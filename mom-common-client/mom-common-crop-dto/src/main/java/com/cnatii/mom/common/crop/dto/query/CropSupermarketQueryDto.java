package com.cnatii.mom.common.crop.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 裁片超市DTO
 * </p>
 *
 * @author csy
 * @since 2023-10-26
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class CropSupermarketQueryDto extends CommonQueryDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 主键
     */
    private String id;

    /**
     * 主键列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;
    /**
     * 精准匹配
     */
    private String eqTenantId;

    /**
     * 裁片车ID
     */
    private String carId;

    /**
     * 裁片车ID
     */
    private List<String> carIdList;

    /**
     * 精准匹配
     */
    private String eqCarId;

    /**
     * 裁片车编号
     */
    private String carCode;

    /**
     * 裁片车编号
     */
    private String likeCarCode;
    /**
     * 精准匹配
     */
    private String eqCarCode;

    /**
     * 裁片车类型
     */
    private String carType;
    /**
     * 精准匹配
     */
    private String eqCarType;

    /**
     * 区域ID
     */
    private String regId;
    /**
     * 精准匹配
     */
    private String eqRegId;

    /**
     * 区域名称
     */
    private String regName;
    /**
     * 精准匹配
     */
    private String eqRegName;

    /**
     * 库位ID
     */
    private String locationId;
    /**
     * 精准匹配
     */
    private String eqLocationId;

    /**
     * 库位名称
     */
    private String locationName;
    /**
     * 精准匹配
     */
    private String eqLocationName;

    /**
     * 发货方向(班组ID)
     */
    private String deptId;
    /**
     * 精准匹配
     */
    private String eqDeptId;

    /**
     * 部门名称
     */
    private String deptName;
    /**
     * 精准匹配
     */
    private String eqDeptName;

    /**
     * 部门编码
     */
    private String deptCode;
    /**
     * 精准匹配
     */
    private String eqDeptCode;

    /**
     * 部门层级代码
     */
    private String wholeCode;
    /**
     * 精准匹配
     */
    private String eqWholeCode;

    /**
     * 部门层级名称
     */
    private String wholeName;
    /**
     * 精准匹配
     */
    private String eqWholeName;

    /**
     * 款式部位主键
     */
    private String modelPartId;
    /**
     * 精准匹配
     */
    private String eqModelPartId;

    /**
     * 款式部位编码
     */
    private String modelPartCode;
    /**
     * 精准匹配
     */
    private String eqModelPartCode;

    /**
     * 款式部位名称
     */
    private String modelPartName;
    /**
     * 精准匹配
     */
    private String eqModelPartName;

    /**
     * 模糊匹配裁片部位
     */
    private String likeModelPartName;

    /**
     * 小包码
     */
    private String instructFormPrintId;

    /**
     * 小包码集合
     */
    private List<String> instructFormPrintIdList;

    /**
     * 精准匹配
     */
    private String eqInstructFormPrintId;

//    /**
//     * 大包码ID
//     */
//    private String instructFormPrintMaxId;
    /**
     * 精准匹配
     */
    private String eqInstructFormPrintMaxId;

    /**
     * 款式主键
     */
    private String modelId;
    /**
     * 精准匹配
     */
    private String eqModelId;

    /**
     * 款式主键列表
     */
    private List<String> modelIdList;

    /**
     * 款号
     */
    @QueryWrapperConfig(ignore = true)
    private String modelCode;

    /**
     * 货号
     */
    private String articleNo;
    /**
     * 精准匹配
     */
    private String eqArticleNo;

    /**
     * 尺码
     */
    private String measures;
    /**
     * 尺码
     */
    private List<String> measuresList;
    /**
     * 精准匹配
     */
    private String eqMeasures;

    /**
     * 尺码排序
     */
    private String measuresSort;

    /**
     * 颜色
     */
    private String color;
    /**
     * 精准匹配
     */
    private String eqColor;

    /**
     * 裁次
     */
    private Integer cropTimes;

    /**
     * 布种
     */
    private String partCode;
    /**
     * 精准匹配
     */
    private String eqPartCode;

    /**
     * 面料code
     */
    private String materialCode;
    /**
     * 精准匹配
     */
    private String eqMaterialCode;

    /**
     * 面料名称
     */
    private String materialName;
    /**
     * 精准匹配
     */
    private String eqMaterialName;

    /**
     * 品名
     */
    private String styleClassifyName;
    /**
     * 精准匹配
     */
    private String eqStyleClassifyName;

    /**
     * 床次
     */
    private Integer bedNumber;

    /**
     * 件数
     */
    private Integer number;
    @QueryWrapperConfig(ignore = true)
    private Integer gtNumber;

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
     * 精准匹配
     */
    private String eqPiecesCopy;

    /**
     * 包每次
     */
    private String pgNumber;
    /**
     * 精准匹配
     */
    private String eqPgNumber;

    /**
     * 床次顺序号
     */
    private Integer sort;

    /**
     * 编码
     */
    private String code;
    /**
     * 精准匹配
     */
    private String eqCode;

    /**
     * 创建人
     */
    private String creator;
    /**
     * 精准匹配
     */
    private String eqCreator;

    /**
     * 创建人名称
     */
    private String createName;
    /**
     * 精准匹配
     */
    private String eqCreateName;

    /**
     * 修改人
     */
    private String updater;
    /**
     * 精准匹配
     */
    private String eqUpdater;

    /**
     * 修改人名称
     */
    private String updateName;
    /**
     * 精准匹配
     */
    private String eqUpdateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 创建时间组
     * <p>
     * ["2023-10-19 05:07:33"，"2023-11-22 05:07:33"]
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> createTimes;
    /**
     * 创建时间（排序用）
     */
    @QueryWrapperConfig(ignore = true)
    private LocalDateTime createTime;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 组合查询(裁片名称、裁片编码、对应布料、款号)
     */
    @QueryWrapperConfig(ignore = true)
    private String composeQuery;

    /**
     * 顺序号(仅供查询用)
     */
    @QueryWrapperConfig(ignore = true)
    private Integer serialNumber;


    /**
     * 出库时间起
     */
    @QueryWrapperConfig(ignore = true)
    private LocalDateTime startOutCreateTime;
    /**
     * 出库时间止
     */
    @QueryWrapperConfig(ignore = true)
    private LocalDateTime endOutCreateTime;

    /**
     * 排序状态
     */
    @QueryWrapperConfig(ignore = true)
    private Boolean sortStatus;

    /**
     * 查询字段
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> selectColumns;

    /**
     * 分组字段
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> groupByColumns;


    /**
     * 裁剪任务id
     */
    @QueryWrapperConfig(ignore = true)
    private String instructFormMarkerPropId;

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
     */
    private String countryId;

    /**
     * 国家code
     */
    private String countryCode;

    /**
     * 国家名称
     */
    private String countryName;


    /**
     * 创建时间集合
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> createTimeList;

    /**
     * 创建日期
     */
    @QueryWrapperConfig(ignore = true)
    private LocalDate createDate;

}
