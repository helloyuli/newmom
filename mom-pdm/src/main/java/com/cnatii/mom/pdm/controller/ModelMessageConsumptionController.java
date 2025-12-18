package com.cnatii.mom.pdm.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.pdm.biz.ModelMessageConsumptionBiz;
import com.cnatii.mom.common.pdm.dto.add.ModelMessageConsumptionAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelMessageConsumptionModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelMessageConsumptionQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelMessageConsumptionViewDto;
import com.cnatii.mom.pdm.entity.ModelMessageConsumption;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.mapper.ModelMessageConsumptionMapper;
import com.cnatii.mom.pdm.vo.input.ModelMessageConsumptionPostVo;
import com.cnatii.mom.pdm.vo.input.ModelMessageConsumptionPutVo;
import com.cnatii.mom.pdm.vo.output.ModelMessageConsumptionGetVo;
import com.cnatii.mom.pdm.vo.query.ModelMessageConsumptionQueryVo;

import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import cn.hutool.core.collection.CollUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 款式消息消费表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-07-08
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/modelMessageConsumption")
@Tag(name = "款式消息消费表")
public class ModelMessageConsumptionController {

    private final ModelMessageConsumptionBiz biz;

    @Autowired(required = false)
    public ModelMessageConsumptionController(ModelMessageConsumptionBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成款式消息消费表
     *
     * @param postModelMessageConsumptionVo 生成款式消息消费表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增款式消息消费表")
    public RestResult<String> add(@RequestBody @Valid ModelMessageConsumptionPostVo postModelMessageConsumptionVo) {

        // 1、新增处理
        ModelMessageConsumptionAddDto addDto = ModelMessageConsumptionMapper.INSTANCE.postVo2Dto(postModelMessageConsumptionVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新款式消息消费表
     *
     * @param putModelMessageConsumptionVo 更新款式消息消费表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新款式消息消费表")
    public RestResult<String> update(@RequestBody @Valid ModelMessageConsumptionPutVo putModelMessageConsumptionVo) {

        // 1、更新处理
        ModelMessageConsumptionModifyDto modifyDto = ModelMessageConsumptionMapper.INSTANCE.putVo2Dto(putModelMessageConsumptionVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除款式消息消费表
     *
     * @param id 款式消息消费表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除款式消息消费表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询款式消息消费表列表
     *
     * @param queryModelMessageConsumptionVo 查询款式消息消费表vo
     * @return 款式消息消费表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询款式消息消费表列表")
    public RestResult<List<ModelMessageConsumptionGetVo>> queryPage(@RequestBody @Valid ModelMessageConsumptionQueryVo queryModelMessageConsumptionVo) {

        //1、信息转换处理
        ModelMessageConsumptionQueryDto queryModelMessageConsumptionDto = ModelMessageConsumptionMapper.INSTANCE.queryVo2Dto(queryModelMessageConsumptionVo);

        //2、查询处理
        PageInfo<ModelMessageConsumptionViewDto> pageInfo = biz.queryModelMessageConsumptionPage(queryModelMessageConsumptionDto);

        List<ModelMessageConsumptionGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ModelMessageConsumptionMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询款式消息消费表列表（不分页）
     *
     * @param queryModelMessageConsumptionVo 查询款式消息消费表vo
     * @return 款式消息消费表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询款式消息消费表列表")
    public RestResult<List<ModelMessageConsumptionGetVo>> queryList(@RequestBody @Valid ModelMessageConsumptionQueryVo queryModelMessageConsumptionVo) {

        //1、信息转换处理
        ModelMessageConsumptionQueryDto queryModelMessageConsumptionDto = ModelMessageConsumptionMapper.INSTANCE.queryVo2Dto(queryModelMessageConsumptionVo);

        //2、查询处理
        List<ModelMessageConsumption> viewDtoList = biz.queryList(queryModelMessageConsumptionDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ModelMessageConsumptionGetVo> getVoList = ModelMessageConsumptionMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询款式消息消费表详情
     *
     * @param id 款式消息消费表ID
     * @return 款式消息消费表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据款式消息消费表ID查询款式消息消费表详情")
    public RestResult<ModelMessageConsumptionGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        ModelMessageConsumption viewModelMessageConsumptionDto = biz.queryById(id);
        if (viewModelMessageConsumptionDto == null) {
            return RestResult.success(null);
        }

        ModelMessageConsumptionGetVo getModelMessageConsumptionVo = ModelMessageConsumptionMapper.INSTANCE.entity2Vo(viewModelMessageConsumptionDto);
        return RestResult.success(getModelMessageConsumptionVo);
    }

}
