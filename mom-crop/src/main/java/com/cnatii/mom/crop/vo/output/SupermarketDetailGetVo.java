package com.cnatii.mom.crop.vo.output;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 裁片超市详情VO
 * </p>
 *
 * @author csy
 * @since 2023-11-10
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "裁片超市详情VO")
public class SupermarketDetailGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "出入库类型(0:出库|1:入库)")
    private Integer inOutType;

    @Schema(description = "出入库类型名称")
    @ExcelProperty(value = "出入库类型", order = 3)
    private String inOutTypeName;

    @Schema(description = "件数")
    @ExcelProperty(value = "数量", order = 7)
    private Integer number;

    @Schema(description = "裁片超市ID")
    private String supermarketId;

    @Schema(description = "裁片车ID")
    private String carId;

    @Schema(description = "裁片车编号")
    @ExcelProperty(value = "裁片车编号", order = 10)
    private String carCode;

    @Schema(description = "裁片车类型")
    @ExcelProperty(value = "裁片车类型", order = 11)
    private String carType;

    @Schema(description = "区域ID")
    private String regId;

    @Schema(description = "区域名称")
    @ExcelProperty(value = "区域名称", order = 8)
    private String regName;

    @Schema(description = "库位ID")
    private String locationId;

    @Schema(description = "库位名称")
    @ExcelProperty(value = "库位名称", order = 9)
    private String locationName;

    @Schema(description = "发货方向(班组ID)")
    private String deptId;

    @Schema(description = "部门名称")
    @ExcelProperty(value = "发货方向", order = 15)
    private String deptName;

    @Schema(description = "部门编码")
    private String deptCode;

    @Schema(description = "部门层级代码")
    private String wholeCode;

    @Schema(description = "部门层级名称")
    private String wholeName;

    @Schema(description = "款式部位主键")
    private String modelPartId;

    @Schema(description = "款式部位编码")
    @ExcelProperty(value = "裁片编码", order = 2)
    private String modelPartCode;

    @Schema(description = "款式部位名称")
    @ExcelProperty(value = "裁片名称", order = 1)
    private String modelPartName;

    @Schema(description = "小包码")
    private String instructFormPrintId;

//    @Schema(description = "大包码")
//    private String instructFormPrintMaxId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    @ExcelProperty(value = "款号", order = 12)
    private String modelCode;

    @Schema(description = "货号")
    @ExcelProperty(value = "货号", order = 13)
    private String articleNo;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "裁次")
    private Integer cropTimes;

    @Schema(description = "布种")
    private String partCode;

    @Schema(description = "面料code")
    private String materialCode;

    @Schema(description = "面料名称")
    private String materialName;

    @Schema(description = "品名")
    @ExcelProperty(value = "品名", order = 14)
    private String styleClassifyName;

    @Schema(description = "床次")
    private Integer bedNumber;

    @Schema(description = "顺序号")
    @ExcelProperty(value = "顺序号", order = 4)
    private Integer nextId;

    @Schema(description = "包次")
    @ExcelProperty(value = "包次", order = 6)
    private String packageNumber;

    @Schema(description = "件/份")
    @ExcelProperty(value = "件/份", order = 5)
    private String piecesCopy;

    @Schema(description = "包每次")
    private String pgNumber;

    @Schema(description = "床次顺序号")
    private Integer sort;

    @Schema(description = "编码")
    private String code;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    @ExcelProperty(value = "创建人", order = 17)
    private String createName;

    @Schema(description = "创建时间")
    @ExcelProperty(value = "创建时间", order = 18)
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    @ExcelProperty(value = "修改人名称", order = 19)
    private String updateName;

    @Schema(description = "修改时间")
    @ExcelProperty(value = "修改时间", order = 20)
    private LocalDateTime updateTime;



    private String brandId;
    @Schema(description = "品牌")
    private String brandName;

    private String quarterDictionaryDetailCode;
    @Schema(description = "季度name")
    private String quarterDictionaryDetailName;

    /**
     * 国家名称
     * */
    @Schema(description = "国家名称")
    private String countryName;

    /**
     * 尺码排序
     */
    @Schema(description = "尺码排序")
    private String measuresSort;


    @Schema(description = "小包数量")
    private Integer minPackageNum;

    @Schema(description = "小包包次")
    private String minPackageNumberJoin;
}
