package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.add.PrePlanMeetingWorkshopAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanMeetingWorkshopModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanMeetingWorkshopQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanMeetingWorkshopViewDto;
import com.cnatii.mom.product.biz.PrePlanMeetingWorkshopBiz;
import com.cnatii.mom.product.entity.PrePlanMeetingWorkshop;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.PrePlanMeetingWorkshopMapper;
import com.cnatii.mom.product.vo.input.PrePlanMeetingWorkshopPostVo;
import com.cnatii.mom.product.vo.input.PrePlanMeetingWorkshopPutVo;
import com.cnatii.mom.product.vo.output.PrePlanMeetingWorkshopGetVo;
import com.cnatii.mom.product.vo.query.PrePlanMeetingWorkshopQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2025-03-24
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/pre-plan-meeting-workshop")
@Tag(name = "产前会议工段")
public class PrePlanMeetingWorkshopController {

    private final PrePlanMeetingWorkshopBiz biz;

    @Autowired(required = false)
    public PrePlanMeetingWorkshopController(PrePlanMeetingWorkshopBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成
     *
     * @param postPrePlanMeetingWorkshopVo 生成vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增")
    public RestResult<String> add(@RequestBody @Valid PrePlanMeetingWorkshopPostVo postPrePlanMeetingWorkshopVo) {

        // 1、新增处理
        PrePlanMeetingWorkshopAddDto addDto = PrePlanMeetingWorkshopMapper.INSTANCE.postVo2Dto(postPrePlanMeetingWorkshopVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新
     *
     * @param putPrePlanMeetingWorkshopVo 更新vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新")
    public RestResult<String> update(@RequestBody @Valid PrePlanMeetingWorkshopPutVo putPrePlanMeetingWorkshopVo) {

        // 1、更新处理
        PrePlanMeetingWorkshopModifyDto modifyDto = PrePlanMeetingWorkshopMapper.INSTANCE.putVo2Dto(putPrePlanMeetingWorkshopVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除
     *
     * @param id Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询列表
     *
     * @param queryPrePlanMeetingWorkshopVo 查询vo
     * @return 列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询列表")
    public RestResult<List<PrePlanMeetingWorkshopGetVo>> queryPage(@RequestBody @Valid PrePlanMeetingWorkshopQueryVo queryPrePlanMeetingWorkshopVo) {

        //1、信息转换处理
        PrePlanMeetingWorkshopQueryDto queryPrePlanMeetingWorkshopDto = PrePlanMeetingWorkshopMapper.INSTANCE.queryVo2Dto(queryPrePlanMeetingWorkshopVo);

        //2、查询处理
        PageInfo<PrePlanMeetingWorkshopViewDto> pageInfo = biz.queryPrePlanMeetingWorkshopPage(queryPrePlanMeetingWorkshopDto);

        List<PrePlanMeetingWorkshopGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = PrePlanMeetingWorkshopMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询列表（不分页）
     *
     * @param queryPrePlanMeetingWorkshopVo 查询vo
     * @return 列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询列表")
    public RestResult<List<PrePlanMeetingWorkshopGetVo>> queryList(@RequestBody @Valid PrePlanMeetingWorkshopQueryVo queryPrePlanMeetingWorkshopVo) {

        //1、信息转换处理
        PrePlanMeetingWorkshopQueryDto queryPrePlanMeetingWorkshopDto = PrePlanMeetingWorkshopMapper.INSTANCE.queryVo2Dto(queryPrePlanMeetingWorkshopVo);

        //2、查询处理
        List<PrePlanMeetingWorkshop> viewDtoList = biz.queryList(queryPrePlanMeetingWorkshopDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<PrePlanMeetingWorkshopGetVo> getVoList = PrePlanMeetingWorkshopMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询详情
     *
     * @param id ID
     * @return 信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据ID查询详情")
    public RestResult<PrePlanMeetingWorkshopGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        PrePlanMeetingWorkshop viewPrePlanMeetingWorkshopDto = biz.queryById(id);
        if (viewPrePlanMeetingWorkshopDto == null) {
            return RestResult.success(null);
        }

        PrePlanMeetingWorkshopGetVo getPrePlanMeetingWorkshopVo = PrePlanMeetingWorkshopMapper.INSTANCE.entity2Vo(viewPrePlanMeetingWorkshopDto);
        return RestResult.success(getPrePlanMeetingWorkshopVo);
    }

}
