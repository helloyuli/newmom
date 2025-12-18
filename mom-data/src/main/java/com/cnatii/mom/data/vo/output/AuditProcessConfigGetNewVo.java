package com.cnatii.mom.data.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 审核流程配置表VO
 * </p>
 *
 * @author hcy
 * @since 2025-07-15
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "审核流程配置表VO")
public class AuditProcessConfigGetNewVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "随机主键")
    private String key;

    @Schema(description = "流程类型")
    private String processType;

    private String processTypeName;


    @Schema(description = "审核开启(0:否|1:是)")
    private Boolean auditFlag;



    @Schema(description = "审核人员明细表")
    private List<AuditProcessConfigGetVo> AuditProcessConfigList;


}
