package com.cnatii.mom.common.report.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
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
public class HangerReceiveSummaryQueryDto extends CommonQueryDto implements Serializable {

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
     * 产线ID
     */
    private String lineId;
    /**
     * 货号
     */
    private String articleNo;

    /**
     * 货号集合
     */
    private List<String> articleNoList;
}
