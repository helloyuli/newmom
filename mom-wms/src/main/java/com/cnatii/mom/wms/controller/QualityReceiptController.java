package com.cnatii.mom.wms.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.http.TotalVO;
import com.cnatii.mom.common.enums.wms.BtnStatus;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.wms.biz.QualityReceiptBiz;
import com.cnatii.mom.common.wms.dto.add.QualityReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.QualityReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.QualityReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.QualityReceiptViewDto;
import com.cnatii.mom.wms.entity.QualityReceipt;
import com.cnatii.mom.wms.mapper.DeliveryReceiptMapper;
import com.cnatii.mom.wms.mapper.PageMapper;
import com.cnatii.mom.wms.mapper.QualityReceiptMapper;
import com.cnatii.mom.wms.service.QualityReceiptService;
import com.cnatii.mom.wms.vo.input.QualityReceiptPostVo;
import com.cnatii.mom.wms.vo.input.QualityReceiptPutVo;
import com.cnatii.mom.wms.vo.output.DeliveryReceiptGetVo;
import com.cnatii.mom.wms.vo.output.QualityReceiptGetVo;
import com.cnatii.mom.wms.vo.output.QualityReceiptNumberGetVo;
import com.cnatii.mom.wms.vo.query.DeliveryReceiptQueryVo;
import com.cnatii.mom.wms.vo.query.QualityReceiptNumberVo;
import com.cnatii.mom.wms.vo.query.QualityReceiptQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import cn.hutool.core.collection.CollUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * WMS检验单 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-04-12
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/quality-receipt")
@Tag(name = "WMS检验单")
public class QualityReceiptController {

    private final QualityReceiptBiz biz;

    private final QualityReceiptService service;

