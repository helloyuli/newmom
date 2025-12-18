package com.cnatii.mom.common.data.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 供应商信息维护DTO
 * </p>
 *
 * @author lfh
 * @since 2024-05-07
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DataSupplierQueryDto extends CommonQueryDto implements Serializable {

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
     * 供应商信息id
     */
    private String id;
    /**
     * 不等于供应商信息id
     */
    private String neId;

    /**
     * 供应商信息id列表
     */
    private List<String> idList;

    /**
     * 客商id
     */
    private String customerId;
    /**
     * 精准匹配
     */
    private String eqCustomerId;

    /**
     * 客商id集合
     */
    private List<String> customerIdList;

    /**
     * 供应商编号
     */
    private String supplierCode;

    /**
     * 供应商名称
     */
    private String supplierName;

    /**
     * 联系人姓名
     */
    private String contactName;
    /**
     * 精准匹配
     */
    private String eqContactName;
    /**
     * 联系电话集合
     */
    private List<String> contactPhoneList;

    /**
     * 联系电话
     */
    private String contactPhone;
    /**
     * 精准匹配
     */
    private String eqContactPhone;

    /**
     * 邮箱
     */
    private String email;
    /**
     * 精准匹配
     */
    private String eqEmail;

    /**
     * 名称邮箱拼接
     */
    private String nameEmail;
    /**
     * 精准匹配
     */
    private String eqNameEmail;

    /**
     * 删除标识
     */
    private Boolean delFlag;
    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 创建时间集合
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> createTimeList;

}
