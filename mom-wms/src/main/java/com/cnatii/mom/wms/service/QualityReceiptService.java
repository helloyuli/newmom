package com.cnatii.mom.wms.service;

import com.cnatii.mom.common.wms.dto.modify.QualityReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.QualityReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.QualityReceiptViewDto;
import com.cnatii.mom.wms.entity.QualityReceipt;
import com.cnatii.mom.wms.vo.output.QualityReceiptNumberGetVo;
import com.cnatii.mom.wms.vo.query.QualityReceiptNumberVo;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;

import java.util.List;

/**
 * <p>
 * WMS检验单 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-04-12
 */
public interface QualityReceiptService {

    /**
     * 删除质检单 逻辑删除
     *
     * @param id
     * @param userId
     * @return
     */
    Boolean delete(String id,String userId);

    /**
     * 分页查询质检单数据
     * @param queryQualityReceiptDto
     * @return
     */
    PageInfo<QualityReceiptViewDto> queryQualityReceiptPage(QualityReceiptQueryDto queryQualityReceiptDto);

    /**
     * 导出质检单数据
     * @param queryVo2Dto
     * @param response
     */
    void appearanceExport(QualityReceiptQueryDto queryVo2Dto, HttpServletResponse response);

    /**
     * 确认检验单
     * @param modifyDto
     * @return
     */
    Boolean appearanceConfirmCheck(QualityReceiptModifyDto modifyDto);

    /**
     * 取消检验处理
     * @param id
     * @return
     */
    Boolean appearanceCancelCheck(String id);

    /**
     * 理化检验确认检查
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/06/11 20:07:48
     */
    Boolean chemicalConfirmCheck(QualityReceiptModifyDto modifyDto);


    /**
     * 理化检验取消检查
     *
     * @param id 身份证件
     * @return boolean
     * @author lifuhao
     * @date 2024/06/11 20:18:56
     */
    Boolean chemicalCancelCheck(String id);

    /**
     * 理化检验导出
     *
     * @param qualityReceiptQueryDto 理化检验导出dto
     * @param response               回答
     * @author lifuhao
     * @date 2024/06/11 21:02:56
     */
    void chemicalExport(QualityReceiptQueryDto qualityReceiptQueryDto, HttpServletResponse response);

    /**
     * 计算损耗
     *
     * @param qualityReceiptNumberVo 质量收据编号vo
     * @return {@link String }
     * @author lifuhao
     * @date 2024/07/01 21:53:15
     */
    QualityReceiptNumberGetVo calculateLosses(QualityReceiptNumberVo qualityReceiptNumberVo);

    /**
     * 查询列表
     *
     * @param queryQualityReceiptDto 查询质量收据数据
     * @return {@link List }<{@link QualityReceiptViewDto }>
     * @author lifuhao
     * @date 2024/09/10 16:14:07
     */
    List<QualityReceiptViewDto> queryList(QualityReceiptQueryDto queryQualityReceiptDto);
}
