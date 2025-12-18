package com.cnatii.mom.account.service.impl;

import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.dev33.satoken.secure.BCrypt;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.account.biz.*;
import com.cnatii.mom.account.entity.*;
import com.cnatii.mom.account.mapper.RoleMapper;
import com.cnatii.mom.account.mapper.UserInfoMapper;
import com.cnatii.mom.account.mapper.UserMapper;
import com.cnatii.mom.account.service.UserService;
import com.cnatii.mom.account.vo.input.EasyPoiAccountUser;
import com.cnatii.mom.account.vo.input.UserPutPasswordVo;
import com.cnatii.mom.account.vo.input.UserRestPasswordVo;
import com.cnatii.mom.account.vo.output.ExportUserVo;
import com.cnatii.mom.common.account.dto.add.AccountUserAddDto;
import com.cnatii.mom.common.account.dto.add.AccountUserRoleAddDto;
import com.cnatii.mom.common.account.dto.modify.AccountUserFreezeDto;
import com.cnatii.mom.common.account.dto.modify.AccountUserModifyDto;
import com.cnatii.mom.common.account.dto.query.*;
import com.cnatii.mom.common.account.dto.view.AccountRoleViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.domain.model.LoginUser;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.account.UserStatusEnum;
import com.cnatii.mom.common.enums.account.UserTypeEnum;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.third.client.ThirdHRClient;
import com.cnatii.mom.common.third.dto.hr.getHrParam;
import com.cnatii.mom.common.third.dto.wage.ThirdUserSyncDto;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 用户表 服务实现类
 * </p>
 *
 * @author liyang
 * @since 2023-09-10
 */
