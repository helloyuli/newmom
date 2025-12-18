package com.cnatii.mom.report.service;

import com.alibaba.fastjson2.JSONArray;
import com.cnatii.mom.common.report.dto.view.DailyAssetVolumeViewDto;
import com.cnatii.mom.report.vo.query.FinanceReportQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

/**
 * 财务报告-服务接口
 *
 * @author WangY
 * @date 2024/09/12
 */
public interface FinanceReportService {


    /**
     * 每日资产量报表
     *
     * @param queryVo 查询vo
     * @return {@link JSONArray }
     */
    PageInfo<DailyAssetVolumeViewDto> dailyAssetVolumeReport(FinanceReportQueryVo queryVo);


    /**
     * 导出每日资产量报告
     *
     * @param queryVo  查询vo
     * @param response 响应
     */
    void exportDailyAssetVolumeReport(FinanceReportQueryVo queryVo, HttpServletResponse response);


    /**
     * 车间生产报表
     *
     * @param queryVo 查询vo
     * @return {@link JSONArray }
     */
    JSONArray workshopProductionReport(FinanceReportQueryVo queryVo);


    /**
     * 导出车间生产报表
     *
     * @param queryVo  查询vo
     * @param response 响应
     */
    void exportWorkshopProductionReport(FinanceReportQueryVo queryVo, HttpServletResponse response);

    /**
     *  通过excel导入考勤
     *
     * @param file 文件
     */
    Boolean importAttend(MultipartFile file);

    /**
     *  更新考勤
     *
     * @param queryVo 查询vo
     * @return {@link Boolean }
     */
    Boolean updateAttend(FinanceReportQueryVo queryVo);

    /**
     *  获取每日资产量报表(一级页面)
     *
     * @param queryVo 查询vo
     * @return {@link PageInfo }<{@link DailyAssetVolumeViewDto }>
     */
    PageInfo<DailyAssetVolumeViewDto> topDailyAssetVolumeReport(FinanceReportQueryVo queryVo);

    /**
     *  导出每日资产量报表(一级页面)
     *
     * @param queryVo 查询vo
     * @param response 响应
     */
    void exportTopDailyAsset(FinanceReportQueryVo queryVo, HttpServletResponse response);
}
