package com.cnatii.mom.system.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 日志查询对象
 *
 * @author WangY
 * @date 2024/10/09
 */
@Data
public class LogQueryVo {

    @Schema(description = "工号和姓名")
    private String workNoName;

    @Schema(description = "客户端主键")
    private String clientId;

    @Schema(description = "模块名称")
    private String modelName;

    @Schema(description = "操作时间区间")
    private List<LocalDateTime> operateTimeSpace;

    private Integer index;

    private Integer size;

}
