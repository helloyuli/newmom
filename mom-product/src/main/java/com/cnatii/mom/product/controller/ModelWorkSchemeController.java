package com.cnatii.mom.product.controller;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import com.alibaba.fastjson.JSON;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.view.DataWorkshopViewDto;
import com.cnatii.mom.common.entity.vo.DynamicTableTitleVo;
import com.cnatii.mom.common.enums.product.WorkSchemeStatusEnum;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.product.dto.add.ModelWorkSchemeAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelWorkSchemeModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelWorkSchemeQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelWorkSchemeViewDto;
import com.cnatii.mom.common.product.dto.view.ModelWorkshopCourseViewDto;
import com.cnatii.mom.product.biz.ModelWorkSchemeBiz;
import com.cnatii.mom.product.mapper.ModelWorkSchemeMapper;
import com.cnatii.mom.product.mapper.ModelWorkshopCourseMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.service.ModelWorkSchemeService;
import com.cnatii.mom.product.vo.input.ModelAnalysisProcessModifyVo;
import com.cnatii.mom.product.vo.input.ModelWorkSchemePostVo;
import com.cnatii.mom.product.vo.input.ModelWorkSchemePutVo;
import com.cnatii.mom.product.vo.input.ModelWorkshopAllocationModifyVo;
import com.cnatii.mom.product.vo.output.*;
import com.cnatii.mom.product.vo.query.ModelWorkSchemeAppQueryVo;
import com.cnatii.mom.product.vo.query.ModelWorkSchemeQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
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
@RequestMapping("/model-work-scheme")
@Tag(name = "加工方案")
public class ModelWorkSchemeController {

    @Resource
    private ModelWorkSchemeBiz biz;
    @Resource
    private ModelWorkSchemeService modelWorkSchemeService;

    /**
     * @param putVo 更新加工方案主信息
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新加工方案主信息")
    public RestResult<String> update(@RequestBody @Valid ModelWorkSchemePutVo putVo) {

        // 1、更新处理
        ModelWorkSchemeModifyDto schemeModifyDto = ModelWorkSchemeMapper.INSTANCE.putVo2Dto(putVo);

        Boolean updateFlg = biz.update(schemeModifyDto);


        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    /**
     * 分页查询款式-加工方案列表
     *
     * @param queryModelWorkSchemeVo 查询款式-加工方案vo
     * @return 款式-加工方案列表
     */
    @PostMapping("/page")
    @Operation(summary = "0.3.4 加工方案列表 -根据条件分页查询款式-加工方案列表")
    public RestResult<List<ModelWorkSchemeGetVo>> queryPage(@RequestBody @Valid ModelWorkSchemeQueryVo queryModelWorkSchemeVo) {

        //1、信息转换处理
        ModelWorkSchemeQueryDto queryModelWorkSchemeDto = ModelWorkSchemeMapper.INSTANCE.queryVo2Dto(queryModelWorkSchemeVo);

        //2、校验租户

        PageInfo<ModelWorkSchemeViewDto> pageInfo = modelWorkSchemeService.queryModelWorkSchemePage(queryModelWorkSchemeDto);
        //3、查询处理
//        PageInfo<ModelWorkSchemeViewDto> pageInfo = biz.queryModelWorkSchemePage(queryModelWorkSchemeDto);

        List<ModelWorkSchemeGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ModelWorkSchemeMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
            getVoList.forEach(f -> {

                f.setStatusName(WorkSchemeStatusEnum.getNameByCode(f.getStatus()));

            });
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }



    /**
     * 查询款式-加工方案详情
     *
     * @param id 加工方案ID
     * @return 加工方案信息
     */
    @GetMapping("/queryNewWorkSchemeById/{id}")
    @Operation(summary = "0.3.4 --> 裁片流转新-id-查询加工方案详情-")
    public RestResult<ModelWorkSchemeGetVo> queryNewWorkSchemeById(@PathVariable String id) {

        ModelWorkSchemeViewDto modelWorkSchemeViewDto = modelWorkSchemeService.queryNewWorkSchemeById(id);

        ModelWorkSchemeGetVo modelWorkSchemeGetVo = ModelWorkSchemeMapper.INSTANCE.viewDto2Vo(modelWorkSchemeViewDto);

        return RestResult.success(modelWorkSchemeGetVo);
    }


