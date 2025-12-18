package com.cnatii.mom.common.product.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 模板管理出借记录详情表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelTemplateLendDetailModifyDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;
    /**
    * 是否跳过自动填充数据（更新人，更新时间等）
    */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式模板主键
     */
    private String templateId;

    /**
     * 款式模板明细主键
     */
    private String templateDetailId;

    /**
     * 出借记录主键
     */
    private String lendId;

    /**
     * 领用类型
     */
    private String receiveType;

    /**
     * 部位代码
     */
    private String partCode;

    /**
     * 部位名称
     */
    private String partName;

    /**
     * 尺码
     */
    private String measure;

    /**
     * 出借/归还数量
     */
    private Long lendNumber;

    /**
     * 废弃数量
     */
    private Long discardNumber;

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
     * 出借类型(0-出借,1-归还)
     * */
    private Integer lendType;

    /**
     * 删除标识
     */
    private Boolean delFlag;

}
