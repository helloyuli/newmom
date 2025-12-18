package com.cnatii.mom.third.thirdparty.tahanger;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 产量明细数据VO
 * </p>
 *
 * @author csy
 * @since 2025-12-08
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class WorkDetailVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @JsonProperty("nid")
    private Long nid;

    /**
     * 日期
     */
    @JsonProperty("dDate")
    private String dDate;

    /**
     * 开始时间
     */
    @JsonProperty("BeginTime")
    private String beginTime;

    /**
     * 结束时间
     */
    @JsonProperty("EndTime")
    private String endTime;

    /**
     * 时间计数
     */
    @JsonProperty("TimeCount")
    private Double timeCount;

    /**
     * 标准标志
     */
    @JsonProperty("StandFlag")
    private Integer standFlag;

    /**
     * 制单号
     */
    @JsonProperty("MONo")
    private String moNo;
    /**
     * 款号
     */
    @JsonProperty("StyleNo")
    private String styleNo;

    /**
     * 颜色名称
     */
    @JsonProperty("ColorName")
    private String colorName;

    /**
     * 尺码名称
     */
    @JsonProperty("SizeName")
    private String sizeName;

    /**
     * 颜色编号
     */
    @JsonProperty("ColorNo")
    private String colorNo;

    /**
     * SAM值
     */
    @JsonProperty("SAM")
    private Double sam;

    /**
     * 价格
     */
    @JsonProperty("Price")
    private Double price;

    /**
     * 站位ID
     */
    @JsonProperty("StationID")
    private Integer stationId;

    /**
     * 吊卡号
     */
    @JsonProperty("RackCard")
    private Long rackCard;

    /**
     * 部件
     */
    @JsonProperty("ProPart")
    private String proPart;

    /**
     * 车间
     */
    @JsonProperty("WorkShop")
    private String workShop;

    /**
     * 产线
     */
    @JsonProperty("WorkLine")
    private String workLine;

    /**
     * 员工工号
     */
    @JsonProperty("EmpID")
    private String empId;
    /**
     * 员工姓名
     */
    @JsonProperty("EmpName")
    private String empName;

    /**
     * 数量
     */
    @JsonProperty("Qty")
    private Integer qty;

    /**
     * 顺序
     */
    @JsonProperty("InsOrder")
    private Integer insOrder;

    /**
     * 是否合并
     */
    @JsonProperty("IsMerge")
    private Boolean isMerge;

    /**
     * 序列版本
     */
    @JsonProperty("SeqVersion")
    private String seqVersion;

    /**
     * 序列代码
     */
    @JsonProperty("SeqCode")
    private String seqCode;

    /**
     * 序列名称
     */
    @JsonProperty("SeqName")
    private String seqName;

    /**
     * 序列号
     */
    @JsonProperty("SeqNo")
    private Integer seqNo;

    /**
     * 卡号
     */
    @JsonProperty("CardNo")
    private String cardNo;

    /**
     * 床号
     */
    @JsonProperty("BedNo")
    private String bedNo;

    /**
     * 组号
     */
    @JsonProperty("GroupNo")
    private String groupNo;
}

