package com.cnatii.mom.account.controller.pubApp;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.account.mapper.PageMapper;
import com.cnatii.mom.account.mapper.UserMapper;
import com.cnatii.mom.account.service.UserService;
import com.cnatii.mom.account.vo.input.UserPutPasswordVo;
import com.cnatii.mom.account.vo.output.UserGetVo;
import com.cnatii.mom.account.vo.query.UserQueryVo;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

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
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/user")
@Tag(name = "APP-用户表")
public class OutUserController {
    @Resource
    private UserService userService;

    @Log(excludeParamNames = {"password", "newPassword", "ensureNewPassword"})
    @PostMapping("/updatePwd/mobile")
    @Operation(summary = "移动端-修改密码")
    public RestResult<String> updatePwdMobile(@RequestBody @Valid UserPutPasswordVo vo) {
        vo.setId(LoginHelper.getUserId());
        Boolean updateFlg = userService.updatePwdMobile(vo);
        return Boolean.TRUE.equals(updateFlg) ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    @PostMapping("/page")
    @Operation(summary = "app对外提供用户接口")
    public RestResult<List<ObjectNode>> queryPage(@RequestBody @Valid UserQueryVo queryAccountUserVo) {

        //1、信息转换处理
        AccountUserQueryDto queryAccountUserDto = UserMapper.INSTANCE.queryVo2Dto(queryAccountUserVo);

        queryAccountUserDto.setTenantId(LoginHelper.getTenantId());
        queryAccountUserDto.setStatus(BooleanEnum.NO.getCode().intValue());

        //3、查询处理
        PageInfo<AccountUserViewDto> pageInfo = userService.queryPage(queryAccountUserDto);

        List<ObjectNode> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            pageInfo.getList().forEach(f -> {
                ObjectNode node = JsonUtils.createJson();
                node.put("accountUserId", f.getId());
                node.put("id", f.getId());
                node.put("name", f.getName());
                node.put("workNo", f.getWorkNo());
                node.put("deptId", f.getDeptId());
                node.put("departmentName", f.getDepartmentName());
                getVoList.add(node);
            });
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
