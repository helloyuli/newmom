package com.cnatii.mom.common.product.dto.add;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 补片管理表DTO
 * </p>
 *
 * @author lfh
 * @since 2024-09-13
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class PatchTypesAddDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 补片类型code
     */
    private String dictCode;

    /**
     * 补片类型name
     */
    private String dictName;

    /**
     * 数值
     */
    private String patchTypeValue;
}
