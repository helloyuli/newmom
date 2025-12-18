package com.cnatii.mom.common.hanger.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 *
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ReceiveLogQueryDto extends CommonQueryDto implements Serializable {

    private String tenantId;
    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 领裁时间
     */
    private LocalDate receiveDate;

    /**
     * 页码(分页查询必传)
     */
    private Integer index;

    /**
     * 每页大小(分页查询必传)
     */
    private Integer size;

    /**
     * 顺序号
     */
    private Integer serialNumber;

}
