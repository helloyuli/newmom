package com.cnatii.mom.common.hanger.dto.add;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * DTO
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-14
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class PatrolCheckBadAddDto implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 是否跳过自动填充数据（更新人，更新时间等）
     */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

    /**
     * 主表ID
     */
    private String checkId;

    /**
     * 疵点ID
     */
    private String defectId;

    /**
     * 疵点
     */
    private String defectName;

    /**
     * 疵点
     */
    private String defectCode;

    /**
     * 部位编码
     */
    private String partCode;

    /**
     * 部位
     */
    private String partName;

}
