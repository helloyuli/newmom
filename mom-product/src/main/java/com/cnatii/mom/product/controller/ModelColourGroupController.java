package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.product.dto.modify.ModelColourGroupModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelColourGroupViewDto;
import com.cnatii.mom.product.biz.ModelColourGroupBiz;
import com.cnatii.mom.product.entity.ModelColourGroup;
import com.cnatii.mom.product.mapper.ModelColourGroupMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.service.ModelColourGroupService;
import com.cnatii.mom.product.vo.input.ModelColourGroupPutVo;
import com.cnatii.mom.product.vo.output.ModelColourGroupGetVo;
import com.cnatii.mom.product.vo.query.ModelColourGroupQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 款式基础信息-关联色域 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/model-colour-group")
@Tag(name = "款式基础信息-关联色域")
public class ModelColourGroupController {

    private final ModelColourGroupBiz biz;

    private final ModelColourGroupService service;

    @Autowired(required = false)
    public ModelColourGroupController(ModelColourGroupBiz biz, ModelColourGroupService service) {
        this.biz = biz;
        this.service = service;
    }

    /**
     * 查询款式货号
     *
     * @param
     * @return
     */
    @PostMapping(value = "/queryArticleNo")
    public RestResult<List<String>> queryArticleNo(@RequestBody @Valid ModelColourGroupQueryVo queryVo) {
        if (CommonStringUtils.isEmpty(queryVo.getModelId())) {
            return RestResult.fail("参数异常，款式不存在");

        }
        List<ModelColourGroup> list = biz.list(new LambdaQueryWrapper<ModelColourGroup>()
                .eq(ModelColourGroup::getModelId, queryVo.getModelId())
                .select(ModelColourGroup::getColourArticleNo));
        if (CollUtil.isEmpty(list)) {
            return RestResult.fail("参数异常，款式不存在");
        }
        List<String> articleNos = list.stream().map(ModelColourGroup::getColourArticleNo).distinct().collect(Collectors.toList());
        return RestResult.success(articleNos);
    }


    /**
     * 获取货号列表
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link JSONArray }>
     */
    @PostMapping(value = "/getArticleNoList")
    public RestResult<JSONArray> getArticleNoList(@RequestBody ModelColourGroupQueryVo queryVo){
        if (StrUtil.isBlank(queryVo.getModelId())) {
            return RestResult.fail("参数异常，款式不存在");
        }
        JSONArray returnArray = new JSONArray();
        List<ModelColourGroup> modelColourGroups = biz.queryList(ModelColourGroupQueryDto.builder()
                .eqModelId(queryVo.getModelId()).build());

        // 工序分析是套装的
        if (StrUtil.isNotBlank(queryVo.getSuit())){
            // 先根据套装标识匹配套装货号数据 如果匹配不到就按照原来的
            List<ModelColourGroup> modelColourGroupList = modelColourGroups.stream()
                    .filter(modelColourGroup -> queryVo.getSuit().equals(modelColourGroup.getSuit())).toList();
            if (CollUtil.isNotEmpty(modelColourGroupList)){
                modelColourGroups = modelColourGroupList;
            }
        }

        if (CollUtil.isNotEmpty(modelColourGroups)) {
            for (ModelColourGroup modelColourGroup : modelColourGroups) {
                JSONObject tmpObj = new JSONObject();
                tmpObj.put("code", modelColourGroup.getColourArticleNo());
                tmpObj.put("name", modelColourGroup.getColourArticleNo());
                tmpObj.put("color", modelColourGroup.getColourDetails());
                tmpObj.put("articleNo", modelColourGroup.getColourArticleNo());
                returnArray.add(tmpObj);
            }
        }
        return RestResult.success(returnArray);
    }


    /**
     * 查询款式基础信息-关联色域列表远程调用
     *
     * @param queryDto
     * @return
     */
    @PostMapping(value = "/queryHttpList")
    public RestResult<List<ModelColourGroupViewDto>> queryHttpList(@RequestBody ModelColourGroupQueryDto queryDto) {
        List<ModelColourGroup> modelColourGroups = biz.queryList(queryDto);

        if (CollUtil.isEmpty(modelColourGroups)) {
            return null;
        }

        List<ModelColourGroupViewDto> viewDtoArrayList = new ArrayList<>(modelColourGroups.size());
        for (ModelColourGroup modelColourGroup : modelColourGroups) {
            ModelColourGroupViewDto modelColourGroupViewDto = ModelColourGroupMapper.INSTANCE.entity2ViewDto(modelColourGroup);
            viewDtoArrayList.add(modelColourGroupViewDto);
        }

        return RestResult.success(viewDtoArrayList);
    }


    /**
     * 款式货号维护for价格查询页面  分页查询
     *
     * @param queryDto
     * @return
     */
    @PostMapping(value = "/queryFobPricePageList")
    @Operation(summary = "款式货号维护for价格查询页面")
    public RestResult<List<ModelColourGroupGetVo>> queryFobPricePageList(@RequestBody ModelColourGroupQueryDto queryDto) {
        PageInfo<ModelColourGroupViewDto> pageInfo = service.queryFobPricePageList(queryDto);

        List<ModelColourGroupGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ModelColourGroupMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    @PostMapping("/fobPriceExportReport")
    @Operation(summary = "款式货号维护for价格导出")
    public void fobPriceExportReport(@RequestBody @Valid ModelColourGroupQueryDto queryDto, HttpServletResponse response) {
        service.fobPriceExportReport(queryDto, response);
    }

    /**
     * 导入
     *
     * @param file 文件
     * @return {@link RestResult }<{@link String }>
     * @author lifuhao
     * @date 2025/03/27 14:04:52
     */
    @PostMapping("/importValue")
    @Operation(summary = "款式货号维护for价格导入")
    public RestResult<String> importValue(@RequestPart(name = "file") MultipartFile file) {
        return service.importValue(file) ? RestResult.success("导入成功") : RestResult.fail("导入失败");
    }


    /**
     * 款式货号数据修改
     *
     * @param putModelVo
     * @return
     */
    @PostMapping(value = "/update")
    @Operation(summary = "款式货号数据修改")
    public RestResult<String> update(@RequestBody ModelColourGroupPutVo putModelVo) {
        ModelColourGroupModifyDto modifyDto = ModelColourGroupMapper.INSTANCE.putVo2Dto(putModelVo);
        return biz.update(modifyDto) ? RestResult.success("修改成功"): RestResult.fail("修改失败");
    }

    /**
     *  查询款式货号列表
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link String }>>
     */
    @PostMapping(value = "/getColourArticleNoList")
    @Operation(summary = "查询款式货号列表")
    public RestResult<List<JSONObject>> queryArticleNoList(@RequestBody ModelColourGroupQueryVo queryVo) {
        if (CommonStringUtils.isEmpty(queryVo.getModelId())) {
            return RestResult.fail("参数异常，款式不存在");
        }
        // 1.信息转换
        ModelColourGroupQueryDto queryDto = ModelColourGroupMapper.INSTANCE.queryVo2Dto(queryVo);
        List<JSONObject> modelColourGroups = service.getColourArticleNoList(queryDto);

        return RestResult.success(modelColourGroups);
    }
}
