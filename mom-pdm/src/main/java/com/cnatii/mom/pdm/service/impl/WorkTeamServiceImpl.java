package com.cnatii.mom.pdm.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.account.client.AccountDeptClient;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.enums.data.DataProcessConfigType;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.pdm.dto.add.WorkTeamAddDto;
import com.cnatii.mom.common.pdm.dto.add.WorkTeamPersonAddDto;
import com.cnatii.mom.common.pdm.dto.modify.WorkTeamModifyDto;
import com.cnatii.mom.common.pdm.dto.query.WorkTeamPersonQueryDto;
import com.cnatii.mom.common.pdm.dto.query.WorkTeamQueryDto;
import com.cnatii.mom.common.pdm.dto.view.WorkTeamViewDto;
import com.cnatii.mom.pdm.biz.WorkTeamBiz;
import com.cnatii.mom.pdm.biz.WorkTeamPersonBiz;
import com.cnatii.mom.pdm.entity.WorkTeam;
import com.cnatii.mom.pdm.entity.WorkTeamPerson;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.mapper.WorkTeamMapper;
import com.cnatii.mom.pdm.mapper.WorkTeamPersonMapper;
import com.cnatii.mom.pdm.service.WorkTeamService;
import com.cnatii.mom.pdm.vo.input.WorkTeamPersonPostVo;
import com.cnatii.mom.pdm.vo.input.WorkTeamPersonPutVo;
import com.cnatii.mom.pdm.vo.input.WorkTeamPostVo;
import com.cnatii.mom.pdm.vo.input.WorkTeamPutVo;
import com.cnatii.mom.pdm.vo.output.AccountUserGetVo;
import com.cnatii.mom.pdm.vo.output.WorkTeamGetVo;
import com.cnatii.mom.pdm.vo.output.WorkTeamPersonGetVo;
import com.cnatii.mom.pdm.vo.query.WorkTeamQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 班组管理表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
@RequiredArgsConstructor
@Transactional(rollbackFor = Exception.class)
public class WorkTeamServiceImpl implements WorkTeamService {

    @Resource
    private DataDictionaryDetailClient dictDetailClient;

    private final AccountUserClient accountUserClient;
    private final AccountDeptClient deptClient;
    private final WorkTeamBiz biz;
    private final WorkTeamPersonBiz workTeamPersonBiz;


    @Override
    public RestResult<List<WorkTeamGetVo>> queryWorkTeamPage(WorkTeamQueryVo queryWorkTeamVo) {
        //1、信息转换处理
        WorkTeamQueryDto queryWorkTeamDto = WorkTeamMapper.INSTANCE.queryVo2Dto(queryWorkTeamVo);

        //查询条件初始化
        if (StrUtil.isNotBlank(queryWorkTeamVo.getLeaderName())){
            List<WorkTeamPerson> teamPersonList = workTeamPersonBiz.queryList(WorkTeamPersonQueryDto.builder().personName(queryWorkTeamVo.getLeaderName()).leaderFlag(Boolean.TRUE).build());
            if (CollUtil.isEmpty(teamPersonList)){
                throw new ServiceException("查询不到组长数据");
            }
            List<String> workTeamIdList = teamPersonList.stream().map(WorkTeamPerson::getWorkTeamId).distinct().toList();
            queryWorkTeamDto.setIdList(workTeamIdList);
        }

        if (StrUtil.isNotBlank(queryWorkTeamVo.getPersonName())){
            List<WorkTeamPerson> teamPersonList = workTeamPersonBiz.queryList(WorkTeamPersonQueryDto.builder().personName(queryWorkTeamVo.getPersonName()).build());
            if (CollUtil.isEmpty(teamPersonList)){
                throw new ServiceException("查询不到员工数据");
            }
            List<String> workTeamIdList = teamPersonList.stream().map(WorkTeamPerson::getWorkTeamId).distinct().toList();
            queryWorkTeamDto.setIdList(workTeamIdList);
        }

        //2、查询处理
        PageInfo<WorkTeamViewDto> pageInfo = biz.queryWorkTeamPage(queryWorkTeamDto);
        if (pageInfo == null) {
            return RestResult.success(null);
        }

        List<WorkTeamGetVo> getVoList = WorkTeamMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        initListResult(getVoList);

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    @Override
    public List<WorkTeamGetVo> queryList(WorkTeamQueryDto queryWorkTeamDto) {
        //1、查询处理
        List<WorkTeam> workTeamList = biz.queryList(queryWorkTeamDto);
        if (CollUtil.isEmpty(workTeamList)){
            return null;
        }
        //转换
        List<WorkTeamGetVo> getVoList = WorkTeamMapper.INSTANCE.entityList2VoList(workTeamList);
        initListResult(getVoList);
        return getVoList;
    }

    /**
     * 删除班组
     * @param id
     * @return
     */
    @Override
    public Boolean delete(String id) {

        List<WorkTeamPerson> teamPersonList = workTeamPersonBiz.queryList(WorkTeamPersonQueryDto.builder().workTeamId(id).build());
        Boolean deleteFlg1 = biz.delete(id);

        List<String> teamPersonIds = teamPersonList.stream().map(WorkTeamPerson::getId).toList();
        Boolean deleteFlg2 = workTeamPersonBiz.removeBatchByIds(teamPersonIds);

        return deleteFlg1 && deleteFlg2;
    }


    /**
     * 新增班组
     * @param postWorkTeamVo
     * @return
     */
    @Override
    public Boolean add(WorkTeamPostVo postWorkTeamVo) {
        // 1、新增处理
        WorkTeamAddDto addDto = WorkTeamMapper.INSTANCE.postVo2Dto(postWorkTeamVo);
        //编号递增
        addDto.setTeamNo("SC"+String.format( "%04d",biz.totoalCount()+1));
        String workTeamId = IdUtil.getSnowflakeNextIdStr();
        addDto.setId(workTeamId);

        List<WorkTeamPersonPostVo> workTeamPersonList = postWorkTeamVo.getWorkTeamPersonList();
        List<WorkTeamPersonAddDto> workTeamPersonAddDtoList = WorkTeamPersonMapper.INSTANCE.postVoList2Dto(workTeamPersonList);
        //新增成员初始化数据
        addPersonInit(workTeamId, workTeamPersonAddDtoList);

        if (StrUtil.isNotBlank(addDto.getTeamType())){
            DataDictionaryDetailViewDto viewDto = dictDetailClient.queryByModel(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.TEAM_TYPE.getCode()).dictCode(addDto.getTeamType()).build());
            addDto.setTeamTypeName(viewDto.getDictName());
        }

        Boolean addFlg = biz.add(addDto);
        Boolean addFlg1 = workTeamPersonBiz.batchAdd(workTeamPersonAddDtoList);

        return addFlg && addFlg1;
    }

