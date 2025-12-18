package com.cnatii.mom.common.system.dto.query;

import lombok.*;
import lombok.experimental.Accessors;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.io.Serial;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 公共文件库DTO
 * </p>
 *
 * @author WangY
 * @since 2024-07-04
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class WorkFileQueryDto extends CommonQueryDto implements Serializable {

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
     * 文件库主键
     */
    private String id;

    /**
     * 文件库主键列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;


    /**
     * 相关主键
     */
    private String linkId;

    /**
     * 相关主键列表
     * */
    private List<String> linkIdList;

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
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
