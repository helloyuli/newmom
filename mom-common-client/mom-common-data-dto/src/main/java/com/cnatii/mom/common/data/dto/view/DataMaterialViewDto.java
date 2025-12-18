package com.cnatii.mom.common.data.dto.view;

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
public class DataMaterialViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 物料档案主键
     */
    private String id;

//    /**
//     * 物料分类主键
//     */
//    private String materialClassifyId;
//
//    /**
//     * 物料分类name
//     */
//    private String materialClassifyName;

    /**
     * 材料关联商品编码
     */
    private String commodityCode;

    /**
     * 物料代码
     */
    private String code;

    /**
     * 物料名称
     */
    private String name;

    /**
     * escm编码
     * */
    private String escmCode;


    /**
     * 材料SAP编号
     */
    private String sapCode;

    /**
     * 物料描述
     */
    private String materialDescribe;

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
     */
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
     * 规格型号
     */
    private String specsType;

    /**
     * 来源
     */
    private String source;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 创建人名称
     * */
    private String createName;

    /**
     * 修改人名称
     * */
    private String updateName;

    /**
     * 是否可以操作,前端所需字段
     */
    private Boolean needOperation;

    /**
     * 来源名称
     */
    private String sourceName;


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
     * 物料组
     */
    private String materialGroupNo;
    /**
     * 物料组名称
     */
    private String materialGroupNm;

    /**
     * 物料类别
     */
    private String attyp;
}
