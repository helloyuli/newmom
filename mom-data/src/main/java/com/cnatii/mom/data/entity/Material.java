package com.cnatii.mom.data.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 物料档案
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class Material extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 物料档案主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 物料代码
     */
    private String code;
    /**
     * escm编码
     * */
    private String escmCode;

    /**
     * 材料SAP编号
     */
    private String sapCode;

    /**
     * 物料名称
     */
    private String name;

    /**
     * 物料描述
     */
    private String materialDescribe;

    /**
     * 物料组
     */
    private String materialGroupNo;
    /**
     * 物料组名称
     */
    private String materialGroupNm;

    /**
     * 材料关联商品编码
     */
    private String commodityCode;

    /**
     * 计量单位
     */
    private String unit;

    /**
     * 大类
     */
    private String bigCategory;

    /**
     * 中类
     */
    private String midCategory;

    /**
     * 小类
     */
    private String smallCategory;

    /**
     * 旧物料代码
     */
    private String oldMaterialCode;

    /**
     * 颜色
     */
    private String color;

    /**
     * 品牌
     */
    private String brand;

    /**
     * 季节
     */
    private String season;

    /**
     * 成分
     */
    private String component;

    /**
     * 克重
     */
    private String weight;

    /**
     * 门幅
     */
    private String width;

    /**
     * 功能性描述
     */
    private String functionDescribe;

    /**
     * 整理描述
     */
    private String arrangeDescribe;

    /**
     * 纱织
     */
    private String yarnCount;

    /**
     * 密度
     */
    private String density;

    /**
     * 部位代码
     */
    private String positionCode;

    /**
     * 部位配置范围
     */
    private String bomSite;

    /**
     * 拉链开闭尾
     */
    private String zipperClose;

    /**
     * 拉链型号
     */
    private String zipperModel;

    /**
     * 辅料材质
     */
    private String accessoriesMaterial;

    /**
     * 来源
     */
    private String source;

    /**
     * 规格型号
     */
    private String specsType;

    /**
     * 删除标识
     */
    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;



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
     * 小类名称
     * */
    private String smallCategoryName;

    /**
     * 面辅料分类
     */
    private String materialCategoryId;

    /**
     * 面辅料分类代码
     */
    private String materialCategoryCode;

    /**
     * 面辅料分类名称
     */
    private String materialCategoryName;

    /**
     * 大类代码
     * */
    private String bigCategoryCode;

    /**
     * 中类代码
     * */
    private String midCategoryCode;

    /**
     * 小类代码
     * */
    private String smallCategoryCode;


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
     * 物料类别
     */
    private String attyp;
}
