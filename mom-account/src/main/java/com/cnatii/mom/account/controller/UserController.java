package com.cnatii.mom.account.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.account.biz.UserBiz;
import com.cnatii.mom.account.entity.User;
import com.cnatii.mom.account.mapper.PageMapper;
import com.cnatii.mom.account.mapper.UserMapper;
import com.cnatii.mom.account.service.UserService;
import com.cnatii.mom.account.vo.input.UserPostVo;
import com.cnatii.mom.account.vo.input.UserPutPasswordVo;
import com.cnatii.mom.account.vo.input.UserPutVo;
import com.cnatii.mom.account.vo.input.UserRestPasswordVo;
import com.cnatii.mom.account.vo.output.UserGetCurrentInfoVo;
import com.cnatii.mom.account.vo.output.UserGetVo;
import com.cnatii.mom.account.vo.query.UserQueryVo;
import com.cnatii.mom.common.account.dto.add.AccountUserAddDto;
import com.cnatii.mom.common.account.dto.modify.AccountUserModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.domain.model.LoginUser;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.redis.utils.RedisUtils;
import com.cnatii.mom.common.role.annotation.InterfaceRole;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.third.dto.hr.getHrParam;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 用户表 前端控制器
 * </p>
 *
 * @author liyang
 * @since 2023-09-10
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/user")
@Tag(name = "用户表")
public class UserController {

    private final UserBiz biz;

    @Resource
    private UserService userService;

