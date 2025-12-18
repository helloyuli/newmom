package com.cnatii.mom.common.data.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 文件库DTO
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
public class DataProductFileViewDto implements Serializable {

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
