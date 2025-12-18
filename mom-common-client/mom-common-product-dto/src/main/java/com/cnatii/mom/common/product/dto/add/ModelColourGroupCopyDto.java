package com.cnatii.mom.common.product.dto.add;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 款式基础信息-BOM表复制VO
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ModelColourGroupCopyDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private String sourceModelId;

    private String targetModelId;

}
