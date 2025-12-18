package com.cnatii.mom.account.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.cnatii.mom.account.biz.UserRoleBiz;
import com.cnatii.mom.account.entity.UserRole;
import com.cnatii.mom.account.mapper.PageMapper;
import com.cnatii.mom.account.mapper.UserMapper;
import com.cnatii.mom.account.mapper.UserRoleMapper;
import com.cnatii.mom.account.service.UserRoleService;
import com.cnatii.mom.account.vo.input.UserRoleBatchPostVo;
import com.cnatii.mom.account.vo.input.UserRoleDeleteVo;
import com.cnatii.mom.account.vo.input.UserRolePostVo;
import com.cnatii.mom.account.vo.input.UserRolePutVo;
import com.cnatii.mom.account.vo.output.UserGetVo;
import com.cnatii.mom.account.vo.output.UserRoleGetVo;
import com.cnatii.mom.account.vo.query.UserRoleQueryVo;
import com.cnatii.mom.common.account.dto.add.AccountUserRoleAddDto;
import com.cnatii.mom.common.account.dto.query.AccountUserRoleQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserRoleViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 用户角色权限表 前端控制器
 * </p>
 *
 * @author liyang
 * @since 2023-09-11
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/userRole")
@Tag(name = "用户角色权限表")
public class UserRoleController {

    private final UserRoleBiz biz;
    @Resource
    private UserRoleService userRoleService;

