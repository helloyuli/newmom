package com.cnatii.mom.data.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 设备信息表VO
 * </p>
 *
 * @author csy
 * @since 2023-10-07
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "设备信息表VO")
@AllArgsConstructor
@NoArgsConstructor
public class DeviceGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "设备图片列表")
    private List<String> imgUrlList;

    @Schema(description = "设备信息主键")
    private String id;

    @Schema(description = "设备编号")
    private String deviceCode;

    @Schema(description = "设备名称")
    private String deviceName;

    @Schema(description = "规格型号")
    private String specNo;

    @Schema(description = "设备类型ID")
    private String deviceTypeId;

    @Schema(description = "设备类型name")
    private String deviceTypeName;

    @Schema(description = "生产厂商")
    private String manufacturer;

    @Schema(description = "供应商")
    private String supplier;

    @Schema(description = "使用周期(单位:月)")
    private Integer useCycle;

    @Schema(description = "保养周期(单位:月)")
    private Integer maintainCycle;

    @Schema(description = "下次保养日期")
    private LocalDate nextMaintainDate;

    @Schema(description = "购买日期")
    private LocalDate buyDate;

    @Schema(description = "使用状态(0:未使用|1:已使用)")
    private Boolean deviceStatus;

    @Schema(description = "来源标志")
    private String source;

    @Schema(description = "设备备注")
    private String remarks;

    @Schema(description = "前端所需字段")
    private Boolean needOperation;

    @Schema(description = "来源名称")
    private String sourceName;

    @Schema(description = "设备位置id")
    private String devicePositionId;

    @Schema(description = "设备位置name(位置表code+name)")
    private String devicePositionName;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "所属生产班组id")
    private String accountDeptId;


    @Schema(description = "所属生产班组name")
    private String accountDeptName;

    @Schema(description = "菲票文员")
    private String ticketPerson;

    @Schema(description = "其他通知人员")
    private List<String> otherPersonList;

    @Schema(description = "拉布操作员")
    private List<String> spreaderPersonList;

    @Schema(description = "裁剪操作员")
    private List<String> cropPersonList;

    @Schema(description = "分包操作员")
    private List<String> subPackagePersonList;
}
