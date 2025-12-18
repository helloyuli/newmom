package com.cnatii.mom.common.report.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

/**
 * <p>
 * 报工记录表DTO
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-25
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ReceiveLogQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;
    /**
     * 款式ID
     */
    private String modelId;
    /**
     * 产线ID
     */
    private String lineId;
    /**
     * 日期
     */
    private LocalDate receiveDate;

    /**
     * 接收日期开始
     */
    @QueryWrapperConfig(ignore = true)
    private LocalDate receiveDateStart;

    /**
     * 接收日期结束
     */
    @QueryWrapperConfig(ignore = true)
    private LocalDate receiveDateEnd;

    /**
     * 货号
     */
    private String articleNo;
    /**
     * 货号集合
     */
    private List<String> articleNoList;

    /**
     * 顺序号
     */
    private Integer serialNumber;

    /**
     * 顺序号集合
     */
    private List<Integer> serialNumberList;

    /**
     * 部门id集合
     */
    private List<String> deptIdList;

    /**
     * 款号主键列表
     */
    private List<String> modelIdList;
}
