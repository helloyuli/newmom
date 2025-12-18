package com.cnatii.mom.account.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.account.biz.DeptBiz;
import com.cnatii.mom.account.biz.UserBiz;
import com.cnatii.mom.account.entity.Dept;
import com.cnatii.mom.account.entity.User;
import com.cnatii.mom.account.mapper.DeptMapper;
import com.cnatii.mom.account.service.DeptService;
import com.cnatii.mom.account.vo.output.DeptGetVo;
import com.cnatii.mom.common.account.dto.OrgTreeNode;
import com.cnatii.mom.common.account.dto.add.AccountDeptAddDto;
import com.cnatii.mom.common.account.dto.modify.AccountDeptModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.data.client.DataWorkshopClient;
import com.cnatii.mom.common.data.dto.view.DataWorkshopViewDto;
import com.cnatii.mom.common.enums.account.DeptTypeEnum;
import com.cnatii.mom.common.hanger.client.HangerLineClient;
import com.cnatii.mom.common.hanger.dto.view.HangerLineViewDto;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.third.client.ThirdHRClient;
import com.cnatii.mom.common.third.dto.hr.getHrParam;
import com.cnatii.mom.common.third.dto.wage.ThirdDeptSyncDto;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 部门表 服务实现类
 * </p>
 *
 * @author liyang
 * @since 2023-09-11
 */
@RequiredArgsConstructor
@Service
@Slf4j
public class DeptServiceImpl implements DeptService {

    private final DeptBiz biz;
    private final UserBiz userBiz;
    @Resource
    private ThirdHRClient hrClient;
    @Resource
    private DataWorkshopClient dataWorkshopClient;

    @Resource
    private HangerLineClient hangerLineClient;

    /**
     * 新增部门表信息
     *
     * @param deptAddDto 新增部门表信息
     * @return 新增部门表信息
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean add(AccountDeptAddDto deptAddDto) {

        // 校验名称唯一性
        if (!checkName(deptAddDto.getName(), null)) {
            throw new ServiceException("已存在相同部门名称，请修改!");
        }

        // 校验编码唯一性
        if (!checkDeptCode(deptAddDto.getDeptCode(), null)) {
            throw new ServiceException("部门编码已存在,新增失败!");
        }
        deptAddDto.setWorkshopName(this.getWorkshopName(deptAddDto.getWorkshopId()));
        deptAddDto.setTenantId(LoginHelper.getTenantId());
        // 保存并返回新增部门ID
        String deptId = biz.add(deptAddDto);
        if (CommonStringUtils.isEmpty(deptId)) {
            return false;
        }

        // 更新部门等级和部门层级代码
        String wholeCode;
        String wholeName;
        int deptLevel;
        if (deptAddDto.getParentId() != null) {
            Dept dept = biz.queryById(deptAddDto.getParentId());
            wholeCode = dept.getWholeCode() + "," + deptId;
            wholeName = dept.getWholeName() + "," + deptAddDto.getName();
            deptLevel = dept.getDeptLevel() + 1;
        } else {
            wholeCode = deptId;
            deptLevel = 1;
            wholeName = deptAddDto.getName();
        }
        return biz.update(new UpdateWrapper<Dept>().lambda().set(Dept::getWholeCode, wholeCode).set(Dept::getWholeName, wholeName)
                .set(Dept::getDeptLevel, deptLevel).eq(Dept::getId, deptId));
    }

    /**
     * 校验部门的名称是否唯一
     *
     * @param name 名字
     * @param neId ne id
     */
    private boolean checkName(String name, String neId) {
        List<Dept> deptList = biz.queryList(AccountDeptQueryDto.builder().eqName(name).neId(neId).build());
        if (CollUtil.isNotEmpty(deptList)) {
            return false;
        }
        return true;
    }

    /**
     * 校验部门的编码是否唯一
     *
     * @param deptCode 部门编码
     * @param neId     ne id
     */
    private boolean checkDeptCode(String deptCode, String neId) {
        List<Dept> deptList = biz.queryList(AccountDeptQueryDto.builder().eqDeptCode(deptCode).neId(neId).build());

        if (CollUtil.isNotEmpty(deptList)) {
            return false;
        }

        return true;
    }

