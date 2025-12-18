package com.cnatii.mom.product.controller.pubApp;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.core.constant.GlobalConstants;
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
import jakarta.annotation.Resource;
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
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/model-colour-group")
@Tag(name = "app-款式基础信息-关联色域")
public class OutModelColourGroupController {

    private final ModelColourGroupBiz biz;

    @Resource
    private ModelColourGroupService service;

    @Autowired(required = false)
    public OutModelColourGroupController(ModelColourGroupBiz biz) {
        this.biz = biz;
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
        List<ModelColourGroup> modelColourGroups = biz.queryList(ModelColourGroupQueryDto.builder().eqModelId(queryVo.getModelId()).build());
        if (CollUtil.isNotEmpty(modelColourGroups)) {
            for (ModelColourGroup modelColourGroup : modelColourGroups) {
                JSONObject tmpObj = new JSONObject();
                tmpObj.put("id", modelColourGroup.getId());
                tmpObj.put("code", modelColourGroup.getColourArticleNo());
                tmpObj.put("name", modelColourGroup.getColourArticleNo());
                tmpObj.put("color", modelColourGroup.getColourDetails());
                returnArray.add(tmpObj);
            }
        }
        return RestResult.success(returnArray);
    }

    /**
     *  获取色域货号列表
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link JSONObject }>>
     */
    @PostMapping(value = "/getColourArticleNoList")
    public RestResult<List<JSONObject>> getColourArticleNoList(@RequestBody ModelColourGroupQueryVo queryVo){

        if (CommonStringUtils.isEmpty(queryVo.getModelId())) {
            return RestResult.fail("参数异常，款式不存在");
        }
        // 1.信息转换
        ModelColourGroupQueryDto queryDto = ModelColourGroupMapper.INSTANCE.queryVo2Dto(queryVo);
        List<JSONObject> modelColourGroups = service.getColourArticleNoList(queryDto);

        return RestResult.success(modelColourGroups);
    }

}
