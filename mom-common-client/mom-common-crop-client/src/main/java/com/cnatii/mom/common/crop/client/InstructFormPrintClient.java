package com.cnatii.mom.common.crop.client;

import com.cnatii.mom.common.crop.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.crop.client.fallback.InstructFormPrintClientFallback;
import com.cnatii.mom.common.crop.dto.add.InstructFormPrintAddDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormPrintQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormPrintViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 裁剪指令单打印记录 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-10-16
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.crop.name}", path = "/remote/instructFormPrint", contextId = "InstructFormPrintClient", fallback = InstructFormPrintClientFallback.class)
public interface InstructFormPrintClient {

    /**
     * 根据条件查询菲票信息
     *
     * @param queryInstructFormPrintDto
     * @return
     */
    @PostMapping("/queryList")
    List<InstructFormPrintViewDto> queryList(@RequestBody InstructFormPrintQueryDto queryInstructFormPrintDto);

    /**
     * 修改 包次的 分包报工状态
     *
     * @param queryInstructFormPrintDto
     * @return
     */
    @PostMapping("/update")
    Boolean updateStatus(@RequestBody InstructFormPrintQueryDto queryInstructFormPrintDto);

    /**
     * 根据菲票ID查询菲票信息
     *
     * @param id 菲票ID
     * @return 菲票信息
     */
    @GetMapping("/queryById/{id}")
    List<InstructFormPrintViewDto> queryById(@PathVariable("id") String id);

    /**
     * 分页查询
     *
     * @param queryInstructFormPrintDto
     * @return
     */
    @PostMapping("/page")
    PageInfo<InstructFormPrintViewDto> queryPage(@RequestBody InstructFormPrintQueryDto queryInstructFormPrintDto);

    /**
     * 通过主键查询对应的菲票
     *
     * @param id 身份证件
     * @return {@link InstructFormPrintViewDto }
     */
    @GetMapping("/queryByPrintId/{id}")
    InstructFormPrintViewDto queryByPrintId(@PathVariable("id") String id);

    @PostMapping("/updateReportStatus")
    Boolean updateReportStatus(@RequestBody List<String> printIdList);

    /**
     * 批量保存
     *
     * @param instructFormPrintList 指示表单打印列表
     */
    @PostMapping("/batchSave")
    Boolean batchSave(@RequestBody List<InstructFormPrintAddDto> instructFormPrintList);

    /**
     * 通过主键查询对应的菲票
     *
     * @param id 本我
     * @return {@link InstructFormPrintViewDto }
     */
    @GetMapping("/queryBySimpleId/{id}")
    InstructFormPrintViewDto queryBySimpleId(@PathVariable("id") String id);

    /**
     * 查询款式任务编号报工编号数据
     * @return
     */
    @PostMapping("/queryRecordBianHao")
    List<InstructFormPrintViewDto> queryRecordBianHaoList(@RequestBody InstructFormPrintQueryDto queryDto);
}
