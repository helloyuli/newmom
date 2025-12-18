package com.cnatii.mom.crop.vo.input;

import com.cnatii.mom.crop.vo.query.InstructFormMarkerPropQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @ClassName MapObject
 * @Description 处理前端特殊对象解析
 * @Author fyname
 * @Date 2023-10-24 18:42
 * @Version 1.0
 */

@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "裁剪查询信息VO")
public class CropObject {

    @Schema(description = "车间编码")
    private String workshopId;

    @Schema(description = "车间")
    private String workshopName;

    /**
     * 历史遗留不好改先这样了
     */
    @Schema(description = "拉布机编码")
    private String spreaderId;

    @Schema(description = "拉布机编码列表")
    private List<String> spreaderCodeList;

    @Schema(description = "拉布机名称")
    private String spreaderName;

    @Schema(description = "裁剪计划开始,结束时间")
    private List<String> cropTimeList;

    @Schema(description = "拉布计划开始,结束时间")
    private List<String> spreaderTimeList;


    @Schema(description = "撤销id|选择id")
    private List<String>  idList;

    private List<CropInstructFormPostVo> cropinstructformpost;

    @Schema(description = "班组id")
    private String deptId;
    @Schema(description = "合并裁剪指令单 0-不合并 1-合并")
    private Boolean mergeInstructformAllStatus;

    @Schema(description = "班组名称")
    private String deptName;

    @Schema(description = "需要拆分的床次列表")
    private List<Integer> markerBedNumList;

    @Schema(description = "裁剪任务单主表id")
    private String cropInstructFormMarkerPropId;

}
