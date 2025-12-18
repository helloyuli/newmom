package com.cnatii.mom.common.system.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 公共文件库DTO
 * </p>
 *
 * @author WangY
 * @since 2024-07-04
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class WorkFileViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 文件库主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 相关主键
     */
    private String linkId;

    /**
     * 文件产生的相关节点
     */
    private String fileNode;

    /**
     * 文件类型
     */
    private String fileType;

    /**
     * 链接
     */
    private String url;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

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

}
