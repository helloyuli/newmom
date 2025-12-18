package com.cnatii.mom.report.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.report.dto.query.ReceiveLogQueryDto;
import com.cnatii.mom.common.report.dto.view.ReceiveLogViewDto;
import com.cnatii.mom.report.entity.ReceiveLog;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 领裁日志 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-29
 */
public interface ReceiveLogBiz extends IService<ReceiveLog> {
    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ReceiveLog }>
     */
    List<ReceiveLog> queryList(ReceiveLogQueryDto queryDto);

    /**
     * 分页查询
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link ReceiveLogViewDto }>
     */
    PageInfo<ReceiveLogViewDto> queryPage(ReceiveLogQueryDto queryDto);

    /**
     * 查询领裁数量
     *
     * @param queryDto 查询dto
     * @return {@link Integer }
     */
    Integer queryReceiveCount(ReceiveLogQueryDto queryDto);


    /**
     * 通过货号查询领裁数量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ReceiveLogViewDto }>
     */
    List<ReceiveLogViewDto> queryReceiveCountByArticleNo(ReceiveLogQueryDto queryDto);

    /**
     * 查询没有报工的货号
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ReceiveLogViewDto }>
     */
    List<ReceiveLogViewDto> queryNoReportArticleNo(ReceiveLogQueryDto queryDto);


    /**
     * 按日查询总和
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ReceiveLog }>
     */
    List<ReceiveLog> querySumByDay(ReceiveLogQueryDto queryDto);

    /**
     * 通过尺码查询对应总和
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ReceiveLog }>
     */
    List<ReceiveLog> querySumBySize(ReceiveLogQueryDto queryDto);
}
