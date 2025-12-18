package com.cnatii.mom.crop.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 裁片超市
 * </p>
 *
 * @author csy
 * @since 2023-10-26
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class Supermarket extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 裁片车ID
     */
    private String carId;

    /**
     * 裁片车编号
     */
    private String carCode;

    /**
     * 裁片车类型
     */
    private String carType;

    /**
     * 区域ID
     */
    private String regId;

    /**
     * 区域名称
     */
    private String regName;

    /**
     * 库位ID
     */
    private String locationId;

    /**
     * 库位名称
     */
    private String locationName;

    /**
     * 发货方向(班组ID)
     */
    private String deptId;

    /**
     * 部门名称
     */
    private String deptName;

    /**
     * 部门编码
     */
    private String deptCode;

    /**
     * 部门层级代码
     */
    private String wholeCode;

    /**
     * 部门层级名称
     */
    private String wholeName;

    /**
     * 款式部位主键
     */
    private String modelPartId;

    /**
     * 款式部位编码
     */
    private String modelPartCode;

    /**
     * 款式部位名称
     */
    private String modelPartName;

    /**
     * 小包码
     */
    private String instructFormPrintId;

//    /**
//     * 大包码
//     */
//    private String instructFormPrintMaxId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 尺码
     */
    private String measures;

    /**
     * 尺码排序
     */
    private String measuresSort;

    /**
     * 颜色
     */
    private String color;

    /**
     * 裁次
     */
    private Integer cropTimes;

    /**
     * 布种
     */
    private String partCode;

    /**
     * 面料code
     */
    private String materialCode;

    /**
     * 面料名称
     */
    private String materialName;

    /**
     * 品名
     */
    private String styleClassifyName;

    /**
     * 床次
     */
    private Integer bedNumber;

    /**
     * 件数
     */
    private Integer number;

    /**
     * 顺序号
     */
    private Integer nextId;

    /**
     * 包次
     */
    private String packageNumber;

    /**
     * 件/份
     */
    private String piecesCopy;

    /**
     * 包每次
     */
    private String pgNumber;

    /**
     * 床次顺序号
     */
    private Integer sort;

    /**
     * 编码
     */
    private String code;

    /**
     * 入库数
     */
    private Integer inNumber;

    /**
     * 入库时间
     */
    private LocalDateTime inCreateTime;

    /**
     * 出库数
     */
    private Integer outNumber;

    /**
     * 出库时间
     */
    private LocalDateTime outCreateTime;
    /**
     * 最新裁片出库人
     */
    private String outCreateName;

    /**
     * 季度code
     */
    private String quarterDictionaryDetailCode;
    /**
     * 季度name
     */
    private String quarterDictionaryDetailName;

    /**
     * 国家id
     * */
    private String countryId;

    /**
     * 国家code
     * */
    private String countryCode;

    /**
     * 国家名称
     * */
    private String countryName;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;
}
