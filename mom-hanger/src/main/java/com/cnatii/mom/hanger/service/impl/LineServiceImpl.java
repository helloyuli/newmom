package com.cnatii.mom.hanger.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.account.client.AccountDeptClient;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.hanger.dto.add.HangerLineAddDto;
import com.cnatii.mom.common.hanger.dto.add.LineDeptAddDto;
import com.cnatii.mom.common.hanger.dto.modify.HangerLineModifyDto;
import com.cnatii.mom.common.hanger.dto.query.HangerLineQueryDto;
import com.cnatii.mom.common.hanger.dto.query.LineDeptQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerLineViewDto;
import com.cnatii.mom.common.hanger.dto.view.LineDeptViewDto;
import com.cnatii.mom.hanger.biz.LineBiz;
import com.cnatii.mom.hanger.biz.LineDeptBiz;
import com.cnatii.mom.hanger.entity.Line;
import com.cnatii.mom.hanger.entity.LineDept;
import com.cnatii.mom.hanger.mapper.LineDeptMapper;
import com.cnatii.mom.hanger.mapper.LineMapper;
import com.cnatii.mom.hanger.service.LineService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 吊挂产线管理 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-10-23
 */
@Service
public class LineServiceImpl implements LineService {

    @Resource
    private LineBiz biz;


    @Resource
    private LineDeptBiz lineDeptBiz;


    @Resource
    private AccountDeptClient accountDeptClient;


    @Resource
    private AccountUserClient accountsUserClient;;


    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;


    /**
     * 新增吊挂产线
     *
     * @param addDto 新增dto
     * @return 处理结果
     */
    @Override
    public Boolean add(HangerLineAddDto addDto) {

        //处理产线
        handelAddDto(addDto);

        return biz.add(addDto);
    }


    /**
     * 修改产线管理
     *
     * @param modifyDto 修改dto
     * @return 处理结果
     */
    @Override
    public Boolean update(HangerLineModifyDto modifyDto) {

        //
        handelModifyDto(modifyDto);

        return biz.update(modifyDto);
    }

    @Override
    public List<HangerLineViewDto> queryList(HangerLineQueryDto dto) {
        List<Line> lines = biz.queryList(dto);
        List<HangerLineViewDto> hangerLineViewDtos = LineMapper.INSTANCE.entityList2ViewDtoList(lines);

        returnHandle(hangerLineViewDtos);

        return hangerLineViewDtos;
    }

    @Override
    public PageInfo<HangerLineViewDto> queryLinePage(HangerLineQueryDto queryLineDto) {
        PageInfo<HangerLineViewDto> hangerLineViewDtoPageInfo = biz.queryLinePage(queryLineDto);
        
        if(hangerLineViewDtoPageInfo == null){
            return null;
        }

        List<HangerLineViewDto> pageInfoList = hangerLineViewDtoPageInfo.getList();

        returnHandle(pageInfoList);

        return hangerLineViewDtoPageInfo;
    }

    private void returnHandle(List<HangerLineViewDto> pageInfoList) {
        Map<String, List<LineDeptViewDto>> lineIdGroup = new HashMap<>();
        List<LineDept> lineDepts = lineDeptBiz.queryList(LineDeptQueryDto.builder().hangerLineIdList(pageInfoList.stream().map(HangerLineViewDto::getId).toList()).build());
        if (CollUtil.isNotEmpty(lineDepts)){
            List<LineDeptViewDto> lineDeptViewDtos = LineDeptMapper.INSTANCE.entityList2ViewDtoList(lineDepts);
            lineIdGroup = lineDeptViewDtos.stream().collect(Collectors.groupingBy(LineDeptViewDto::getHangerLineId));
        }


        Map<String, String> dictionaryCodeNameMap = getDeparTment();
        for (HangerLineViewDto hangerLineViewDto : pageInfoList) {
            if (dictionaryCodeNameMap.containsKey(hangerLineViewDto.getDepartmentCode())){
                hangerLineViewDto.setDepartmentCodeName(dictionaryCodeNameMap.get(hangerLineViewDto.getDepartmentCode()));
            }
            hangerLineViewDto.setLineDeptList(lineIdGroup.get(hangerLineViewDto.getId()));

            if (StrUtil.isNotBlank(hangerLineViewDto.getSectionCiId())) {
                List<String> sectionCiIdList = Arrays.stream(hangerLineViewDto.getSectionCiId().split(",")).toList();
                hangerLineViewDto.setSectionCiIdList(sectionCiIdList);
            }
        }
    }

    @Override
    public Boolean delete(String id) {

        Boolean deleteFlg = biz.delete(id);

        //删除关联的部门
        List<LineDept> lineDepts = lineDeptBiz.queryList(LineDeptQueryDto.builder().hangerLineId(id).build());
        if (CollUtil.isNotEmpty(lineDepts)){
            lineDeptBiz.removeBatchByIds(lineDepts.stream().map(LineDept::getId).collect(Collectors.toList()));
        }

        return deleteFlg;
    }

