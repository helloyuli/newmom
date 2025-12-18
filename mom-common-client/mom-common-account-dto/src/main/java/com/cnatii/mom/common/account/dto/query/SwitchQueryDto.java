package com.cnatii.mom.common.account.dto.query;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.io.Serial;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 功能开关表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-03-12
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class SwitchQueryDto extends CommonQueryDto implements Serializable {

    @Serial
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
     * 开关表主键
     */
    private String id;

    /**
     * 开关表主键列表
     */
    private List<String> idList;

    /**
     * 开关代码
     */
    private String switchCode;
    /**
     * 精准匹配
     */
    private String eqSwitchCode;

    /**
     * 开关名称
     */
    private String switchName;
    /**
     * 精准匹配
     */
    private String eqSwitchName;

    /**
     * 开关状态
     */
    private Integer switchFlag;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
