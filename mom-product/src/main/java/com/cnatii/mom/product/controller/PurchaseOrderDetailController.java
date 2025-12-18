package com.cnatii.mom.product.controller;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.query.DataMaterialQueryDto;
import com.cnatii.mom.common.enums.product.DetailStatusEnum;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.product.biz.PurchaseOrderDetailBiz;
import com.cnatii.mom.common.product.dto.add.PurchaseOrderDetailAddDto;
import com.cnatii.mom.common.product.dto.modify.PurchaseOrderDetailModifyDto;
import com.cnatii.mom.common.product.dto.query.PurchaseOrderDetailQueryDto;
import com.cnatii.mom.common.product.dto.view.PurchaseOrderDetailViewDto;
import com.cnatii.mom.product.entity.PurchaseOrderDetail;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.PurchaseOrderDetailMapper;
import com.cnatii.mom.product.service.PurchaseOrderDetailService;
import com.cnatii.mom.product.vo.input.PurchaseOrderDetailPostVo;
import com.cnatii.mom.product.vo.input.PurchaseOrderDetailPutVo;
import com.cnatii.mom.product.vo.output.ModelBomGetVo;
import com.cnatii.mom.product.vo.output.PurchaseOrderDetailFileVo;
import com.cnatii.mom.product.vo.output.PurchaseOrderDetailGetVo;
import com.cnatii.mom.product.vo.output.ThirdEScmAccessoriesGetVo;
import com.cnatii.mom.product.vo.query.PurchaseOrderDetailQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import cn.hutool.core.collection.CollUtil;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * <p>
 * 采购订单明细表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-05-08
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/purchaseOrderDetail")
@Tag(name = "采购订单明细表")
public class PurchaseOrderDetailController {

    @Resource
    private PurchaseOrderDetailBiz biz;

    @Resource
    private PurchaseOrderDetailService purchaseOrderDetailService;


