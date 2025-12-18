package com.cnatii.mom.report.vo.query;

import com.cnatii.mom.common.entity.vo.PageQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 配送报表详情
 * </p>
 *
 * @author zhuangwj
 * @since 2023-11-24
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "配送报表详情")
public class DeliveryStatisticDetailQueryVo extends PageQueryVo implements Serializable {
    private String modelId;
    private String articleNo;
    //顺序号
    private Integer nextId;
    //report_mating_statistic_id
    private String id;
    private String workshopCode;
    //顺序号
    private Integer serialNumber;
    //拉布机code
    private String spreaderCode;
    private String spreaderName;
    //尺码
    private String measures;

}
