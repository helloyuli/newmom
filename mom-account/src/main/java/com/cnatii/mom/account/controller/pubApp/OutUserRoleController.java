package com.cnatii.mom.account.controller.pubApp;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.account.mapper.UserRoleMapper;
import com.cnatii.mom.account.service.UserRoleService;
import com.cnatii.mom.account.vo.output.UserRoleGetVo;
import com.cnatii.mom.account.vo.query.UserRoleQueryVo;
import com.cnatii.mom.common.account.dto.query.AccountUserRoleQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserRoleViewDto;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.json.utils.JsonUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 * 用户角色权限表 前端控制器
 * </p>
 *
 * @author liyang
 * @since 2025-11-17
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/userRole")
@Tag(name = "角色权限表")
public class OutUserRoleController {
    @Resource
    private UserRoleService userRoleService;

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
}