    /**
     * 查询部门表列表（不分页）
     *
     * @param queryDto 查询部门表dto
     * @return 部门表列表
     */
    @Override
    public List<AccountDeptViewDto> queryList(AccountDeptQueryDto queryDto) {
        //获得所有部门对象
        List<Dept> deptList = biz.queryList(queryDto);

        List<AccountDeptViewDto> viewAccountDeptDtoList = DeptMapper.INSTANCE.entityList2ViewDtoList(deptList);
        //将各个部门的所有成员数量放入对象
        initListResult(viewAccountDeptDtoList);
        //找出所有的主节点
        List<AccountDeptViewDto> parentDeptList = viewAccountDeptDtoList.stream().filter(i -> i.getParentId() == null).collect(Collectors.toList());
        //主节点循环遍历，拿到每个主节点下的子节点
        for (AccountDeptViewDto DeptDto : parentDeptList) {

            DeptDto.setAccountDeptId(DeptDto.getId());
            List<AccountDeptViewDto> tmpSonList = viewAccountDeptDtoList.stream().filter(i ->
                            CommonStringUtils.splitList(i.getWholeCode(), ",").contains(DeptDto.getId()) && i.getDeptLevel() > DeptDto.getDeptLevel())
                    .collect(Collectors.toList());

            //找到所有子节点并赋值
            initSonList(DeptDto, tmpSonList);
        }

        return parentDeptList;
    }

    /**
     * 初始化列表查询结果
     *
     * @param viewAccountDeptDtoList 列表查询结果
     */
    private void initListResult(List<AccountDeptViewDto> viewAccountDeptDtoList) {
        if (CollUtil.isNotEmpty(viewAccountDeptDtoList)) {
            List<User> users = userBiz.queryList(AccountUserQueryDto.builder().build());
            Map<String, List<User>> accountUserMap = users.stream().collect(Collectors.groupingBy(User::getDeptId));

            for (AccountDeptViewDto viewAccountDeptDto : viewAccountDeptDtoList) {
                viewAccountDeptDto.setAccountDeptId(viewAccountDeptDto.getId());
                if (viewAccountDeptDto.getDeptType() != null) {
                    viewAccountDeptDto.setDeptTypeName(DeptTypeEnum.getNameByCode(viewAccountDeptDto.getDeptType()));
                }
                //统计各个部门下的员工数量
                List<User> userList = accountUserMap.get(viewAccountDeptDto.getId());
                if (CollUtil.isNotEmpty(userList)) {
                    viewAccountDeptDto.setUserNum(userList.size());
                }

                //为下拉框所用属性赋值
                viewAccountDeptDto.setKey(String.valueOf(viewAccountDeptDto.getId()));
                viewAccountDeptDto.setTitle(viewAccountDeptDto.getName());
                viewAccountDeptDto.setValue(String.valueOf(viewAccountDeptDto.getId()));
            }
        }
    }


    /**
     * 通过父节点找到所有子节点 并赋值
     *
     * @param parentVo 父节点
     * @param sonList  所有子节点
     */
    private void initSonList(AccountDeptViewDto parentVo, List<AccountDeptViewDto> sonList) {
        if (CollUtil.isNotEmpty(sonList)) {
            for (AccountDeptViewDto accountDeptDto : sonList) {
                accountDeptDto.setAccountDeptId(accountDeptDto.getId());

                List<AccountDeptViewDto> returnList = sonList.stream().filter(i -> accountDeptDto.getId()
                        .equals(i.getParentId())).collect(Collectors.toList());

                if (CollUtil.isNotEmpty(returnList)) {
                    accountDeptDto.setChildren(returnList);
                }
            }

            //筛选掉跨级节点
            sonList = sonList.stream().filter(i -> i.getDeptLevel() == (parentVo.getDeptLevel() + 1)).collect(Collectors.toList());
            parentVo.setChildren(sonList);
        }
    }

    /**
     * 分页查询部门表列表
     *
     * @param queryAccountDeptDto 查询部门表dto
     * @return 部门表列表
     */
    @Override
    public PageInfo<AccountDeptViewDto> queryPage(AccountDeptQueryDto queryAccountDeptDto) {
        queryAccountDeptDto.setParentIdNullFlag(true);
        PageInfo<AccountDeptViewDto> viewAccountDeptDtoPageInfo = biz.queryAccountDeptPage(queryAccountDeptDto);
        if (viewAccountDeptDtoPageInfo != null) {
            initListResult(viewAccountDeptDtoPageInfo.getList());
        } else {
            return new PageInfo<>();
        }

        //获得所有子对象
        //处理返回数据
        initListResult(queryAccountDeptDto, viewAccountDeptDtoPageInfo.getList());
        return viewAccountDeptDtoPageInfo;
    }

