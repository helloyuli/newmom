package com.cnatii.mom.account.vo.output;


import com.cnatii.mom.common.entity.vo.BasicVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;

/**
 * <p>
 * 用户表VO
 * </p>
 *
 * @author liyang
 * @since 2023-09-10
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "用户表VO")
public class UserSimpleVO {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "用户序号")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "工号")
    private String workNo;

    @Schema(description = "姓名")
    private String name;
}
