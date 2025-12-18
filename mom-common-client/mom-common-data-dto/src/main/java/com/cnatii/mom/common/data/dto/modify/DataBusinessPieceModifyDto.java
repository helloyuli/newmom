package com.cnatii.mom.common.data.dto.modify;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 业务板块库DTO
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DataBusinessPieceModifyDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 业务板块表主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 业务板块代码
     */
    private String code;

    /**
     * 业务板块名称
     */
    private String name;

    /**
     * 来源标志
     */
    private String source;

    /**
     * 排序
     */
    private Integer sort;

    /**
     * 品牌主键列表
     */
    private List<String> brandIdList;

    /**
     * 备注
     */
    private String memo;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改人名称
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

}
