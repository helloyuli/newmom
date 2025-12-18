package com.cnatii.mom.common.pdm.dto.view;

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
public class AgencyNatureViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 用户ID
     */
    private String userId;

    /**
     * 员工名称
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
     * 机构名称
     */
    private String agencyName;

    /**
     * 品牌ID组
     */
    private String brandId;

    /**
     * 品牌ID组集合
     */
    private List<String> brandIdList;

    /**
     * 品牌ID组集合名称
     */
    private String brandIdListName;

    /**
     * 品名ID组
     */
    private String styleClassifyId;

    /**
     * 品名ID组集合
     */
    private List<String> styleClassifyIdList;

    /**
     * 品名ID组集合名称
     */
    private String styleClassifyIdListName;

    /**
     * 针梭织类型(字典)
     */
    private String knittingCode;

    /**
     * 针梭织类型(字典)集合
     */
    private List<String> knittingCodeList;

    /**
     * 针梭织类型(字典)集合名称
     */
    private String knittingCodeListName;

    /**
     * 上下装类型(字典)
     */
    private String clothingTypeCode;

    /**
     * 上下装类型(字典)集合
     */
    private List<String> clothingTypeCodeList;

    /**
     * 上下装类型(字典)集合名称
     */
    private String clothingTypeCodeListName;

    /**
     * 性别类型(字典)
     */
    private String genderTypeCode;

    /**
     * 性别类型(字典)集合
     */
    private List<String> genderTypeCodeList;

    /**
     * 性别类型(字典)集合名称
     */
    private String genderTypeCodeListName;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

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