    @Override
    public void fixHistoryData() {
        List<LineDept> lineDeptList = lineDeptBiz.queryList(LineDeptQueryDto.builder().build());
        if (CollUtil.isNotEmpty(lineDeptList)) {
            List<String> deptIdList = lineDeptList.stream().filter(lineDept -> StrUtil.isBlank(lineDept.getDeptCode())).map(LineDept::getDeptId).distinct().toList();
            Map<String, AccountDeptViewDto> deptMap = null;
            if (CollUtil.isNotEmpty(deptIdList)) {
                List<AccountDeptViewDto> deptList = accountDeptClient.getAll(AccountDeptQueryDto.builder().idList(deptIdList).build());
                if (CollUtil.isNotEmpty(deptList)) {
                    deptMap = deptList.stream().collect(Collectors.toMap(AccountDeptViewDto::getId, Function.identity()));
                }
            }
            List<LineDept> updateList = new ArrayList<>();
            for (LineDept lineDept : lineDeptList) {
                if (CollUtil.isNotEmpty(deptMap) && deptMap.containsKey(lineDept.getDeptId())) {
                    lineDept.setDeptCode(deptMap.get(lineDept.getDeptId()).getDeptCode());
                    updateList.add(lineDept);
                }
            }
            if (CollUtil.isNotEmpty(updateList)) {
                lineDeptBiz.updateBatchById(updateList);
            }
        }
    }

    /**
     * 获取科室信息
     *
     * @return {@link Map }<{@link String }, {@link String }>
     * @author lifuhao
     * @date 2024/07/23 20:11:42
     */
    private Map<String, String> getDeparTment() {
        List<DataDictionaryDetailViewDto> abnormalTypeDetailViewDtos = dataDictionaryDetailClient.
                queryList(DataDictionaryDetailQueryDto.builder().tenantId(TenantEnum.CHANGTING.getCode())
                        .dictionaryCode(SelectDataSource.DEPAR_TMENT.getCode()).build());
        Map<String, String> dictionaryCodeNameMap = new HashMap<>();
        if (CollUtil.isNotEmpty(abnormalTypeDetailViewDtos)){
            dictionaryCodeNameMap = abnormalTypeDetailViewDtos.stream().collect(Collectors.toMap(DataDictionaryDetailViewDto::getDictCode, DataDictionaryDetailViewDto::getDictName));
        }
        return dictionaryCodeNameMap;
    }

    /**
     * 处理新增
     *
     * @param addDto
     */
    private void handelAddDto(HangerLineAddDto addDto) {
        // 1、校验编号是否重复
        HangerLineQueryDto queryLineDto = HangerLineQueryDto.builder().eqLineCode(addDto.getLineCode()).build();
        List<Line> viewDtoList = biz.queryList(queryLineDto);

        if (CollUtil.isNotEmpty(viewDtoList) && viewDtoList.size() > 0) {
            throw new ServiceException("吊挂产线编号已经存在");
        }

        //设置课长名称
        if (StrUtil.isNotBlank(addDto.getSectionChiefId())){
            AccountUserViewDto userViewDto = accountsUserClient.getUserById(addDto.getSectionChiefId());
            if (Optional.ofNullable(userViewDto).isPresent()) {
                addDto.setSectionChiefName(userViewDto.getName());
            }
        }

        //设置CI名称
        if (CollUtil.isNotEmpty(addDto.getSectionCiIdList())) {
            Set<String> haset = new HashSet<>(addDto.getSectionCiIdList());
            if (haset.size() != addDto.getSectionCiIdList().size()) {
                throw new ServiceException("选择的用户重复，请重新选择");
            }
            List<AccountUserViewDto> accountUserViewDtos = accountsUserClient.queryList(AccountUserQueryDto.builder().idList(addDto.getSectionCiIdList()).build());
            if (CollUtil.isNotEmpty(accountUserViewDtos)) {
                addDto.setSectionCiName(accountUserViewDtos.stream().map(AccountUserViewDto::getName).collect(Collectors.joining(",")));
                addDto.setSectionCiId(String.join(",", addDto.getSectionCiIdList()));
            }else {
                throw new ServiceException("选择的用户不在系统中,重新选择");
            }
        }

        //默认设置产线id
        String hangerLineId = IdUtil.getSnowflakeNextIdStr();
        addDto.setId(hangerLineId);


        //新增部门班组
        addLineDeptInit(hangerLineId, addDto.getLineDeptList());
        //将班组id\name拼接起来
        if (CollUtil.isNotEmpty(addDto.getLineDeptList())){
            addDto.setDeptId(addDto.getLineDeptList().stream().map(LineDeptAddDto::getDeptId).collect(Collectors.joining(",")));
            addDto.setDeptName(addDto.getLineDeptList().stream().map(LineDeptAddDto::getDeptName).collect(Collectors.joining(",")));
        }

    }

