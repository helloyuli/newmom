package com.cnatii.mom.lower.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 页面组件表VO
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "页面组件表VO")
@AllArgsConstructor
@NoArgsConstructor
public class LowerCodePageComponentGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页面组件表主键")
    private String id;

    @Schema(description = "页面组件名称")
    private String name;

    @Schema(description = "页面组件key值")
    private String componentKey;

    @Schema(description = "说明")
    private String memo;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改时间")
//    @JsonDeserialize(using = CustomLocalDateTimeDeserializer.class)
    private LocalDateTime updateTime;


}
