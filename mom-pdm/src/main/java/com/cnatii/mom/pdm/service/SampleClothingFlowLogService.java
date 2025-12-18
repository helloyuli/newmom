package com.cnatii.mom.pdm.service;


import com.cnatii.mom.common.pdm.dto.query.SampleClothingFlowLogQueryDto;
import com.cnatii.mom.pdm.vo.output.SampleClothingFlowLogGetVo;
import com.cnatii.mom.pdm.vo.query.SampleClothingFlowLogQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;

/**
 * <p>
 * 样衣流向日志 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-26
 */
public interface SampleClothingFlowLogService {

    /**
     * 根据条件分页查询样衣流向日志列表
     * @param querySampleClothingFlowLogVo
     * @return
     */
    PageInfo<SampleClothingFlowLogGetVo> flowLogPage(SampleClothingFlowLogQueryVo querySampleClothingFlowLogVo);

    /**
     * 样衣流向日志导出
     * @param response
     * @param querySampleClothingFlowLogVo
     */
    void exportXls(HttpServletResponse response,SampleClothingFlowLogQueryVo querySampleClothingFlowLogVo);

    /**
     * 根据样衣编号查询样衣流转日志记录(查看轨迹)
     * @param sampleNo
     * @return
     */
    Object queryBySampleNo(String sampleNo);
}