    @Override
    public Boolean delete(String id, String userId) {
        Dept dept = biz.queryById(id);
        //删除校验是否关联员工或下级部门关联员工
        List<User> users = userBiz.queryList(AccountUserQueryDto.builder().deptId(id).tenantId(dept.getTenantId()).build());
        if (CollUtil.isNotEmpty(users)) {
            throw new ServiceException("部门已关联员工,删除失败!");
        }

        //根据id查询下级所有部门集合,并校验下级所有部门是否存在关联员工
        List<Dept> deptList = biz.queryList(AccountDeptQueryDto.builder()
                .rightWholeCode(dept.getWholeCode() + ",").tenantId(dept.getTenantId()).build());
        List<String> idList = new ArrayList<>();
        if (CollUtil.isNotEmpty(deptList)) {
            idList = deptList.stream().map(Dept::getId).collect(Collectors.toList());
            List<User> userList = userBiz.queryList(AccountUserQueryDto.builder().depatIdList(idList)
                    .tenantId(dept.getTenantId()).build());
            if (CollUtil.isNotEmpty(userList)) {
                throw new ServiceException("下级部门已关联员工,删除失败!");
            }
        }
        idList.add(id);

        return biz.update(new UpdateWrapper<Dept>().lambda().set(Dept::getDelFlag, 1).set(Dept::getUpdateTime, LocalDateTime.now())
                .set(Dept::getUpdater, userId)
                .in(Dept::getId, idList));
    }

    @Override
    public Boolean syncDept(getHrParam param) {
        List<ThirdDeptSyncDto> wageDeptList = hrClient.getDeptList(param);
        if (wageDeptList != null && !wageDeptList.isEmpty()) {
            for (ThirdDeptSyncDto wageDept : wageDeptList) {

                String parentId = "";
                //处理父级部门
                //不是一级部门
                if (CommonStringUtils.isNotEmpty(wageDept.getParentCode())) {
                    Dept parent;
                    try {
                        parent = biz.getOne(new LambdaQueryWrapper<Dept>()
                                .eq(Dept::getDeptCode, wageDept.getParentCode())
                                .eq(Dept::getTenantId, wageDept.getTenantId())
                                .eq(Dept::getDelFlag, false));
                    } catch (Exception e) {
                        log.error("获取上级部门getOne失败:{}", wageDept);
                        return false;
                    }

                    //上级部门为空 则新增上级部门
                    if (parent == null) {
                        Dept accountDeptAddDto = addParentDept(wageDept);
                        parentId = accountDeptAddDto.getId();
                        this.updateWholeCodeAndName(accountDeptAddDto, parentId, parentId);
                    } else {    //上级部门不为空
                        parentId = parent.getId();
                    }
                }
                Dept dept;
                try {
                    dept = biz.getOne(new LambdaQueryWrapper<Dept>()
                            .eq(Dept::getDeptCode, wageDept.getDeptCode())
                            .eq(Dept::getTenantId, wageDept.getTenantId())
                            .eq(Dept::getDelFlag, false));
                } catch (Exception e) {
                    log.error("获取部门getOne失败:{}", wageDept);
                    return false;
                }
                if (dept != null) {
                    dept.setName(wageDept.getName());
                    dept.setParentId(parentId);
                    dept.setDeptLevel(wageDept.getDeptLevel());
                    VOUtil.fillUpdateSpecial(dept);
                    biz.updateById(dept);
                    this.updateWholeCodeAndName(dept, dept.getId(), parentId);
                } else if ("0".equals(wageDept.getStatus())) {
                    Dept accountDeptAddDto = addDept(wageDept, parentId);
                    this.updateWholeCodeAndName(accountDeptAddDto, accountDeptAddDto.getId(), parentId);
                }
            }

        }
        return true;
    }

    private Dept addDept(ThirdDeptSyncDto wageDept, String parentId) {
        Dept accountDeptAddDto = new Dept();
        accountDeptAddDto.setTenantId(wageDept.getTenantId());
        accountDeptAddDto.setDeptCode(wageDept.getDeptCode());
        accountDeptAddDto.setName(wageDept.getName());
        accountDeptAddDto.setParentId(parentId);
        accountDeptAddDto.setDeptLevel(wageDept.getDeptLevel());
        accountDeptAddDto.setWholeCode("");
        accountDeptAddDto.setWorkshopId("");
        accountDeptAddDto.setWorkshopName("");

        VOUtil.fillCreateSpecial(accountDeptAddDto);
        biz.save(accountDeptAddDto);
        return accountDeptAddDto;
    }

