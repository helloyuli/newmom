package com.cnatii.mom.data.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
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
@Schema(description = "更新跳码配置基础码表VO")
public class JumpYardSizePutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "跳码配置主表ID")
    private String jumpYardId;

    @Schema(description = "度量方法")
    private String measurementMethhod;

    @Schema(description = "部位代码")
    private String partCode;

    @Schema(description = "部位代码说明")
    private String partCodeMemo;

    @Schema(description = "上下装-字典表详情-code")
    private String udClothingDictionaryDetailCode;

    @Schema(description = "跳码基础码 尺码详情list")
    private List<JumpYardSizeDetailPutVo> jumpYardSizeDetailList;

    @Schema(description = "排序号")
    private Integer sortNum;
}
