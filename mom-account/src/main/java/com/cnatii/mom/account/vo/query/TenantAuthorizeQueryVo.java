package com.cnatii.mom.account.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * VO
 * </p>
 *
 * @author zhuangwj
 * @since 2024-10-30
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "VO")
public class TenantAuthorizeQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "用户ID")
    private String userId;

    @Schema(description = "租户ID")
    private String tenantId;
    /**
     * 用户名称
     */
    private String userName;
    /**
     * 用户工号
     */
    private String userWorkNo;
}