    private Dept addParentDept(ThirdDeptSyncDto wageDept) {
        Dept accountDeptAddDto = new Dept();
        accountDeptAddDto.setTenantId(wageDept.getTenantId());
        accountDeptAddDto.setDeptCode(wageDept.getParentCode());
        accountDeptAddDto.setName(wageDept.getParentName());
        accountDeptAddDto.setDeptLevel((byte) 1);
        accountDeptAddDto.setParentId("");
        accountDeptAddDto.setWholeCode("");
        accountDeptAddDto.setWorkshopId("");
        accountDeptAddDto.setWorkshopName("");

        VOUtil.fillCreateSpecial(accountDeptAddDto);
        biz.save(accountDeptAddDto);
        return accountDeptAddDto;
    }

    /**
     * 更新 wholeCode 和 wholeName
     *
     * @param dto
     * @param id
     * @param parentId
     */
    private void updateWholeCodeAndName(Dept dto, String id, String parentId) {
        AccountDeptModifyDto modifyDto = new AccountDeptModifyDto();
        modifyDto.setId(id);
        if (dto.getDeptLevel() == 1) {
            modifyDto.setWholeCode(id);
            modifyDto.setWholeName(dto.getName().trim());
            biz.update(modifyDto);
        } else {
            Dept parentDept = biz.queryById(parentId);
            if (!Objects.isNull(parentDept)) {
                modifyDto.setWholeCode(parentDept.getWholeCode() + "," + id);
                modifyDto.setWholeName(parentDept.getWholeName() + "," + dto.getName());
                biz.update(modifyDto);
            }
        }
    }

