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
import java.time.LocalDateTime;
import java.util.List;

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
public class MaterialQueryVo extends CommonQueryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)", example = "1")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)", example = "20")
    private Integer size;

    @Schema(description = "物料档案主键")
    private String id;

    @Schema(description = "物料档案主键列表")
    private List<String> idList;

    @Schema(description = "物料分类主键")
    private String materialClassifyId;

    @Schema(description = "物料代码")
    private String code;

    @Schema(description = "物料名称")
    private String name;

    @Schema(description = "物料描述")
    private String materialDescribe;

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

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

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

    @Schema(description = "物料分类查询列表")
    private List<String> categoryList;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "物料类别")
    private String attyp;
}
