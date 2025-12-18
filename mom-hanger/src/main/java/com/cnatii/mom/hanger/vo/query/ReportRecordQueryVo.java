package com.cnatii.mom.hanger.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 线外单件流报工表VO
 * </p>
 *
 * @author WangY
 * @since 2025-03-19
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "线外单件流报工表VO")
public class ReportRecordQueryVo extends CommonQueryVo implements Serializable {
    private static final long serialVersionUID = 1L;

    @Schema(description = "工序名称")
    private String processName;
}
