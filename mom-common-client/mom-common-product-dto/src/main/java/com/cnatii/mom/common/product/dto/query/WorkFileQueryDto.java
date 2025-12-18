package com.cnatii.mom.common.product.dto.query;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 生产文件库DTO
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class WorkFileQueryDto implements Serializable {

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
     * 文件库主键
     */
    private String id;

    /**
     * 文件库主键列表
     */
    private List<String> idList;


    /**
     * 相关主键
     */
    private String linkId;
    private List<String> linkIdList;
    /**
     * 精准匹配
     */
    private String eqLinkId;

    /**
     * 文件产生的相关节点
     */
    private String fileNode;
    /**
     * 精准匹配
     */
    private String eqFileNode;

    /**
     * 文件类型
     */
    private String fileType;
    /**
     * 精准匹配
     */
    private String eqFileType;

    /**
     * 链接
     */
    private String url;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
