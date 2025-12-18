package com.cnatii.mom.common.data.dto.query;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 设备操作员表DTO
 * </p>
 *
 * @author hcy
 * @since 2025-05-09
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DevicePersonQueryDto extends CommonQueryDto implements Serializable {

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
     * 设备操作员主键
     */
    private String id;

    /**
     * 设备操作员主键列表
     */
    private List<String> idList;

    /**
     * 设备id
     */
    private String deviceId;

    /**
     * 设备id
     */
    private List<String> deviceIdList;


    /**
     * 人员类型
     */
    private String personType;


    /**
     * 操作人id
     */
    private String userId;


    /**
     * 操作人name
     */
    private String userName;


    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
