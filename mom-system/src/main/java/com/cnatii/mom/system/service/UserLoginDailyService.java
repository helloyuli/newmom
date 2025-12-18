package com.cnatii.mom.system.service;

import com.cnatii.mom.common.system.dto.add.SystemWorkAddDto;
import com.cnatii.mom.common.system.dto.query.UserLoginDailyQueryDto;
import com.cnatii.mom.system.vo.output.UserLoginSummaryGetVo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2024-12-20
 */
public interface UserLoginDailyService {
    /**
     * 初始化
     */
    void init(SystemWorkAddDto addDto);

    /**
     * 查询汇总数据
     */
    List<UserLoginSummaryGetVo> querySummary(UserLoginDailyQueryDto queryUserLoginDailyVo);

    /**
     * 导入excel
     *
     * @param file 文件
     */
    void importExcel(MultipartFile file);

    /**
     * 导出输出
     *
     * @param param
     * @param response
     */
    void exportData(UserLoginDailyQueryDto param, HttpServletResponse response);

    /**
     * 导出汇总数据
     *
     * @param param
     * @param response
     */
    void exportSummaryData(UserLoginDailyQueryDto param, HttpServletResponse response);
}
