package com.cnatii.mom.report.service;

import com.cnatii.mom.report.vo.input.YieldAutoCommitLogModifyStateVo;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2024-11-28
 */
public interface YieldAutoCommitLogService {
    /**
     * @param vo
     */
    void modifyStatus(YieldAutoCommitLogModifyStateVo vo);
}
