package com.cnatii.mom.report.service;

import com.cnatii.mom.report.vo.output.CropMatingGetVo;
import com.cnatii.mom.report.vo.query.CropMatingInfoQueryVo;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

/**
 * @Description: 裁剪配套报表
 * @Author: sxm
 * @Date: 2024/4/10 14:55
 */
public interface CropMatingInfoService {

    /**
     * @Description: 组装裁剪配套主报表
     * @Author: sxm
     * @Date: 2024/4/10 14:55
     */
    CropMatingGetVo cropMatingPrimaryReport(CropMatingInfoQueryVo vo);

    /**
     * @Description: 裁剪配套子报表
     * @Author: sxm
     * @Date: 2024/4/10 14:55
     */
    CropMatingGetVo cropMatingLesserReport(CropMatingInfoQueryVo vo);

    /**
     * @Description: 裁剪配套裁剪任务卷包明细报表
     * @Author: sxm
     * @Date: 2024/4/10 14:55
     */
    CropMatingGetVo spreaderDetailClothReport(List<String> instructFormIdList);

    /**
     * @Description: 裁剪配套主报表导出
     * @Author: sxm
     * @Date: 2024/4/10 14:55
     */
    void cropMatingPrimaryReportExport(CropMatingInfoQueryVo vo, HttpServletResponse response) throws IOException;
}