    private void addLineDeptInit(String hangerLineId, List<LineDeptAddDto> lineDeptList) {
        //校验其中用户是否选择重复
        if (CollUtil.isNotEmpty(lineDeptList)){
            //先删除之前的数据
            List<LineDept> lineDepts = lineDeptBiz.queryList(LineDeptQueryDto.builder().hangerLineId(hangerLineId).build());
            if (CollUtil.isNotEmpty(lineDepts)){
                lineDeptBiz.removeBatchByIds(lineDepts);
            }


            List<String> deptIdList = lineDeptList.stream().map(LineDeptAddDto::getDeptId).distinct().toList();
            if (lineDeptList.size() != deptIdList.size()){
                throw new ServiceException("部门选择重复");
            }
            //查询部门表查询关联数据
            List<AccountDeptViewDto> deptViewDtoList = accountDeptClient.getAll(AccountDeptQueryDto.builder().idList(deptIdList).build());
            Map<String, AccountDeptViewDto> deptMap = deptViewDtoList.stream().collect(Collectors.toMap(AccountDeptViewDto::getId, Function.identity()));


            //查询组长数据
            Map<String, String> userIdAndNameMap = new HashMap<>();
            List<String> leaderIdList = lineDeptList.stream().map(LineDeptAddDto::getLeaderId).distinct().toList();
            if (CollUtil.isNotEmpty(leaderIdList) && leaderIdList.size() > 0){
                List<AccountUserViewDto> userViewDtos = accountsUserClient.getAllInfo(leaderIdList);
                userIdAndNameMap = userViewDtos.stream().collect(Collectors.toMap(AccountUserViewDto::getId, AccountUserViewDto::getName));
            }

            for (LineDeptAddDto lineDeptAddDto : lineDeptList) {
                lineDeptAddDto.setDeptName(deptMap.get(lineDeptAddDto.getDeptId()).getName());
                lineDeptAddDto.setDeptCode(deptMap.get(lineDeptAddDto.getDeptId()).getDeptCode());
                lineDeptAddDto.setLeaderName(userIdAndNameMap.get(lineDeptAddDto.getLeaderId()));
                lineDeptAddDto.setHangerLineId(hangerLineId);
            }

            //批量新增产线班组数据
            lineDeptBiz.batchAdd(lineDeptList);
        }
    }

    /**
     * 处理修改
     *
     * @param modifyDto
     */
    private void handelModifyDto(HangerLineModifyDto modifyDto) {
        // 1、校验编号是否重复
        HangerLineQueryDto queryLineDto = HangerLineQueryDto.builder().eqLineCode(modifyDto.getLineCode()).build();
        List<Line> viewDtoList = biz.queryList(queryLineDto);

        if (CollUtil.isNotEmpty(viewDtoList) && viewDtoList.stream()
                .filter(line -> !StrUtil.equals(line.getId(), modifyDto.getId()))
                .anyMatch(line -> StrUtil.equals(line.getLineCode(), modifyDto.getLineCode()))) {
            throw new ServiceException("吊挂产线编号已经存在");
        }


        //设置课长名称
        if (StrUtil.isNotBlank(modifyDto.getSectionChiefId())){
            AccountUserViewDto userViewDto = accountsUserClient.getUserById(modifyDto.getSectionChiefId());
            if (Optional.ofNullable(userViewDto).isPresent()) {
                modifyDto.setSectionChiefName(userViewDto.getName());
            }
        }

        //设置CI名称
        if (CollUtil.isNotEmpty(modifyDto.getSectionCiIdList())) {
            Set<String> haset = new HashSet<>(modifyDto.getSectionCiIdList());
            if (haset.size() != modifyDto.getSectionCiIdList().size()) {
                throw new ServiceException("选择的用户重复，请重新选择");
            }
            List<AccountUserViewDto> accountUserViewDtos = accountsUserClient.queryList(AccountUserQueryDto.builder().idList(modifyDto.getSectionCiIdList()).build());
            if (CollUtil.isNotEmpty(accountUserViewDtos)) {
                modifyDto.setSectionCiName(accountUserViewDtos.stream().map(AccountUserViewDto::getName).collect(Collectors.joining(",")));
                modifyDto.setSectionCiId(String.join(",", modifyDto.getSectionCiIdList()));
            }else {
                throw new ServiceException("选择的用户不在系统中,重新选择");
            }
        }

        //新增部门班组
        addLineDeptInit(modifyDto.getId(), modifyDto.getLineDeptList());

        //将班组id\name拼接起来
        if (CollUtil.isNotEmpty(modifyDto.getLineDeptList())){
            modifyDto.setDeptId(modifyDto.getLineDeptList().stream().map(LineDeptAddDto::getDeptId).collect(Collectors.joining(",")));
            modifyDto.setDeptName(modifyDto.getLineDeptList().stream().map(LineDeptAddDto::getDeptName).collect(Collectors.joining(",")));
        }

    }
}
