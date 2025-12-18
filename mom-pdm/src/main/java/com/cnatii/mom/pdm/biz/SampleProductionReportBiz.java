package com.cnatii.mom.pdm.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.add.SampleProductionReportAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SampleProductionReportModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SampleProductionReportQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SampleProductionReportViewDto;
import com.cnatii.mom.pdm.entity.SampleProductionReport;
import com.cnatii.mom.pdm.vo.output.SampleProductionReportExportGetVo;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 样衣产量报表表 服务类
 * </p>
 *
 * @author hhm
 * @since 2025-07-09
 */
public interface SampleProductionReportBiz extends IService<SampleProductionReport> {

    /**
     * 新增样衣产量报表表信息
     *
     * @param addSampleProductionReportDto 新增样衣产量报表表信息
     * @return 新增样衣产量报表表信息
     */
    Boolean add(SampleProductionReportAddDto addSampleProductionReportDto);


    /**
     * 批量新增样衣产量报表表信息
     *
     * @param addSampleProductionReportDtoList 批量新增样衣产量报表表信息
     * @return 批量新增样衣产量报表表信息
     */
    Boolean batchAdd(List<SampleProductionReportAddDto> addSampleProductionReportDtoList);


    /**
     * 更新样衣产量报表表信息
     *
     * @param modifySampleProductionReportDto 更新样衣产量报表表信息
     * @return 更新样衣产量报表表信息
     */
    Boolean update(SampleProductionReportModifyDto modifySampleProductionReportDto);


    /**
     * 删除样衣产量报表表信息
     *
     * @param id 样衣产量报表表Id
     * @return 删除样衣产量报表表信息
     */
    Boolean delete(String id);


    /**
     * 根据样衣产量报表表ID查询样衣产量报表表信息
     *
     * @param id 样衣产量报表表ID
     * @return 根据样衣产量报表表ID查询样衣产量报表表信息
     */
    SampleProductionReport queryById(String id);


    /**
     * 根据条件查询样衣产量报表表 信息
     *
     * @param querySampleProductionReportDto 查询样衣产量报表表dto
     * @return 样衣产量报表表 信息
     */
    SampleProductionReport queryByModel(SampleProductionReportQueryDto querySampleProductionReportDto);


    /**
     * 查询样衣产量报表表列表（不分页）
     *
     * @param querySampleProductionReportDto 查询样衣产量报表表dto
     * @return 样衣产量报表表列表
     */
    List<SampleProductionReport> queryList(SampleProductionReportQueryDto querySampleProductionReportDto);


    /**
     * 分页查询样衣产量报表表列表
     *
     * @param querySampleProductionReportDto 查询样衣产量报表表dto
     * @return 样衣产量报表表列表
     */
    PageInfo<SampleProductionReportViewDto> querySampleProductionReportPage(SampleProductionReportQueryDto querySampleProductionReportDto);

}
