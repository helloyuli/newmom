package com.cnatii.mom.common.product.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 唛架配比床次尺码数量表DTO
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class MarkerPropBedNumTableViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 唛架配比床次尺码数量表主键
     */
    private String id;


    /**
     * 款式主键
     */
    private String styleId;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 唛架配比表主键
     */
    private String propId;

    /**
     * 唛架配比床次表主键
     */
    private String propBedId;

    /**
     * 床次
     */
    private Integer bedCode;

    /**
     * 尺码
     */
    private String measures;

    /**
     * 尺码的马克配比
     */
    private Integer sizeMaker;

    /**
     * 层数
     */
    private Integer storey;

    /**
     * 件份(马克配比)
     */
    private Integer marker;

    /**
     * 唛架长
     */
    private BigDecimal markerLength;

    /**
     * 用布量
     */
    private BigDecimal clothUsage;


    /**
     * 部位代码
     * */
    private String partCode;

}
