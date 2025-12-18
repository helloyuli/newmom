package com.cnatii.mom.hanger.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 吊挂跨线配置VO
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
@Schema(description = "吊挂跨线配置VO")
public class CrossLineQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "吊挂跨线表主键")
    private String id;

    @Schema(description = "吊挂跨线表主键列表")
    private List<String> idList;

    @Schema(description = "产线编号")
    private String lineCode;

    @Schema(description = "产线名称")
    private String lineName;


}
