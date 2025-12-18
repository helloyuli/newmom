package com.cnatii.mom.report.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 配套报表详情标题
 * </p>
 *
 * @author zhuangwj
 * @since 2023-10-18
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "配套报表详情标题")
public class MatingStatisticDetailTitleVo implements Serializable {

    private static final long serialVersionUID = 1L;
    @Schema(description = "id")
    private String id;
    @Schema(description = "workshopId")
    private String workshopId;
    /**
     * 标题
     */
    private String title;
    @Schema(description = "件数")
    private long totalNum;
    @Schema(description = "顺序号数")
    private long nextIdNum;
    @Schema(description = "已配套数量")
    private long finishNum;
    @Schema(description = "待配套数量")
    private long unfinishedNum;
    @Schema(description = "已配套顺序号数")
    private long finishedNxtIdNum;
    @Schema(description = "待配套顺序号数")
    private long unfinishedNxtIdNNum;
}
