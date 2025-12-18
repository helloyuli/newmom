package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.biz.ModelTemplateLendDetailBiz;
import com.cnatii.mom.common.product.dto.add.ModelTemplateLendDetailAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelTemplateLendDetailModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelTemplateLendDetailQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelTemplateLendDetailViewDto;
import com.cnatii.mom.product.entity.ModelTemplateLendDetail;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.ModelTemplateLendDetailMapper;
import com.cnatii.mom.product.vo.input.ModelTemplateLendDetailPostVo;
import com.cnatii.mom.product.vo.input.ModelTemplateLendDetailPutVo;
import com.cnatii.mom.product.vo.output.ModelTemplateLendDetailGetVo;
import com.cnatii.mom.product.vo.query.ModelTemplateLendDetailQueryVo;

import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.annotation.Resource;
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
 * 模板管理出借记录详情表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/model-template-lend-detail")
@Tag(name = "模板管理出借记录详情表")
public class ModelTemplateLendDetailController {

    @Resource
    private ModelTemplateLendDetailBiz biz;


    /**
     * 生成模板管理出借记录详情表
     *
     * @param postModelTemplateLendDetailVo 生成模板管理出借记录详情表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增模板管理出借记录详情表")
    public RestResult<String> add(@RequestBody @Valid ModelTemplateLendDetailPostVo postModelTemplateLendDetailVo) {

        // 1、新增处理
        ModelTemplateLendDetailAddDto addDto = ModelTemplateLendDetailMapper.INSTANCE.postVo2Dto(postModelTemplateLendDetailVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新模板管理出借记录详情表
     *
     * @param putModelTemplateLendDetailVo 更新模板管理出借记录详情表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新模板管理出借记录详情表")
    public RestResult<String> update(@RequestBody @Valid ModelTemplateLendDetailPutVo putModelTemplateLendDetailVo) {

        // 1、更新处理
        ModelTemplateLendDetailModifyDto modifyDto = ModelTemplateLendDetailMapper.INSTANCE.putVo2Dto(putModelTemplateLendDetailVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除模板管理出借记录详情表
     *
     * @param id 模板管理出借记录详情表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除模板管理出借记录详情表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询模板管理出借记录详情表列表
     *
     * @param queryModelTemplateLendDetailVo 查询模板管理出借记录详情表vo
     * @return 模板管理出借记录详情表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询模板管理出借记录详情表列表")
    public RestResult<List<ModelTemplateLendDetailGetVo>> queryPage(@RequestBody @Valid ModelTemplateLendDetailQueryVo queryModelTemplateLendDetailVo) {

        //1、信息转换处理
        ModelTemplateLendDetailQueryDto queryModelTemplateLendDetailDto = ModelTemplateLendDetailMapper.INSTANCE.queryVo2Dto(queryModelTemplateLendDetailVo);

        //2、查询处理
        PageInfo<ModelTemplateLendDetailViewDto> pageInfo = biz.queryModelTemplateLendDetailPage(queryModelTemplateLendDetailDto);

        List<ModelTemplateLendDetailGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ModelTemplateLendDetailMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询模板管理出借记录详情表列表（不分页）
     *
     * @param queryModelTemplateLendDetailVo 查询模板管理出借记录详情表vo
     * @return 模板管理出借记录详情表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询模板管理出借记录详情表列表")
    public RestResult<List<ModelTemplateLendDetailGetVo>> queryList(@RequestBody @Valid ModelTemplateLendDetailQueryVo queryModelTemplateLendDetailVo) {

        //1、信息转换处理
        ModelTemplateLendDetailQueryDto queryModelTemplateLendDetailDto = ModelTemplateLendDetailMapper.INSTANCE.queryVo2Dto(queryModelTemplateLendDetailVo);

        //2、查询处理
        List<ModelTemplateLendDetail> viewDtoList = biz.queryList(queryModelTemplateLendDetailDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ModelTemplateLendDetailGetVo> getVoList = ModelTemplateLendDetailMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询模板管理出借记录详情表详情
     *
     * @param id 模板管理出借记录详情表ID
     * @return 模板管理出借记录详情表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据模板管理出借记录详情表ID查询模板管理出借记录详情表详情")
    public RestResult<ModelTemplateLendDetailGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        ModelTemplateLendDetail viewModelTemplateLendDetailDto = biz.queryById(id);
        if (viewModelTemplateLendDetailDto == null) {
            return RestResult.success(null);
        }

        ModelTemplateLendDetailGetVo getModelTemplateLendDetailVo = ModelTemplateLendDetailMapper.INSTANCE.entity2Vo(viewModelTemplateLendDetailDto);
        return RestResult.success(getModelTemplateLendDetailVo);
    }

}
