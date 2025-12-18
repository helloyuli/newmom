package com.cnatii.mom.third.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @className: WageRouteInfo
 * @description: 工序档案
 * @author: zhuangwj
 * @date: 2022/03/17
 **/
@Data
@TableName("dbo.tSeqBase")
public class WageRouteInfo {
    /**
     * id
     */
    @TableId(value = "Guid", type = IdType.NONE)
    private String guid;

    /**
     * 车缝标识,0表示不是车缝；1表示是车缝
     */
    @TableField("CmFlag")
    private String CmFlag;

    /**
     * 工序组
     */
    @TableField("SeqGroup")
    private String SeqGroup;

    /**
     * 标准生产用时
     */
    @TableField("SAM")
    private String sAM;

    /**
     * 价格
     */
    @TableField("Price")
    private BigDecimal price;

    /**
     * 工序代码
     */
    @TableField("SeqCode")
    private String seqCode;

    /**
     * 工序名称
     */
    @TableField("SeqName")
    private String seqName;

    /**
     * 工序名称
     */
    @TableField("SeqShortName")
    private String seqShortName;

    /**
     * 工序类别名称
     */
    @TableField("SeqTypeName")
    private String seqTypeName;

    /**
     * 工序类别代码
     */
    @TableField("SeqTypeCode")
    private String seqTypeCode;

    /**
     *
     */
    @TableField("SeqType_Guid")
    private String seqTypeGuid;
    /**
     * 工序级别名称
     */
    @TableField(value = "SeqLevelName")
    private String seqLevelName;
    /**
     * 工序级别代号
     */
    @TableField(value = "SeqLevelCode")
    private String seqLevelCode;
    /**
     * 工序级别名称
     */
    @TableField(value = "SeqLevel_Guid")
    private String seqLevelGuid;
    /**
     * 缝纫技术代码
     */
    @TableField(value = "SewTechCode")
    private String sewTechCode;
    /**
     * 缝纫技术名称
     */
    @TableField(value = "SewTechName")
    private String sewTechName;
    /**
     * 匹配类别名称
     */
    @TableField(value = "MachTypeName")
    private String machTypeName;
    /**
     * 匹配类别代码
     */
    @TableField(value = "MachTypeCode")
    private String machTypeCode;

    /**
     * 插入时间
     */
    @TableField(value = "InsertTime")
    private LocalDateTime insertTime;
    /**
     * 更新时间
     */
    @TableField(value = "EditTime")
    private LocalDateTime editTime;
    /**
     * 同步时间
     */
    @TableField(value = "SyncTime")
    private LocalDateTime syncTime;
}