    @Autowired(required = false)
    public UserRoleController(UserRoleBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成用户角色权限表
     *
     * @param userRoleDeleteVo 生成用户角色权限表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增用户角色权限表")
    public RestResult<String> add(@RequestBody @Valid UserRoleDeleteVo userRoleDeleteVo) {
        log.info("AccountUserRoleController#add,请求参数信息为postAccountUserRoleVo:{}", JsonUtils.toJsonString(userRoleDeleteVo));

        // 1、新增处理
        AccountUserRoleAddDto addDto = UserRoleMapper.INSTANCE.deleteVo2Dto(userRoleDeleteVo);

        Boolean addFlg = userRoleService.associationLoneUser(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新用户角色权限表
     *
     * @param putAccountUserRoleVo 更新用户角色权限表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新用户角色权限表")
    public RestResult<String> update(@RequestBody @Valid UserRolePostVo putAccountUserRoleVo) {
        log.info("AccountUserRoleController#update,请求参数信息为putAccountUserRoleVo:{}", JsonUtils.toJsonString(putAccountUserRoleVo));

        AccountUserRoleAddDto accountUserRoleAddDto = UserRoleMapper.INSTANCE.postVo2Dto(putAccountUserRoleVo);
        accountUserRoleAddDto.setUserId(putAccountUserRoleVo.getAccountUserId());
        Boolean updateFlg = userRoleService.updateExpireTime(accountUserRoleAddDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 移除当前角色下的员工
     *
     * @param userRoleDeleteVo 用户角色权限表Id
     * @return 删除结果
     */
    @PostMapping("/delete")
    @Operation(summary = "删除用户角色权限表")
    public RestResult<String> delete(@RequestBody @Valid UserRoleDeleteVo userRoleDeleteVo) {

        Boolean deleteFlg = userRoleService.removeUserRole(userRoleDeleteVo.getRoleId(), userRoleDeleteVo.getUserId());

        return deleteFlg ? RestResult.success("移除成功") : RestResult.fail("移除失败");
    }


    /**
     * 分页查询用户角色权限表列表
     *
     * @param queryAccountUserRoleVo 查询用户角色权限表vo
     * @return 用户角色权限表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询用户角色权限表列表")
    public RestResult<List<UserRoleGetVo>> queryPage(@RequestBody @Valid UserRoleQueryVo queryAccountUserRoleVo) {
        log.info("AccountUserRoleController#queryPage,请求参数信息为queryAccountUserRoleVo:{}", JsonUtils.toJsonString(queryAccountUserRoleVo));

        //1、信息转换处理
        AccountUserRoleQueryDto queryAccountUserRoleDto = UserRoleMapper.INSTANCE.queryVo2Dto(queryAccountUserRoleVo);

        //3、查询处理
        PageInfo<AccountUserRoleViewDto> pageInfo = userRoleService.queryPage(queryAccountUserRoleDto);

        List<UserRoleGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = UserRoleMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }




    /**
     * 查询用户角色权限表列表（不分页）
     *
     * @param queryAccountUserRoleVo 查询用户角色权限表vo
     * @return 用户角色权限表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询用户角色权限表列表")
    public RestResult<List<UserRoleGetVo>> queryList(@RequestBody @Valid UserRoleQueryVo queryAccountUserRoleVo) {
        log.info("AccountUserRoleController#queryList,请求参数信息为queryAccountUserRoleVo:{}", JsonUtils.toJsonString(queryAccountUserRoleVo));

        //1、信息转换处理
        AccountUserRoleQueryDto queryAccountUserRoleDto = UserRoleMapper.INSTANCE.queryVo2Dto(queryAccountUserRoleVo);

        //3、查询处理
        List<AccountUserRoleViewDto> viewDtoList = userRoleService.queryList(queryAccountUserRoleDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<UserRoleGetVo> getVoList = UserRoleMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询用户角色权限表详情
     *
     * @param id 用户角色权限表ID
     * @return 用户角色权限表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据用户角色权限表ID查询用户角色权限表详情")
    public RestResult<UserRoleGetVo> queryById(@PathVariable String id) {
        log.info("AccountUserRoleController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        UserRole viewUserRoleDto = biz.queryById(id);
        if (viewUserRoleDto == null) {
            return RestResult.success(null);
        }

        UserRoleGetVo getAccountUserRoleVo = UserRoleMapper.INSTANCE.entity2Vo(viewUserRoleDto);
        return RestResult.success(getAccountUserRoleVo);
    }

    /**
     * 关联当前角色的员工
     *
     * @param param 参数
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/associationUser")
    @Operation(summary = "关联当前角色的员工")
    @RepeatSubmit(interval = 5000)
    public RestResult<String> associationUser(@RequestBody UserRolePutVo param) {

        if (CommonStringUtils.isEmpty(param.getRoleId()) || CollectionUtil.isEmpty(param.getUserIdList())) {
            return RestResult.fail("角色id或用户id参数不能为空！");
        }

        Boolean batchAddFlag = userRoleService.associationUser(param.getRoleId(), param.getUserIdList());

        return batchAddFlag ? RestResult.success("关联成功") : RestResult.fail("关联失败");
    }

    /**
     * 一键续期权限
     *
     * @param postVo 后置vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/batchExtendRoleExpireTime")
    @Operation(summary = "一键续期")
    public RestResult<String> batchExtendRoleExpireTime(@RequestBody @Valid UserRoleBatchPostVo postVo){
        log.info("AccountUserRoleController#batchExtendRoleExpireTime,请求参数信息为id:{}", JSONUtil.toJsonStr(postVo));

        AccountUserRoleAddDto addDto = UserRoleMapper.INSTANCE.batchVo2AddDto(postVo);

        Boolean updateFlag = userRoleService.batchExtendRoleExpireTime(addDto);

        return updateFlag?RestResult.success("更新成功"):RestResult.fail("更新失败");
    }

    /**
     * 通过权限查询用户
     *
     * @param param param
     * @return {@link RestResult }<{@link List }<{@link UserRoleGetVo }>>
     */
    @PostMapping("/queryUserByRole")
    @Operation(summary = "通过权限查询用户")
    public RestResult<List<UserGetVo>> queryUserByRole(@RequestBody UserRoleQueryVo param){
        AccountUserRoleQueryDto queryDto = UserRoleMapper.INSTANCE.queryVo2Dto(param);
        List<AccountUserViewDto> userViewDtoList = biz.queryUserList(queryDto);
        if (CollUtil.isEmpty(userViewDtoList)) {
            return RestResult.success(null);
        }
        for (AccountUserViewDto accountUserViewDto : userViewDtoList) {
            accountUserViewDto.setNameWorkNo(accountUserViewDto.getName() + "(" + accountUserViewDto.getWorkNo() + ")");
        }
        List<UserGetVo> userGetVos = UserMapper.INSTANCE.viewDtoList2Vo(userViewDtoList);
        return RestResult.success(userGetVos);
    }


    /**
     * 通过权限查询用户下拉
     *
     * @param param  param
     * @return {@link RestResult }<{@link List }<{@link JSONObject }>>
     */
    @PostMapping(value = "/optionsUserByRole")
    @Operation(summary = "通过权限查询用户下拉")
    public RestResult<List<JSONObject>> optionsUserByRole(@RequestBody UserRoleQueryVo param) {
        AccountUserRoleQueryDto queryDto = UserRoleMapper.INSTANCE.queryVo2Dto(param);
        List<JSONObject> userViewDtoList = userRoleService.optionsUserByRole(queryDto);
        if (CollUtil.isEmpty(userViewDtoList)) {
            return RestResult.success(null);
        }
        return RestResult.success(userViewDtoList);
    }

}
