package com.cnatii.mom.common.crop.dto.add;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 单件流DTO
 * </p>
 *
 * @author fyname
 * @since 2023-10-17
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class OnePieceFlowAddDto implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 租户id
     */
    private String tenantId;

    /**
     * 裁剪包次打印主键
     */
    private String instructFormPrintId;

    /**
     * 单件流编号
     */
    private String code;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改人名称
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

}
