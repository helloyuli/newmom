package com.cnatii.mom.pdm.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 开发订单货号表VO
 * </p>
 *
 * @author hcy
 * @since 2025-06-05
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "开发订单货号表VO")
public class ModelDevelopOrderGroupDeliveryVo implements Serializable {

    private static final long serialVersionUID = 1L;


    @Schema(description = "主键列表")
    private List<String> idList;

    @Schema(description = "库位主键")
    private String localId;

}
