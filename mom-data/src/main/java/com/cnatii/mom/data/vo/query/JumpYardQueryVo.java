package com.cnatii.mom.data.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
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
 * 跳码配置主表VO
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
@Schema(description = "跳码配置主表VO")
public class JumpYardQueryVo extends CommonQueryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "基础数据品牌-主键")
    private List<String> brandIdList;

    @Schema(description = "性别-字典表详情-code")
    private List<String> sexDictionaryDetailCodeList;

    @Schema(description = "上下装-字典表详情-code")
    private List<String> udClothingDictionaryDetailCodeList;

    @Schema(description = "基础尺码类型-字典表id")
    private List<String> baseSizeTypeDictionaryCodeList;

}
