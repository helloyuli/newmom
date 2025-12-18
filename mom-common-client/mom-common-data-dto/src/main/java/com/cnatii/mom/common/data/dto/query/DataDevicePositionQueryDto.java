package com.cnatii.mom.common.data.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 设备位置表DTO
 * </p>
 *
 * @author csy
 * @since 2023-10-07
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DataDevicePositionQueryDto extends CommonQueryDto implements Serializable {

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
     * 设备位置主键
     */
    private String id;

    /**
     * 设备位置主键列表
     */
    private List<String> idList;

    /**
     * 位置编号
     */
    private String posCode;
    /**
     * 精准匹配
     */
    private String eqPosCode;

    /**
     * 位置名称
     */
    private String posName;
    /**
     * 精准匹配
     */
    private String eqPosName;

    /**
     * 所属区域code
     */
    private String posRegionCode;

    /**
     * 所属区域name
     */
    private String posRegion;
    /**
     * 精准匹配
     */
    private String eqPosRegion;

    /**
     * 位置负责人
     */
    private String posCurator;
    /**
     * 精准匹配
     */
    private String eqPosCurator;

    /**
     * 负责人电话
     */
    private String curatorPhone;
    /**
     * 精准匹配
     */
    private String eqCuratorPhone;

    /**
     * 启用状态(0:禁用|1:启用)
     */
    private Boolean posStatus;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
