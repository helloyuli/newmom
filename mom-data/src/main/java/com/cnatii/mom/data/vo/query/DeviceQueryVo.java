package com.cnatii.mom.data.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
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
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "设备信息表VO")
public class DeviceQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "设备编号")
    private String deviceCode;

    @Schema(description = "设备名称")
    private String deviceName;

    @Schema(description = "设备类型ID")
    private String deviceTypeId;

    @Schema(description = "设备类型编码")
    private String deviceTypeCode;

    @Schema(description = "生产厂商")
    private String manufacturer;

    @Schema(description = "供应商")
    private String supplier;

    @Schema(description = "使用状态(0:未使用|1:已使用)")
    private Boolean deviceStatus;

    @Schema(description = "所属生产班组id")
    private String accountDeptId;


    @Schema(description = "所属生产班组name")
    private String accountDeptName;
}
