package com.cnatii.mom.hanger.mqtt.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * Mqtt 发送消息VO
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
@Schema(description = "MQTT发送消息VO")
public class MqttPublishVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "消息内容")
    private String val;

    @Schema(description = "消息类型")
    private String st;
}