    /**
     * 查询款式-加工方案标题
     *
     * @param id 加工方案ID
     * @return 加工方案信息
     */
    @GetMapping("/queryWorkSchemeTitleById/{id}")
    @Operation(summary = "加工方案的表格标题---报表用")
    public RestResult<DynamicTableTitleVo> queryWorkSchemeTitleById(@PathVariable String id) {

        DynamicTableTitleVo modelWorkSchemeViewDto = modelWorkSchemeService.queryWorkSchemeTitleById(id);
        return RestResult.success(modelWorkSchemeViewDto);
    }






    /**
     * 删除款式-加工方案
     *
     * @param id 款式-加工方案Id
     * @return 删除结果
     */
    @DeleteMapping("/deleteWorkScheme/{id}")
    @Operation(summary = "0.3.4也用 --> 新-删除款式-加工方案")
    public RestResult<String> deleteWorkScheme(@PathVariable String id) {

        Boolean deleteFlg = modelWorkSchemeService.deleteWorkScheme(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 生成款式-加工方案   0.3.4 需求接口
     *
     * @param postVo 保存加工方案请求参数
     * @return 新增结果
     */
    @PostMapping("/saveWorkSchemeAllocation")
    @Operation(summary = "0.3.4-生成-加工方案(裁片任务流向分配)")
    @RepeatSubmit
    public RestResult<String> saveWorkSchemeAllocation(@RequestBody ModelWorkSchemePostVo postVo) {

        // 1、新增处理
        ModelWorkSchemeAddDto schemeAddDto = ModelWorkSchemeMapper.INSTANCE.postVo2Dto(postVo);

        if (ObjectUtil.isEmpty(postVo.getWorkshopCourseAllocationObject())) {
            throw new ServiceException("流向任务分配为空数据");
        }
        schemeAddDto.setWorkshopCourseAllocationObject(postVo.getWorkshopCourseAllocationObject());

        Boolean addFlg = modelWorkSchemeService.saveWorkSchemeAllocation(schemeAddDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 0.3.4-->裁片流转完善 --> 查询列表数据
     *
     * @param queryModelWorkSchemeVo 查询条件
     * @return
     */
    @PostMapping("/queryUserAllocationPage")
    @Operation(summary = "0.3.4-->裁片流转完善 -->查询列表数据")
    public RestResult<List<ModelWorkSchemeGetVo>> queryUserAllocationPage(@RequestBody @Valid ModelWorkSchemeQueryVo queryModelWorkSchemeVo) {

        //1、信息转换处理
        ModelWorkSchemeQueryDto queryModelWorkSchemeDto = ModelWorkSchemeMapper.INSTANCE.queryVo2Dto(queryModelWorkSchemeVo);

        //3、查询处理
        PageInfo<ModelWorkSchemeViewDto> pageInfo = modelWorkSchemeService.queryUserAllocationPage(queryModelWorkSchemeDto);

        List<ModelWorkSchemeGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ModelWorkSchemeMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 0.3.4 ---> 完善裁片流转，只查询自己被分配的流向及标题:
     *
     * @param id 加工方案主表id
     * @return
     */
    @GetMapping("/queryWorkSchemeAllocationByWorkSchemeId/{id}")
    @Operation(summary = "0.3.4-->完善裁片流转，只查询自己被分配的流向及标题")
    public RestResult<Object> queryWorkSchemeAllocationByWorkSchemeId(@PathVariable String id) {



        return RestResult.success(modelWorkSchemeService.queryWorkSchemeAllocationByWorkSchemeId(id));
    }


    /**
     * 完善裁片流向-查询分配审核
     * @param id
     * @return
     */
    @GetMapping("/queryAllocationAuditByWorkSchemeId/{id}")
    @Operation(summary = "完善裁片流向-查询分配审核")
    public RestResult<ObjectNode> queryAllocationAuditByWorkSchemeId(@PathVariable String id) {

        return RestResult.success(modelWorkSchemeService.queryAllocationAuditByWorkSchemeId(id));
    }


    /**
     * 0.3.4 ---> 修改加工方-> 完善被分配裁片流转
     *
     * @param modifyObj
     * @return
     */
    @PostMapping("/modifySaveWorkSchemeAllocation")
    @Operation(summary = "0.3.4-->修改加工方-> 完善被分配裁片流转")
    public RestResult<String> modifySaveWorkSchemeAllocation(@RequestBody Object modifyObj) {


        Boolean aBoolean = modelWorkSchemeService.modifySaveWorkSchemeAllocation(modifyObj);

        return aBoolean ? RestResult.success("保存成功") : RestResult.fail("保存失败");

    }


    @PostMapping("/queryModelBomMaterialCodeByWorkSchemeId")
    @Operation(summary = "0.3.4-->流向查看面辅料信息  {id:数据,type: fabric }")
    public RestResult<Object> queryModelBomMaterialCodeByWorkSchemeId(@RequestBody ObjectNode objectNode) {



        return RestResult.success(modelWorkSchemeService.queryModelBomMaterialCodeByWorkSchemeId(objectNode));
    }


    @PostMapping("exportWorkScheme")
    @Operation(summary = "加工方案流向导出")
    public void exportWorkScheme(@RequestBody ModelWorkSchemeQueryVo queryModelWorkSchemeVo, HttpServletResponse response) {

        //1、信息转换处理
        ModelWorkSchemeQueryDto schemeQueryDto = ModelWorkSchemeMapper.INSTANCE.queryVo2Dto(queryModelWorkSchemeVo);

        //加工方案流向导出
        modelWorkSchemeService.exportWorkScheme(schemeQueryDto, response);
    }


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
        if (StrUtil.isBlank(queryVo.getModelId())) {
            throw new ServiceException("款主键不能为空");
        }
        if (StrUtil.isBlank(queryVo.getWorkshopId()) && StrUtil.isBlank(queryVo.getModelPartId())) {
            throw new ServiceException("工段主键与裁片主键不能同时为空");
        }
        List<ModelWorkshopCourseViewDto> modelWorkshopCourseViewDtos = modelWorkSchemeService.querySchemePart(queryVo);
        return RestResult.success(ModelWorkshopCourseMapper.INSTANCE.viewDtoList2Vo(modelWorkshopCourseViewDtos));
    }


    /**
     * @Description: 加工方案预览裁片流向
     * @Author: sxm
     * @Date: 2024/3/27 13:54
     */
    @GetMapping("/previewWorkScheme/{id}")
    @Operation(summary = "加工方案预览裁片流向")
    public RestResult<ModelWorkSchemeGetVo> previewWorkScheme(@PathVariable String id) {

        ModelWorkSchemeViewDto modelWorkSchemeViewDto = modelWorkSchemeService.previewWorkScheme(id);

        ModelWorkSchemeGetVo modelWorkSchemeGetVo = ModelWorkSchemeMapper.INSTANCE.viewDto2Vo(modelWorkSchemeViewDto);

        return RestResult.success(modelWorkSchemeGetVo);
    }


    @PostMapping("/querywWorkshopCodeList")
    @Operation(summary = "查询款式关联的工段信息")
    public RestResult<Object> querywWorkshopCodeList(@RequestBody @Valid ModelWorkSchemeQueryVo queryVo) {
        ModelWorkSchemeQueryDto schemeQueryDto = ModelWorkSchemeMapper.INSTANCE.queryVo2Dto(queryVo);

        return RestResult.success(modelWorkSchemeService.querywWorkshopCodeList(schemeQueryDto));
    }


    /**
     * 根据条件查询加工方案工段信息
     */
    @PostMapping("/queryByWorkshopCodeList")
    @Operation(summary = "根据条件查询加工方案工段信息")
    public RestResult<Object> queryWorkshopCodeListByCondition(@RequestBody @Valid ModelWorkSchemeQueryVo queryVo) {
        ModelWorkSchemeQueryDto schemeQueryDto = ModelWorkSchemeMapper.INSTANCE.queryVo2Dto(queryVo);

        return RestResult.success(modelWorkSchemeService.queryByWorkshopCodeList(schemeQueryDto));
    }

    /**
     * 复制加工方案
     * @param workSchemePostVo
     * @return
     */
    @RepeatSubmit
    @PostMapping("/copyModelWorkScheme")
    @Operation(summary = "复制加工方案")
    public RestResult<String> copyModelWorkScheme(@RequestBody @Valid ModelWorkSchemePostVo workSchemePostVo){
        modelWorkSchemeService.copyInformation(workSchemePostVo);
        return RestResult.success("复制成功");
    }

    @PostMapping("/checkCopyModelWorkScheme")
    @Operation(summary = "校验复制加工方案")
    public RestResult<String> checkCopyModelWorkScheme(@RequestBody @Valid ModelWorkSchemePostVo workSchemePostVo){
        return RestResult.success(modelWorkSchemeService.checkCopyInformation(workSchemePostVo));
    }


}