    @Override
    public Boolean update(WorkTeamPutVo putWorkTeamVo) {

        WorkTeamModifyDto workTeamModifyDto = WorkTeamMapper.INSTANCE.putVo2Dto(putWorkTeamVo);

        //全量删除成员
        List<WorkTeamPerson> workTeamPeople = workTeamPersonBiz.queryList(WorkTeamPersonQueryDto.builder().workTeamId(putWorkTeamVo.getId()).build());
        List<String> personId = workTeamPeople.stream().map(WorkTeamPerson::getId).toList();
        boolean deleteFlg = workTeamPersonBiz.removeBatchByIds(personId);

        //全量新增
        List<WorkTeamPersonPostVo> workTeamPersonList = putWorkTeamVo.getWorkTeamPersonList();
        List<WorkTeamPersonAddDto> workTeamPersonAddDtoList = WorkTeamPersonMapper.INSTANCE.postVoList2Dto(workTeamPersonList);
        //新增成员初始化数据
        addPersonInit(putWorkTeamVo.getId(), workTeamPersonAddDtoList);

        if (StrUtil.isNotBlank(workTeamModifyDto.getTeamType())){
            DataDictionaryDetailViewDto dictView = dictDetailClient.queryByModel(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.TEAM_TYPE.getCode())
                    .dictCode(workTeamModifyDto.getTeamType()).build());
            workTeamModifyDto.setTeamTypeName(dictView.getDictName());
        }
        Boolean updateFlg = biz.update(workTeamModifyDto);
        Boolean addFlg = workTeamPersonBiz.batchAdd(workTeamPersonAddDtoList);

