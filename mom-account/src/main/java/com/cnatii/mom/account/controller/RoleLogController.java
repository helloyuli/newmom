package com.cnatii.mom.account.controller;

import com.cnatii.mom.account.mapper.PageMapper;
import com.cnatii.mom.account.mapper.RoleLogMapper;
import com.cnatii.mom.account.service.RoleLogService;
import com.cnatii.mom.account.vo.output.RoleLogGetVo;
import com.cnatii.mom.account.vo.query.RoleLogQueryVo;
import com.cnatii.mom.common.account.dto.query.RoleLogQueryDto;
import com.cnatii.mom.common.account.dto.view.RoleLogViewDto;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 角色调整记录表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-03-11
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/roleLog")
@Tag(name = "角色调整记录表")
public class RoleLogController {

    private final RoleLogService roleLogService;

    @Autowired(required = false)
    public RoleLogController(RoleLogService roleLogService) {
        this.roleLogService = roleLogService;
    }


    /**
     * 分页查询角色调整记录表列表
     *
     * @param queryRoleLogVo 查询角色调整记录表vo
     * @return 角色调整记录表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询角色调整记录表列表")
    public RestResult<List<RoleLogGetVo>> queryPage(@RequestBody @Valid RoleLogQueryVo queryRoleLogVo) {

        //1、信息转换处理
        RoleLogQueryDto queryRoleLogDto = RoleLogMapper.INSTANCE.queryVo2Dto(queryRoleLogVo);

        //2、查询处理
        PageInfo<RoleLogViewDto> pageInfo = roleLogService.queryPage(queryRoleLogDto);

        List<RoleLogGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = RoleLogMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

}
