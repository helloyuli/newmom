package com.cnatii.mom.wms.service;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.view.ShippingOrderDetailsViewDto;
import com.cnatii.mom.common.wms.dto.add.DeliveryReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.DeliveryReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.DeliveryReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.DeliveryReceiptViewDto;
import com.cnatii.mom.wms.entity.DeliveryReceipt;
import com.cnatii.mom.wms.vo.query.DeliveryReceiptQueryVo;
import com.cnatii.mom.wms.vo.query.ScanCodeQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * WMS收货单主表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-04-12
 */
public interface DeliveryReceiptService {

    /**
     *  分页查询收货单
     * @param queryDeliveryReceiptDto
     * @return
     */
    PageInfo<DeliveryReceiptViewDto> queryDeliveryReceiptPage(DeliveryReceiptQueryDto queryDeliveryReceiptDto);

    /**
     * 导出收货单
     * @param queryVo2Dto
     * @param response
     */
    void export(DeliveryReceiptQueryDto queryVo2Dto, HttpServletResponse response);
    /**
     * 收据统计
     *
     * @param queryDeliveryReceiptDto 查询交货收据dto
     * @return {@link PageInfo }<{@link DeliveryReceiptViewDto }>
     * @author lifuhao
     * @date 2024/07/09 10:30:42
     */
    PageInfo<DeliveryReceiptViewDto> receiptStatistics(DeliveryReceiptQueryDto queryDeliveryReceiptDto);

    /**
     * 收货统计导出
     *
     * @param deliveryReceiptQueryDto 收货查询dto
     * @param response                回答
     * @author lifuhao
     * @date 2024/07/09 15:58:59
     */
    void receiptExport(DeliveryReceiptQueryDto deliveryReceiptQueryDto, HttpServletResponse response);

    /**
     * 公共扫描接口
     *
     * @param scanCodeQueryVo 扫描码查询vo
     * @return {@link List }<{@link ShippingOrderDetailsViewDto }>
     * @author lifuhao
     * @date 2024/07/25 20:53:53
     */
    List<ShippingOrderDetailsViewDto> publicScanningInterface(ScanCodeQueryVo scanCodeQueryVo);

    /**
     * 根据条件获取发货单栈板管理信息
     *
     * @param queryDeliveryReceiptDto 查询收货数据
     * @return {@link PageInfo }<{@link DeliveryReceiptViewDto }>
     * @author lifuhao
     * @date 2024/12/18 10:27:18
     */
    PageInfo<DeliveryReceiptViewDto> queryListDeliveryPallet(DeliveryReceiptQueryDto queryDeliveryReceiptDto);

    List<ObjectNode> queryPalletDetail(DeliveryReceiptQueryDto queryDeliveryReceiptDto);

    /**
     * 根据发货单id查询缸号集合信息
     *
     * @param queryDeliveryReceiptDto 查询收货数据
     * @return {@link List }<{@link String }>
     * @author lifuhao
     * @date 2024/12/18 16:41:02
     */
    List<ObjectNode> queryDeliveryDyelotList(DeliveryReceiptQueryVo queryDeliveryReceiptDto);









    /**
     *  收货单通过excel批量导入
     * @param file 文件
     * @return
     */
    RestResult<String> importExcel(MultipartFile file);

    /**
     * 删除收货单 逻辑删除
     *
     * @param id
     * @param userId
     * @return
     */
    Boolean delete(String id,String userId);



    /**
     * 收货单确认 生成入库单信息
     *
     * @param modifyDto@return
     */
    Boolean confirmReceipt(DeliveryReceiptModifyDto modifyDto);


    /**
     * 收货单取消接口 逻辑删除已经生成的入库单 并将收货单状态改为取消
     *
     * @param id
     * @param userId
     * @return
     */
    Boolean cancelBtn(String id,String userId);


    /**
     * 批处理更新
     *
     * @param deliveryReceipts 交货收据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/06/07 10:46:44
     */
    Boolean batchUpdate(List<DeliveryReceipt> deliveryReceipts);

    /**
     * 批量确认收货
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/07/03 20:23:45
     */
    Boolean batchConfirmReceipt(DeliveryReceiptModifyDto modifyDto);


    /**
     * 批量添加
     *
     * @param deliveryReceiptAddDtos 交货收据添加数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/07/22 14:21:29
     */
    Boolean batchAdd(List<DeliveryReceiptAddDto> deliveryReceiptAddDtos);

    /**
     * 手持批量确认收货
     *
     * @param modifyDtoList 修改数据列表
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/08/29 10:26:18
     */
    Boolean handBatchConfirmReceipt(List<DeliveryReceiptModifyDto> modifyDtoList);

    /**
     * 手持批量确认收货二次提示信息接口
     *
     * @param modifyDtoList 修改数据列表
     * @return {@link RestResult }<{@link ObjectNode }>
     * @author lifuhao
     * @date 2024/11/14 10:48:32
     */
    RestResult<ObjectNode> handSecondaryConfirmation(List<DeliveryReceiptModifyDto> modifyDtoList);

    /**
     * 新增或编辑栈板分配信息
     *
     * @param objectNodes 对象节点
     * @return {@link List }<{@link ObjectNode }>
     * @author lifuhao
     * @date 2024/12/18 16:59:27
     */
    Boolean addorUpdatePallet(List<ObjectNode> objectNodes);
}
