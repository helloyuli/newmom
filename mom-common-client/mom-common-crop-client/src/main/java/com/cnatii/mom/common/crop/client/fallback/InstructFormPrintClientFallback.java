package com.cnatii.mom.common.crop.client.fallback;

import com.cnatii.mom.common.crop.client.InstructFormPrintClient;
import com.cnatii.mom.common.crop.dto.add.InstructFormPrintAddDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormPrintQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormPrintViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 裁剪指令单打印记录
 * </p>
 *
 * @author fyname
 * @since 2023-10-16
 */
@Component
public class InstructFormPrintClientFallback implements InstructFormPrintClient {

    @Override
    public List<InstructFormPrintViewDto> queryList(InstructFormPrintQueryDto queryInstructFormPrintDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public Boolean updateStatus(InstructFormPrintQueryDto queryInstructFormPrintDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public List<InstructFormPrintViewDto> queryById(String id) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public PageInfo<InstructFormPrintViewDto> queryPage(InstructFormPrintQueryDto queryInstructFormPrintDto) {
        throw new RuntimeException("访问接口异常");
    }

    /**
     * 通过主键查询对应的菲票
     *
     * @param id 身份证件
     * @return {@link InstructFormPrintViewDto }
     */
    @Override
    public InstructFormPrintViewDto queryByPrintId(String id) {
        throw new RuntimeException();
    }

    @Override
    public Boolean updateReportStatus(List<String> printIdList) {
        throw new RuntimeException();
    }

    /**
     * 批量保存
     *
     * @param instructFormPrintList 指示表单打印列表
     */
    @Override
    public Boolean batchSave(List<InstructFormPrintAddDto> instructFormPrintList) {
        throw new RuntimeException();
    }

    /**
     * 通过主键查询对应的菲票
     *
     * @param id 本我
     * @return {@link InstructFormPrintViewDto }
     */
    @Override
    public InstructFormPrintViewDto queryBySimpleId(String id) {
        throw new RuntimeException();
    }

    @Override
    public List<InstructFormPrintViewDto> queryRecordBianHaoList(InstructFormPrintQueryDto queryDto) {
        throw new RuntimeException();
    }
}
