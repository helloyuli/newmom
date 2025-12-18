package com.cnatii.mom.system.service;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.system.vo.query.LogQueryVo;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * 日志信息服务
 *
 * @author WangY
 * @date 2024/10/09
 */
public interface LogInfoService {


    /**
     * 查询登录日志
     *
     * @param queryVo 查询vo
     * @return {@link Object }
     */
    RestResult<Object> queryLoginLog(LogQueryVo queryVo) throws IOException;


    /**
     * 查询操作日志
     *
     * @param queryVo 查询vo
     * @return {@link Object }
     */
    RestResult<Object> queryOperateLog(LogQueryVo queryVo) throws IOException;

    /**
     * 导出操作日志
     *
     * @param queryVo
     * @param response
     */
    void exportOperateLog(LogQueryVo queryVo, HttpServletResponse response) throws IOException;
}
