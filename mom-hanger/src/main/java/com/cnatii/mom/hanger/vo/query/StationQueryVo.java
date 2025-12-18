package com.cnatii.mom.hanger.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 吊挂站位管理VO
 * </p>
 *
 * @author csy
 * @since 2023-10-23
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "吊挂站位管理VO")
public class StationQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "吊挂站位表主键")
    private String id;

    @Schema(description = "吊挂站位表主键列表")
    private List<String> idList;

    @Schema(description = "产线ID")
    private String lineId;

    @Schema(description = "产线编号")
    private String lineCode;

    @Schema(description = "产线名称")
    private String lineName;

    @Schema(description = "顺序号")
    private Integer sortNum;

    @Schema(description = "站位编号")
    private String stationCode;

    @Schema(description = "站位名称")
    private String stationName;

    @Schema(description = "站位状态")
    private String stationStatus;

    @Schema(description = "展示状态(0:隐藏|默认1:显示)")
    private Boolean displayStatus;

    @Schema(description = "站位类型")
    private String stationTypeCode;

    @Schema(description = "对应鸟勾站位ID")
    private String birdStationId;

    @Schema(description = "尺码")
    private String sizeNo;

    @Schema(description = "款号")
    private String style;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "站位编号集合")
    private List<String> stationCodeList;

    @Schema(description = "创建时间区间集合")
    private List<String> createTimeList;
}
