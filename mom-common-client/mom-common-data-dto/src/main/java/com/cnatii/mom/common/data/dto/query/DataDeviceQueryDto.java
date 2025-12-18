package com.cnatii.mom.common.data.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 设备信息表DTO
 * </p>
 *
 * @author csy
 * @since 2023-10-07
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DataDeviceQueryDto extends CommonQueryDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 设备信息主键
     */
    private String id;

    /**
     * 设备信息主键列表
     */
    private List<String> idList;

    /**
     * 设备编号
     */
    private String deviceCode;


    /**
     * 设备编号
     */
    private List<String> deviceCodeList;
    /**
     * 精准匹配
     */
    private String eqDeviceCode;

    /**
     * 设备名称
     */
    private String deviceName;
    /**
     * 精准匹配
     */
    private String eqDeviceName;

    /**
     * 设备类型ID
     */
    private String deviceTypeId;

    private List<String> deviceTypeIdList;
    /**
     * 精准匹配
     */
    private String eqDeviceTypeId;
    /**
     * 设备类型编码
     */
    @QueryWrapperConfig(ignore = true)
    private String deviceTypeCode;

    /**
     * 使用状态(0:未使用|1:已使用)
     */
    private Boolean deviceStatus;


    /**
     * 来源标志
     */
    private String source;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;


    /**
     * 所属生产班组id
     */
    private String accountDeptId;

    /**
     * 所属生产班组name
     */
    private String accountDeptName;

    /**
     * 菲票文员
     */
    private String ticketPerson;

    /**
     * 生产厂商
     */
    private String manufacturer;

    /**
     * 供应商
     */
    private String supplier;
}
