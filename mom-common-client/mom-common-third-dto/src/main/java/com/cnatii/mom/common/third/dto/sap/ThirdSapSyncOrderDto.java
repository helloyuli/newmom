package com.cnatii.mom.common.third.dto.sap;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.util.List;

/**
 * 销售订单同步SAP返回对象
 *
 * @author WangY
 * @date 2024/06/29
 */
@Data
public class ThirdSapSyncOrderDto {

    /**
     * MES系列号
     * */
    @JSONField(name = "MES_VBELN")
    private String mesVbeln;
    /**
     * MES子表主键（行ID)
     * */
    @JSONField(name = "MES_VBELP")
    private String mesVbelp;
    /**
     * 上传文件ID
     * */
    @JSONField(name = "UPLID")
    private String uplid;
    /**
     * 行号
     * */
    @JSONField(name = "LINEID")
    private String lineid;
    /**
     * 销售和分销凭证号
     * */
    @JSONField(name = "VBELN")
    private String vbeln;
    /**
     * 销售和分销凭证的项目号
     * */
    @JSONField(name = "POSNR")
    private String posnr;
    /**
     * 消息状态-S002成功，S003失败
     * */
    @JSONField(name = "MSG_TYPE")
    private String msgType;
    /**
     * 消息文本
     * */
    @JSONField(name = "MSG_TEXT")
    private String msgText;

    @JSONField(name = "LINE")
    private List<ThirdSapSyncOrderLineDto> lines;

}
