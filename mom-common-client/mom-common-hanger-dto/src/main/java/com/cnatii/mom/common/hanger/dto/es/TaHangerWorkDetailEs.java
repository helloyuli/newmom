package com.cnatii.mom.common.hanger.dto.es;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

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
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class TaHangerWorkDetailEs implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * ES中的唯一ID，使用nid作为ID
     */
    private String id;

    /**
     * 圣瑞斯系统主键ID
     */
    private Long nid;

    /**
     * 日期
     */
    private String dDate;

    /**
     * 开始时间
     */
    private String beginTime;

    /**
     * 结束时间
     */
    private String endTime;

    /**
     * 时间计数
     */
    private Double timeCount;

    /**
     * 标准标志
     */
    private Integer standFlag;

    /**
     * 制单号
     */
    private String moNo;

    /**
     * 颜色名称
     */
    private String colorName;

    /**
     * 尺码名称
     */
    private String sizeName;

    /**
     * 颜色编号
     */
    private String colorNo;

    /**
     * SAM值
     */
    private Double sam;

    /**
     * 价格
     */
    private Double price;

    /**
     * 站位ID（圣瑞斯系统）
     */
    private Integer stationId;
    /**
     * 站位Code
     * workLine + "-" + stationId
     */
    private String stationCode;
    /**
     * 吊卡号
     */
    private Long rackCard;

    /**
     * 部件
     */
    private String proPart;

    /**
     * 车间
     */
    private String workShop;

    /**
     * 产线
     */
    private String workLine;

    /**
     * 员工ID（圣瑞斯系统）
     */
    private String empId;

    /**
     * 数量
     */
    private Integer qty;

    /**
     * 顺序
     */
    private Integer insOrder;

    /**
     * 是否合并
     */
    private Boolean isMerge;

    /**
     * 序列版本
     */
    private String seqVersion;

    /**
     * 序列代码
     */
    private String seqCode;

    /**
     * 序列名称
     */
    private String seqName;

    /**
     * 序列号
     */
    private Integer seqNo;

    /**
     * 卡号
     */
    private String cardNo;

    /**
     * 床号
     */
    private String bedNo;

    /**
     * 组号
     */
    private String groupNo;

    /**
     * 员工姓名
     */
    private String empName;

    /**
     * 同步时间
     */
    private LocalDateTime syncTime;

    /**
     * 租户ID
     */
    private String tenantId;
}

