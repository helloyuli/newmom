package com.cnatii.mom.third.thirdparty.sap.model;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

/**
 * @className: SapResponseBase
 * @description: Sap 响应数据
 * @author: zhuangwj
 * @date: 2021/7/13
 **/
@Data
public class SapResponseBase {
    @JSONField(name = "RSP_TRACE_ID")
    private String rspTraceId ;
    @JSONField(name = "RSP_REQ_TRACEID")
    private String rspReqTraceId ;
    @JSONField(name = "RSP_SEND_TIME")
    private String rspSendTime ;
    @JSONField(name = "RSP_SRC_SYS")
    private String rspSrcSys ;
    @JSONField(name = "RSP_TAR_SYS")
    private String rspTarSys ;
    @JSONField(name = "RSP_SERVICE_NAME")
    private String rspServiceName ;
    @JSONField(name = "RSP_SYSEVRI")
    private String rspSysEvri ;
}