@RequiredArgsConstructor
@Service
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserBiz biz;
    private final UserInfoBiz userInfoBiz;

    private final UserRoleBiz userRoleBiz;

    private final DeptBiz deptBiz;

    private final PostBiz postBiz;

    private final RoleBiz roleBiz;
    @Resource
    private ThirdHRClient hrClient;

    @Override
    public Boolean add(AccountUserAddDto userAddDto) {
        //手机号唯一性校验
        this.checkPhone(userAddDto.getPhone(), null);
        this.checkWorkNo(userAddDto.getWorkNo(), null);
        //this.checkEmail(userAddDto.getEmail(), null);
        if (StrUtil.isBlank(userAddDto.getPassword())) {
            userAddDto.setPassword(getPassword("anta2024"));
        }
        userAddDto.setTenantId(LoginHelper.getTenantId());
        //暂时先用自增，之后如果数据量大了，主键修改为雪花算法
        String userId = biz.add(userAddDto);
        //如果插入用户表得到的用户主键为-1 则返回false 报错
        if (StrUtil.isBlank(userId)) {
            return false;
        }

        if (CollUtil.isNotEmpty(userAddDto.getRoleList())) {
            List<AccountUserRoleAddDto> accountUserRoleDtoList = this.getUserRoleList(userId, userAddDto.getRoleList(), userAddDto.getCreator());
            return userRoleBiz.batchAdd(accountUserRoleDtoList);
        }
        return true;
    }

    @Override
    public Boolean update(AccountUserModifyDto modifyAccountUserDto) {
        //对用户修改的
        this.checkPhone(modifyAccountUserDto.getPhone(), modifyAccountUserDto.getId());
        this.checkWorkNo(modifyAccountUserDto.getWorkNo(), modifyAccountUserDto.getId());
        this.checkEmail(modifyAccountUserDto.getEmail(), modifyAccountUserDto.getId());
        if (!biz.update(modifyAccountUserDto)) {
            return false;
        }

        //对选择的权限进行先删后插
        userRoleBiz.remove(new QueryWrapper<UserRole>().lambda().eq(UserRole::getUserId, modifyAccountUserDto.getId()));
        if (CollUtil.isNotEmpty(modifyAccountUserDto.getRoleList())) {
            List<AccountUserRoleAddDto> userRoleList = getUserRoleList(modifyAccountUserDto.getId(), modifyAccountUserDto.getRoleList(), modifyAccountUserDto.getUpdater());
            return userRoleBiz.batchAdd(userRoleList);
        }
        return true;
    }

    /**
     * 手机号唯一性校验
     *
     * @param phone 电话
     */
    private void checkPhone(String phone, String id) {
        if (StrUtil.isBlank(phone)) {
            return;
        }
        List<User> users = biz.queryList(AccountUserQueryDto.builder().eqPhone(phone).neId(id).build());
        if (CollUtil.isNotEmpty(users)) {
            throw new ServiceException(phone + ":当前手机号码已经在系统中注册过");
        }
    }

    /**
     * 工号唯一性校验
     *
     * @param workNo 电话
     */
    private void checkWorkNo(String workNo, String id) {
        if (StrUtil.isBlank(workNo)) {
            throw new ServiceException("工号不能为空");
        }
        List<User> users = biz.queryList(AccountUserQueryDto.builder().eqWorkNo(workNo).neId(id).build());
        if (CollUtil.isNotEmpty(users)) {
            throw new ServiceException(workNo + ":当前工号已经在系统中注册");
        }
    }

    /**
     * 工号唯一性校验
     *
     * @param email 电话
     */
    private void checkEmail(String email, String id) {
        if (StrUtil.isBlank(email)) {
            return;
        }
        List<User> users = biz.queryList(AccountUserQueryDto.builder().eqEmail(email).neId(id).build());
        if (CollUtil.isNotEmpty(users)) {
            throw new ServiceException(email + ":当前邮箱已经在系统中注册过");
        }
    }

    /**
     * 通过用户主键和选择的角色主键，组装出添加对象列表
     *
     * @param userId   用户id
     * @param roleList 角色列表
     * @param creator  创造者
     * @return {@link List}<{@link AccountUserRoleAddDto}>
     */
    private List<AccountUserRoleAddDto> getUserRoleList(String userId, List<String> roleList, String creator) {
        if (CollUtil.isEmpty(roleList)) {
            return null;
        }
        List<AccountUserRoleAddDto> addList = new ArrayList<>();
        for (String roleId : roleList) {
            AccountUserRoleAddDto addAccountUserRoleDto = new AccountUserRoleAddDto();
            addAccountUserRoleDto.setUserId(userId);
            addAccountUserRoleDto.setRoleId(roleId);
            addAccountUserRoleDto.setRoleExpireTime(LocalDateTimeUtil.offset(LocalDateTime.now(), 1, ChronoUnit.YEARS));
            addAccountUserRoleDto.setCreator(creator);
            addAccountUserRoleDto.setUpdater(creator);
            addList.add(addAccountUserRoleDto);
        }
        return addList;
    }

    /**
     * 删除用户表信息
     *
     * @param id 请求参数
     * @return 删除用户表信息
     */
    @Override
    public Boolean delete(String id, String userId) {

        //删除用户表信息
        boolean flag = biz.update(new UpdateWrapper<User>().lambda().set(User::getDelFlag, 1).set(User::getUpdater, userId)
                .set(User::getUpdateTime, LocalDateTime.now())
                .eq(User::getId, id));
        if (!flag) {
            return false;
        }
        //删除用户权限关联表信息
        userRoleBiz.remove(new QueryWrapper<UserRole>().lambda().eq(UserRole::getUserId, id));
        return true;
    }

    /**
     * 重置密码   实现类
     *
     * @param userModifyDto 更新用户VO
     * @return {@link Boolean}
     */
    @Override
    public Boolean updatePassword(UserRestPasswordVo userModifyDto) {
        //新密码和确认新密码是否一致
        if (!StrUtil.equals(userModifyDto.getNewPassword(), userModifyDto.getEnsureNewPassword())) {
            throw new ServiceException("新密码和确认密码不一致");
        }

        String passWord = getPassword(userModifyDto.getNewPassword());

        return biz.update(new UpdateWrapper<User>().lambda().set(User::getPassword, passWord)
                .eq(User::getId, userModifyDto.getId()));
    }

    private String getPassword(String password) {
        if (password.length() < 6) {
            throw new ServiceException("密码长度不能小于6位");
        }
        return BCrypt.hashpw(password);
    }

    @Override
    public PageInfo<AccountUserViewDto> queryPage(AccountUserQueryDto queryAccountUserDto) {

        //初始化查询条件
        if (initQuery(queryAccountUserDto)) {
            return null;
        }
        PageInfo<AccountUserViewDto> viewAccountUserDtoPageInfo = biz.queryAccountUserPage(queryAccountUserDto);
        if (viewAccountUserDtoPageInfo != null) {
            initListResult(viewAccountUserDtoPageInfo.getList(), queryAccountUserDto);
        }

        return viewAccountUserDtoPageInfo;
    }


    /**
     * 查询用户列表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link AccountUserViewDto}>
     */
    @Override
    public List<AccountUserViewDto> queryList(AccountUserQueryDto queryDto) {
        //初始化查询条件
        if (initQuery(queryDto)) {
            return null;
        }
        List<User> users = biz.queryList(queryDto);
        List<AccountUserViewDto> userViewDtoList = UserMapper.INSTANCE.entityList2ViewDtoList(users);
        if (CollUtil.isNotEmpty(userViewDtoList)) {
            initListResult(userViewDtoList, queryDto);
        }

        return userViewDtoList;
    }

    /**
     * 通过菜单主键查询所属员工
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link AccountUserViewDto}>
     */
    @Override
    public PageInfo<AccountUserViewDto> queryByMenuIdPage(AccountUserQueryDto queryDto) {
        if (StrUtil.isBlank(queryDto.getMenuId())) {
            throw new CheckedException("菜单主键不能为空");
        }
        PageInfo<AccountUserViewDto> pageInfo = biz.queryUserPageByMenuId(queryDto);
        if (pageInfo == null) {
            return null;
        }
        initListResult(pageInfo.getList(), queryDto);
        return pageInfo;
    }

    @Override
    public RestResult<String> importExcel(MultipartFile file) {
        List<EasyPoiAccountUser> importList = getImportExcelList(file);
        checkImportData(importList);
        saveImportData(importList);
        return RestResult.success("导入成功");
    }

    private List<EasyPoiAccountUser> getImportExcelList(MultipartFile file) {
        InputStream fileStream;
        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new ServiceException("文件损坏，无法导入");
        }
        ImportParams params = new ImportParams();
        List<EasyPoiAccountUser> importList;
        try {
            importList = ExcelImportUtil.importExcel(fileStream, EasyPoiAccountUser.class, params);
        } catch (Exception e) {
            log.error("用户导入失败：{}", e.getMessage());
            throw new ServiceException("导入Excel出错");
        }
        importList.remove(0);
        return importList;
    }

    /**
     * 通过部门导出用户的权限角色
     *
     * @param queryAccountUserDto 查询帐户用户dto
     * @param response            回答
     */
    @Override
    public void exportDeptUserRole(AccountUserQueryDto queryAccountUserDto, HttpServletResponse response) {
        List<AccountUserViewDto> userViewDtoList = this.queryList(queryAccountUserDto);
        if (CollUtil.isEmpty(userViewDtoList)) {
            throw new CheckedException("无数据，无法导出");
        }
        List<ExportUserVo> exportList = UserMapper.INSTANCE.viewDtoList2ExportVo(userViewDtoList);
        ExcelUtil.exportExcel(exportList, "用户列表", ExportUserVo.class, response);
    }

    @Override
    public Boolean pushMdmUser(List<AccountUserViewDto> param) {
        List<User> updateUserList = new ArrayList<>();
        for (AccountUserViewDto dto : param) {
            User user = biz.getOne(new LambdaQueryWrapper<>(User.class)
                    .eq(User::getWorkNo, dto.getWorkNo()), false);
            if (user != null) {
                user.setLeavingDate(dto.getLeavingDate());
                //禁用事件
                forbidUser(user);
                updateUserList.add(user);
            }
        }
        if (CollUtil.isNotEmpty(updateUserList)) {
            VOUtil.fillUpdateListSpecial(updateUserList);
            biz.updateBatchById(updateUserList);

            for (User user : updateUserList) {
                //拼接工号推送日志
                log.error("MDM推送用户离职，禁用帐号：{},姓名:{},租户:{}", user.getWorkNo(), user.getName(), user.getTenantId());
            }
        }
        return true;
    }

    @Override
    public Integer syncUser(getHrParam param) {
        List<ThirdUserSyncDto> wageUser = hrClient.getWageUser(param);
        if (wageUser != null && !wageUser.isEmpty()) {
            List<User> addList = new ArrayList<>();
            List<User> updateList = new ArrayList<>();

            List<UserInfo> addUserInfoList = new ArrayList<>();
            List<UserInfo> updateUserInfoList = new ArrayList<>();
            for (ThirdUserSyncDto syncData : wageUser) {
                handUserAccount(syncData, addList, updateList);
                handUserInfo(syncData, addUserInfoList, updateUserInfoList);
            }
            if (!addList.isEmpty()) {
                VOUtil.fillCreateListSpecial(addList);
                biz.saveBatch(addList);
            }
            if (!updateList.isEmpty()) {
                VOUtil.fillUpdateListSpecial(updateList);
                biz.updateBatchById(updateList);
            }
            if (!addUserInfoList.isEmpty()) {
                VOUtil.fillCreateListSpecial(addUserInfoList);
                userInfoBiz.saveBatch(addUserInfoList);
            }
            if (!updateUserInfoList.isEmpty()) {
                VOUtil.fillUpdateListSpecial(updateUserInfoList);
                userInfoBiz.updateBatchById(updateUserInfoList);
            }
            return wageUser.size();
        }
        return 0;
    }

    private void handUserAccount(ThirdUserSyncDto syncData, List<User> addList, List<User> updateList) {
        LocalDateTime now = LocalDateTime.now();
        String deptId = getDeptId(syncData);
        User data = biz.getOne(new LambdaQueryWrapper<User>()
                .eq(User::getWorkNo, syncData.getWorkNo().trim())
                .eq(User::getTenantId, syncData.getTenantId().trim())
                .eq(User::getDelFlag, false));
        if (data != null) {
            data.setName(syncData.getName());
            data.setDeptId(deptId);
            //离职才更状态
            if (String.valueOf(UserStatusEnum.FORBID.getCode()).equals(syncData.getStatus())) {
                data.setLeavingDate(syncData.getLeavingDate());
                //禁用事件
                forbidUser(data);
            }
            updateList.add(data);
        } else {
            User accountUserAddDto = new User();
            accountUserAddDto.setUserType(UserTypeEnum.NORMAL.getCode());
            if (String.valueOf(UserStatusEnum.NORMAL.getCode()).equals(syncData.getStatus())) {
                accountUserAddDto.setStatus(UserStatusEnum.FREEZE.getCode());
            } else {
                accountUserAddDto.setStatus(UserStatusEnum.FORBID.getCode());
            }
            accountUserAddDto.setPassword(getPassword("anta2024"));
            accountUserAddDto.setWorkNo(syncData.getWorkNo().trim());
            accountUserAddDto.setDeptId(deptId);
            accountUserAddDto.setName(syncData.getName());
            //accountUserAddDto.setPhone(syncData.getPhone());
            accountUserAddDto.setTenantId(syncData.getTenantId());
            accountUserAddDto.setPostId("");
            accountUserAddDto.setAdminFlag((byte) 0);
            accountUserAddDto.setLeaderFlag((byte) 0);
            accountUserAddDto.setDelFlag(false);
            accountUserAddDto.setInfoGather("");
            accountUserAddDto.setLastLoginTime(now);
            addList.add(accountUserAddDto);
        }
    }

    private void handUserInfo(ThirdUserSyncDto syncData, List<UserInfo> addList, List<UserInfo> updateList) {
        UserInfo data = userInfoBiz.getOne(new LambdaQueryWrapper<UserInfo>()
                .eq(UserInfo::getWorkNo, syncData.getWorkNo().trim())
                .eq(UserInfo::getTenantId, syncData.getTenantId().trim())
                .eq(UserInfo::getDelFlag, false));
        UserInfo userInfo = UserInfoMapper.INSTANCE.syncDto2Entity(syncData);
        if (data != null) {
            userInfo.setId(data.getId());
            updateList.add(userInfo);
        } else {
            addList.add(userInfo);
        }
    }

    /**
     * 获取同步用户的部门信息
     *
     * @param syncData
     * @return
     */
    private String getDeptId(ThirdUserSyncDto syncData) {
        String deptId;
        Dept dept = deptBiz.getOne(new LambdaQueryWrapper<Dept>()
                .eq(Dept::getDeptCode, syncData.getDeptCode().trim())
                .eq(Dept::getTenantId, syncData.getTenantId().trim())
                .eq(Dept::getDelFlag, false));
        if (dept == null) {
            Dept accountDeptAddDto = new Dept();
            accountDeptAddDto.setDeptCode(syncData.getDeptCode().trim());
            accountDeptAddDto.setName(syncData.getDeptName().trim());
            accountDeptAddDto.setTenantId(syncData.getTenantId());

            accountDeptAddDto.setDeptLevel((byte) 1);
            accountDeptAddDto.setWholeCode("");
            accountDeptAddDto.setParentId("");
            accountDeptAddDto.setWorkshopId("");
            accountDeptAddDto.setWorkshopName("");
            accountDeptAddDto.setDelFlag(false);
            VOUtil.fillCreateSpecial(accountDeptAddDto);
            deptBiz.save(accountDeptAddDto);
            deptId = accountDeptAddDto.getId();
        } else {
            deptId = dept.getId();
        }
        return deptId;
    }

    @Override
    public Long freezeUser(@RequestBody AccountUserFreezeDto param) {
        //先更新使用时间
        if (CollUtil.isNotEmpty(param.getUserWorkCodeList())) {
            biz.update(new LambdaUpdateWrapper<User>()
                    .eq(User::getStatus, UserStatusEnum.NORMAL.getCode())
                    .lt(User::getLastLoginTime, param.getUseTime())
                    .in(User::getWorkNo, param.getUserWorkCodeList())
                    .set(User::getLastLoginTime, param.getUseTime()));
        }

        List<User> userIdList = biz.list(new LambdaQueryWrapper<User>()
                .select(User::getId)
                .eq(User::getStatus, UserStatusEnum.NORMAL.getCode())
                .lt(User::getLastLoginTime, LocalDateTime.now().minusMonths(1)));
        if (CollUtil.isEmpty(userIdList)) {
            return 0L;
        }

        for (User user : userIdList) {
            LoginHelper.logoutByUserId(user.getId());
        }
        LoginUser systemUser = VOUtil.getLoginUser();
        biz.update(new LambdaUpdateWrapper<User>()
                .eq(User::getStatus, UserStatusEnum.NORMAL.getCode())
                .lt(User::getLastLoginTime, LocalDateTime.now().minusMonths(1))
                .set(User::getStatus, UserStatusEnum.FREEZE.getCode())
                .set(User::getUpdateTime, LocalDateTime.now())
                .set(User::getUpdateName, systemUser.getNickname())
                .set(User::getUpdater, systemUser.getUserId()));
        return (long) userIdList.size();
    }

    @Override
    public Boolean updatePwdMobile(UserPutPasswordVo vo) {

        User user = biz.queryById(vo.getId());
        if (Objects.isNull(user)) {
            throw new ServiceException("不存在的用户");
        }
        if (!BCrypt.checkpw(vo.getPassword(), user.getPassword())) {
            throw new ServiceException("旧密码错误");
        }
        if (!StrUtil.equals(vo.getNewPassword(), vo.getEnsureNewPassword())) {
            throw new ServiceException("新密码和确认密码不一致");
        }
        String passWord = getPassword(vo.getNewPassword());
        return biz.update(new UpdateWrapper<User>().lambda().set(User::getPassword, passWord)
                .eq(User::getId, vo.getId()));
    }

    @Override
    public AccountUserViewDto queryById(String id) {
        User user = biz.queryById(id);
        if (Objects.isNull(user)) {
            return null;
        }
        AccountUserViewDto viewDto = UserMapper.INSTANCE.entity2ViewDto(user);
        List<UserRole> userRoleList = userRoleBiz.queryList(AccountUserRoleQueryDto.builder().eqUserId(viewDto.getId()).build());
        //获取所有权限
        List<Role> allRoles = roleBiz.queryList(AccountRoleQueryDto.builder().build());
        if (CollUtil.isNotEmpty(userRoleList)) {
            List<String> roleIdList = userRoleList.stream().map(UserRole::getRoleId).collect(Collectors.toList());
            viewDto.setRoleList(roleIdList);
            List<AccountRoleViewDto> existsRoleList = new ArrayList<>();
            List<AccountRoleViewDto> othersRoleList = new ArrayList<>();

            Map<String, UserRole> userRoleMap = userRoleList.stream().collect(Collectors.toMap(UserRole::getRoleId, Function.identity()));

            for (Role roleVo : allRoles) {
                if (roleIdList.contains(roleVo.getId())) {
                    if (CollUtil.isNotEmpty(userRoleMap)) {
                        UserRole userRole = userRoleMap.get(roleVo.getId());
                        if (userRole != null) {
                            AccountRoleViewDto accountRoleViewDto = RoleMapper.INSTANCE.entity2ViewDto(roleVo);
                            accountRoleViewDto.setRoleExpireTime(userRole.getRoleExpireTime());
                            existsRoleList.add(accountRoleViewDto);
                        }
                    }
                } else {
                    othersRoleList.add(RoleMapper.INSTANCE.entity2ViewDto(roleVo));
                }
            }

            //获取拥有的角色
            viewDto.setExistsRoleList(existsRoleList);
            //可添加的角色
            viewDto.setOthersRoleList(othersRoleList);
        } else {
            //可添加的角色
            viewDto.setOthersRoleList(RoleMapper.INSTANCE.entityList2ViewDtoList(allRoles));
        }
        return viewDto;
    }

    @Override
    public boolean updateStatus(AccountUserModifyDto modifyDto) {
        User user = biz.getById(modifyDto.getId());
        if (ObjectUtil.isNull(user)) {
            throw new CheckedException("用户不存在");
        }
        user.setStatus(modifyDto.getStatus());
        switch (modifyDto.getStatus()) {
            //禁用
            case 1:
                //禁用账户
                forbidUser(user);
                break;
            //冻结
            case 2:
                //踢出登录
                LoginHelper.logoutByUserId(modifyDto.getId());
                break;
            default:
                break;
        }
        return biz.updateById(user);
    }

    private void forbidUser(User user) {
        user.setStatus(UserStatusEnum.FORBID.getCode());
        user.setPresentNum("");
        LoginHelper.logoutByUserId(user.getId());
        //删除用户权限关联表信息
        userRoleBiz.remove(new QueryWrapper<UserRole>().lambda().eq(UserRole::getUserId, user.getId()));
    }

    @Override
    public AccountUserViewDto queryByPresentNum(String tenantId, String presentNum) {
        // 兼容工号登录和考勤号登录
        User user = biz.queryByModel(AccountUserQueryDto.builder().eqTenantId(tenantId).eqPresentNum(presentNum).build());

        if (user == null || Optional.ofNullable(user).isEmpty()) {
            user = biz.queryByModel(AccountUserQueryDto.builder().eqTenantId(tenantId).eqWorkNo(presentNum).build());
        }

        return UserMapper.INSTANCE.entity2ViewDto(user);
    }

    /**
     * 查询指定部门下的用户
     *
     * @param queryAccountUserDto 查询参数
     * @return 用户列表
     */
    @Override
    public List<AccountUserViewDto> queryListAppointDept(AccountUserQueryDto queryAccountUserDto) {

        if (StrUtil.isBlank(queryAccountUserDto.getDeptId())) {
            List<String> arrayList = new ArrayList<>();
            Dept dept = deptBiz.queryByModel(AccountDeptQueryDto.builder().eqDeptCode("TCB").build());
            if (dept != null) {
                arrayList.add(dept.getId());

                List<Dept> deptList = deptBiz.queryList(AccountDeptQueryDto.builder().parentId(dept.getId()).build());
                if (CollUtil.isNotEmpty(deptList)) {
                    arrayList.addAll(deptList.stream().map(Dept::getId).collect(Collectors.toList()));
                }
            }
            queryAccountUserDto.setDeptIdList(arrayList);
        }
        List<User> userList = biz.queryList(queryAccountUserDto);
        List<AccountUserViewDto> accountUserViewDtos = UserMapper.INSTANCE.entityList2ViewDtoList(userList);
        accountUserViewDtos.forEach(f -> f.setNameWorkNo(f.getName() + "(" + f.getWorkNo() + ")"));

        return accountUserViewDtos;
    }

    /**
     * 保存导入数据
     *
     * @param importList 导入列表
     */
    private void checkImportData(List<EasyPoiAccountUser> importList) {
        StringBuilder stringBuilder = new StringBuilder();
        if (CollUtil.isNotEmpty(importList)) {
            for (int i = 0; i < importList.size(); i++) {
                //表格行数
                int tableNum = i + 3;
                EasyPoiAccountUser easyPoiAccountUser = importList.get(i);
                //校验是否有空数据
                if (StrUtil.isBlank(easyPoiAccountUser.getWorkNo())) {
                    stringBuilder.append("第").append(tableNum).append("行：工号不可为空!\n");
                    continue;
                }
                if (StrUtil.isBlank(easyPoiAccountUser.getName())
                        || StrUtil.isBlank(easyPoiAccountUser.getDeptName())) {
                    stringBuilder.append("第").append(tableNum).append("行：姓名，所属部门，不可为空!\n");
                }
                //检查workNo是否在系统中存在
                long count = biz.count(new LambdaQueryWrapper<User>().eq(User::getWorkNo, easyPoiAccountUser.getWorkNo()));
                if (count != 0L) {
                    stringBuilder.append("第").append(tableNum).append("行：").append(easyPoiAccountUser.getWorkNo()).append("工号已经在系统中注册!\n");
                }
                //检查workNo是否有重复
                long count1 = importList.stream().filter(s -> StrUtil.equals(s.getWorkNo(), easyPoiAccountUser.getWorkNo())).count();
                if (count1 > 1) {
                    stringBuilder.append("第").append(tableNum).append("行：").append(easyPoiAccountUser.getWorkNo()).append("工号在导入文件中重复!\n");
                }
            }
        }
        String string = stringBuilder.toString();
        if (StringUtils.isNotBlank(string)) {
            throw new ServiceException(string);
        }
    }

    /**
     * 保存导入数据
     *
     * @param importList 导入列表
     */
    private void saveImportData(List<EasyPoiAccountUser> importList) {
        if (CollUtil.isNotEmpty(importList)) {
            ParamMap paramMap = getParamMap(importList);
            //遍历列表，看
            for (EasyPoiAccountUser easyPoiAccountUser : importList) {
                //校验是否有空数据
                if (StrUtil.isBlank(easyPoiAccountUser.getName())
                        || StrUtil.isBlank(easyPoiAccountUser.getDeptName())
                        || StrUtil.isBlank(easyPoiAccountUser.getWorkNo())) {
                    throw new ServiceException("必填数据有空数据!");
                }
                //部门转换
                compareDept(easyPoiAccountUser, paramMap);
                //岗位转换
                comparePost(easyPoiAccountUser, paramMap);
                //角色转换
                compareRole(easyPoiAccountUser, paramMap);
            }

            List<AccountUserAddDto> addAccountUserDtoList = UserMapper.INSTANCE.easyPoiList2addDtoList(importList);
            for (AccountUserAddDto addAccountUserDto : addAccountUserDtoList) {
                addAccountUserDto.setUserType(UserTypeEnum.DOMAIN.getCode());
                addAccountUserDto.setTenantId(LoginHelper.getTenantId());
                Boolean addFlag = this.add(addAccountUserDto);
                if (Boolean.FALSE.equals(addFlag)) {
                    throw new ServiceException("导入失败");
                }
            }
        }
    }

    /**
     * 比较角色
     *
     * @param easyPoiAccountUser 易账户用户
     * @param paramMap           参数图
     */
    private void compareRole(EasyPoiAccountUser easyPoiAccountUser, ParamMap paramMap) {
        if (StrUtil.isNotBlank(easyPoiAccountUser.getRoleName())) {
            List<String> roleList = new ArrayList<>();
            String[] split = easyPoiAccountUser.getRoleName().split(",");
            for (Role role : paramMap.allRoleList()) {
                for (String s : split) {
                    if (s.equals(role.getName())) {
                        roleList.add(role.getId());
                    }
                }
            }
            easyPoiAccountUser.setRoleList(roleList);
        }
    }

    /**
     * 比较职位
     *
     * @param easyPoiAccountUser 易账户用户
     * @param paramMap           参数图
     */
    private void comparePost(EasyPoiAccountUser easyPoiAccountUser, ParamMap paramMap) {
        if (StrUtil.isNotBlank(easyPoiAccountUser.getPostName()) && CollUtil.isNotEmpty(paramMap.postList())) {
            for (Post post : paramMap.postList()) {
                if (easyPoiAccountUser.getPostName().equals(post.getName())) {
                    easyPoiAccountUser.setPostId(post.getId());
                }
            }
            if (easyPoiAccountUser.getPostId() == null) {
                throw new ServiceException(easyPoiAccountUser.getWorkNo() + ":未找到相关岗位");
            }
        }
    }

    /**
     * 比较部门
     *
     * @param easyPoiAccountUser 易账户用户
     * @param paramMap           参数图
     */
    private void compareDept(EasyPoiAccountUser easyPoiAccountUser, ParamMap paramMap) {
        if (StrUtil.isNotBlank(easyPoiAccountUser.getDeptName()) && CollUtil.isNotEmpty(paramMap.accountDepartmentList())) {
            for (Dept accountDepartment : paramMap.accountDepartmentList()) {
                if (easyPoiAccountUser.getDeptName().equals(accountDepartment.getName())) {
                    easyPoiAccountUser.setDeptId(accountDepartment.getId());
                }
            }
            if (easyPoiAccountUser.getDeptId() == null) {
                throw new ServiceException(easyPoiAccountUser.getWorkNo() + ":未找到所属部门");
            }
        }
    }

    /**
     * 获取参数映射
     *
     * @param importList 进口清单
     * @return {@link ParamMap }
     */
    private ParamMap getParamMap(List<EasyPoiAccountUser> importList) {
        //所有部门的列表
        List<String> departmentNameList = importList.stream()
                .map(EasyPoiAccountUser::getDeptName)
                .filter(StrUtil::isNotBlank)
                .distinct()
                .toList();
        List<Dept> accountDepartmentList = null;
        if (CollUtil.isNotEmpty(departmentNameList)) {
            accountDepartmentList = deptBiz.queryList(AccountDeptQueryDto.builder().nameList(departmentNameList).build());
        }
        //所有岗位的列表
        List<String> postNameList = importList.stream().map(EasyPoiAccountUser::getPostName)
                .filter(StrUtil::isNotBlank)
                .distinct()
                .toList();
        List<Post> postList = null;
        if (CollUtil.isNotEmpty(postNameList)) {
            postList = postBiz.queryList(AccountPostQueryDto.builder().nameList(postNameList).build());
        }

        //获得所有权限列表
        List<Role> allRoleList = roleBiz.queryList(AccountRoleQueryDto.builder().build());
        return new ParamMap(accountDepartmentList, postList, allRoleList);
    }

    /**
     * 参数键值对
     *
     * @author WangY
     * @date 2024/10/10
     */
    private record ParamMap(List<Dept> accountDepartmentList,
                            List<Post> postList,
                            List<Role> allRoleList) {
    }

    /**
     * 初始化查询条件
     *
     * @param queryAccountUserDto 查询帐户用户dto
     * @return boolean
     */
    private boolean initQuery(AccountUserQueryDto queryAccountUserDto) {
        if (StrUtil.isNotEmpty(queryAccountUserDto.getRoleId())) {
            //权限关联查询
            List<UserRole> userRoles = userRoleBiz.queryList(AccountUserRoleQueryDto.builder()
                    .roleId(queryAccountUserDto.getRoleId()).build());
            if (CollUtil.isEmpty(userRoles)) {
                return true;
            }
            List<String> userIdList = userRoles.stream().map(UserRole::getUserId).distinct().collect(Collectors.toList());
            queryAccountUserDto.setIdList(userIdList);
        }
        if (StrUtil.isNotEmpty(queryAccountUserDto.getDeptCode())) {
            Dept dept = deptBiz.queryByModel(AccountDeptQueryDto.builder().eqDeptCode(queryAccountUserDto.getDeptCode()).build());
            if (dept == null) {
                return true;
            }
            queryAccountUserDto.setDeptId(dept.getId());
        }
        if (CollUtil.isNotEmpty(queryAccountUserDto.getDeptCodeList())) {
            List<Dept> deptList = deptBiz.queryList(AccountDeptQueryDto.builder().deptCodeList(queryAccountUserDto.getDeptCodeList()).build());
            if (CollUtil.isEmpty(deptList)) {
                return true;
            }
            queryAccountUserDto.setDeptIdList(deptList.stream().map(Dept::getId).collect(Collectors.toList()));
        }
        if (StrUtil.isNotEmpty(queryAccountUserDto.getPostName())) {
            Post post = postBiz.queryByModel(AccountPostQueryDto.builder().eqName(queryAccountUserDto.getPostName()).build());
            if (post == null) {
                return true;
            }
            queryAccountUserDto.setPostId(post.getId());
        }
        if (CollUtil.isNotEmpty(queryAccountUserDto.getDeptCodeList())) {
            List<Dept> depts = deptBiz.queryList(AccountDeptQueryDto.builder().deptCodeList(queryAccountUserDto.getDeptCodeList()).build());

            if (CollUtil.isNotEmpty(depts)) {
                // 父级部门
                List<String> parentDeptIdList = depts.stream().map(Dept::getId).distinct().toList();
                // 查询子集部门的所有部门 使用递归
                List<String> deptIdList = new ArrayList<>();
                getChildDept(parentDeptIdList, deptIdList);
                deptIdList.addAll(parentDeptIdList);
                queryAccountUserDto.setDeptIdList(deptIdList);
            }
        }
        return false;
    }

    private void getChildDept(List<String> parentDeptIdList, List<String> deptIdList) {
        List<Dept> childDeptList = deptBiz.queryList(AccountDeptQueryDto.builder().parentIdList(parentDeptIdList).build());
        if (CollUtil.isNotEmpty(childDeptList)) {
            List<String> childDeptIdList = childDeptList.stream().map(Dept::getId).distinct().toList();
            deptIdList.addAll(childDeptIdList);
            getChildDept(childDeptIdList, deptIdList);
        }
    }

    /**
     * 初始化列表查询结果
     *
     * @param viewAccountUserDtoList 查询的用户列表
     */
    private void initListResult(List<AccountUserViewDto> viewAccountUserDtoList, AccountUserQueryDto queryAccountUserDto) {
        if (CollUtil.isNotEmpty(viewAccountUserDtoList)) {

            InitListParamMap paramMap = getInitListParamMap(viewAccountUserDtoList, queryAccountUserDto);


            for (AccountUserViewDto viewAccountUserDto : viewAccountUserDtoList) {
                //员工类型
                viewAccountUserDto.setStatusName(UserStatusEnum.getNameByCode(viewAccountUserDto.getStatus()));
                viewAccountUserDto.setUserTypeName(UserTypeEnum.getNameByCode(viewAccountUserDto.getUserType()));

                //下拉框所需CODE赋值
                //        viewAccountUserDto.setCode(String.valueOf(viewAccountUserDto.getId()));
                //部门
                viewAccountUserDto.setAccountUserId(viewAccountUserDto.getId());
                viewAccountUserDto.setNameWorkNo(viewAccountUserDto.getName() + "(" + viewAccountUserDto.getWorkNo() + ")");
                //按钮类型(0-显示禁用和冻结，1-启用)
                if (UserStatusEnum.NORMAL.getCode().equals(viewAccountUserDto.getStatus())) {
                    viewAccountUserDto.setBtnsStatus(0);
                } else {
                    viewAccountUserDto.setBtnsStatus(1);
                }
                initDeptName(viewAccountUserDto, paramMap);
                //岗位
                initPostName(viewAccountUserDto, paramMap);
                //权限失效时间
                initRoleLostTime(viewAccountUserDto, paramMap);
                //获得权限字符串
                initRoleStr(viewAccountUserDto, paramMap);
            }
        }
    }

    /**
     * 初始化权限失效时间
     *
     * @param viewAccountUserDto 查看帐户用户dto
     * @param paramMap           参数图
     */
    private void initRoleLostTime(AccountUserViewDto viewAccountUserDto, InitListParamMap paramMap) {
        if (CollUtil.isNotEmpty(paramMap.roleMap())) {
            UserRole userRole = paramMap.roleMap().get(viewAccountUserDto.getId());
            if (userRole != null) {
                viewAccountUserDto.setRoleExpireTime(userRole.getRoleExpireTime());
            }
        }
    }

    /**
     * 初始化角色清单
     *
     * @param viewAccountUserDto 查看帐户用户dto
     * @param paramMap           参数图
     */
    private void initRoleStr(AccountUserViewDto viewAccountUserDto, InitListParamMap paramMap) {
        if (CollUtil.isNotEmpty(paramMap.roleList()) && CollUtil.isNotEmpty(paramMap.userRoleMap())) {
            List<String> roleIdList = paramMap.userRoleMap().get(viewAccountUserDto.getId());
            if (CollUtil.isNotEmpty(roleIdList)) {
                viewAccountUserDto.setRoleStr(paramMap.roleList().stream().filter(i -> roleIdList.contains(i.getId())).map(Role::getName).collect(Collectors.joining(",")));
            }
        }
    }

    /**
     * 初始化岗位名称
     *
     * @param viewAccountUserDto 查看帐户用户dto
     * @param paramMap           参数图
     */
    private void initPostName(AccountUserViewDto viewAccountUserDto, InitListParamMap paramMap) {
        if (CollUtil.isNotEmpty(paramMap.accountPostMap()) && viewAccountUserDto.getPostId() != null) {
            Post post = paramMap.accountPostMap().get(viewAccountUserDto.getPostId());
            if (ObjectUtil.isNotEmpty(post)) {
                viewAccountUserDto.setPostName(post.getName());
            }
        }
    }

    /**
     * 初始化部门名称
     *
     * @param viewAccountUserDto 查看帐户用户dto
     * @param paramMap           参数图
     */
    private void initDeptName(AccountUserViewDto viewAccountUserDto, InitListParamMap paramMap) {
        if (CollUtil.isNotEmpty(paramMap.accountDeptMap()) && viewAccountUserDto.getDeptId() != null) {
            Dept dept = paramMap.accountDeptMap().get(viewAccountUserDto.getDeptId());
            if (ObjectUtil.isNotEmpty(dept)) {
                viewAccountUserDto.setDepartmentName(dept.getName());
            }
        }
    }

    /**
     * 获取初始化列表的参数映射
     *
     * @param viewAccountUserDtoList 查看帐户用户数据列表
     * @param queryAccountUserDto    查询帐户用户dto
     * @return {@link InitListParamMap }
     */
    private InitListParamMap getInitListParamMap(List<AccountUserViewDto> viewAccountUserDtoList, AccountUserQueryDto queryAccountUserDto) {
        //部门map
        List<String> departmentIdList = viewAccountUserDtoList.stream().map(AccountUserViewDto::getDeptId).distinct().collect(Collectors.toList());
        Map<String, Dept> accountDeptMap = null;
        if (CollUtil.isNotEmpty(departmentIdList)) {
            List<Dept> deptList = deptBiz.queryList(AccountDeptQueryDto.builder().idList(departmentIdList).build());
            accountDeptMap = deptList.stream().collect(Collectors.toMap(Dept::getId, Function.identity()));
        }

        //岗位map
        List<String> postIdList = viewAccountUserDtoList.stream().map(AccountUserViewDto::getPostId).distinct().collect(Collectors.toList());
        Map<String, Post> accountPostMap = null;
        if (CollUtil.isNotEmpty(postIdList)) {
            List<Post> postList = postBiz.queryList(AccountPostQueryDto.builder().idList(postIdList).build());
            accountPostMap = postList.stream().collect(Collectors.toMap(Post::getId, Function.identity()));
        }
        //权限失效时间map
        Map<String, UserRole> roleMap = null;
        if (StrUtil.isNotBlank(queryAccountUserDto.getRoleId())) {
            List<UserRole> userRoles = userRoleBiz.queryList(AccountUserRoleQueryDto.builder().roleId(queryAccountUserDto.getRoleId()).build());
            if (CollUtil.isNotEmpty(userRoles)) {
                roleMap = userRoles.stream().collect(Collectors.toMap(UserRole::getUserId, Function.identity(), (k1, k2) -> k2));
            }
        }

        List<Role> roleList = roleBiz.queryList(AccountRoleQueryDto.builder().build());

        List<String> userIdList = viewAccountUserDtoList.stream().map(AccountUserViewDto::getId).toList();

        Map<String, List<String>> userRoleMap = null;
        if (CollUtil.isNotEmpty(userIdList)) {
            List<UserRole> userRoles = userRoleBiz.queryList(AccountUserRoleQueryDto.builder().userIdList(userIdList).build());
            if (CollUtil.isNotEmpty(userRoles)) {
                userRoleMap = userRoles.stream().collect(Collectors.groupingBy(UserRole::getUserId, Collectors.mapping(UserRole::getRoleId, Collectors.toList())));
            }
        }
        InitListParamMap paramMap = new InitListParamMap(accountDeptMap, accountPostMap, roleMap, roleList, userRoleMap);
        return paramMap;
    }

    private record InitListParamMap(Map<String, Dept> accountDeptMap, Map<String, Post> accountPostMap,
                                    Map<String, UserRole> roleMap, List<Role> roleList,
                                    Map<String, List<String>> userRoleMap) {
    }

}
