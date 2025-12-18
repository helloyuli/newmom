package com.cnatii.mom.common.product.dto.add;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 模板管理明细表DTO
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
public class ModelTemplateDetailAddDto implements Serializable {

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
     * 租户号
     */
    private String tenantId;

    /**
     * 主键
     * */
    private String id;

    /**
     * 款式模板主键
     */
    private String templateId;

    /**
     * 领用类型
     */
    private String receiveType;

    /**
     * 领用类型
     */
    private String receiveTypeName;

    /**
     * 部位id
     */
    private String partId;

    /**
     * 部位代码
     */
    private String partCode;

    /**
     * 部位名称
     */
    private String partName;

    /**
     * 设备id
     */
    private String deviceCode;

    /**
     * 设备名称
     */
    private String deviceName;

    /**
     * 尺码
     */
    private String measure;

    /**
     * 尺码
     */
    private List<String> measureList;

    /**
     * 申请数量
     */
    private Long applyNumber;

    /**
     * 完成数量
     */
    private Long finishNumber;

    /**
     * 借出数量
     * */
    private Long lendNumber;

    /**
     * 板材用量(张)
     */
    private Long boardQuantity;

    /**
     * 板材重量 两位小数(克)
     */
    private BigDecimal boardWeight;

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

    /**
     * 库存数量
     * */
    private Long stockNumber;

    /**
     * 待归还数量
     * */
    private Long returnNumber;

    /**
     * 部件主键列表
     * */
    private List<String> partCodeList;
}
