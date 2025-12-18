package com.cnatii.mom.wms.service;

import com.cnatii.mom.common.wms.dto.add.FinishedTransferRecordAddDto;
import com.cnatii.mom.common.wms.dto.modify.FinishedTransferRecordModifyDto;
import com.cnatii.mom.common.wms.dto.query.FinishedTransferRecordQueryDto;
import com.cnatii.mom.common.wms.dto.view.FinishedTransferRecordViewDto;
import com.cnatii.mom.wms.vo.output.PackingAreaReportBHGetVo;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 成品仓调拨记录表 服务类
 * </p>
 *
 * @author zyj
 * @since 2025-09-12
 */
public interface FinishedTransferRecordService {

    /**
     *  查询调拨记录列表
     *
     * @param queryDto 查询参数
     * @return {@link List }<{@link PackingAreaReportBHGetVo }>
     */
    List<PackingAreaReportBHGetVo> queryRecordList(FinishedTransferRecordQueryDto queryDto);
}
