package com.cnatii.mom.common.crop.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 裁片超市详情DTO
 * </p>
 *
 * @author csy
 * @since 2023-11-10
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class CropSupermarketDetailViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 出入库类型(0:出库|1:入库)
     */
    private Integer inOutType;

    /**
     * 出入库名称
     */
    private String inOutTypeName;

    /**
     * 件数
     */
    private Integer number;

    /**
     * 裁片超市ID
     */
    private String supermarketId;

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
     * 床次
     */
    private Integer bedNumber;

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
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改人名称
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 品名
     */
    private String styleClassifyName;

    /**
     * 品牌
     */
    private String brandId;
    private String brandName;

    /**
     * 季度code
     */
    private String quarterDictionaryDetailCode;
    private String quarterDictionaryDetailName;

    /**
     * 国家id
     * */
    private String countryId;

    /**
     * 国家名称
     * */
    private String countryName;

    /**
     * 尺码排序
     */
    private String measuresSort;
    /**
     * 小包数量
     */
    private Integer minPackageNum;
    /**
     * 小包包次拼接
     */
    private String minPackageNumberJoin;
}
