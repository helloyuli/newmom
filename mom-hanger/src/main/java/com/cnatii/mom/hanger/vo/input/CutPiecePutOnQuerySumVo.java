package com.cnatii.mom.hanger.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 裁片上架汇总查询VO
 * </p>
 *
 * @author csy
 * @since 2023-10-23
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "裁片上架汇总查询")
public class CutPiecePutOnQuerySumVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "产线ID")
    private String lineId;

    @Schema(description = "设备MAC编号")
    private String deviceExternalCode;
}