    @Autowired(required = false)
    public QualityReceiptController(QualityReceiptBiz biz, QualityReceiptService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成WMS检验单
     *
     * @param postQualityReceiptVo 生成WMS检验单vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增WMS检验单")
    public RestResult<String> add(@RequestBody @Valid QualityReceiptPostVo postQualityReceiptVo) {

        // 1、新增处理
        QualityReceiptAddDto addDto = QualityReceiptMapper.INSTANCE.postVo2Dto(postQualityReceiptVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新WMS检验单
     *
     * @param putQualityReceiptVo 更新WMS检验单vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新WMS检验单")
    public RestResult<String> update(@RequestBody @Valid QualityReceiptPutVo putQualityReceiptVo) {

        // 1、更新处理
        QualityReceiptModifyDto modifyDto = QualityReceiptMapper.INSTANCE.putVo2Dto(putQualityReceiptVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除WMS检验单
     *
     * @param id WMS检验单Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除WMS检验单")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = service.delete(id, LoginHelper.getUserId());

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询WMS检验单列表
     *
     * @param queryQualityReceiptVo 查询WMS检验单vo
     * @return WMS检验单列表
     */
    @PostMapping("/appearancePage")
    @Operation(summary = "根据条件分页查询WMS检验单列表")
    public RestResult<List<QualityReceiptGetVo>> appearancePage(@RequestBody @Valid QualityReceiptQueryVo queryQualityReceiptVo) {

        //1、信息转换处理
        QualityReceiptQueryDto queryQualityReceiptDto = QualityReceiptMapper.INSTANCE.queryVo2Dto(queryQualityReceiptVo);

        //2、查询处理
        PageInfo<QualityReceiptViewDto> pageInfo = service.queryQualityReceiptPage(queryQualityReceiptDto);

        List<QualityReceiptGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            for (QualityReceiptViewDto qualityReceiptViewDto : pageInfo.getList()) {
                if (qualityReceiptViewDto.getAppearanceQualityStatus() != null) {
                    if (qualityReceiptViewDto.getAppearanceQualityStatus() == true) {
                        qualityReceiptViewDto.setBtnsStatus(BtnStatus.NO_AVAILABLE_STATUS.getCode());
                    } else if (qualityReceiptViewDto.getAppearanceQualityStatus() == false) {
                        qualityReceiptViewDto.setBtnsStatus(BtnStatus.AVAILABLE_STATUS.getCode());
                    }
                }
            }
            getVoList = QualityReceiptMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        // 3.返回查询数据
        return RestResult.success(getVoList, page, getDeliverySum(getVoList));
    }

    /**
     * 分页查询WMS理化检验单列表
     *
     * @param queryQualityReceiptVo 查询WMS理化检验单vo
     * @return WMS检验单列表
     */
    @PostMapping("/chemicalPage")
    @Operation(summary = "根据条件分页查询WMS理化检验单列表")
    public RestResult<List<QualityReceiptGetVo>> chemicalPage(@RequestBody @Valid QualityReceiptQueryVo queryQualityReceiptVo) {

        //1、信息转换处理
        QualityReceiptQueryDto queryQualityReceiptDto = QualityReceiptMapper.INSTANCE.queryVo2Dto(queryQualityReceiptVo);

        //2、查询处理
        PageInfo<QualityReceiptViewDto> pageInfo = service.queryQualityReceiptPage(queryQualityReceiptDto);

        List<QualityReceiptGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            for (QualityReceiptViewDto qualityReceiptViewDto : pageInfo.getList()) {
                if (qualityReceiptViewDto.getChemicalQualityStatus() != null){

                    if (qualityReceiptViewDto.getChemicalQualityStatus() == true){
                        qualityReceiptViewDto.setBtnsStatus(BtnStatus.NO_AVAILABLE_STATUS.getCode());
                    }else if(qualityReceiptViewDto.getChemicalQualityStatus() == false) {
                        qualityReceiptViewDto.setBtnsStatus(BtnStatus.AVAILABLE_STATUS.getCode());
                    }
                }

            }
            getVoList = QualityReceiptMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);

        // 3.返回查询数据
        return RestResult.success(getVoList, page, getDeliverySum(getVoList));
    }


    /**
     * 获取交货金额
     *
     * @param getVoList 获取vo列表
     * @return {@link List }<{@link TotalVO }>
     * @author lifuhao
     * @date 2024/06/11 19:47:49
     */
    public List<TotalVO> getDeliverySum(List<QualityReceiptGetVo> getVoList) {
        BigDecimal deliverySum = getVoList.stream()
                .filter(QualityReceiptGetVo -> QualityReceiptGetVo.getDeliverySum() != null)
                .map(QualityReceiptGetVo -> QualityReceiptGetVo.getDeliverySum())
                .reduce(BigDecimal::add)
                .orElse(BigDecimal.ZERO);
        List<TotalVO> totalList = new ArrayList<>(1);
        totalList.add(TotalVO.builder().title("收货数量合计").number(String.valueOf(deliverySum)).build());
        return totalList;
    }


    /**
     * 查询WMS检验单列表（不分页）
     *
     * @param queryQualityReceiptVo 查询WMS检验单vo
     * @return WMS检验单列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询WMS检验单列表")
    public RestResult<List<QualityReceiptGetVo>> queryList(@RequestBody @Valid QualityReceiptQueryVo queryQualityReceiptVo) {

        //1、信息转换处理
        QualityReceiptQueryDto queryQualityReceiptDto = QualityReceiptMapper.INSTANCE.queryVo2Dto(queryQualityReceiptVo);

        //2、查询处理
        List<QualityReceiptViewDto> viewDtoList = service.queryList(queryQualityReceiptDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<QualityReceiptGetVo> getVoList = QualityReceiptMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询WMS检验单详情
     *
     * @param id WMS检验单ID
     * @return WMS检验单信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据WMS检验单ID查询WMS检验单详情")
    public RestResult<QualityReceiptGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        QualityReceipt viewQualityReceiptDto = biz.queryById(id);
        if (viewQualityReceiptDto == null) {
            return RestResult.success(null);
        }

        QualityReceiptGetVo getQualityReceiptVo = QualityReceiptMapper.INSTANCE.entity2Vo(viewQualityReceiptDto);
        return RestResult.success(getQualityReceiptVo);
    }


    /**
     * 导出WMS外观检验单数据
     *
     * @param param 查询vo
     * @return 导出WMS外观检验单数据
     */
    @PostMapping("/appearanceExport")
    @Operation(summary = "导出外观检验单详情数据")
    public void export(@RequestBody @Valid QualityReceiptQueryVo param, HttpServletResponse response) {
        service.appearanceExport(QualityReceiptMapper.INSTANCE.queryVo2Dto(param), response);
    }

    /**
     * 导出WMS理化检验单数据
     *
     * @param param 查询vo
     * @return 导出WMS理化检验单数据
     */
    @PostMapping("/chemicalExport")
    @Operation(summary = "导出理化检验单详情数据")
    public void chemicalExport(@RequestBody @Valid QualityReceiptQueryVo param, HttpServletResponse response) {
        service.chemicalExport(QualityReceiptMapper.INSTANCE.queryVo2Dto(param), response);
    }


    /**
     * 外观检验单确认检验按钮接口
     */
    @PostMapping("/appearanceConfirmCheck")
    @Operation(summary = "外观检验确认检验")
    public RestResult<String> appearanceConfirmCheck(@RequestBody @Valid QualityReceiptPutVo putQualityReceiptVo) {
        // 1、更新处理
        QualityReceiptModifyDto modifyDto = QualityReceiptMapper.INSTANCE.putVo2Dto(putQualityReceiptVo);
        return service.appearanceConfirmCheck(modifyDto) ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }

    /**
     * 检验单确认检验按钮接口
     */
    @PostMapping("/chemicalConfirmCheck")
    @Operation(summary = "理化检验确认检验")
    public RestResult<String> chemicalConfirmCheck(@RequestBody @Valid QualityReceiptPutVo putQualityReceiptVo) {
        // 1、更新处理
        QualityReceiptModifyDto modifyDto = QualityReceiptMapper.INSTANCE.putVo2Dto(putQualityReceiptVo);
        return service.chemicalConfirmCheck(modifyDto) ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }

    /**
     * 外观检验单取消检验按钮接口
     */
    @DeleteMapping("/appearanceCancelCheck/{id}")
    @Operation(summary = "外观取消检验")
    public RestResult<String> appearanceCancelCheck(@PathVariable String id) {
        //1、取消检验处理
        return service.appearanceCancelCheck(id) ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }

    /**
     * 理化检验单取消检验按钮接口
     */
    @DeleteMapping("/chemicalCancelCheck/{id}")
    @Operation(summary = "理化取消检验")
    public RestResult<String> chemicalCancelCheck(@PathVariable String id) {
        //1、取消检验处理
        return service.chemicalCancelCheck(id) ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }

    /**
     * 质检联动 计算损耗接口
     */
    @PostMapping("/calculateLosses")
    @Operation(summary = "计算损耗接口")
    public  RestResult<QualityReceiptNumberGetVo> calculateLosses(@RequestBody @Valid QualityReceiptNumberVo qualityReceiptNumberVo) {
        QualityReceiptNumberGetVo qualityReceiptNumberGetVo = service.calculateLosses(qualityReceiptNumberVo);
        return RestResult.success(qualityReceiptNumberGetVo);
    }

}
