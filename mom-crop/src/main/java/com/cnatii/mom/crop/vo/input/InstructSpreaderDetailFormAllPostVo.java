package com.cnatii.mom.crop.vo.input;

import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.crop.vo.output.Column;
import com.cnatii.mom.crop.vo.output.InstructSpreaderDetailGetVo;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 拉布记录详情VO
 * </p>
 *
 * @author fyname
 * @since 2023-10-21
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增拉布记录详情-按照裁剪指令单来新增")
public class InstructSpreaderDetailFormAllPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "裁剪指令单主键")
    @NotBlank(message = "裁剪指令单主键不能为空")
    private String instructFormAllId;

    @Schema(description = "拉布记录表头")
    private List<Column> columnList;

    @Schema(description = "拉布记录记录数据")
    private List<JSONObject> dataSourceList;

    @Schema(description = "拉布记录合计用量信息")
    private JSONObject totalInformation;

    @Schema(description = "左侧产品信息--->开始拉布，针对的是裁剪指令单统一数据")
    private JSONObject instructFormAllNode;

    @Schema(description = "开始裁剪详情待裁信息列表")
    private List<InstructSpreaderDetailGetVo> detailList;
}
