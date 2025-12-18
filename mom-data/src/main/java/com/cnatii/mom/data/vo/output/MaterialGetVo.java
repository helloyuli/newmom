package com.cnatii.mom.data.vo.output;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 物料档案VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "物料档案VO")
@AllArgsConstructor
@NoArgsConstructor
public class MaterialGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "物料档案主键")
    private String id;

    @Schema(description = "物料分类主键")
    private String materialClassifyId;

    @Schema(description = "物料代码")
    private String code;

    @Schema(description = "物料名称")
    private String name;

    @Schema(description = "物料描述")
    private String materialDescribe;

    @Schema(description = "材料关联商品编码")
    private String commodityCode;

    @Schema(description = "计量单位")
    private String unit;

    @Schema(description = "大类")
    private String bigCategory;

    @Schema(description = "中类")
    private String midCategory;

    @Schema(description = "小类")
    private String smallCategory;

    @Schema(description = "面辅料分类")
    private String materialCategoryId;

    @Schema(description = "面辅料分类代码")
    private String materialCategoryCode;

    @Schema(description = "面辅料分类名称")
    private String materialCategoryName;

    @Schema(description = "大类代码")
    private String bigCategoryCode;

    @Schema(description = "中类代码")
    private String midCategoryCode;

    @Schema(description = "小类代码")
    private String smallCategoryCode;

    @Schema(description = "旧物料代码")
    private String oldMaterialCode;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "品牌")
    private String brand;

    @Schema(description = "季节")
    private String season;

    @Schema(description = "成分")
    private String component;

    @Schema(description = "克重")
    private String weight;

    @Schema(description = "门幅")
    private String width;

    @Schema(description = "功能性描述")
    private String functionDescribe;

    @Schema(description = "整理描述")
    private String arrangeDescribe;

    @Schema(description = "纱织")
    private String yarnCount;

    @Schema(description = "密度")
    private String density;

    @Schema(description = "部位代码")
    private String positionCode;

    @Schema(description = "部位配置范围")
    private String bomSite;

    @Schema(description = "拉链开闭尾")
    private String zipperClose;

    @Schema(description = "拉链型号")
    private String zipperModel;

    @Schema(description = "辅料材质")
    private String accessoriesMaterial;

    @Schema(description = "来源")
    private String source;

    @Schema(description = "规格型号")
    private String specsType;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "前端所需字段")
    private Boolean needOperation;

    @Schema(description = "来源名称")
    private String sourceName;

    @Schema(description = "计量单位名称")
    private String unitName;

    @Schema(description = "大类名称")
    private String bigCategoryName;

    @Schema(description = "中类名称")
    private String midCategoryName;

    @Schema(description = "小类名称")
    private String smallCategoryName;

    @Schema(description = "品牌名称")
    private String brandName;

    @Schema(description = "季节名称")
    private String seasonName;

    @Schema(description = "部位名称")
    private String positionName;

    @Schema(description = "物料类别")
    private String attyp;
}
