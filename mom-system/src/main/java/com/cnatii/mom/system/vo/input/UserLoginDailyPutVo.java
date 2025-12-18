package com.cnatii.mom.system.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * VO
 * </p>
 *
 * @author zhuangwj
 * @since 2024-12-16
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新VO")
public class UserLoginDailyPutVo implements Serializable {

    private static final long serialVersionUID = 1L;
    private String id;
    @Schema(description = "使用天数")
    private Integer usageDays;
}