    /**
     * 更新采购订单明细表
     *
     * @param putPurchaseOrderDetailVo 更新采购订单明细表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新采购订单明细表")
    public RestResult<String> update(@RequestBody @Valid PurchaseOrderDetailPutVo putPurchaseOrderDetailVo) {

        // 1、更新处理
        PurchaseOrderDetailModifyDto modifyDto = PurchaseOrderDetailMapper.INSTANCE.putVo2Dto(putPurchaseOrderDetailVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    /**
     * 更新物料详情中的预下单数
     *
     * @param putPurchaseOrderDetailVo 输入采购订单详细信息vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PutMapping("/updateProQuantity")
    @Operation(summary = "更新物料详情中的预下单数")
    public RestResult<String> updateProQuantity(@RequestBody @Valid PurchaseOrderDetailPutVo putPurchaseOrderDetailVo) {
        // 1、更新处理
        PurchaseOrderDetailModifyDto modifyDto = PurchaseOrderDetailMapper.INSTANCE.putVo2Dto(putPurchaseOrderDetailVo);

        Boolean updateFlg = purchaseOrderDetailService.updateProQuantity(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 分页查询采购订单明细表列表
     *
     * @param queryPurchaseOrderDetailVo 查询采购订单明细表vo
     * @return 采购订单明细表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询采购订单明细表列表")
    public RestResult<List<PurchaseOrderDetailGetVo>> queryPage(@RequestBody @Valid PurchaseOrderDetailQueryVo queryPurchaseOrderDetailVo) {

        //1、信息转换处理
        PurchaseOrderDetailQueryDto queryPurchaseOrderDetailDto = PurchaseOrderDetailMapper.INSTANCE.queryVo2Dto(queryPurchaseOrderDetailVo);

        //2、查询处理
        PageInfo<PurchaseOrderDetailViewDto> pageInfo = purchaseOrderDetailService.queryPurchaseOrderDetailPage(queryPurchaseOrderDetailDto);

        List<PurchaseOrderDetailGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = PurchaseOrderDetailMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    /**
     * 根据条件分页查询采购订单页面列表数据
     *
     * @param queryPurchaseOrderDetailVo 查询采购订单明细表vo
     * @return 根据条件分页查询采购订单页面列表数据
     */
    @PostMapping("/OrderPage")
    @Operation(summary = "根据条件分页查询采购订单页面列表数据")
    public RestResult<List<PurchaseOrderDetailGetVo>> queryOrderPage(@RequestBody @Valid PurchaseOrderDetailQueryVo queryPurchaseOrderDetailVo) {

        //1、信息转换处理
        PurchaseOrderDetailQueryDto queryPurchaseOrderDetailDto = PurchaseOrderDetailMapper.INSTANCE.queryVo2Dto(queryPurchaseOrderDetailVo);

        if (queryPurchaseOrderDetailDto.getOrderStatus() == null){
//            queryPurchaseOrderDetailDto.setOrderStatus(DetailStatusEnum.TO_BE_PURCHASED.getCode());
            queryPurchaseOrderDetailDto.setOrderStatusList(Arrays.asList(DetailStatusEnum.TO_BE_PURCHASED.getCode(), DetailStatusEnum.ORDER_PASS.getCode()));
        }
        //2、查询处理
        PageInfo<PurchaseOrderDetailViewDto> pageInfo = purchaseOrderDetailService.queryPurchaseOrderDetailPage(queryPurchaseOrderDetailDto);

        List<PurchaseOrderDetailGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = PurchaseOrderDetailMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询采购订单明细表列表（不分页）
     *
     * @param queryPurchaseOrderDetailVo 查询采购订单明细表vo
     * @return 采购订单明细表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询采购订单明细表列表")
    public RestResult<List<PurchaseOrderDetailGetVo>> queryList(@RequestBody @Valid PurchaseOrderDetailQueryVo queryPurchaseOrderDetailVo) {

        //1、信息转换处理
        PurchaseOrderDetailQueryDto queryPurchaseOrderDetailDto = PurchaseOrderDetailMapper.INSTANCE.queryVo2Dto(queryPurchaseOrderDetailVo);

        //2、查询处理
        List<PurchaseOrderDetailViewDto> viewDtoList = purchaseOrderDetailService.queryList(queryPurchaseOrderDetailDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<PurchaseOrderDetailGetVo> getVoList = PurchaseOrderDetailMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }

    /**
     * 根据条件查询采购订单明细动态列表
     *
     * @param queryDto 查询dto
     * @return {@link RestResult}<{@link JSONArray}>
     */
    @PostMapping("/queryOrderDetailList")
    @Operation(summary = "根据条件查询采购订单明细动态列表")
    public RestResult<JSONArray> queryOrderDetailList(@RequestBody @Valid PurchaseOrderDetailQueryVo queryDto) {
        //1、信息转换处理
        PurchaseOrderDetailQueryDto queryPurchaseOrderDetailDto = PurchaseOrderDetailMapper.INSTANCE.queryVo2Dto(queryDto);

        //2、查询处理
        JSONArray objects = purchaseOrderDetailService.queryOrderDetailList(queryPurchaseOrderDetailDto);

        if (CollUtil.isEmpty(objects)) {
            return RestResult.success(null);
        }
        return RestResult.success(objects);
    }


    /**
     * 根据条件查询采购订单MRP计算列表查询
     *
     * @param queryVo 查询vo
     * @return {@link RestResult}<{@link JSONObject}>
     */
    @PostMapping("/queryMrpDetailList")
    @Operation(summary = "根据条件查询采购订单MRP计算列表查询")
    public RestResult<JSONObject> queryMrpDetailList(@RequestBody @Valid PurchaseOrderDetailQueryVo queryVo) {
        //1、信息转换处理
        PurchaseOrderDetailQueryDto queryPurchaseOrderDetailDto = PurchaseOrderDetailMapper.INSTANCE.queryVo2Dto(queryVo);

        //2、查询处理
        JSONObject objects = purchaseOrderDetailService.queryMrpDetailList(queryPurchaseOrderDetailDto);

        if (objects == null) {
            return RestResult.success(null);
        }
        return RestResult.success(objects);
    }


    /**
     * 查询采购订单明细表详情
     *
     * @param id 采购订单明细表ID
     * @return 采购订单明细表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据采购订单明细表ID查询采购订单明细表详情")
    public RestResult<PurchaseOrderDetailGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        PurchaseOrderDetail viewPurchaseOrderDetailDto = biz.queryById(id);
        if (viewPurchaseOrderDetailDto == null) {
            return RestResult.success(null);
        }

        PurchaseOrderDetailGetVo getPurchaseOrderDetailVo = PurchaseOrderDetailMapper.INSTANCE.entity2Vo(viewPurchaseOrderDetailDto);
        return RestResult.success(getPurchaseOrderDetailVo);
    }

    /**
     * 同步面料
     *
     * @param postVo 后置vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/syncFabric")
    @Operation(summary = "同步面料")
    public RestResult<String> syncFabric(@RequestBody PurchaseOrderDetailPostVo postVo) {

        PurchaseOrderDetailAddDto addDto = PurchaseOrderDetailMapper.INSTANCE.postVo2Dto(postVo);

        Boolean syncFlag = purchaseOrderDetailService.syncFabric(addDto);

        return syncFlag ? RestResult.success("同步成功") : RestResult.fail("同步失败");

    }

    /**
     * 同步面料单价
     *
     * @param postVo 后置vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/syncFabricPrice")
    @Operation(summary = "同步面料单价")
    public RestResult<String> syncFabricPrice(@RequestBody PurchaseOrderDetailPostVo postVo) {

        PurchaseOrderDetailAddDto addDto = PurchaseOrderDetailMapper.INSTANCE.postVo2Dto(postVo);

        Boolean syncFlag = purchaseOrderDetailService.syncFabricPrice(addDto);

        return syncFlag ? RestResult.success("同步成功") : RestResult.fail("同步失败");

    }


    /**
     * 辅料(羽，棉)同步的列表
     *
     * @param postVo 邮政信箱
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/syncAccessoriesList")
    @Operation(summary = "辅料(羽，棉)列表")
    public RestResult<List<ThirdEScmAccessoriesGetVo>> syncAccessoriesList(@RequestBody PurchaseOrderDetailPostVo postVo){
        PurchaseOrderDetailAddDto addDto = PurchaseOrderDetailMapper.INSTANCE.postVo2Dto(postVo);
        List<ThirdEScmAccessoriesGetVo> getVoList = purchaseOrderDetailService.syncAccessoriesList(addDto);
        return RestResult.success(getVoList);
    }

    /**
     * 提交辅料(羽，棉)清单
     *
     * @param postVo 邮政信箱
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/submitAccessoriesList")
    @Operation(summary = "提交辅料(羽，棉)列表")
    public RestResult<String> submitAccessoriesList(@RequestBody PurchaseOrderDetailPostVo postVo){
        purchaseOrderDetailService.submitAccessoriesList(postVo);
        return RestResult.success("添加成功");
    }

    /**
     * 辅料(衬)列表
     *
     * @param postVo 邮政信箱
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/syncBomList")
    @Operation(summary = "辅料(衬)列表")
    public RestResult<List<ModelBomGetVo>> syncBomList(@RequestBody PurchaseOrderDetailPostVo postVo){
        PurchaseOrderDetailAddDto addDto = PurchaseOrderDetailMapper.INSTANCE.postVo2Dto(postVo);
        List<ModelBomGetVo> getVoList = purchaseOrderDetailService.syncBomList(addDto);
        return RestResult.success(getVoList);
    }


    /**
     * 提交辅料(衬)列表
     *
     * @param postVo 邮政信箱
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/submitBomList")
    @Operation(summary = "提交辅料(衬)列表")
    public RestResult<String> submitBomList(@RequestBody PurchaseOrderDetailPostVo postVo){
        purchaseOrderDetailService.submitBomList(postVo);
        return RestResult.success("添加成功");
    }


    /**
     * 材料明细导出excel
     *
     * @param queryVo  查询vo
     * @param response 回答
     */
    @PostMapping("/materialDetailExportExcel")
    @Operation(summary = "材料详情导出表格")
    public void materialDetailExportExcel(@RequestBody PurchaseOrderDetailQueryVo queryVo, HttpServletResponse response) {
        PurchaseOrderDetailQueryDto purchaseOrderDetailQueryDto = PurchaseOrderDetailMapper.INSTANCE.queryVo2Dto(queryVo);
        purchaseOrderDetailService.materialDetailExportExcel(purchaseOrderDetailQueryDto, response);
    }

    /**
     * 发送邮件弹窗文件地址接口
     *
     * @param queryVo id列表
     * @return 更新结果
     */
    @PostMapping("/emailSendingFileUrl")
    @Operation(summary = "发送邮件弹窗文件地址接口")
    public RestResult<PurchaseOrderDetailFileVo> emailSendingFileUrl(@RequestBody PurchaseOrderDetailQueryVo queryVo) {
        //1、获取要发送的邮件文件url
        return RestResult.success(purchaseOrderDetailService.emailSendingFileUrl(queryVo));
    }


    /**
     * 物料明细导入excel
     *
     * @param file 文件
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/materialDetailImportExcel")
    @Operation(summary = "材料详情导入表格")
    public RestResult<String> materialDetailImportExcel(@RequestPart(name = "file") MultipartFile file,
                                                   @RequestParam String[] procurementOrderIdList) {
        PurchaseOrderDetailQueryDto queryDto = new PurchaseOrderDetailQueryDto();
        queryDto.setProcurementOrderIdList(CollUtil.toList(procurementOrderIdList));
        Boolean importExcel = purchaseOrderDetailService.materialDetailImportExcel(file, queryDto);
        return importExcel ? RestResult.success("导入成功") : RestResult.fail("导入失败");
    }


    /**
     * 订单查询导出excel
     *
     * @param queryVo  查询vo
     * @param response 回答
     * @author lifuhao
     * @date 2024/05/18 10:15:59
     */
    @PostMapping("/orderInquiryExportExcel")
    @Operation(summary = "订单详情导出表格")
    public void orderInquiryExportExcel(@RequestBody PurchaseOrderDetailQueryVo queryVo, HttpServletResponse response) {
        PurchaseOrderDetailQueryDto purchaseOrderDetailQueryDto = PurchaseOrderDetailMapper.INSTANCE.queryVo2Dto(queryVo);
        purchaseOrderDetailService.orderInquiryExportExcel(purchaseOrderDetailQueryDto, response);
    }


    /**
     * 采购订单导出excel
     *
     * @param queryVo  查询vo
     * @param response 回答
     * @author lifuhao
     * @date 2024/05/18 14:29:16
     */
    @PostMapping("/purchaseOrderExportExcel")
    @Operation(summary = "采购订单导出表格")
    public void purchaseOrderExportExcel(@RequestBody PurchaseOrderDetailQueryVo queryVo, HttpServletResponse response){
        PurchaseOrderDetailQueryDto purchaseOrderDetailQueryDto = PurchaseOrderDetailMapper.INSTANCE.queryVo2Dto(queryVo);
        purchaseOrderDetailService.purchaseOrderExportExcel(purchaseOrderDetailQueryDto, response);
    }


    /**
     * mrp细节导入excel
     * mrp计算详情页导入料率
     *
     * @param file                   文件
     * @param procurementOrderIdList 采购订单id列表
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/mrpDetailImportExcel")
    @Operation(summary = "mrp计算详情excel导入")
    public RestResult<String> mrpDetailImportExcel(@RequestPart(name = "file") MultipartFile file,
                                              @RequestParam String[] procurementOrderIdList) {
        PurchaseOrderDetailQueryDto queryDto = new PurchaseOrderDetailQueryDto();
        queryDto.setProcurementOrderIdList(CollUtil.newArrayList(procurementOrderIdList));
        Boolean importExcel = purchaseOrderDetailService.mrpDetailImportExcel(file, queryDto);
        return importExcel ? RestResult.success("导入成功") : RestResult.fail("导入失败");
    }

    /**
     * mrp计算详情excel导出
     *
     * @param queryVo  查询vo
     * @param response 回答
     */
    @PostMapping("/mrpDetailExportExcel")
    @Operation(summary = "mrp计算详情excel导出")
    public void mrpDetailExportExcel(@RequestBody PurchaseOrderDetailQueryVo queryVo, HttpServletResponse response) {
        PurchaseOrderDetailQueryDto purchaseOrderDetailQueryDto = PurchaseOrderDetailMapper.INSTANCE.queryVo2Dto(queryVo);
        purchaseOrderDetailService.mrpDetailExportExcel(purchaseOrderDetailQueryDto, response);
    }


    /**
     * 计算mrp
     *
     * @param queryVo 查询vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/computeMrp")
    @Operation(summary = "计算mrp")
    public RestResult<String> computeMrp(@RequestBody PurchaseOrderDetailQueryVo queryVo) {
        PurchaseOrderDetailQueryDto purchaseOrderDetailQueryDto = PurchaseOrderDetailMapper.INSTANCE.queryVo2Dto(queryVo);
        Boolean computeFlag = purchaseOrderDetailService.computeMrp(purchaseOrderDetailQueryDto);
        return computeFlag ? RestResult.success("计算成功") : RestResult.fail("计算失败");
    }


    /**
     * 提交申请
     *
     * @param param 参数
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/submitApply")
    @Operation(summary = "提交申请")
    public RestResult<String> submitApply(@RequestBody String param){
        Boolean submitFlag = purchaseOrderDetailService.submitApply(param);
        return submitFlag ? RestResult.success("提交成功") : RestResult.fail("提交失败");
    }


    /**
     * 损失更新导入
     *
     * @param file                   文件
     * @param procurementOrderIdList 采购订单id列表
     * @return {@link RestResult }<{@link ? }>
     * @author lifuhao
     * @date 2024/08/15 15:23:02
     */
    @PostMapping("/lossUpdateImport")
    @Operation(summary = "损耗更改导入")
    public RestResult<String> lossUpdateImport(@RequestPart(name = "file") MultipartFile file,
                                              @RequestParam String[] procurementOrderIdList) {
        PurchaseOrderDetailQueryDto queryDto = new PurchaseOrderDetailQueryDto();
        queryDto.setProcurementOrderIdList(CollUtil.newArrayList(procurementOrderIdList));
        Boolean importExcel = purchaseOrderDetailService.lossUpdateImport(file, queryDto);
        return importExcel ? RestResult.success("损耗更改导入成功") : RestResult.fail("损耗更改导入失败");
    }



    /**
     * 删除销售订单表
     *
     * @param id 销售订单表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除采购订单明细表")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("PurchaseOrderDetailController#delete,请求参数信息为id:{}", id);
        return purchaseOrderDetailService.delete(id) ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 更新损耗
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link ? }>
     * @author lifuhao
     * @date 2024/08/15 19:11:15
     */
    @PostMapping("/updateLoss")
    @Operation(summary = "更新损耗")
    public RestResult<String> updateLoss(@RequestBody PurchaseOrderDetailQueryVo queryVo) {
        PurchaseOrderDetailQueryDto purchaseOrderDetailQueryDto = PurchaseOrderDetailMapper.INSTANCE.queryVo2Dto(queryVo);
        Boolean updateFlag = purchaseOrderDetailService.updateLoss(purchaseOrderDetailQueryDto);
        return updateFlag ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    /**
     * 采购料率更改
     */
    @PostMapping("/updatePurchaseRate")
    @Operation(summary = "采购料率更改")
    public RestResult<String> updatePurchaseRate(@RequestBody String param) {
        Boolean updateFlag = purchaseOrderDetailService.updatePurchaseRate(param);
        return updateFlag ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 动态表头导入修改料率和损耗
     *
     * @param file                   文件
     * @param procurementOrderIdList 采购订单id列表
     * @return {@link RestResult }<{@link ? }>
     * @author lifuhao
     * @date 2024/08/15 15:23:02
     */
    @PostMapping("/dynamicHeaderImport")
    @Operation(summary = "动态表头导入修改料率和损耗")
    public RestResult<String> dynamicHeaderImport(@RequestPart(name = "file") MultipartFile file,
                                               @RequestParam String[] procurementOrderIdList) {
        PurchaseOrderDetailQueryDto queryDto = new PurchaseOrderDetailQueryDto();
        queryDto.setProcurementOrderIdList(CollUtil.newArrayList(procurementOrderIdList));
        Boolean importExcel = purchaseOrderDetailService.dynamicHeaderImport(file, queryDto);
        return importExcel ? RestResult.success("导入成功") : RestResult.fail("导入成功");
    }


    /**
     * 将采购订单详细信息同步到sap
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link String }>
     * @author lifuhao
     * @date 2025/05/09 17:00:15
     */
    @PostMapping("/syncPurchaseOrderDetailToSap")
    @Operation(summary = "将采购订单同步到sap")
    public RestResult<String> syncPurchaseOrderDetailToSap(@RequestBody PurchaseOrderDetailQueryVo queryVo){
        PurchaseOrderDetailQueryDto purchaseOrderDetailQueryDto = PurchaseOrderDetailMapper.INSTANCE.queryVo2Dto(queryVo);
        return purchaseOrderDetailService.syncPurchaseOrderDetailToSap(purchaseOrderDetailQueryDto);
    }


}
