package com.cnatii.mom.hanger.controller;

import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.hanger.dto.query.AssignGoalQueryDto;
import com.cnatii.mom.common.hanger.dto.view.AssignGoalViewDto;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.hanger.biz.AssignGoalBiz;
import com.cnatii.mom.hanger.mapper.AssignGoalMapper;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.service.AssignGoalService;
import com.cnatii.mom.hanger.vo.input.AssignGoalPostVo;
import com.cnatii.mom.hanger.vo.output.AssignGoalGetVo;
import com.cnatii.mom.hanger.vo.query.AssignGoalQueryVo;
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
 * 吊挂指定打站记录表 前端控制器
 * </p>
 *
 * @author csy
 * @since 2023-12-06
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/assign-goal")
@Tag(name = "吊挂指定打站记录表")
public class AssignGoalController {

    private final AssignGoalBiz biz;

    private final AssignGoalService service;

    @Autowired(required = false)
    public AssignGoalController(AssignGoalBiz biz, AssignGoalService service) {
        this.biz = biz;
        this.service = service;
    }

    /**
     * 批量生成吊挂指定打站记录表
     *
     * @param postVo 生成吊挂指定打站记录表vo
     * @return 新增结果
     */
    @RepeatSubmit
    @PostMapping("/batchCreate")
    @Operation(summary = "批量新增吊挂指定打站记录表")
    public RestResult<String> bathAdd(@RequestBody @Valid AssignGoalPostVo postVo) {
        log.info("AssignGoalController#bathAdd,postVo:{}", JsonUtils.toJsonString(postVo));

        Boolean addFlg = service.bathAdd(postVo);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

    /**
     * 查询指定打站是否存在跨线打站
     *
     * @param postVo 生成吊挂指定打站记录表vo
     * @return 是否跨线
     */
    @PostMapping("/checkCross")
    @Operation(summary = "查询指定打站是否存在跨线打站")
    public RestResult<String> checkCross(@RequestBody @Valid AssignGoalPostVo postVo) {
        String msg = service.checkCross(postVo);

        if (StrUtil.isNotBlank(msg)) {
            return RestResult.success(msg);
        } else {
            return RestResult.success("");
        }
    }

    /**
     * 分页查询吊挂指定打站记录表列表
     *
     * @param queryAssignGoalVo 查询吊挂指定打站记录表vo
     * @return 吊挂指定打站记录表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询吊挂指定打站记录表列表")
    public RestResult<List<AssignGoalGetVo>> queryPage(@RequestBody @Valid AssignGoalQueryVo queryAssignGoalVo) {
        log.info("AssignGoalController#queryPage,请求参数信息为queryAssignGoalVo:{}", JsonUtils.toJsonString(queryAssignGoalVo));

        //1、信息转换处理
        AssignGoalQueryDto queryAssignGoalDto = AssignGoalMapper.INSTANCE.queryVo2Dto(queryAssignGoalVo);

        //2、查询处理
        PageInfo<AssignGoalViewDto> pageInfo = biz.queryAssignGoalPage(queryAssignGoalDto);

        List<AssignGoalGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = AssignGoalMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }
}
