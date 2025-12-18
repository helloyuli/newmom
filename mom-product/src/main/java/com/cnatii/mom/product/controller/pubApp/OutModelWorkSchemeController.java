package com.cnatii.mom.product.controller.pubApp;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import com.alibaba.fastjson.JSON;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.view.DataWorkshopViewDto;
import com.cnatii.mom.common.product.dto.view.ModelWorkshopCourseViewDto;
import com.cnatii.mom.product.mapper.ModelWorkshopCourseMapper;
import com.cnatii.mom.product.service.ModelWorkSchemeService;
import com.cnatii.mom.product.vo.input.ModelAnalysisProcessModifyVo;
import com.cnatii.mom.product.vo.input.ModelWorkshopAllocationModifyVo;
import com.cnatii.mom.product.vo.output.*;
import com.cnatii.mom.product.vo.query.ModelWorkSchemeAppQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 款式-加工方案 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2023-10-19
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/model-work-scheme")
@Tag(name = "APP-加工方案")
public class OutModelWorkSchemeController {
    @Resource
    private ModelWorkSchemeService modelWorkSchemeService;

    /**
     * @Description: 移动端加工方案设置-款号模糊查询
     * @Author: sxm
     * @Date: 2024/3/26 11:19
     */
    @PostMapping({"/queryWorkSchemeSetModelCode"})
    @Operation(summary = "移动端加工方案设置-款号条件模糊查询")
    public RestResult<List<ModelGetVo>> queryWorkSchemeSetModelCode(@RequestBody @Valid ModelWorkSchemeAppQueryVo queryVo) {
        return RestResult.success(modelWorkSchemeService.queryWorkSchemeSetModelCode(queryVo));
    }


    /**
     * @Description: 移动端加工方案设置-布种查询
     * @Author: sxm
     * @Date: 2024/3/26 11:19
     */
    @PostMapping({"/queryWorkSchemeSetPartCode"})
    @Operation(summary = "移动端加工方案设置-布种条件查询")
    public RestResult<JSONArray> queryWorkSchemeSetPartCode(@RequestBody @Valid ModelWorkSchemeAppQueryVo queryVo) {
        return RestResult.success(modelWorkSchemeService.queryWorkSchemeSetPartCode(queryVo));
    }

    /**
     * @Description: 移动端加工方案设置-裁片条件查询
     * @Author: sxm
     * @Date: 2024/3/26 11:19
     */
    @PostMapping({"/queryWorkSchemeSetPartName"})
    @Operation(summary = "移动端加工方案设置-裁片条件查询")
    public RestResult<List<ModelPartGetVo>> queryWorkSchemeSetPartName(@RequestBody @Valid ModelWorkSchemeAppQueryVo queryVo) {
        return RestResult.success(modelWorkSchemeService.queryWorkSchemeSetPartName(queryVo));
    }


    /**
     * @Description: 移动端加工方案设置工段查询
     * @Author: sxm
     * @Date: 2024/3/26 11:19
     */
    @PostMapping({"/queryWorkSchemeSetWorkShop"})
    @Operation(summary = "移动端加工方案设置-工段查询")
    public RestResult<List<DataWorkshopViewDto>> queryWorkSchemeWorkShopByParams(@RequestBody @Valid ModelWorkSchemeAppQueryVo queryVo) {
        return RestResult.success(modelWorkSchemeService.queryWorkSchemeWorkShopByParams(queryVo));
    }

    /**
     * @Description: 移动端加工方案设置-列表查询
     * @Author: sxm
     * @Date: 2024/3/26 11:19
     */
    @PostMapping({"/queryWorkSchemeAllocationByParams"})
    @Operation(summary = "移动端加工方案设置-列表查询")
    public RestResult<List<ModelPartGetVo>> queryWorkSchemeAllocationByParams(@RequestBody @Valid ModelWorkSchemeAppQueryVo queryVo) {
        if (StrUtil.isBlank(queryVo.getModelId())) {
            return RestResult.success(null);
        }
        return RestResult.success(modelWorkSchemeService.queryWorkSchemeAllocationByParams(queryVo));
    }


    /**
     * @Description: 移动端加工方案设置
     * @Author: sxm
     * @Date: 2024/3/26 11:19
     */
    @PostMapping({"/updateWorkSchemeAllocation"})
    @Operation(summary = "移动端加工方案设置")
    public RestResult<String> updateWorkSchemeAllocation(@RequestBody @Valid ModelWorkshopAllocationModifyVo modifyVo) {
        return RestResult.success(modelWorkSchemeService.updateWorkSchemeAllocation(modifyVo));
    }


