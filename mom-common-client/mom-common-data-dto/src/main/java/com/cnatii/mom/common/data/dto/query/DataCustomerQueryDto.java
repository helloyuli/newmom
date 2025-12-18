package com.cnatii.mom.common.data.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 客商档案DTO
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DataCustomerQueryDto extends CommonQueryDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 客商档案主键
     */
    private String id;

    /**
     * 客商档案主键
     */
    private String neId;

    /**
     * 客商档案主键列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;
    /**
     * 精准匹配
     */
    private String eqTenantId;

    /**
     * 客商编号
     */
    private String code;
    /**
     * 精准匹配
     */
    private String eqCode;

    /**
     * 客商编号模糊匹配
     */
    private String likeCode;

    /**
     * 客商编号列表
     */
    private List<String> codeList;

    /**
     * 客商名称
     */
    private String name;

    /**
     * 客商名称-模糊查询
     */
    private String likeName;

    /**
     * 精准匹配
     */
    private String eqName;

    /**
     * 关联账户 例:1,2,3,4
     */
    private String relatedAccounts;

    /**
     * 关联账户 例:1,2,3,4
     */
    private String likeRelatedAccounts;

    /**
     * 客商名称列表
     */
    private List<String> nameList;

    /**
     * 客商简称
     */
    private String simpleName;
    private List<String> simpleNameList;

    /**
     * 客商简称-模糊查询
     */
    private String likeSimpleName;

    /**
     * 客商类型
     */
    private String customerType;

    /**
     * 数据来源
     */
    private String source;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 创建时间区间段
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> createTimeInterval;

    /**
     * 供应商appid
     */
    private String appId;

}
