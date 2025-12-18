package com.cnatii.mom.hanger.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 人员报工详情回显对象
 *
 * @author WangY
 * @date 2025/03/20
 */
@Data
public class PersonReportVo {

    @Schema(description = "主键")
    private String id;

    @Schema(description = "报工日期")
    private LocalDateTime reportTime;

    @Schema(description = "报工数量")
    private Integer reportNum;

    @Schema(description = "顺序号")
    private Integer printNextId;

    @Schema(description = "尺码")
    private String measure;

}
