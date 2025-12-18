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
public class SunriseResult<T> implements Serializable {
    /**
     * 成功
     */
    public static final int SUCCESS = 0;
    /**
     * 失败
     */
    public static final int FAIL = 2;

    @JsonProperty("Code")
    private String Code;

    @JsonProperty("Message")
    private String Message;

    @JsonProperty("Data")
    private T Data;

    @JsonProperty("Success")
    private Boolean Success;
}
