package com.cnatii.mom.common.lower.dto.query;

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
 * 导入模板表DTO
 * </p>
 *
 * @author WangY
 * @since 2023-09-01
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class LowerCodeTemplateQueryDto implements Serializable {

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
     * 模板表主键
     */
    private String id;

    /**
     * 模板表主键列表
     */
    private List<String> idList;

    /**
     * 模板名称
     */
    private String name;
    /**
     * 精准匹配
     */
    private String eqName;

    /**
     * 模板下载地址
     */
    private String templateUrl;
    /**
     * 精准匹配
     */
    private String eqTemplateUrl;

    /**
     * 下载文件名
     */
    private String fileName;
    /**
     * 精准匹配
     */
    private String eqFileName;

    /**
     * 下载文件类型
     */
    private String fileType;
    /**
     * 精准匹配
     */
    private String eqFileType;

    /**
     * 模板备注
     */
    private String memo;
    /**
     * 精准匹配
     */
    private String eqMemo;

    /**
     * 创建人主键
     */
    private Long creator;

    /**
     * 修改人主键
     */
    private Long updater;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标志(0-未删除,1-已删除)
     */
    private Byte delFlag;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
