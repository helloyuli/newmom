package com.cnatii.mom.crop.service;

import com.cnatii.mom.common.crop.dto.add.InstructFormPrintExtractAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFormPrintExtractModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormPrintExtractQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormPrintExtractViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 裁片抽包记录 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-08-13
 */
public interface InstructFormPrintExtractService {

    /**
     * 扫码查询抽包包次数据
     * @param queryDto
     * @return
     */
    List<InstructFormPrintExtractViewDto> queryPrintList(InstructFormPrintExtractQueryDto queryDto);

    /**
     * 分页查询裁片抽包记录列表
     * @param queryDto
     * @return
     */
    PageInfo<InstructFormPrintExtractViewDto> queryInstructFormPrintExtractPage(InstructFormPrintExtractQueryDto queryDto);

    /**
     * 新增裁片抽包记录
     * @param addDto
     * @return
     */
    Boolean add(InstructFormPrintExtractAddDto addDto);
}
