package com.cnatii.mom.product.service;


import com.cnatii.mom.common.product.dto.modify.BiweeklyPlanDateModifyDto;
import com.cnatii.mom.product.vo.input.BiweeklyPlanDatePutVo;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.List;

/**
 * <p>
 * 双周计划日期关联表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-01-17
 */
public interface BiweeklyPlanDateService {

    /**
     * 按照双周计划导入
     * @param file
     * @param biweeklyPlanId
     * @return
     */
    String biweePlanImportDate(MultipartFile file, String biweeklyPlanId, String deptId, List<LocalDate> plantTimeList);


    /**
     * 双周计划日期顺延
     * @param productBiweeklyPlanDateId
     * @return
     */
    Boolean datePostpone(String productBiweeklyPlanDateId);

    String updatePlanDate(BiweeklyPlanDateModifyDto dateModifyDto);

    /**
     * 批量修改双周计划日期数据
     * @param dateModifyDto
     * @return
     */
    String batchUpdatePlanDate(BiweeklyPlanDateModifyDto dateModifyDto);

    /**
     * 双周计划明细数据顺延
     *
     * @param datePutVo
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/12/13 16:58:33
     */
    Boolean datePostponeItem(BiweeklyPlanDatePutVo datePutVo);

    void fixHistoryData();

    void fixHistoryData2();
}
