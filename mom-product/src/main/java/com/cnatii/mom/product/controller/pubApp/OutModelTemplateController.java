package com.cnatii.mom.product.controller.pubApp;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.text.CharSequenceUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.product.TemplateStatusEnum;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.product.dto.add.ModelTemplateAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelTemplateBatchAuditDto;
import com.cnatii.mom.common.product.dto.modify.ModelTemplateModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelTemplateQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelTemplateViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.product.biz.ModelTemplateBiz;
import com.cnatii.mom.product.entity.ModelTemplate;
import com.cnatii.mom.product.mapper.ModelTemplateMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.service.ModelTemplateService;
import com.cnatii.mom.product.vo.input.ModelTemplateBatchAuditVo;
import com.cnatii.mom.product.vo.input.ModelTemplatePostVo;
import com.cnatii.mom.product.vo.input.ModelTemplatePutVo;
import com.cnatii.mom.product.vo.output.*;
import com.cnatii.mom.product.vo.query.ModelTemplateLendQueryVo;
import com.cnatii.mom.product.vo.query.ModelTemplateQueryVo;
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
import java.util.Arrays;
import java.util.List;

/**
 * <p>
 * 模板管理主表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/model-template")
@Tag(name = "app-模板管理主表")
public class OutModelTemplateController {

    @Resource
    private ModelTemplateBiz biz;

    @Resource
    private ModelTemplateService service;


    /**
     * 生成模板管理主表
     *
     * @param postModelTemplateVo 生成模板管理主表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增模板管理主表")
    public RestResult<String> add(@RequestBody @Valid ModelTemplatePostVo postModelTemplateVo) {

        // 1、新增处理
        ModelTemplateAddDto addDto = ModelTemplateMapper.INSTANCE.postVo2Dto(postModelTemplateVo);

        String tenantId = LoginHelper.getTenantId();
        if (TenantEnum.TONGAN.getCode().equals(tenantId)) {
            // 2、同安默认数据状态 ：待制版
            addDto.setDataStatus(TemplateStatusEnum.PLATE_TO_BE_MADE.getCode());
        }
        service.create(addDto);

        return RestResult.success("新增成功");
    }


    /**
     * 更新模板管理主表
     *
     * @param putModelTemplateVo 更新模板管理主表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新模板管理主表")
    public RestResult<String> update(@RequestBody @Valid ModelTemplatePutVo putModelTemplateVo) {

        // 1、更新处理
        ModelTemplateModifyDto modifyDto = ModelTemplateMapper.INSTANCE.putVo2Dto(putModelTemplateVo);

        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除模板管理主表
     *
     * @param id 模板管理主表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除模板管理主表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = service.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }

    /**
     * 查询模板管理主表列表（不分页）
     *
     * @param queryModelTemplateVo 查询模板管理主表vo
     * @return 模板管理主表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询模板管理主表列表")
    public RestResult<List<ModelTemplateGetVo>> queryList(@RequestBody @Valid ModelTemplateQueryVo queryModelTemplateVo) {

        //1、信息转换处理
        ModelTemplateQueryDto queryModelTemplateDto = ModelTemplateMapper.INSTANCE.queryVo2Dto(queryModelTemplateVo);

        //2、查询处理
        List<ModelTemplate> viewDtoList = biz.queryList(queryModelTemplateDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ModelTemplateGetVo> getVoList = ModelTemplateMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 按queryVo查询
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link ModelTemplateGetVo }>
     * @author lifuhao
     * @date 2025/05/16 11:17:23
     */
    @PostMapping("/queryModelTemplate")
    @Operation(summary = "根据模板管理主表ID查询模板管理主表详情")
    public RestResult<ModelTemplateGetVo> queryById(@RequestBody ModelTemplateLendQueryVo queryVo) {
        // 1、参数校验
        if (StrUtil.isBlank(queryVo.getId()) || queryVo.getLendType() == null){
            return RestResult.fail("缺少参数！");
        }
        //2、查询处理
        ModelTemplateViewDto viewModelTemplateDto = service.queryById(queryVo.getId());
        if (viewModelTemplateDto == null) {
            return RestResult.success(null);
        }
        Boolean isStockNumber = false;
        if (queryVo.getLendType() == 0){
            isStockNumber = true;
        }

        ModelTemplateGetVo getModelTemplateVo = ModelTemplateMapper.INSTANCE.viewDto2Vo(viewModelTemplateDto);
        for (ModelTemplateDetailGetVo m : getModelTemplateVo.getDetailList()) {
            // 默认数量
            if (isStockNumber){
                m.setLendNumber(m.getStockNumber());
            }else {
                m.setLendNumber(m.getReturnNumber());
            }
        }
        return RestResult.success(getModelTemplateVo);
    }

    @GetMapping("/viewById/{id}")
    @Operation(summary = "根据模板管理主表ID查询模板管理主表详情-模板任务")
    public RestResult<ModelTemplateGetVo> viewById(@PathVariable String id) {
        //1、查询处理
        ModelTemplateViewDto viewModelTemplateDto = service.viewById(id);

        if (viewModelTemplateDto == null) {
            return RestResult.success(null);
        }

        ModelTemplateGetVo getModelTemplateVo = ModelTemplateMapper.INSTANCE.viewDto2Vo(viewModelTemplateDto);
        return RestResult.success(getModelTemplateVo);
    }

    /**
     * 查询领用详情
     *
     * @param queryVo 身份证件
     * @return {@link RestResult }<{@link ModelTemplateGetVo }>
     */
    @PostMapping("/queryLendDetailById")
    @Operation(summary = "查询领用详情")
    public RestResult<List<ModelTemplateLendGetVo>> queryLendDetailById(@RequestBody ModelTemplateLendQueryVo queryVo){
        if (StrUtil.isBlank(queryVo.getTemplateId())) {
            return RestResult.fail("模板主键不能为空");
        }
        if (queryVo.getLendType() == null) {
            return RestResult.fail("领用类型不能为空");
        }
        ModelTemplateViewDto modelTemplateViewDto = service.queryLendDetailById(queryVo.getTemplateId(), queryVo.getLendType());
        if (modelTemplateViewDto == null) {
            return RestResult.success(null);
        }
        ModelTemplateGetVo getModelTemplateVo = ModelTemplateMapper.INSTANCE.viewDto2Vo(modelTemplateViewDto);
        if (CollUtil.isNotEmpty(getModelTemplateVo.getLendList())){
            for (ModelTemplateLendGetVo modelTemplateLendGetVo : getModelTemplateVo.getLendList()) {
                if (CollUtil.isNotEmpty(modelTemplateLendGetVo.getLendDetailList())){
                    List<ModelTemplateLendDetailGetVo> lendDetailList = modelTemplateLendGetVo.getLendDetailList();
                    Long l = lendDetailList.stream().map(ModelTemplateLendDetailGetVo::getLendNumber).reduce(Long::sum).orElse(0L);
                    ModelTemplateLendDetailGetVo m = new ModelTemplateLendDetailGetVo();
                    m.setReceiveTypeName("合计");
                    m.setLendNumber(l);
                    modelTemplateLendGetVo.getLendDetailList().add(m);
                    modelTemplateLendGetVo.setLendNumberCount(l);
                }
            }
        }
        return RestResult.success(getModelTemplateVo.getLendList());
    }

    /**
     * 模板报表
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link ModelTemplateGetVo }>>
     */
    @PostMapping("/queryReportPage")
    @Operation(summary = "模板报表")
    public RestResult<List<ModelTemplateGetVo>> queryReportPage(@RequestBody ModelTemplateQueryVo queryVo){

        //1、信息转换处理
        ModelTemplateQueryDto queryModelTemplateDto = ModelTemplateMapper.INSTANCE.queryVo2Dto(queryVo);

        //2、查询处理
        PageInfo<ModelTemplateViewDto> pageInfo = service.queryReportPage(queryModelTemplateDto);

        List<ModelTemplateGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ModelTemplateMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    /**
     * 导出模板报表
     *
     * @param queryVo  查询vo
     * @param response 响应
     */
    @PostMapping("/exportReportExcel")
    @Operation(summary = "导出模板报表")
    public void exportReportExcel(@RequestBody ModelTemplateQueryVo queryVo, HttpServletResponse response){
        ModelTemplateQueryDto queryDto = ModelTemplateMapper.INSTANCE.queryVo2Dto(queryVo);
        service.exportReportExcel(queryDto, response);
    }

    /**
     * 查询模板数量
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link ModelTemplate }>>
     */
    @Operation(summary = "查询模板数量")
    @PostMapping("/selectJobCount")
    public RestResult<List<ModelTemplateGetVo>> selectJobCount(@RequestBody ModelTemplateQueryVo queryVo){
        ModelTemplateQueryDto queryDto = ModelTemplateMapper.INSTANCE.queryVo2Dto(queryVo);
        List<ModelTemplateViewDto> modelTemplates = service.selectJobCount(queryDto);
        List<ModelTemplateGetVo> modelTemplateGetVos = ModelTemplateMapper.INSTANCE.viewDtoList2Vo(modelTemplates);
        return RestResult.success(modelTemplateGetVos);
    }


    /**
     * 查询模板数量
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link ModelTemplate }>>
     */
    @Operation(summary = "查询模板数量")
    @PostMapping("/selectReceiveCount")
    public RestResult<List<ModelTemplateGetVo>> selectReceiveCount(@RequestBody ModelTemplateQueryVo queryVo){
        List<Integer> countStatus = Arrays.asList(TemplateStatusEnum.COMPLETED.getCode(), TemplateStatusEnum.WAITING_TO_BE_CLAIMED.getCode());
        queryVo.setCountStatusList(countStatus);
        ModelTemplateQueryDto queryDto = ModelTemplateMapper.INSTANCE.queryVo2Dto(queryVo);
        List<ModelTemplateViewDto> modelTemplates = service.selectReceiveCount(queryDto);
        List<ModelTemplateGetVo> modelTemplateGetVos = ModelTemplateMapper.INSTANCE.viewDtoList2Vo(modelTemplates);
        return RestResult.success(modelTemplateGetVos);
    }

    /**
     * 查询制版申请数量
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link ModelTemplate }>>
     */
    @Operation(summary = "查询制版申请数量")
    @PostMapping("/selectPlateApplyCount")
    public RestResult<List<ModelTemplateGetVo>> selectPlateApplyCount(@RequestBody ModelTemplateQueryVo queryVo){
        ModelTemplateQueryDto queryDto = ModelTemplateMapper.INSTANCE.queryVo2Dto(queryVo);
        List<ModelTemplateViewDto> modelTemplates;

        // todo 安踏测试临时调整

        modelTemplates = service.selectTaPlateApplyCount(queryDto);
        List<ModelTemplateGetVo> modelTemplateGetVos = ModelTemplateMapper.INSTANCE.viewDtoList2Vo(modelTemplates);
        return RestResult.success(modelTemplateGetVos);
    }


    /**
     * 查询制版任务数量
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link ModelTemplate }>>
     */
    @Operation(summary = "查询制版任务数量")
    @PostMapping("/selectPlateJobCount")
    public RestResult<List<ModelTemplateGetVo>> selectPlateJobCount(@RequestBody ModelTemplateQueryVo queryVo){
        ModelTemplateQueryDto queryDto = ModelTemplateMapper.INSTANCE.queryVo2Dto(queryVo);
        List<ModelTemplateViewDto> modelTemplates = service.selectPlateJobCount(queryDto);
        List<ModelTemplateGetVo> modelTemplateGetVos = ModelTemplateMapper.INSTANCE.viewDtoList2Vo(modelTemplates);
        return RestResult.success(modelTemplateGetVos);
    }


    /**
     * 分页查询模板管理主表列表
     *
     * @param queryModelTemplateVo 查询模板管理主表vo
     * @return 模板管理主表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询模板管理主表列表")
    public RestResult<List<ModelTemplateGetVo>> queryPage(@RequestBody @Valid ModelTemplateQueryVo queryModelTemplateVo) {
        //1、信息转换处理
        ModelTemplateQueryDto queryModelTemplateDto = ModelTemplateMapper.INSTANCE.queryVo2Dto(queryModelTemplateVo);

        return selectPage(queryModelTemplateDto);
    }

    /**
     * 查询模板管理主表详情
     *
     * @param id 模板管理主表ID
     * @return 模板管理主表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据模板管理主表ID查询模板管理主表详情")
    public RestResult<ModelTemplateGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        ModelTemplateViewDto viewModelTemplateDto = service.queryById(id);
        if (viewModelTemplateDto == null) {
            return RestResult.success(null);
        }

        ModelTemplateGetVo getModelTemplateVo = ModelTemplateMapper.INSTANCE.viewDto2Vo(viewModelTemplateDto);
        return RestResult.success(getModelTemplateVo);
    }

    /**
     * 查询我的申请分页接口
     *
     * @param queryModelTemplateVo 查询模板管理主表vo
     * @return 模板管理主表列表
     */
    @PostMapping("/myPage")
    @Operation(summary = "查询我的申请分页接口")
    public RestResult<List<ModelTemplateGetVo>> queryMyPage(@RequestBody @Valid ModelTemplateQueryVo queryModelTemplateVo) {
        //1、信息转换处理
        ModelTemplateQueryDto queryModelTemplateDto = ModelTemplateMapper.INSTANCE.queryVo2Dto(queryModelTemplateVo);
        queryModelTemplateDto.setCreator(LoginHelper.getUserId());
        return selectPage(queryModelTemplateDto);
    }

    private RestResult<List<ModelTemplateGetVo>> selectPage(ModelTemplateQueryDto queryModelTemplateDto) {
        //2、查询处理
        PageInfo<ModelTemplateViewDto> pageInfo = service.queryModelTemplatePage(queryModelTemplateDto);

        List<ModelTemplateGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ModelTemplateMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    /**
     * 设计/制版完成
     *
     * @param postVo 邮政信箱
     * @return {@link RestResult }<{@link ? }>
     */
    @Operation(summary = "设计/制版完成")
    @PostMapping("/finishDesignerOrPlateMarking")
    @RepeatSubmit
    public RestResult<String> finishDesignerOrPlateMarking(@RequestBody ModelTemplatePostVo postVo){
        ModelTemplateAddDto addDto = ModelTemplateMapper.INSTANCE.postVo2Dto(postVo);
        if (TemplateStatusEnum.TO_BE_DESIGNED.getCode().equals(addDto.getDataStatus())) {
            if (CollUtil.isEmpty(addDto.getDesignerIdList())) {
                addDto.setDesignerIdList(CollUtil.toList(LoginHelper.getUserId()));
            }
        }
        if (TemplateStatusEnum.PLATE_TO_BE_MADE.getCode().equals(addDto.getDataStatus())) {
            if (CollUtil.isEmpty(addDto.getPatternMarkerIdList())) {
                addDto.setPatternMarkerIdList(CollUtil.toList(LoginHelper.getUserId()));
            }
        }
        service.finishDesignerOrPlateMarking(addDto);
        return RestResult.success("操作成功");
    }


    @PostMapping("/taPage")
    @Operation(summary = "同安根据条件分页查询模板管理主表列表")
    public RestResult<List<ModelTemplateTaGetVo>> queryTaPage(@RequestBody @Valid ModelTemplateQueryVo queryModelTemplateVo) {
        //1、信息转换处理
        ModelTemplateQueryDto queryModelTemplateDto = ModelTemplateMapper.INSTANCE.queryVo2Dto(queryModelTemplateVo);

        PageInfo<ModelTemplateViewDto> pageInfo = service.queryTaModelTemplatePage(queryModelTemplateDto);

        List<ModelTemplateTaGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ModelTemplateMapper.INSTANCE.taViewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    @PostMapping("/myAudit")
    @Operation(summary = "查询待我审核的")
    public RestResult<List<ModelTemplateGetVo>> queryMyAudit(@RequestBody @Valid ModelTemplateQueryVo queryModelTemplateVo) {
        //1、信息转换处理
        ModelTemplateQueryDto queryModelTemplateDto = ModelTemplateMapper.INSTANCE.queryVo2Dto(queryModelTemplateVo);
        // 指定当前审核人
        queryModelTemplateDto.setAuditPerson(LoginHelper.getUserId());
        PageInfo<ModelTemplateViewDto> pageInfo = service.queryTaModelTemplatePage(queryModelTemplateDto);

        List<ModelTemplateGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ModelTemplateMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    @PostMapping("/submitAudit")
    @Operation(summary = "提交模板审核", description = "参数仅需传递：ids")
    public RestResult<String> submitAudit(@RequestBody @Valid ModelTemplatePostVo postModelTemplateVo) {
        if (CharSequenceUtil.isBlank(postModelTemplateVo.getId())) {
            throw new ServiceException("模板申请ID为空");
        }
        service.batchSubmitAudit(List.of(postModelTemplateVo.getId()));
        return RestResult.success("提交审核成功");
    }

    @PutMapping("/counterAudit")
    @Operation(summary = "模板审核撤回", description = "参数仅需传递：id")
    public RestResult<String> counterAudit(@RequestBody @Valid ModelTemplatePostVo postVo) {
        service.counterAudit(postVo.getId());
        return RestResult.success("撤回成功");
    }

    @PutMapping("/auditTemplate")
    @Operation(summary = "模板审核")
    public RestResult<String> auditTemplate(@RequestBody @Valid ModelTemplateBatchAuditVo auditVo) {
        ModelTemplateBatchAuditDto batchAuditDto = ModelTemplateMapper.INSTANCE.batchAuditVo2Dto(auditVo);
        service.batchAuditTemplate(batchAuditDto);
        return RestResult.success("审核完成");
    }

}
