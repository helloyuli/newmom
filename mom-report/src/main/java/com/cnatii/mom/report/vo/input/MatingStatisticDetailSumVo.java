package com.cnatii.mom.report.vo.input;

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
 * @author zhuangwj
 * @since 2023-11-24
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MatingStatisticDetailSumVo implements Serializable {

    private static final long serialVersionUID = 1L;


    /**
     * 布种
     */
    private String partCode;

    /**
     * 统计数量
     */
    private Integer sumNumber;
    /**
     * 款式部位ID
     */
    private String modelPartId;
    /**
     * 款式部位ID
     */
    private String modelPartName;
    /**
     * 款式部位ID
     */
    private String modelPartCode;
    /**
     * 顺序号
     */
    private Integer nextId;

}
