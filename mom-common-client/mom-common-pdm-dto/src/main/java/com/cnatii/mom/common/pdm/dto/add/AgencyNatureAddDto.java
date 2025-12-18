package com.cnatii.mom.common.pdm.dto.add;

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
 * 研发机构属性库DTO
 * </p>
 *
 * @author csy
 * @since 2025-06-05
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class AgencyNatureAddDto implements Serializable {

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
     * 租户号
     */
    private String tenantId;

    /**
     * 用户ID
     */
    private String userId;

    /**
     * 用户ID集合
     */
    private List<String> userIdList;

    /**
     * 机构编码
     */
    private String agencyCode;

    /**
     * 员工名称
     */
    private String userName;

    /**
     * 员工工号
     */
    private String workNo;

    /**
     * 品牌ID组
     */
    private String brandId;

    /**
     * 品牌ID组集合
     */
    private List<String> brandIdList;

    /**
     * 品名ID组
     */
    private String styleClassifyId;

    /**
     * 品名ID组集合
     */
    private List<String> styleClassifyIdList;

    /**
     * 针梭织类型(字典)
     */
    private String knittingCode;

    /**
     * 针梭织类型(字典)集合
     */
    private List<String> knittingCodeList;

    /**
     * 上下装类型(字典)
     */
    private String clothingTypeCode;

    /**
     * 上下装类型(字典)集合
     */
    private List<String> clothingTypeCodeList;

    /**
     * 性别类型(字典)
     */
    private String genderTypeCode;

    /**
     * 性别类型(字典)集合
     */
    private List<String> genderTypeCodeList;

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

}
