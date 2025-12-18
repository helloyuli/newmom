package com.cnatii.mom.third.thirdparty.sap.model;

import com.alibaba.fastjson.annotation.JSONField;
import com.cnatii.mom.common.core.utils.LocalDateTimeUtil;
import com.cnatii.mom.third.thirdparty.sap.SapConfig;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * @className: SapRequestBase
 * @description: Sap 请求参数
 * @author: zhuangwj
 * @date: 2021/7/13
 **/
@Getter
public class SapRequestBase {

    @JSONField(name = "REQ_TRACE_ID")
    private String reqTraceId;
    @JSONField(name = "REQ_SEND_TIME")
    private String reqSendTime;
    @JSONField(name = "REQ_SRC_SYS")
    private String reqSrcSys;
    @JSONField(name = "REQ_TAR_SYS")
    private String reqTarSys;
    @JSONField(name = "REQ_SERVICE_NAME")
    private String reqServiceName;
    @JSONField(name = "REQ_SYN_FLAG")
    private String reqSynFlag;
    @JSONField(name = "REQ_SYSEVRI")
    private String reqSysEvri;


    public static SapRequestBase create(SapConfig config, String serviceName, boolean isMes) {
        SapRequestBase base = new SapRequestBase();
        base.reqTraceId = UUID.randomUUID().toString().replace("-", "");
        base.reqSendTime = LocalDateTimeUtil.formatTime(LocalDateTime.now(), "yyyyMMddHHmmss");
        base.reqSrcSys = config.getReqSrcSys();
        base.reqTarSys = config.getReqTarSys();
        base.reqSysEvri = config.getReqSysEvri();
        base.reqServiceName = serviceName;
        base.reqSynFlag = "0";
        return base;
    }
}
