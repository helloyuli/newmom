package com.cnatii.mom.common.third.dto.dingtalk;

import com.taobao.api.TaobaoResponse;
import com.taobao.api.internal.mapping.ApiField;
import lombok.Data;

/**
 * 钉钉消息通知公共返回对象
 *
 * @author WangY
 * @date 2024/06/25
 */
@Data
public class DingTalkResp{

    /**
     * 错误码。0代表成功。
     */
    private String errCode;

    /**
     * 错误信息
     */
    private String errMsg;

    /**
     * 任务id
     */
    private String taskId;


    public boolean isSuccess() {
        return (this.errCode == null || this.errCode.isEmpty() || "0".equals(this.errCode));
    }
}
