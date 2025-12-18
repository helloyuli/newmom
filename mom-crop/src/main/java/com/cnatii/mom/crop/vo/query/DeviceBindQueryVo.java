package com.cnatii.mom.crop.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 设备绑定明细表VO
 * </p>
 *
 * @author sxm
 * @since 2023-12-01
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "设备绑定明细表VO")
public class DeviceBindQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "绑定类型1裁剪报；2平板拉布")
    @NotNull(message = "绑定类型不能为空")
    private Integer bindType;

    @Schema(description = "设备编号")
    private String deviceCode;


    @Schema(description = "设备类型编号")
    private String deviceTypeCode;

    @Schema(description = "完成状态")
    private Boolean state;



}
