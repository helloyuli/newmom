package com.cnatii.mom.common.lower.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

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
public class LowerCodeTemplateViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 模板表主键
     */
    private String id;

    /**
     * 模板名称
     */
    private String name;

    /**
     * 模板下载地址
     */
    private String templateUrl;

    /**
     * 下载文件名
     */
    private String fileName;

    /**
     * 下载文件类型
     */
    private String fileType;

    /**
     * 模板备注
     */
    private String memo;

    /**
     * 创建人主键
     */
    private Long creator;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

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

}
