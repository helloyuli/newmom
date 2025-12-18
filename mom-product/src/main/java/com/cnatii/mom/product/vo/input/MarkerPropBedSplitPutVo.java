package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 唛架床次表VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新唛架床次表VO")
public class MarkerPropBedSplitPutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "唛架配比床次表主键")
    private String bedId;

    @Schema(description = "唛架配比床次表主键")
    private List<String> bedIdList;

    @Schema(description = "拆分层数")
    private Integer splitStorey;

//    @Schema(description = "货号")
//    private String articleNo;


    @Schema(description = "老床次层数")
    private Integer oldBedStorey;


    @Schema(description = "老床次货号")
    private String splitOldArticleNo;

    @Schema(description = "新床次货号")
    private String splitNewArticleNo;

    @Schema(description = "床次")
    private Integer bedCode;


}
