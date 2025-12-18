package com.cnatii.mom.data.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 主题系列关联表
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class TopicSeries implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主题系列关联表主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 租户ID
     * */
    private String tenantId;

    /**
     * 系列表主键
     */
    private String seriesId;

    /**
     * 主题表主键
     */
    private String topicId;

}
