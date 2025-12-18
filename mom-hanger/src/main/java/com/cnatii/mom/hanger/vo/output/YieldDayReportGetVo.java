package com.cnatii.mom.hanger.vo.output;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * @author sxm
 * @describe
 * @date 2024/3/14 16:44
 **/
@Data
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "时段产量vo")
public class YieldDayReportGetVo {

    /**
     * @describe 值
     * @author sxm
     * @date 2024/3/14 16:44
     **/
    private transient Object text;

    /**
     * @describe 跨列
     * @author sxm
     * @date 2024/3/14 16:44
     **/
    private Integer colspan;

    /**
     * @describe 跨行
     * @author sxm
     * @date 2024/3/14 16:44
     **/
    private Integer rowspan;

}