    @Override
    public List<Dept> querySecondList(AccountDeptQueryDto queryAccountDeptDto) {
        //先查出一级部门
        List<Dept> list = biz.queryList(queryAccountDeptDto.setDeptLevel((byte) 3));
        if (CollectionUtil.isNotEmpty(list)) {
            //在查出二级部门
            return biz.queryList(AccountDeptQueryDto.builder().parentIdList(list.stream().map(Dept::getId).toList()).deptLevel((byte) 4).build());
        }
        return null;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean update(AccountDeptModifyDto modifyDto) {
        // 校验名称唯一性
        if (!checkName(modifyDto.getName(), modifyDto.getId())) {
            throw new ServiceException("已存在相同部门名称，请修改!");
        }
        // 校验编码唯一性
        if (!checkDeptCode(modifyDto.getDeptCode(), modifyDto.getId())) {
            throw new ServiceException("部门编码已存在,新增失败!");
        }
        if (CommonStringUtils.equals(modifyDto.getId(), modifyDto.getParentId())) {
            throw new ServiceException("上级部门不能为自己!");
        }
        modifyDto.setWorkshopName(this.getWorkshopName(modifyDto.getWorkshopId()));
        //检验上级部门是否为自己的下级部门
        this.checkChildDept(modifyDto);
        //如果部门名称更新了，则所有的相关wholeName都要更新
        this.updateWholeName(modifyDto);
        //如果上级部门变更了,则更新部门等级和部门层级代码
        this.updateLayer(modifyDto);
        boolean flag = biz.update(modifyDto);
        if (!flag) {
            throw new ServiceException("部门更新失败!");
        }
        return flag;
    }

    /**
     * 查询部门树状数据数据
     *
     * @param queryAccountDeptDto
     * @return
     */
    @Override
    public List<AccountDeptViewDto> queryDeptTree(AccountDeptQueryDto queryAccountDeptDto) {


        queryAccountDeptDto.setParentIdNullFlag(true);
        List<Dept> depts = biz.queryList(queryAccountDeptDto);
        if (CollUtil.isEmpty(depts)) {
            return null;
        }
        List<AccountDeptViewDto> accountDeptViewDtoList = DeptMapper.INSTANCE.entityList2ViewDtoList(depts);

        //父节点
        initListResult(accountDeptViewDtoList);

        //子节点
        initListResult(queryAccountDeptDto, accountDeptViewDtoList);


        return accountDeptViewDtoList;
    }

    /**
     * 查询单个部门的树状结构
     * @param queryAccountDeptDto
     * @return
     */
    @Override
    public List<AccountDeptViewDto> queryOneDeptTree(AccountDeptQueryDto queryAccountDeptDto) {

        //查询单个部门以及下面所有的子节点信息
        Dept dept = biz.queryByModel(queryAccountDeptDto);
        if (ObjectUtil.isEmpty(dept)) {
            return null;
        }
        //转换list 和其他接口方法做兼容
        AccountDeptViewDto accountDeptViewDto = DeptMapper.INSTANCE.entity2ViewDto(dept);
        List<AccountDeptViewDto> accountDeptViewDtoList = Collections.singletonList(accountDeptViewDto);


        //查询下级子节点的方案，只需要查询对应的数据即可
        AccountDeptQueryDto deptQueryDto = AccountDeptQueryDto.builder().build();
        //查询包含部门层级代码
        deptQueryDto.setWholeCode(dept.getId());
        //子节点
        initListResult(deptQueryDto, accountDeptViewDtoList);

        //返回数据
        return accountDeptViewDtoList;

    }

    /**
     * 分页查询部门班组
     *
     * @param queryAccountDeptDto 查询账户部门dto
     * @return {@link PageInfo }<{@link AccountDeptViewDto }>
     * @author lifuhao
     * @date 2024/06/13 21:01:37
     */
    @Override
    public List<AccountDeptViewDto> specifyPage(AccountDeptQueryDto queryAccountDeptDto) {
        List<Dept> depts = biz.queryList(queryAccountDeptDto);
        if (CollUtil.isEmpty(depts)) {
            return null;
        }
        List<Dept> deptList = depts.stream().filter(i -> queryAccountDeptDto.getWholeCodeList().contains(i.getId())).collect(Collectors.toList());
        List<AccountDeptViewDto> viewAccountDeptDtoPageInfo = DeptMapper.INSTANCE.entityList2ViewDtoList(deptList);

        if (viewAccountDeptDtoPageInfo != null) {
            initListResult(viewAccountDeptDtoPageInfo);
        } else {
            return null;
        }

        //获得所有子对象
        //处理返回数据
        givenListResult(queryAccountDeptDto, viewAccountDeptDtoPageInfo);
        return viewAccountDeptDtoPageInfo;
    }

    /**
     * 查询下一级部门列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link AccountDeptViewDto }>
     */
    @Override
    public List<AccountDeptViewDto> queryNextLevelDeptList(AccountDeptQueryDto queryDto) {
        List<Dept> depts = biz.queryList(queryDto);
        if (CollUtil.isNotEmpty(depts)) {
            List<String> parentDeptList = depts.stream().map(Dept::getId).distinct().toList();
            if (CollUtil.isNotEmpty(parentDeptList)){
                List<Dept> deptList = biz.queryList(AccountDeptQueryDto.builder()
                        .parentIdList(parentDeptList).build());
                return DeptMapper.INSTANCE.entityList2ViewDtoList(deptList);
            }
        }
        return null;
    }

    @Override
    public List<DeptGetVo> queryListByLineId(AccountDeptQueryDto queryAccountDeptDto) {
        List<Dept> workShop = biz.queryList(AccountDeptQueryDto.builder().deptType(DeptTypeEnum.WORKSHOP.getCode()).build());
        if (CollUtil.isEmpty(workShop)) {
            return null;
        }
        List<String> list = workShop.stream().map(Dept::getId).toList();
        queryAccountDeptDto.setParentId(null);
        queryAccountDeptDto.setParentIdList(list);
        List<Dept> depts = biz.queryList(queryAccountDeptDto);
        if (CollUtil.isEmpty(depts)) {
            return null;
        }
        List<DeptGetVo> deptGetVos = DeptMapper.INSTANCE.entityList2VoList(depts);
        return deptGetVos.stream().sorted(Comparator.comparing(DeptGetVo::getSortNum)).toList();
    }

    /**
     * 根据产线查询关联的部门信息
     *
     * @param queryAccountDeptDto 查询会计部门数据
     * @return {@link List }<{@link DeptGetVo }>
     * @author lifuhao
     * @date 2025/06/10 14:11:43
     */
    @Override
    public List<DeptGetVo> queryLineDeptList(AccountDeptQueryDto queryAccountDeptDto) {
        if (StrUtil.isBlank(queryAccountDeptDto.getLineId())){
            throw new ServiceException("产线id不能为空!");
        }
        HangerLineViewDto hangerLineViewDto = hangerLineClient.queryById(queryAccountDeptDto.getLineId());
        if (Objects.isNull(hangerLineViewDto)){
            throw new ServiceException("查询产线信息为空!");
        }
        if (StrUtil.isNotBlank(hangerLineViewDto.getDeptId())){
            String[] split = hangerLineViewDto.getDeptId().split(",");
            queryAccountDeptDto.setIdList(Arrays.asList(split));
        }
        List<Dept> depts = biz.queryList(queryAccountDeptDto);
        if (CollUtil.isEmpty(depts)){
            return new ArrayList<>();
        }
        List<DeptGetVo> deptGetVos = DeptMapper.INSTANCE.entityList2VoList(depts);
        return deptGetVos;
    }

    @Override
    public List<DeptGetVo> queryLineDeptListNoChild(AccountDeptQueryDto queryAccountDeptDto) {
        List<Dept> depts = biz.queryList(queryAccountDeptDto);
        if (CollUtil.isEmpty(depts)) {
            return new ArrayList<>();
        }
        return DeptMapper.INSTANCE.entityList2VoList(depts);
    }

    /**
     * 处理返回数据
     *
     * @param queryAccountDeptDto
     * @param accountDeptViewDtoList
     */
    private void givenListResult(AccountDeptQueryDto queryAccountDeptDto, List<AccountDeptViewDto> accountDeptViewDtoList) {
        //获得所有子对象
        queryAccountDeptDto.setParentIdNullFlag(false);
        List<Dept> deptList = biz.queryList(queryAccountDeptDto).stream().filter(i -> !queryAccountDeptDto.getWholeCodeList().contains(i.getId())).collect(Collectors.toList());
        List<AccountDeptViewDto> viewAccountDeptDtoList = DeptMapper.INSTANCE.entityList2ViewDtoList(deptList);
        if (CollectionUtil.isNotEmpty(viewAccountDeptDtoList)) {
            //主节点循环遍历，拿到每个主节点下的子节点
            for (AccountDeptViewDto DeptDto : accountDeptViewDtoList) {
                DeptDto.setAccountDeptId(DeptDto.getId());

                List<AccountDeptViewDto> tmpSonList = viewAccountDeptDtoList.stream().filter(i ->
                                CommonStringUtils.splitList(i.getWholeCode(), ",")
                                        .contains(DeptDto.getId()) && i.getDeptLevel() > DeptDto.getDeptLevel())
                        .collect(Collectors.toList());

                //找到所有子节点并赋值
                initSonList(DeptDto, tmpSonList);
            }
        }
    }

    /**
     * 处理返回数据
     *
     * @param queryAccountDeptDto
     * @param accountDeptViewDtoList
     */
    private void initListResult(AccountDeptQueryDto queryAccountDeptDto, List<AccountDeptViewDto> accountDeptViewDtoList) {
        //获得所有子对象
        queryAccountDeptDto.setParentIdNullFlag(false);
        List<Dept> deptList = biz.queryList(queryAccountDeptDto);
        List<AccountDeptViewDto> viewAccountDeptDtoList = DeptMapper.INSTANCE.entityList2ViewDtoList(deptList);
        if (CollectionUtil.isNotEmpty(viewAccountDeptDtoList)) {
            //主节点循环遍历，拿到每个主节点下的子节点
            for (AccountDeptViewDto DeptDto : accountDeptViewDtoList) {
                DeptDto.setAccountDeptId(DeptDto.getId());

                List<AccountDeptViewDto> tmpSonList = viewAccountDeptDtoList.stream().filter(i ->
                                CommonStringUtils.splitList(i.getWholeCode(), ",")
                                        .contains(DeptDto.getId()) && i.getDeptLevel() > DeptDto.getDeptLevel())
                        .collect(Collectors.toList());

                //找到所有子节点并赋值
                initSonList(DeptDto, tmpSonList);
            }
        }
    }

    private void checkChildDept(AccountDeptModifyDto modifyDto) {
        if (CommonStringUtils.isEmpty(modifyDto.getParentId())) {
            return;
        }
        List<Dept> deptList = biz.queryList(AccountDeptQueryDto.builder().wholeCode(modifyDto.getId()).build());
        if (CollectionUtil.isNotEmpty(deptList)) {
            deptList.forEach(i -> {
                List<String> deptCodeList = Arrays.asList(i.getWholeCode().split(","));
                List<String> list = new ArrayList<>();
                int b = Integer.MAX_VALUE;
                for (int a = 0; a < deptCodeList.size(); a++) {
                    if (CommonStringUtils.equals(deptCodeList.get(a), modifyDto.getId())) {
                        b = a;
                    }
                    if (a > b) {
                        list.add(deptCodeList.get(a));
                    }
                }
                if (list.contains(modifyDto.getParentId())) {
                    throw new ServiceException("上级部门不能为自己的下级部门!");
                }
            });
        }
    }

    private void updateLayer(AccountDeptModifyDto modifyDto) {
        Dept dept = biz.queryById(modifyDto.getId());
        if (!CommonStringUtils.equals(dept.getParentId(), modifyDto.getParentId())) {
            if (CommonStringUtils.isEmpty(modifyDto.getParentId())) {
                throw new ServiceException("一级部门以下不允许变更为一级部门!");
            }
            Dept parentDept = biz.queryById(modifyDto.getParentId());
            if (Objects.isNull(parentDept)) {
                throw new ServiceException("上级部门不存在,更新失败!");
            }
            modifyDto.setDeptLevel((byte) (parentDept.getDeptLevel() + 1));
            modifyDto.setWholeCode(parentDept.getWholeCode() + "," + modifyDto.getId());
            modifyDto.setWholeName(parentDept.getWholeName() + "," + modifyDto.getName());
            //更新与之相关联的部门层级
            List<Dept> deptList = biz.queryList(AccountDeptQueryDto.builder().wholeCode(modifyDto.getId()).build());
            if (CollectionUtil.isNotEmpty(deptList)) {
                deptList.forEach(i -> {
                    if (!CommonStringUtils.equals(i.getId(), modifyDto.getId())) {
                        AccountDeptModifyDto o = new AccountDeptModifyDto();
                        o.setId(i.getId());
                        String abc = i.getWholeCode().split(modifyDto.getId())[1];
                        o.setWholeCode(modifyDto.getWholeCode() + abc);
                        List<String> nameList = Arrays.asList(i.getWholeName().split(","));
                        List<String> list = new ArrayList<>();
                        list.addAll(Arrays.asList(modifyDto.getWholeName().split(",")));
                        int f = Integer.MAX_VALUE;
                        for (int a = 0; a < nameList.size(); a++) {
                            String name = nameList.get(a);
                            if (a > f) {
                                list.add(name);
                            }
                            if (CommonStringUtils.equals(name, modifyDto.getName())) {
                                f = a;
                            }
                        }
                        o.setWholeName(String.join(",", list));
                        o.setDeptLevel((byte) Arrays.asList(o.getWholeCode().split(",")).size());
                        biz.update(o);
                    }
                });
            }
        }
    }

    private void updateWholeName(AccountDeptModifyDto modifyDto) {
        Dept dept = biz.queryById(modifyDto.getId());
        if (!CommonStringUtils.equals(dept.getName(), modifyDto.getName())) {
            List<Dept> deptList = biz.queryList(AccountDeptQueryDto.builder().wholeCode(modifyDto.getId()).build());
            if (CollectionUtil.isNotEmpty(deptList)) {
                deptList.forEach(i -> {
                    String wholeName = i.getWholeName();
                    List<String> list = Arrays.asList(wholeName.split(","));
                    list.replaceAll(j -> CommonStringUtils.equals(dept.getName(), j) ? modifyDto.getName() : j);
                    AccountDeptModifyDto o = new AccountDeptModifyDto();
                    o.setId(i.getId());
                    o.setWholeName(String.join(",", list));
                    biz.update(o);
                });
            }
        }
    }

    private String getWorkshopName(String workshopId) {
        if (CommonStringUtils.isNotEmpty(workshopId)) {
            DataWorkshopViewDto dto = dataWorkshopClient.queryById(workshopId);
            if (!Objects.isNull(dto)) {
                return dto.getName();
            }
        }
        return null;
    }

    /**
     * 同步MDM组织数据到部门
     *
     * @param orgList MDM组织树节点列表
     * @return 同步结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean syncMdmOrgToDept(List<OrgTreeNode> orgList) {
        try {
            if (CollUtil.isEmpty(orgList)) {
                return false;
            }
            // 查询所有已存在的部门（根据mdmCode）
            List<AccountDeptViewDto> existingDeptList = queryList(new AccountDeptQueryDto());
            Map<String, AccountDeptViewDto> mdmCodeToDeptMap = new HashMap<>();
            if (CollUtil.isNotEmpty(existingDeptList)) {
                mdmCodeToDeptMap = existingDeptList.stream()
                        .filter(dept -> StringUtils.isNotBlank(dept.getMdmCode()))
                        .collect(Collectors.toMap(AccountDeptViewDto::getMdmCode, dept -> dept, (k1, k2) -> k1));
            }

            // 建立mdmCode到deptId的映射（用于建立父子关系）
            Map<String, String> mdmCodeToDeptIdMap = new HashMap<>();
            for (AccountDeptViewDto dept : existingDeptList) {
                if (StringUtils.isNotBlank(dept.getMdmCode())) {
                    mdmCodeToDeptIdMap.put(dept.getMdmCode(), dept.getId());
                }
            }

            // 递归同步组织树（已经是树结构，直接递归处理）
            for (OrgTreeNode rootOrg : orgList) {
                syncOrgRecursive(rootOrg, mdmCodeToDeptMap, mdmCodeToDeptIdMap);
            }

            return true;
        } catch (Exception e) {
            log.error("同步组织树到dept异常", e);
            return false;
        }
    }

    /**
     * 递归同步组织节点
     *
     * @param orgNode 组织树节点
     * @param mdmCodeToDeptMap mdmCode到部门视图的映射
     * @param mdmCodeToDeptIdMap mdmCode到部门ID的映射
     */
    private void syncOrgRecursive(OrgTreeNode orgNode,
                                   Map<String, AccountDeptViewDto> mdmCodeToDeptMap,
                                   Map<String, String> mdmCodeToDeptIdMap) {
        if (StringUtils.isBlank(orgNode.getMdmCode())) {
            return;
        }

        String mdmCode = orgNode.getMdmCode();
        String deptName = StringUtils.isNotBlank(orgNode.getMdmName()) ? orgNode.getMdmName() : mdmCode;

        // 获取父部门ID
        String parentMdmCode = orgNode.getParent();
        String parentDeptId = null;
        if (StringUtils.isNotBlank(parentMdmCode) && mdmCodeToDeptIdMap.containsKey(parentMdmCode)) {
            parentDeptId = mdmCodeToDeptIdMap.get(parentMdmCode);
        }

        AccountDeptViewDto existingDept = mdmCodeToDeptMap.get(mdmCode);
        if (existingDept != null) {
            // 更新已存在的部门
            AccountDeptModifyDto modifyDto = new AccountDeptModifyDto();
            modifyDto.setId(existingDept.getId());
            modifyDto.setName(deptName);
            modifyDto.setMdmCode(mdmCode);
            modifyDto.setParentId(parentDeptId);
            modifyDto.setDeptCode(mdmCode);

            update(modifyDto);
            // 更新映射关系
            mdmCodeToDeptIdMap.put(mdmCode, existingDept.getId());
        } else {
            // 新增部门
            AccountDeptAddDto addDto = new AccountDeptAddDto();
            addDto.setName(deptName);
            addDto.setDeptCode(mdmCode);
            addDto.setMdmCode(mdmCode);
            addDto.setParentId(parentDeptId);
            addDto.setDeptType(1); // 默认为部门类型

            Boolean addResult = add(addDto);
            if (Boolean.TRUE.equals(addResult)) {
                // 查询新增的部门，获取ID
                List<AccountDeptViewDto> newDeptList = queryList(
                        AccountDeptQueryDto.builder().mdmCode(mdmCode).build());
                if (CollUtil.isNotEmpty(newDeptList)) {
                    AccountDeptViewDto newDept = newDeptList.get(0);
                    mdmCodeToDeptIdMap.put(mdmCode, newDept.getId());
                    mdmCodeToDeptMap.put(mdmCode, newDept);
                }
            } else {
                log.warn("新增部门失败，mdmCode: {}", mdmCode);
            }
        }

        // 递归同步子节点
        List<OrgTreeNode> children = orgNode.getChildren();
        if (CollUtil.isNotEmpty(children)) {
            for (OrgTreeNode child : children) {
                syncOrgRecursive(child, mdmCodeToDeptMap, mdmCodeToDeptIdMap);
            }
        }
    }



}
