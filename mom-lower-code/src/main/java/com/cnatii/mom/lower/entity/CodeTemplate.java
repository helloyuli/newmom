package com.cnatii.mom.lower.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 导入模板表
 * </p>
 *
 * @author WangY
 * @since 2023-09-01
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class CodeTemplate implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 模板表主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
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
