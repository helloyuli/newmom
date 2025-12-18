package com.cnatii.mom.hanger.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 仓储鸟勾衣架信息VO
 * </p>
 *
 * @author lfh
 * @since 2024-03-09
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "仓储鸟勾衣架信息VO")
public class StorageCarrierQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "吊挂衣架表主键")
    private String id;

    @Schema(description = "吊挂衣架表主键列表")
    private List<String> idList;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "编号")
    private String code;

    @Schema(description = "当前产线")
    private String currentLineId;

    @Schema(description = "状态(0:在途|1:在轨|2:异常)")
    private Integer status;

    @Schema(description = "当前站位")
    private String currentStationId;

    @Schema(description = "上一站")
    private String prevStationId;

    @Schema(description = "下一站")
    private String nextStationId;

    @Schema(description = "国家")
    private String countryId;

    @Schema(description = "款号")
    private String style;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "尺码")
    private String sizeNo;

    @Schema(description = "排序队列值")
    private Long trainSort;

    @Schema(description = "顺序号")
    private Integer sort;
    private String singleFlowId;
    private String singleFlowCode;

    @Schema(description = "锁定状态(1:已锁定指已经绑定单件流|默认0:未锁定)")
    private Boolean lockStatus;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "站位进轨id")
    private String stationOrbitId;

    @Schema(description = "进轨编号")
    private String inOrbitCode;

    @Schema(description = "下一站进轨id")
    private String nextOrbitId;

    @Schema(description = "下一站的进轨编号")
    private String nextOrbitCode;

    @Schema(description = "下一站工序序号")
    private Integer nextOprnSortnum;

    @Schema(description = "上一站轨道id")
    private String prevStationOrbitId;

    @Schema(description = "上一站轨道编号")
    private String prevInOrbitCode;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;
    private String teamNo;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

}
