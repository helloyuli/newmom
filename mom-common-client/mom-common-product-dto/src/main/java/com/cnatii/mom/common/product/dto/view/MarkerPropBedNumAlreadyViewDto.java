package com.cnatii.mom.common.product.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;


/**
 * @author Coke
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class MarkerPropBedNumAlreadyViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 裁剪指令单主表ID
     */
    private String productInstructCropId;

    /**
     * 批次id
     */
    private String batchId;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 唛架配比表主键
     */
    private String propId;

    /**
     * 尺码
     */
    private String measures;

    /**
     * 部位代码
     * */
    private String partCode;

    /**
     * 已排数量
     */
    private Integer measureAmount;
}