        return updateFlg && addFlg && deleteFlg;
    }

    /**
     * 查询用户数据
     * @param postWorkTeamVo
     * @return
     */
    @Override
    public List<AccountUserGetVo> queryAccountList(WorkTeamPostVo postWorkTeamVo) {

        //查询用户
        List<AccountUserViewDto> accountUserViewDtos = accountUserClient.queryList(AccountUserQueryDto.builder().status(BooleanEnum.NO.getCode().intValue()).build());
        if (CollUtil.isEmpty(accountUserViewDtos)){
            return null;
        }

        List<AccountUserGetVo> accountUserGetVos = BeanUtil.copyToList(accountUserViewDtos, AccountUserGetVo.class);
        List<String> personIdList = new ArrayList<>();
        List<WorkTeamPerson> workTeamPersonList = workTeamPersonBiz.queryList(WorkTeamPersonQueryDto.builder().build());
        if (CollUtil.isNotEmpty(workTeamPersonList)){
            personIdList = workTeamPersonList.stream().map(WorkTeamPerson::getPersonId).toList();
        }

        //用户转换，特定给班组管理，如果已经选择过员工则置灰
        List<String> finalPersonIdList = personIdList;
        accountUserGetVos.forEach(f -> {
            f.setAccountUserId(f.getId());
            if (CollUtil.isNotEmpty(finalPersonIdList)){
                if (finalPersonIdList.contains(f.getId())){
                    f.setExist(Boolean.TRUE);
                }else {
                    f.setExist(Boolean.FALSE);
                }
            }
        });


        return accountUserGetVos;
    }

    /**
     * 查询详情
     * @param id
     * @return
     */
    @Override
    public WorkTeamGetVo queryById(String id) {
        WorkTeam workTeam = biz.queryById(id);
        if (ObjectUtil.isEmpty(workTeam)){
            return null;
        }
        WorkTeamGetVo getWorkTeamVo = WorkTeamMapper.INSTANCE.entity2Vo(workTeam);

        List<WorkTeamPerson> teamPersonList = workTeamPersonBiz.queryList(WorkTeamPersonQueryDto.builder().workTeamId(getWorkTeamVo.getId()).build());
        List<WorkTeamPersonGetVo> teamPersonGetVos = WorkTeamPersonMapper.INSTANCE.entityList2VoList(teamPersonList);

        getWorkTeamVo.setWorkTeamPersonList(teamPersonGetVos);
        getWorkTeamVo.setPersonNum(teamPersonGetVos.size());

        //组长显示
        List<WorkTeamPersonGetVo> workTeamPersonGetVos = teamPersonGetVos.stream().filter(WorkTeamPersonGetVo::getLeaderFlag).toList();
        AtomicInteger keyAtomic = new AtomicInteger(1);
        workTeamPersonGetVos.forEach(f-> f.setKey(keyAtomic.getAndIncrement()));
        String personName = workTeamPersonGetVos.iterator().next().getPersonName();
        getWorkTeamVo.setLeaderName(personName);
        getWorkTeamVo.setWorkTeamPersonList(workTeamPersonGetVos);
        //返回
        return getWorkTeamVo;
    }



    private void addPersonInit(String workTeamId, List<WorkTeamPersonAddDto> workTeamPersonAddDtoList) {

        //校验其中用户是否选择重复
        if (CollUtil.isNotEmpty(workTeamPersonAddDtoList)){
            List<String> personIdList = workTeamPersonAddDtoList.stream().map(WorkTeamPersonAddDto::getPersonId).distinct().toList();
            if (personIdList.size() != workTeamPersonAddDtoList.size()){
                throw new ServiceException("人员选择重复");
            }
        }
        //查询人员是否已经被选择过，如果存在则删除之前选择的人员
        List<WorkTeamPerson> workTeamPersonList = workTeamPersonBiz.queryList(WorkTeamPersonQueryDto.builder().personIdList(workTeamPersonAddDtoList.stream().map(WorkTeamPersonAddDto::getPersonId).toList()).build());
        if (CollUtil.isNotEmpty(workTeamPersonList)){
            //删除对应已存在的用户，班组人员只能选择一个班组
            workTeamPersonBiz.removeBatchByIds(workTeamPersonList.stream().map(WorkTeamPerson::getId).toList());

            //校验当前人员是否是组长，如果是组长变更当前组下面人员组长信息
            Optional<String> stringOptional = workTeamPersonList.stream().filter(WorkTeamPerson::getLeaderFlag).map(WorkTeamPerson::getWorkTeamId).findFirst();
            if (stringOptional.isPresent()){
                //老的班组信息(如果班组只有一个成员，则抛出错误信息)
                String oldWorkTeamId = stringOptional.get();
                WorkTeamPersonQueryDto personQueryDto = WorkTeamPersonQueryDto.builder().workTeamId(oldWorkTeamId).build();
                personQueryDto.setSortColumn("+createTime");
                List<WorkTeamPerson> teamPersonList = workTeamPersonBiz.queryList(personQueryDto);
                if (CollUtil.isEmpty(teamPersonList) || teamPersonList.size() == 0){
                    throw new ServiceException(workTeamPersonList.get(0).getPersonName() +",成员有被选过，且班组只有一个成员,请修改正常");
                }
                WorkTeamPerson workTeamPerson = teamPersonList.get(0);

                //更改第一个组员为组长
                if (ObjectUtil.isNotEmpty(workTeamPerson)){
                    workTeamPerson.setLeaderFlag(Boolean.TRUE);
                    workTeamPersonBiz.updateById(workTeamPerson);
                }
            }
        }


        //校验是否有组长
        List<WorkTeamPersonAddDto> personAddDtos = workTeamPersonAddDtoList.stream().filter(f -> f.getLeaderFlag()).toList();
        if (CollUtil.isEmpty(personAddDtos) || personAddDtos.size() > 1){
            throw new ServiceException("没有选择组长或者组长选择了多个");
        }
        //查找部门 、 查询人员
        List<String> personIdList = workTeamPersonAddDtoList.stream().map(WorkTeamPersonAddDto::getPersonId).toList();
        List<AccountUserViewDto> userViewDtos = accountUserClient.queryList(AccountUserQueryDto.builder().idList(personIdList).build());
        Map<String, AccountUserViewDto> userIdMap = userViewDtos.stream().collect(Collectors.toMap(AccountUserViewDto::getId, Function.identity()));

        Map<String, AccountDeptViewDto> deptViewDtoMap = new HashMap<>();
        List<String> deptIds = workTeamPersonAddDtoList.stream().map(WorkTeamPersonAddDto::getDeptId).toList();
        List<AccountDeptViewDto> deptViewDtos = deptClient.getAll(AccountDeptQueryDto.builder().idList(deptIds).build());
        if (CollUtil.isNotEmpty(deptViewDtos)){
            deptViewDtoMap = deptViewDtos.stream().collect(Collectors.toMap(AccountDeptViewDto::getId, Function.identity()));
        }
        //数据处理
        Map<String, AccountDeptViewDto> finalDeptViewDtoMap = deptViewDtoMap;
        workTeamPersonAddDtoList.forEach(f ->{
            AccountUserViewDto userViewDto = userIdMap.get(f.getPersonId());

            f.setPersonName(userViewDto.getName());

            AccountDeptViewDto deptViewDto = finalDeptViewDtoMap.get(f.getDeptId());
            if (ObjectUtil.isNotEmpty(deptViewDto)){
                f.setDeptName(deptViewDto.getName());
            }

            f.setWorkTeamId(workTeamId);
        });
    }


    /**
     * 初始化返回数据
     * @param getVoList
     */
    private void initListResult(List<WorkTeamGetVo> getVoList) {
        //数据初始化
        List<String> workTeamIdList = getVoList.stream().map(WorkTeamGetVo::getId).toList();

        Map<String, List<WorkTeamPerson>> workTeamIdGroup = new HashMap<>();
        List<WorkTeamPerson> teamPersonList = workTeamPersonBiz.queryList(WorkTeamPersonQueryDto.builder().workTeamIdList(workTeamIdList).build());
        if (CollUtil.isNotEmpty(teamPersonList)){
            workTeamIdGroup = teamPersonList.stream().collect(Collectors.groupingBy(WorkTeamPerson::getWorkTeamId));
        }
        Map<String, List<WorkTeamPerson>> finalWorkTeamIdGroup = workTeamIdGroup;
        getVoList.forEach(f -> {
            f.setName(f.getTeamName());
            //成员必填，可不用判空
            List<WorkTeamPerson> workTeamPersonList = finalWorkTeamIdGroup.get(f.getId());
            if (CollUtil.isNotEmpty(workTeamPersonList)){
                f.setWorkTeamName(f.getName());

                f.setPersonNum(workTeamPersonList.size());
                f.setPersonNameJoint(workTeamPersonList.stream().map(WorkTeamPerson::getPersonName).collect(Collectors.joining("、")));

                Optional<WorkTeamPerson> teamPerson = workTeamPersonList.stream().filter(WorkTeamPerson::getLeaderFlag).findFirst();
                if (teamPerson.isPresent()){
                    WorkTeamPerson workTeamPerson = teamPerson.get();
                    f.setLeaderName(workTeamPerson.getPersonName());
                    f.setLeaderPersonName(workTeamPerson.getPersonName());
                    f.setLeaderId(workTeamPerson.getPersonId());
                    f.setPersonId(workTeamPerson.getPersonId());
                    f.setPersonName(workTeamPerson.getPersonName());

                }
                List<WorkTeamPersonGetVo> teamPersonGetVos = WorkTeamPersonMapper.INSTANCE.entityList2VoList(workTeamPersonList);
                AtomicInteger keyAtomic = new AtomicInteger(1);
                teamPersonGetVos.forEach(personGetVo-> {
                    personGetVo.setKey(keyAtomic.getAndIncrement());
                    personGetVo.setName(personGetVo.getPersonName());

                });
                f.setWorkTeamPersonList(teamPersonGetVos);
            }


        });
    }
}
