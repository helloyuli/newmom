package com.cnatii.mom.common.hanger.client.fallback;

import com.cnatii.mom.common.hanger.client.HangerDataClearingClient;
import org.springframework.stereotype.Component;

/**
 * <p>
 * 吊挂垃圾数据清理
 * </p>
 *
 * @author liyang
 * @since 2023-11-29
 */
@Component
public class HangerDataClearingClientFallback implements HangerDataClearingClient {
    /**
     * 删除吊挂衣架流水日志数据
     *
     * @param jobParam
     * @return
     */
    @Override
    public Boolean cleanHangerCarrierLog(String jobParam) {
        return false;
    }

    /**
     * 删除吊挂衣架完成日志数据
     *
     * @param jobParam
     * @return
     */
    @Override
    public Boolean cleanHangerDoneLog(String jobParam) {
        return false;
    }

    /**
     * 删除吊挂衣架单件流水数据
     *
     * @param jobParam
     * @return
     */
    @Override
    public Boolean cleanHangerSingleFlow(String jobParam) {
        return false;
    }
}