    /**
     * @Description: 移动端加工方案-裁片工序定义查询(jjq:将款式工序分析阶段中的工序加载体现)
     * @Author: sxm
     * @Date: 2024/5/22 16:05
     */
    @PostMapping({"/queryWorkSchemeAnalysisProcessList"})
    @Operation(summary = "移动端加工方案-裁片工序定义查询")
    public RestResult<List<ModelAnalysisProcessGetVo>> queryWorkSchemeAnalysisProcessList(@RequestBody @Valid ModelWorkSchemeAppQueryVo queryVo) {
        return RestResult.success(modelWorkSchemeService.queryWorkSchemeAnalysisProcessList(queryVo));
    }

    /**
     * @Description: 移动端加工方案-裁片工序定义查询(jjq:将款式工序分析阶段中的工序加载体现)
     * @Author: sxm
     * @Date: 2024/5/22 16:05
     */
    @PostMapping({"/updateWorkSchemeAnalysisProcess"})
    @Operation(summary = "移动端加工方案-裁片工序定义选择工段提交")
    public RestResult<String> updateWorkSchemeAnalysisProcess(@RequestBody @Valid ModelAnalysisProcessModifyVo modifyVo) {
        Boolean bool = modelWorkSchemeService.updateWorkSchemeAnalysisProcess(modifyVo);
        return bool ? RestResult.success("更新成功") : RestResult.success("更新失败");
    }

    /**
     * @Description: 移动端加工方案查询-工段查询
     * @Author: sxm
     * @Date: 2024/3/26 11:19
     */
    @PostMapping({"/querySchemeModelCode"})
    @Operation(summary = "移动端加工方案查询-款号条件模糊查询")
    public RestResult<List<ModelWorkSchemeGetVo>> querySchemeModelCode(@RequestBody @Valid ModelWorkSchemeAppQueryVo queryVo) {
        return RestResult.success(modelWorkSchemeService.querySchemeModelCode(queryVo));
    }


    /**
     * @Description: 移动端加工方案查询-工段查询
     * @Author: sxm
     * @Date: 2024/3/26 11:19
     */
    @PostMapping({"/querySchemeWorkshop"})
    @Operation(summary = "移动端加工方案查询-工段条件查询")
    public RestResult<List<DataWorkshopViewDto>> querySchemeWorkshop(@RequestBody @Valid ModelWorkSchemeAppQueryVo queryVo) {
        log.info("OutModelWorkSchemeController#querySchemeWorkshop,请求参数信息为:{}", JSON.toJSON(queryVo));
        return RestResult.success(modelWorkSchemeService.querySchemeWorkshop(queryVo));
    }


    /**
     * @Description: 移动端加工方案查询-裁片查询
     * @Author: sxm
     * @Date: 2024/3/26 11:19
     */
    @PostMapping({"/querySchemePartName"})
    @Operation(summary = "移动端加工方案查询-裁片条件查询")
    public RestResult<List<ModelPartGetVo>> querySchemePartName(@RequestBody @Valid ModelWorkSchemeAppQueryVo queryVo) {
        log.info("OutModelWorkSchemeController#querySchemePartName,请求参数信息为:{}", JSON.toJSON(queryVo));
        List<ModelPartGetVo> PartList = modelWorkSchemeService.querySchemePartName(queryVo);
        return RestResult.success(PartList);
    }


    /**
     * @Description: 移动端加工方案查询-裁片查询
     * @Author: sxm
     * @Date: 2024/3/26 11:19
     */
    @PostMapping("/querySchemePart")
    @Operation(summary = "移动端加工方案查询-列表查询")
    public RestResult<List<ModelWorkshopCourseGetVo>> querySchemePart(@RequestBody @Valid ModelWorkSchemeAppQueryVo queryVo) {
        log.info("OutModelWorkSchemeController#querySchemePart,请求参数信息为:{}", JSON.toJSON(queryVo));
        if (StrUtil.isBlank(queryVo.getModelId())) {
            throw new ServiceException("款主键不能为空");
        }
        if (StrUtil.isBlank(queryVo.getWorkshopId()) && StrUtil.isBlank(queryVo.getModelPartId())) {
            throw new ServiceException("工段主键与裁片主键不能同时为空");
        }
        List<ModelWorkshopCourseViewDto> modelWorkshopCourseViewDtos = modelWorkSchemeService.querySchemePart(queryVo);
        return RestResult.success(ModelWorkshopCourseMapper.INSTANCE.viewDtoList2Vo(modelWorkshopCourseViewDtos));
    }
}
