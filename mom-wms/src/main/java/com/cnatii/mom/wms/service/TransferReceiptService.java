package com.cnatii.mom.wms.service;

import com.cnatii.mom.common.wms.dto.add.TransferReceiptAddDto;
import com.cnatii.mom.common.wms.dto.query.TransferReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.TransferReceiptViewDto;
import com.cnatii.mom.wms.vo.query.ScanCodeQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;

/**
 * <p>
 * 物料调拨单 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-07-08
 */
public interface TransferReceiptService {

    /**
     * 添加
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/07/08 17:31:00
     */
    Boolean add(TransferReceiptAddDto addDto);

    /**
     * 审核ok
     *
     * @param transferReceiptQueryDto 修改dto
     * @return boolean
     * @author lifuhao
     * @date 2024/07/08 19:33:23
     */
    void auditOk(TransferReceiptQueryDto transferReceiptQueryDto);

    /**
     * 查询调拨单数据 分页
     *
     * @param queryTransferReceiptDto 查询调拨单数据dto
     * @return {@link PageInfo }<{@link TransferReceiptViewDto }>
     * @author lifuhao
     * @date 2024/07/09 17:22:23
     */
    PageInfo<TransferReceiptViewDto> queryTransferReceiptPage(TransferReceiptQueryDto queryTransferReceiptDto);

    /**
     * 导出
     *
     * @param transferReceiptQueryDto 转账收据查询dto
     * @param response                回答
     * @author lifuhao
     * @date 2024/07/09 18:56:48
     */
    void export(TransferReceiptQueryDto transferReceiptQueryDto, HttpServletResponse response);

    /**
     * 手动确认审核正常
     *
     * @param scanCodeQueryVo 扫描码查询vo
     * @return boolean
     * @author lifuhao
     * @date 2024/08/02 09:09:35
     */
    Boolean handConfirmAuditOk(ScanCodeQueryVo scanCodeQueryVo);
}
