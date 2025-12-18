package com.cnatii.mom.account.remote;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cnatii.mom.account.biz.*;
import com.cnatii.mom.account.dao.UserDao;
import com.cnatii.mom.account.entity.*;
import com.cnatii.mom.account.mapper.UserMapper;
import com.cnatii.mom.account.service.MenuButtonInterfaceService;
import com.cnatii.mom.account.service.MenuService;
import com.cnatii.mom.account.service.UserService;
import com.cnatii.mom.common.account.dto.add.AccountUserAddDto;
import com.cnatii.mom.common.account.dto.modify.AccountUserFreezeDto;
import com.cnatii.mom.common.account.dto.query.*;
import com.cnatii.mom.common.account.dto.view.AccountUserCountDto;
import com.cnatii.mom.common.account.dto.view.AccountUserDeptInfoDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.constant.UserConstants;
import com.cnatii.mom.common.core.domain.model.LoginUser;
import com.cnatii.mom.common.core.domain.model.LoginUserRole;
import com.cnatii.mom.common.core.enums.UserStatus;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.exception.user.UserPasswordNotMatchException;
import com.cnatii.mom.common.enums.hanger.RedisConstant;
import com.cnatii.mom.common.redis.utils.RedisUtils;
import com.cnatii.mom.common.tenant.helper.TenantHelper;
import com.cnatii.mom.common.third.dto.hr.getHrParam;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

