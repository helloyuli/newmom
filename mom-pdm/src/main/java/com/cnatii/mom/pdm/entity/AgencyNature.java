package com.cnatii.mom.pdm.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 研发机构属性库
 * </p>
 *
 * @author csy
 * @since 2025-06-05
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class AgencyNature extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 用户ID
     */
    private String userId;

    /**
     * 员工姓名
     */
    private String userName;

    /**
     * 员工工号
     */
    private String workNo;

    /**
     * 机构编码
     */
    private String agencyCode;

    /**
     * 品牌ID组
     */
    private String brandId;

    /**
     * 品名ID组
     */
    private String styleClassifyId;

    /**
     * 针梭织类型(字典)
     */
    private String knittingCode;

    /**
     * 上下装类型(字典)
     */
    private String clothingTypeCode;

    /**
     * 性别类型(字典)
     */
    private String genderTypeCode;
}
