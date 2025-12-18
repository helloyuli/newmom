package com.cnatii.mom.crop.vo.output;

import com.alibaba.fastjson.JSONObject;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @ClassName InstructSpreaderDetailVo
 * @Description
 * @Author fyname
 * @Date 2023-10-22 16:46
 * @Version 1.0
 */

@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "拉布记录详情VO")
public class InstructSpreaderDetailVo {

    @Schema(description = "开始时间")
    private LocalDateTime startTime;

    @Schema(description = "结束时间")
    private LocalDateTime endTime;

    @Schema(description = "裁剪开始时间")
    private LocalDateTime cropStartTime;

    @Schema(description = "裁剪结束时间")
    private LocalDateTime cropEndTime;

    @Schema(description = "待裁列表信息")
    private List<InstructSpreaderDetailGetVo> instructSpreaderDetailList;

    @Schema(description = "开始裁剪详情待裁信息列表")
    private List<InstructSpreaderDetailGetVo> detailList;

    @Schema(description = "已裁剪详情待裁信息列表")
    private List<InstructSpreaderDetailGetVo> alreadyCropDetailList;

    @Schema(description = "左侧产品信息")
    private CropInstructFormGetVo cropInstructFormGetVo;

    @Schema(description = "左侧产品信息--->开始拉布，针对的是裁剪指令单统一数据")
    private transient ObjectNode instructFormAllNode;

    @Schema(description = "底部信息")
    private ModelBomErGetVo modelBomErGetVo;

    @Schema(description = "拉布记录表头")
    private List<Column> columnList;

    @Schema(description = "拉布记录记录数据")
    private List<JSONObject> dataSourceList;

    @Schema(description = "拉布记录合计用量信息")
    private JSONObject totalInformation;
}
