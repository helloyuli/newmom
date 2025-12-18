package com.cnatii.mom.common.data.dto.view;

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
public class DataCustomerViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 客商档案主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 客商编号
     */
    private String code;

    /**
     * 客商名称
     */
    private String name;
    /**
     * 客商简称
     */
    private String simpleName;

    /**
     * 客商类型
     */
    private String customerType;

    /**
     * 统一社会信用代码
     */
    private String uscc;

    /**
     * 国家
     */
    private String countryId;


    /**
     * 固定电话
     */
    private String mobile;

    /**
     * 地址
     */
    private String registerAddress;

    /**
     * 注册资金
     */
    private BigDecimal registerCapital;

    /**
     * 开户银行名称
     */
    private String bankName;

    /**
     * 开户银行账号
     */
    private String bankCode;

    /**
     * 办公省
     */
    private String officeProvince;

    /**
     * 办公市
     */
    private String officeCity;

    /**
     * 办公区
     */
    private String officeArea;

    /**
     * 办公省市区
     */
    private List<String> areaList;

    /**
     * 办公详细地址
     */
    private String officeAddress;

    /**
     * 企业性质
     */
    private String companyNature;

    /**
     * 法人代表
     */
    private String legalPerson;

    /**
     * 工商状态
     */
    private String businessStatus;

    /**
     * 终端客户
     */
    private String termCustomer;

    /**
     * 客户来源
     */
    private String customerSource;

    /**
     * 老客商编号
     */
    private String oldCode;

    /**
     * 数据来源
     */
    private String source;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;
    /**
     * 客商类型名称
     */
    private String customerTypeName;

    /**
     * 国家名称
     */
    private String countryName;

    /**
     * 国家缩写
     * */
    private String countryCode;

    /**
     * 客户来源名称
     */
    private String customerSourceName;

    /**
     * 地区字符串
     */
    private String areaStr;

    /**
     * 是否可以操作,前端所需字段
     */
    private Integer btnsStatus;
//    private Boolean needOperation;

    /**
     * 来源名称
     */
    private String sourceName;

    /**
     * 创建人名称
     * */
    private String createName;

    /**
     * 修改人名称
     * */
    private String updateName;

    /**
     * 关联账户 例:1,2,3,4
     */
    private String relatedAccounts;

    /**
     * 关联账户集合
     */
    private List<String> relatedAccountsList;


    /**
     * 供应商appid
     */
    private String appId;

}
