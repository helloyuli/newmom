package com.cnatii.mom.product.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 报工记录表VO
 * </p>
 *
 * @author hhm
 * @since 2023-10-18
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "报工记录表VO")
public class CombinedPrintProcessRequestvo implements Serializable {

    private static final long serialVersionUID = 1L;

    /*
     * 报工记录表VO
     */
    private ReportRecordQueryVo queryDto;
    /*
     * 报工记录表VO
     */
    private ReportRecordMoreQueryVoV2 moreQueryVo;


}
