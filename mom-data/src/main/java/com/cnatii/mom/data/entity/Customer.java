package com.cnatii.mom.data.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 客商档案
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class Customer extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 客商档案主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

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
     * 国家代码
     * */
    private String countryCode;

    /**
     * 国家名称
     * */
    private String countryName;

    /**
     * 关联账户 例:1,2,3,4
     */
    private String relatedAccounts;

    /**
     * 删除标识
     */
    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;

    /**
     * 供应商appid
     */
    private String appId;

}
