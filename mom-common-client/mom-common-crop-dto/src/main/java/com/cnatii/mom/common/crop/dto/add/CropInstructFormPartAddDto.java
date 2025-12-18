package com.cnatii.mom.common.crop.dto.add;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 裁剪指令单DTO
 * </p>
 *
 * @author fyname
 * @since 2023-10-12
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class CropInstructFormPartAddDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 拉布机编码
     */
    private String spreaderId;

    /**
     * 车间编码
     */
    private String workshopId;

    /**
     * 车间
     */
    private String workshopName;

    /**
     * 拉布机名称
     */
    private String spreaderName;

    /**
     * 拉布开始时间
     */
    private LocalDateTime spreaderStartTime;

    /**
     * 拉布结束时间
     */
    private LocalDateTime spreaderEndTime;

    /**
     * 裁剪开始时间
     */
    private LocalDateTime cropStartTime;

    /**
     * 裁剪结束时间
     */
    private LocalDateTime cropEndTime;

    /**
     * 裁剪类型(0常规裁|1补裁)
     */
    private Boolean cropType;

}
