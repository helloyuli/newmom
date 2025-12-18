package com.cnatii.mom.common.data.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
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
 * 物料档案DTO
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DataMaterialQueryDto extends CommonQueryDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    /**
     * 租户号
     */
    private String tenantId;
    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 物料档案主键
     */
    private String id;

    /**
     * 物料档案主键列表
     */
    private List<String> idList;

    /**
     * 物料分类主键
     */
    private String materialClassifyId;
    /**
     * 精准匹配
     */
    private String eqMaterialClassifyId;

    /**
     * 物料代码
     */
    private String code;

    /**
     * 精准匹配
     */
    private String eqCode;

    /**
     * escm代码
     */
    private String escmCode;

    /**
     * 物料代码列表
     * */
    private List<String> codeList;

    /**
     * escm物料代码列表
     * */
    private List<String> escmCodeList;

    /**
     * 物料名称
     */
    private String name;
    /**
     * 精准匹配
     */
    private String eqName;

    /**
     * 物料描述
     */
    private String materialDescribe;
    /**
     * 精准匹配
     */
    private String eqMaterialDescribe;

    /**
     * 计量单位
     */
    private String unit;
    /**
     * 精准匹配
     */
    private String eqUnit;

    /**
     * 面辅料分类
     */
    private String materialCategoryId;

    /**
     * 面辅料分类ID为空
     */
    private Boolean isNoMaterialCategoryId;

    /**
     * 面辅料分类代码
     */
    private String materialCategoryCode;

    /**
     * 面辅料分类名称
     */
    private String materialCategoryName;

    /**
     * 大类
     */
    private String bigCategory;
    /**
     * 精准匹配
     */
    private String eqBigCategory;

    /**
     * 中类
     */
    private String midCategory;
    /**
     * 精准匹配
     */
    private String eqMidCategory;

    /**
     * 小类
     */
    private String smallCategory;
    /**
     * 精准匹配
     */
    private String eqSmallCategory;

    /**
     * 大类代码
     */
    private String bigCategoryCode;
    /**
     * 精准匹配
     */
    private String eqBigCategoryCode;

    /**
     * 中类代码
     * */
    private String midCategoryCode;
    /**
     * 精准匹配
     */
    private String eqMidCategoryCode;

    /**
     * 小类代码
     * */
    private String smallCategoryCode;
    /**
     * 精准匹配
     * */
    private String eqSmallCategoryCode;

    /**
     * 旧物料代码
     */
    private String oldMaterialCode;
    /**
     * 精准匹配
     */
    private String eqOldMateialCode;

    /**
     * 颜色
     */
    private String color;
    /**
     * 精准匹配
     */
    private String eqColor;


    private List<String> colorList;

    /**
     * 品牌
     */
    private String brand;
    /**
     * 精准匹配
     */
    private String eqBrand;

    /**
     * 季节
     */
    private String season;
    /**
     * 精准匹配
     */
    private String eqSeason;

    /**
     * 成分
     */
    private String component;
    /**
     * 精准匹配
     */
    private String eqComponent;

    /**
     * 克重
     */
    private String weight;
    /**
     * 精准匹配
     */
    private String eqWeight;

    /**
     * 门幅
     */
    private String width;
    /**
     * 精准匹配
     */
    private String eqWidth;

    /**
     * 功能性描述
     */
    private String functionDescribe;
    /**
     * 精准匹配
     */
    private String eqFunctionDescribe;

    /**
     * 整理描述
     */
    private String arrangeDescribe;
    /**
     * 精准匹配
     */
    private String eqArrangeDescribe;

    /**
     * 纱织
     */
    private String yarnCount;
    /**
     * 精准匹配
     */
    private String eqYarnCount;

    /**
     * 密度
     */
    private String density;
    /**
     * 精准匹配
     */
    private String eqDensity;

    /**
     * 部位代码
     */
    private String positionCode;
    /**
     * 精准匹配
     */
    private String eqPositionCode;

    /**
     * 部位配置范围
     */
    private String bomSite;
    /**
     * 精准匹配
     */
    private String eqBomSite;

    /**
     * 拉链开闭尾
     */
    private String zipperClose;
    /**
     * 精准匹配
     */
    private String eqZipperClose;

    /**
     * 拉链型号
     */
    private String zipperModel;
    /**
     * 精准匹配
     */
    private String eqZipperModel;

    /**
     * 辅料材质
     */
    private String accessoriesMaterial;
    /**
     * 精准匹配
     */
    private String eqAccessoriesMaterial;


    /**
     * 规格型号
     */
    private String specsType;

    /**
     * 来源
     */
    private String source;
    /**
     * 精准匹配
     */
    private String eqSource;

    /**
     * 创建人
     */
    private String creator;
    /**
     * 精准匹配
     */
    private String eqCreator;

    /**
     * 修改人
     */
    private String updater;
    /**
     * 精准匹配
     */
    private String eqUpdater;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;


    /**
     * 计量单位名称
     * */
    private String unitName;

    /**
     * 大类名称
     * */
    private String bigCategoryName;

    /**
     * 中类名称
     * */
    private String midCategoryName;

    /**
     * 中类名称集合
     * */
    private List<String> midCategoryNameList;

    /**
     * 小类名称
     * */
    private String smallCategoryName;

    /**
     * 品牌名称
     * */
    private String brandName;

    /**
     * 季节名称
     * */
    private String seasonName;

    /**
     * 部位名称
     * */
    private String positionName;

    /**
     * 物料分类查询列表
     * */
    @QueryWrapperConfig(ignore = true)
    private List<String> categoryList;

    /**
     * 物料类别
     */
    private String attyp;
}
