package com.cnatii.mom.pdm.service;

import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.pdm.dto.add.SeamingReportUserSummaryHoursWagesAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SeamingReportUserSummaryHoursWagesModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SeamingReportUserSummaryHoursWagesQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SeamingReportUserSummaryHoursWagesViewDto;
import com.cnatii.mom.pdm.vo.input.SeamingReportUserSummaryHoursWagesBatchPutVo;
import com.cnatii.mom.pdm.vo.query.SeamingReportUserSummaryHoursWagesQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 缝制报工用户特殊工时表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-07-02
 */
public interface SeamingReportUserSummaryHoursWagesService {

    /**
     * 查询用户报工汇总工时绑定数据
     * @param queryDto
     * @return
     */
    List<SeamingReportUserSummaryHoursWagesViewDto> queryListBySummaryId(SeamingReportUserSummaryHoursWagesQueryDto queryDto);

    /**
     * 新增或者修改
     * @param modifyDto
     * @return
     */
    Boolean saveOrUpdate(SeamingReportUserSummaryHoursWagesModifyDto modifyDto);

    /**
     * 批量新增或者修改
     * @param batchPutVo
     * @return
     */
    Boolean batchSaveOrUpdate(@Valid SeamingReportUserSummaryHoursWagesBatchPutVo batchPutVo);

    /**
     * 批量新增或者修改
     * @param modifyListDto
     * @return
     */
    Boolean saveOrUpdateList(List<SeamingReportUserSummaryHoursWagesModifyDto> modifyListDto);

}
