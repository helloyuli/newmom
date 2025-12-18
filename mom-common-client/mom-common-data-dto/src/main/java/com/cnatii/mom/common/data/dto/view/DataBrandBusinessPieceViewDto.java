package com.cnatii.mom.common.data.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 业务板块品牌关联表DTO
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DataBrandBusinessPieceViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 业务板块品牌关联表主键
     */
    private String id;

    /**
     * 业务板块主键
     */
    private String businessPieceId;

    /**
     * 业务板块主键
     */
    private String brandId;

}
