package com.cnatii.mom.common.third.dto.escm;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

/**
 * 获取大货成衣进度子节点
 *
 * @author WangY
 * @date 2025/06/29
 */
@Data
public class ThirdEscmJinDuDetailDto {

    @JSONField(name = "EscmId")
    private String EscmId;

    @JSONField(name = "StyleNum")
    private String StyleNum;

    @JSONField(name = "SizeNo")
    private String SizeNo;

    @JSONField(name = "SizeCaption")
    private String SizeCaption;

    @JSONField(name = "KaiCaiNums")
    private int KaiCaiNums;

    @JSONField(name = "BaoZhuangNums")
    private int BaoZhuangNums;

    @JSONField(name = "CheFengNums")
    private int CheFengNums;

    @JSONField(name = "ETime")
    private String ETime;

    @JSONField(name = "Serialno")
    private String Serialno;

}
