package com.cnatii.mom.common.hanger.dto.modify;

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
 * 线外质检返工表DTO
 * </p>
 *
 * @author WangY
 * @since 2025-03-21
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class QualityInspectionReworkModifyDto implements Serializable {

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
     * 派工主键
     */
    private String dispatchId;

    /**
     * 部位
     */
    private String partName;

    /**
     * 疵点
     */
    private String defectName;

    /**
     * 返工数量
     */
    private Integer reworkQuantity;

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
     * 部位代码
     * */
    private String partCode;

    /**
     * 疵点编码
     * */
    private String defectCode;

    /**
     * 部位代码列表
     * */
    private List<String> partCodeList;

    /**
     * 疵点列表
     * */
    private List<String> defectCodeList;

}
