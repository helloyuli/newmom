package com.cnatii.mom.third.es.entity;

import lombok.Data;
import org.dromara.easyes.annotation.IndexField;
import org.dromara.easyes.annotation.IndexId;
import org.dromara.easyes.annotation.IndexName;
import org.dromara.easyes.annotation.rely.FieldType;
import org.dromara.easyes.annotation.rely.IdType;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 同安吊挂产量明细ES实体（普通POJO，不包含ES注解，供跨模块使用）
 * </p>
 *
 * @author zhuangwj
 * @since 2025-12-11
 */
@Data
@IndexName(value = "ta_hanger_work_detail")
public class TaHangerWorkDetailEs implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * ES中的唯一ID，使用nid作为ID
     */
    @IndexId(type = IdType.CUSTOMIZE)
    private String id;

    /**
     * 圣瑞斯系统主键ID
     */
    @IndexField(value = "nid")
    private Long nid;

    /**
     * 日期
     */
    @IndexField(value = "dDate", fieldType = FieldType.DATE)
    private String dDate;

    /**
     * 开始时间
     */
    @IndexField(value = "beginTime", fieldType = FieldType.DATE)
    private String beginTime;

    /**
     * 结束时间
     */
    @IndexField(value = "endTime", fieldType = FieldType.DATE)
    private String endTime;

    /**
     * 时间计数
     */
    @IndexField(value = "timeCount")
    private Double timeCount;

    /**
     * 标准标志
     */
    @IndexField(value = "standFlag")
    private Integer standFlag;

    /**
     * 制单号
     */
    @IndexField(value = "moNo")
    private String moNo;
    /**
     * 款号
     */
    @IndexField(value = "styleNo")
    private String styleNo;

    /**
     * 颜色名称
     */
    @IndexField(value = "colorName")
    private String colorName;

    /**
     * 尺码名称
     */
    @IndexField(value = "sizeName")
    private String sizeName;

    /**
     * 颜色编号
     */
    @IndexField(value = "colorNo")
    private String colorNo;

    /**
     * SAM值
     */
    @IndexField(value = "sam")
    private Double sam;

    /**
     * 价格
     */
    @IndexField(value = "price")
    private Double price;

    /**
     * 站位ID（圣瑞斯系统）
     */
    @IndexField(value = "stationId")
    private Integer stationId;

    /**
     * 吊卡号
     */
    @IndexField(value = "rackCard")
    private Long rackCard;

    /**
     * 部件
     */
    @IndexField(value = "proPart")
    private String proPart;

    /**
     * 车间
     */
    @IndexField(value = "workShop")
    private String workShop;

    /**
     * 产线
     */
    @IndexField(value = "workLine")
    private String workLine;

    /**
     * 员工工号
     */
    @IndexField(value = "empId")
    private String empId;
    /**
     * 员工姓名
     */
    @IndexField(value = "empName")
    private String empName;

    /**
     * 数量
     */
    @IndexField(value = "qty")
    private Integer qty;

    /**
     * 顺序
     */
    @IndexField(value = "insOrder")
    private Integer insOrder;

    /**
     * 是否合并
     */
    @IndexField(value = "isMerge")
    private Boolean isMerge;

    /**
     * 序列版本
     */
    @IndexField(value = "seqVersion")
    private String seqVersion;

    /**
     * 序列代码
     */
    @IndexField(value = "seqCode")
    private String seqCode;

    /**
     * 序列名称
     */
    @IndexField(value = "seqName")
    private String seqName;

    /**
     * 序列号
     */
    @IndexField(value = "seqNo")
    private Integer seqNo;

    /**
     * 卡号
     */
    @IndexField(value = "cardNo")
    private String cardNo;

    /**
     * 床号
     */
    @IndexField(value = "bedNo")
    private String bedNo;

    /**
     * 组号
     */
    @IndexField(value = "groupNo")
    private String groupNo;

    /**
     * 同步时间
     */
    @IndexField(value = "syncTime")
    private LocalDateTime syncTime;

    /**
     * 租户ID
     */
    @IndexField(value = "tenantId")
    private String tenantId;


    /**
     * 当日统计时间(仅到小时)
     */
    @IndexField(value = "dayTime", fieldType = FieldType.INTEGER)
    private Integer dayTime;
}