    @Autowired(required = false)
    public UserController(UserBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成用户表
     *
     * @param postAccountUserVo 生成用户表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增用户表")
    public RestResult<String> add(@RequestBody @Valid UserPostVo postAccountUserVo) {
        // 1、新增处理
        AccountUserAddDto addDto = UserMapper.INSTANCE.postVo2Dto(postAccountUserVo);
        addDto.setTenantId(LoginHelper.getTenantId());
        return userService.add(addDto) ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

    /**
     * 同步用户表
     *
     * @return 新增结果
     */
    @PostMapping("/sync")
    @Operation(summary = "同步用户表")
    public RestResult<String> sync() {
        LoginUser loginUser = LoginHelper.getLoginUser();
        assert loginUser != null;
        userService.syncUser(getHrParam.builder().dayNum(1).tenantId(loginUser.getTenantId()).build());
        return RestResult.success("同步成功");
    }


    /**
     * 更新用户表
     *
     * @param putAccountUserVo 更新用户表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新用户表")
    public RestResult<String> update(@RequestBody @Valid UserPutVo putAccountUserVo) {
        // 1、更新处理
        AccountUserModifyDto modifyDto = UserMapper.INSTANCE.putVo2Dto(putAccountUserVo);

        return userService.update(modifyDto) ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    @PutMapping("/updateStatus")
    @Operation(summary = "更新用户状态")
    public RestResult<String> updateStatus(@RequestBody @Valid UserPutVo putAccountUserVo) {
        // 1、更新处理
        AccountUserModifyDto modifyDto = UserMapper.INSTANCE.putVo2Dto(putAccountUserVo);

        return userService.updateStatus(modifyDto) ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除用户表
     *
     * @param id 用户表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除用户表")
    public RestResult<String> delete(@PathVariable String id) {

        return userService.delete(id, LoginHelper.getUserId()) ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询用户表列表
     *
     * @param queryAccountUserVo 查询用户表vo
     * @return 用户表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询用户表列表")
    public RestResult<List<UserGetVo>> queryPage(@RequestBody @Valid UserQueryVo queryAccountUserVo) {

        //1、信息转换处理
        AccountUserQueryDto queryAccountUserDto = UserMapper.INSTANCE.queryVo2Dto(queryAccountUserVo);

        queryAccountUserDto.setTenantId(LoginHelper.getTenantId());
        //3、查询处理
        PageInfo<AccountUserViewDto> pageInfo = userService.queryPage(queryAccountUserDto);

        return getPageResult(pageInfo);
    }

    /**
     * 根据菜单主键分页查询用户表列表
     *
     * @param queryVo 查询vo
     * @return {@link RestResult}<{@link List}<{@link UserGetVo}>>
     */
    @PostMapping("/queryPageByMenuId")
    @Operation(summary = "根据菜单主键分页查询用户表列表")
    public RestResult<List<UserGetVo>> queryPageByMenuId(@RequestBody @Valid UserQueryVo queryVo) {
        AccountUserQueryDto queryDto = UserMapper.INSTANCE.queryVo2Dto(queryVo);

        PageInfo<AccountUserViewDto> pageInfo = userService.queryByMenuIdPage(queryDto);

        return getPageResult(pageInfo);
    }

    /**
     * 拼装页面返回结果公共代码
     *
     * @param pageInfo 页面信息
     * @return {@link RestResult}<{@link List}<{@link UserGetVo}>>
     */
    private RestResult<List<UserGetVo>> getPageResult(PageInfo<AccountUserViewDto> pageInfo) {
        List<UserGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = UserMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
            getVoList.forEach(f -> f.setAccountUserId(f.getId()));
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询用户表列表（不分页）
     *
     * @param queryAccountUserVo 查询用户表vo
     * @return 用户表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询用户表列表")
    public RestResult<List<UserGetVo>> queryList(@RequestBody @Valid UserQueryVo queryAccountUserVo) {

        //1、信息转换处理
        AccountUserQueryDto queryAccountUserDto = UserMapper.INSTANCE.queryVo2Dto(queryAccountUserVo);
        queryAccountUserDto.setTenantId(LoginHelper.getTenantId());
        //3、查询处理
        List<AccountUserViewDto> viewDtoList = userService.queryList(queryAccountUserDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }

        List<UserGetVo> getVoList = UserMapper.INSTANCE.viewDtoList2Vo(viewDtoList);

        return RestResult.success(getVoList);
    }

    @PostMapping("/pdm/queryList")
    @Operation(summary = "根据条件查询使用用户表列表")
    public RestResult<List<UserGetVo>> queryUseList(@RequestBody @Valid UserQueryVo queryAccountUserVo) {
        //查询未禁用的用户列表
        queryAccountUserVo.setStatus(BooleanEnum.NO.getCode().intValue());
        return this.queryList(queryAccountUserVo);

    }

    @PostMapping("/exportDeptUserRole")
    @Operation(summary = "通过部位维度查询用户数据")
    public void exportDeptUserRole(@RequestBody @Valid UserQueryVo queryVo, HttpServletResponse response) {
        AccountUserQueryDto queryAccountUserDto = UserMapper.INSTANCE.queryVo2Dto(queryVo);
        queryAccountUserDto.setTenantId(LoginHelper.getTenantId());
        userService.exportDeptUserRole(queryAccountUserDto, response);
    }

    /**
     * 查询用户表详情
     *
     * @param id 用户表ID
     * @return 用户表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据用户表ID查询用户表详情")
    public RestResult<UserGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        AccountUserViewDto viewUserDto = userService.queryById(id);
        if (viewUserDto == null) {
            return RestResult.success(null);
        }

        UserGetVo getAccountUserVo = UserMapper.INSTANCE.viewDto2Vo(viewUserDto);
        getAccountUserVo.setAccountUserId(getAccountUserVo.getId());
        return RestResult.success(getAccountUserVo);
    }

    /**
     * 获取当前用户信息
     *
     * @return 用户表信息
     */
    @GetMapping("/getCurrentInfo")
    @Operation(summary = "获取当前用户信息")
    @InterfaceRole(isSkip = true)
    public RestResult<UserGetCurrentInfoVo> getCurrentInfo() {
        //1、查询处理
        User user = biz.getById(LoginHelper.getUserId());
        if (user == null) {
            return RestResult.success(null);
        }
        return RestResult.success(UserMapper.INSTANCE.entity2CurrentInfoVo(user));
    }


    @GetMapping("/queryByPresentNum/{tenantId}/{presentNum}")
    @Operation(summary = "根据考勤号查询用户表详情")
    public RestResult<AccountUserViewDto> queryByPresentNum(@PathVariable("tenantId") String tenantId, @PathVariable("presentNum") String presentNum) {
        //1、查询处理
        AccountUserViewDto viewUserDto = userService.queryByPresentNum(tenantId, presentNum);
        if (viewUserDto == null) {
            return RestResult.success(null);
        }
        return RestResult.success(viewUserDto);
    }

    @PostMapping("/updatePwd")
    @Operation(summary = "重置密码")
    @InterfaceRole(isSkip = true)
    public RestResult<String> updatePwd(@RequestBody @Valid UserRestPasswordVo vo) {
        Boolean updateFlg = userService.updatePassword(vo);

        return Boolean.TRUE.equals(updateFlg) ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    @PostMapping("/unlock/{id}")
    @Operation(summary = "账户解锁")
    public RestResult<String> unlock(@PathVariable("id") String id) {
        User user = biz.getById(id);
        if (user != null) {
            String loginName = GlobalConstants.LOGIN_ERR_CNT_KEY + user.getWorkNo();
            if (RedisUtils.hasKey(loginName)) {
                RedisUtils.deleteObject(loginName);
            }
        }
        return RestResult.success("解锁成功");
    }

    @PostMapping("/updatePwd/mobile")
    @Operation(summary = "移动端-修改密码")
    public RestResult<String> updatePwdMobile(@RequestBody @Valid UserPutPasswordVo vo) {
        vo.setId(LoginHelper.getUserId());
        Boolean updateFlg = userService.updatePwdMobile(vo);
        return Boolean.TRUE.equals(updateFlg) ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    /**
     * 员工通过excel批量导入
     *
     * @param file 文件
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/importExcel")
    @Operation(summary = "通过excel导入用户数据")
    public RestResult<String> importExcel(@Valid MultipartFile file) {

        return userService.importExcel(file);
    }

    /**
     * 根据ID集合查询用户信息远程调用
     */
    @PostMapping(value = "/getHttpAllInfo")
    public RestResult<List<AccountUserViewDto>> getHttpAllInfo(@RequestBody List<String> idList) {
        List<User> list = biz.queryList(AccountUserQueryDto.builder().idList(idList).build());
        return RestResult.success(UserMapper.INSTANCE.entityList2ViewDtoList(list));
    }

    @PostMapping("/queryList/dept")
    @Operation(summary = "根据条件查询用户表列表")
    public RestResult<List<UserGetVo>> queryListDept(@RequestBody @Valid UserQueryVo queryAccountUserVo) {

        //1、信息转换处理
        AccountUserQueryDto queryAccountUserDto = UserMapper.INSTANCE.queryVo2Dto(queryAccountUserVo);
        queryAccountUserDto.setTenantId(LoginHelper.getTenantId());
        queryAccountUserDto.setEqDeptId(LoginHelper.getDeptId());
        //3、查询处理
        List<AccountUserViewDto> viewDtoList = userService.queryList(queryAccountUserDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<UserGetVo> getVoList = UserMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        getVoList.forEach(f -> f.setAccountUserId(f.getId()));
        return RestResult.success(getVoList);
    }


    @PostMapping("/queryListAppointDept")
    @Operation(summary = "查询指定部门员工")
    public RestResult<List<UserGetVo>> queryListAppointDept(@RequestBody @Valid UserQueryVo queryAccountUserVo) {

        //1、信息转换处理
        AccountUserQueryDto queryAccountUserDto = UserMapper.INSTANCE.queryVo2Dto(queryAccountUserVo);
        //3、查询处理
        List<AccountUserViewDto> viewDtoList = userService.queryListAppointDept(queryAccountUserDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<UserGetVo> getVoList = UserMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        getVoList.forEach(f -> f.setAccountUserId(f.getId()));
        return RestResult.success(getVoList);
    }
}