/**
 * @author Coke
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/remote/user")
public class UserRemote {
    private final UserBiz biz;
    private final UserDao userDao;
    private final UserService userService;
    private final TenantAuthorizeBiz tenantAuthorizeBiz;
    private final MenuButtonInterfaceService menuButtonInterfaceService;
    private final MenuService menuService;
    private final RoleDetailBiz roleDetailBiz;
    private final RoleBiz roleBiz;
    private final UserRoleBiz userRoleBiz;

    /**
     * 创建用户
     *
     * @param addDto
     * @return
     */
    @PostMapping("/addUser")
    public Boolean addUser(@RequestBody AccountUserAddDto addDto) {
        return userService.add(addDto);
    }

    /**
     * 主数据下发用户数据
     */
    @PostMapping("/pushMdmUser")
    public Boolean pushMdmUser(@RequestBody List<AccountUserViewDto> param) {
        return userService.pushMdmUser(param);
    }

    /**
     * 同步件资系统用户信息
     */
    @PostMapping("/syncUser")
    public Integer syncUser(@RequestBody getHrParam param) {
        return userService.syncUser(param);
    }
    /**
     * 同步主数据账号
     */
    @PostMapping("/syncMdpAccount")
    public Integer syncMdpAccount(@RequestBody getHrParam param) {
        return userService.syncUser(param);
    }
    /**
     * 用户登录成功
     *
     * @param userId
     * @return
     */
    @PostMapping(value = "/userLogin")
    public void userLogin(@RequestBody String userId) {
        biz.update(new LambdaUpdateWrapper<>(User.class).eq(User::getId, userId).set(User::getLastLoginTime, LocalDateTime.now()));
    }

    /**
     * 冻结用户
     *
     * @return
     */
    @PostMapping(value = "/freezeUser")
    public Long freezeUser(@RequestBody AccountUserFreezeDto param) {
        return userService.freezeUser(param);
    }

    /**
     * 获取登录用户
     *
     * @return
     */
    @PostMapping(value = "/getLoginUser")
    public LoginUser getLoginUser(@RequestBody GetLoginUserDto param) {
        User user = biz.getOne(new LambdaQueryWrapper<>(User.class)
                .eq(User::getWorkNo, param.getWorkNo()), false);
        if (Objects.isNull(user)) {
            return null;
        }
        return buildLoginUser(user);
    }

    /**
     * 获取登录用户
     *
     * @return
     */
    @PostMapping(value = "/getLoginUserByUserId")
    public LoginUser getLoginUserByUserId(@RequestBody GetLoginUserDto param) {
        User user = biz.getById(param.getId());
        if (Objects.isNull(user)) {
            return null;
        }
        TenantAuthorize authorize = tenantAuthorizeBiz.getOne(new LambdaQueryWrapper<>(TenantAuthorize.class)
                .eq(TenantAuthorize::getUserId, param.getId())
                .eq(TenantAuthorize::getTenantId, param.getTenantId()), false);
        if (Objects.isNull(authorize)) {
            throw new ServiceException("用户:" + user.getWorkNo() + " 没有‘" + param.getTenantId() + "’租户权限，无法切换登录");

        }
        user.setTenantId(param.getTenantId());
        return buildLoginUser(user);
    }

    private LoginUser buildLoginUser(User userVo) {
        LoginUser loginUser = new LoginUser();
        loginUser.setTenantId(userVo.getTenantId());
        loginUser.setUserId(userVo.getId());
        loginUser.setDeptId(userVo.getDeptId());
        loginUser.setUsername(userVo.getWorkNo());
        loginUser.setNickname(userVo.getName());
        loginUser.setPassword(userVo.getPassword());
        loginUser.setStatus(userVo.getStatus());
        loginUser.setUserType(userVo.getUserType().toString());
        //后续可以根据此字段扩展不同用户类型
        loginUser.setUserClientType(UserConstants.SYS_USER_TYPE);
        loginUser.setLeaderFlag(userVo.getLeaderFlag());

        //用户角色
        List<UserRole> userRoles = userRoleBiz.queryList(AccountUserRoleQueryDto.builder().eqUserId(userVo.getId()).build());
        LoginUserRole loginUserRole = new LoginUserRole();
        if (CollUtil.isNotEmpty(userRoles)) {
            //查询用户角色
            List<Role> roleList = roleBiz.queryList(AccountRoleQueryDto.builder().idList(userRoles.stream().map(UserRole::getRoleId).distinct().toList()).build());
            loginUserRole.setRoleNames(roleList.stream().map(Role::getName).toList());

            //查询开启鉴权的菜单
            List<RoleDetail> roleDetails = roleDetailBiz.queryList(AccountRoleDetailQueryDto.builder().roleIdList(roleList.stream().map(Role::getId).toList()).build());
            if (CollUtil.isNotEmpty(roleDetails)) {
                //查询开启权限的菜单
                long openMenuCount = menuService.getMenuUrlByMenuId(loginUser.getUserId(),1);


                if (openMenuCount > 0) {
                    //需要开启 鉴权
                    loginUserRole.setMenuRoleSwitch(1);
                } else {
                    //所以角色菜单
                    long allPpenMenuCount = menuService.getMenuUrlByMenuId(loginUser.getUserId(),null);
                    if (allPpenMenuCount == 0) {
                        //没有菜单
                        loginUserRole.setMenuRoleSwitch(3);
                    } else {
                        //有角色，有菜单未开启
                        loginUserRole.setMenuRoleSwitch(0);
                    }
                }
            }
        }else {
            //没有角色 需要鉴权
            loginUserRole.setMenuRoleSwitch(2);
        }
        //获取所有有权限的接口列表
        loginUserRole.setUrlList(menuButtonInterfaceService.getUrlByUserId(loginUser.getUserId()));
        loginUserRole.setTenantId(userVo.getTenantId());
        loginUserRole.setUserWorkNo(userVo.getWorkNo());
        loginUserRole.setUserId(userVo.getId());
        RedisUtils.setCacheObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.ACCOUNT_USER_ROLE + userVo.getId(), loginUserRole, Duration.ofDays(365));
        return loginUser;
    }


    @PostMapping(value = "/getAllInfo")
    public List<AccountUserViewDto> getAllInfo(@RequestBody List<String> idList) {
        List<User> list = biz.queryList(AccountUserQueryDto.builder().idList(idList).build());
        return UserMapper.INSTANCE.entityList2ViewDtoList(list);
    }


    @PostMapping(value = "/queryList")
    public List<AccountUserViewDto> queryList(@RequestBody AccountUserQueryDto queryDto) {
        List<User> list = biz.queryList(queryDto);
        return UserMapper.INSTANCE.entityList2ViewDtoList(list);
    }

    @GetMapping(value = "/getOneByPresentNum")
    public LoginUser getOneByPresentNum(@RequestParam("presentNum") String presentNum, @RequestParam("tenantId") String tenantId) {
        AccountUserQueryDto dto = AccountUserQueryDto.builder().eqPresentNum(presentNum).build();
        if (TenantHelper.isEnable()) {
            dto.setTenantId(tenantId);
        }

        User user = biz.queryByModel(dto);
        if (Objects.isNull(user)) {
            throw new UserPasswordNotMatchException();
        }
        if (UserStatus.DISABLE.getCode().equals(user.getStatus())) {
            throw new ServiceException("用户已停用，请联系管理员");
        }
        // 框架登录不限制从什么表查询 只要最终构建出 LoginUser 即可
        // 此处可根据登录用户的数据不同 自行创建 loginUser 属性不够用继承扩展就行了

        return buildLoginUser(user);
    }

    @GetMapping(value = "/getUserById/{id}")
    public AccountUserViewDto getUserById(@PathVariable("id") String id) {
        User user = biz.queryById(id);
        return UserMapper.INSTANCE.entity2ViewDto(user);
    }

    /**
     * 获取租户用户总数
     */
    @GetMapping("/getUserCount")
    public List<AccountUserCountDto> getUserCount(@RequestParam(value = "tenantId") String tenantId) {
        return userDao.getUserCount(tenantId);
    }
    /**
     * 获取用户部门信息
     *
     * @param param 查询参数
     * @return 用户部门信息列表
     */
    @PostMapping("/getUserDeptInfo")
    public List<AccountUserDeptInfoDto> getUserDeptInfo(@RequestBody GetUserDeptInfoDto param) {
        return userDao.getUserDeptInfo(param.getTenantId(), param.getWorkNoList());
    }



    /**
     * 获取登录用户角色
     *
     * @param param 登录参数
     * @return {@link LoginUser }
     */
    @PostMapping(value = "/getLoginUserRole")
    public LoginUser getLoginUserRole(@RequestBody GetLoginUserDto param) {
        User user = biz.getOne(new LambdaQueryWrapper<>(User.class)
                .eq(User::getId, param.getId()), false);
        if (Objects.isNull(user)) {
            return null;
        }
        return buildLoginUser(user);
    }
}
