package com.cnatii.mom.hanger.vo.query;

import java.io.Serializable;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "检验平板启动暂停初始查询接口VO")
public class StationStopQuerystatusVo implements Serializable{
	
    private static final long serialVersionUID = 1L;

    @Schema(description = "设备号")
    @NotBlank(message = "设备号不可为空")
    private String deviceId;

}
