package com.cnatii.mom.third.thirdparty.tahanger;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * 圣瑞斯返回结果
 *
 * @author csy
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class SunriseValidateTokenResult implements Serializable {

    @JsonProperty("LastActivity")
    private String lastActivity;
}
