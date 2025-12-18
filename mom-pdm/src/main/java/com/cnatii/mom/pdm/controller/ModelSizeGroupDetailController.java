package com.cnatii.mom.pdm.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.add.ModelSizeGroupDetailAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSizeGroupDetailModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSizeGroupDetailQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSizeGroupDetailViewDto;
import com.cnatii.mom.pdm.biz.ModelSizeGroupDetailBiz;
import com.cnatii.mom.pdm.entity.ModelSizeGroupDetail;
import com.cnatii.mom.pdm.mapper.ModelSizeGroupDetailMapper;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.service.ModelSizeGroupDetailService;
import com.cnatii.mom.pdm.vo.input.ModelSizeGroupDetailPostVo;
import com.cnatii.mom.pdm.vo.input.ModelSizeGroupDetailPutVo;
import com.cnatii.mom.pdm.vo.output.ModelSizeGroupDetailGetVo;
import com.cnatii.mom.pdm.vo.output.ModelSizeGroupDetailVo;
import com.cnatii.mom.pdm.vo.query.ModelSizeGroupDetailQueryVo;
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
 * 款式尺寸详情表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/model-size-group-detail")
@Tag(name = "款式尺寸详情表")
public class ModelSizeGroupDetailController {

    private final ModelSizeGroupDetailBiz biz;
    @Resource
    private ModelSizeGroupDetailService modelSizeGroupDetailService;

    @Autowired(required = false)
    public ModelSizeGroupDetailController(ModelSizeGroupDetailBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成款式尺寸详情表
     *
     * @param postModelSizeGroupDetailVo 生成款式尺寸详情表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增款式尺寸详情表")
    public RestResult<String> add(@RequestBody @Valid ModelSizeGroupDetailPostVo postModelSizeGroupDetailVo) {

        // 1、新增处理
        ModelSizeGroupDetailAddDto addDto = ModelSizeGroupDetailMapper.INSTANCE.postVo2Dto(postModelSizeGroupDetailVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新款式尺寸详情表
     *
     * @param putModelSizeGroupDetailVo 更新款式尺寸详情表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新款式尺寸详情表")
    public RestResult<String> update(@RequestBody @Valid ModelSizeGroupDetailPutVo putModelSizeGroupDetailVo) {

        // 1、更新处理
        ModelSizeGroupDetailModifyDto modifyDto = ModelSizeGroupDetailMapper.INSTANCE.putVo2Dto(putModelSizeGroupDetailVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除款式尺寸详情表
     *
     * @param id 款式尺寸详情表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除款式尺寸详情表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询款式尺寸详情表列表
     *
     * @param queryModelSizeGroupDetailVo 查询款式尺寸详情表vo
     * @return 款式尺寸详情表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询款式尺寸详情表列表")
    public RestResult<List<ModelSizeGroupDetailGetVo>> queryPage(@RequestBody @Valid ModelSizeGroupDetailQueryVo queryModelSizeGroupDetailVo) {

        //1、信息转换处理
        ModelSizeGroupDetailQueryDto queryModelSizeGroupDetailDto = ModelSizeGroupDetailMapper.INSTANCE.queryVo2Dto(queryModelSizeGroupDetailVo);

        //2、查询处理
        PageInfo<ModelSizeGroupDetailViewDto> pageInfo = biz.queryModelSizeGroupDetailPage(queryModelSizeGroupDetailDto);

        List<ModelSizeGroupDetailGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ModelSizeGroupDetailMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    /**
     * 查询款式尺寸详情表列表（不分页）
     *
     * @param queryModelSizeGroupDetailVo 查询款式尺寸详情表vo
     * @return 款式尺寸详情表列表
     */
    @PostMapping("/queryDetailList")
    @Operation(summary = "根据条件查询款式尺寸详情表列表")
    public RestResult<List<ModelSizeGroupDetailVo>> queryDetailList(@RequestBody @Valid ModelSizeGroupDetailQueryVo queryModelSizeGroupDetailVo) {
        //1、信息转换处理
        ModelSizeGroupDetailQueryDto queryModelSizeGroupDetailDto = ModelSizeGroupDetailMapper.INSTANCE.queryVo2Dto(queryModelSizeGroupDetailVo);
        return RestResult.success(modelSizeGroupDetailService.queryDetailList(queryModelSizeGroupDetailDto));
    }

    /**
     * 查询款式尺寸详情表列表（不分页）
     *
     * @param queryModelSizeGroupDetailVo 查询款式尺寸详情表vo
     * @return 款式尺寸详情表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询款式尺寸详情表列表")
    public RestResult<List<ModelSizeGroupDetailGetVo>> queryList(@RequestBody @Valid ModelSizeGroupDetailQueryVo queryModelSizeGroupDetailVo) {

        //1、信息转换处理
        ModelSizeGroupDetailQueryDto queryModelSizeGroupDetailDto = ModelSizeGroupDetailMapper.INSTANCE.queryVo2Dto(queryModelSizeGroupDetailVo);

        //2、查询处理
        List<ModelSizeGroupDetailViewDto> viewDtoList = modelSizeGroupDetailService.queryList(queryModelSizeGroupDetailDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ModelSizeGroupDetailGetVo> getVoList = ModelSizeGroupDetailMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询款式尺寸详情表详情
     *
     * @param id 款式尺寸详情表ID
     * @return 款式尺寸详情表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据款式尺寸详情表ID查询款式尺寸详情表详情")
    public RestResult<ModelSizeGroupDetailGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        ModelSizeGroupDetail viewModelSizeGroupDetailDto = biz.queryById(id);
        if (viewModelSizeGroupDetailDto == null) {
            return RestResult.success(null);
        }

        ModelSizeGroupDetailGetVo getModelSizeGroupDetailVo = ModelSizeGroupDetailMapper.INSTANCE.entity2Vo(viewModelSizeGroupDetailDto);
        return RestResult.success(getModelSizeGroupDetailVo);
    }

}
