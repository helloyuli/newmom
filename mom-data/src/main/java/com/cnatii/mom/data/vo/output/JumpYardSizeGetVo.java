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
 * 跳码配置基础码表VO
 * </p>
 *
 * @author hucj
 * @since 2025-08-05
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "跳码配置基础码表VO")
public class JumpYardSizeGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "部件主键")
    private String id;

    @Schema(description = "跳码配置主表ID")
    private String jumpYardId;

    @Schema(description = "度量方法")
    private String measurementMethhod;

    @Schema(description = "部位代码")
    private String partCode;

    @Schema(description = "部位代码说明")
    private String partCodeMemo;

    @Schema(description = "排序号")
    private Integer sortNum;

    @Schema(description = "跳码基础码配置详情")
    private List<JumpYardSizeDetailGetVo> jumpYardSizeDetailList;


}
