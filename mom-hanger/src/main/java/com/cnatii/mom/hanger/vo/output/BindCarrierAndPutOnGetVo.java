package com.cnatii.mom.hanger.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 绑定衣架并上架单件流VO
 * </p>
 *
 * @author csy
 * @since 2023-11-29
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "绑定衣架并上架单件流VO")
public class BindCarrierAndPutOnGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "单件流ID")
    private String id;

    @Schema(description = "当前衣架号")
    private String carrierCode;

    @Schema(description = "mqtt消息类型")
    private String mqttType;
}
