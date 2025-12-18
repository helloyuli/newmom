package com.cnatii.mom.data.vo.output;

//import com.cnaii.mom.common.core.util.CustomLocalDateTimeDeserializer;
//import com.cnaii.mom.common.core.util.CustomLocalDateTimeNormalSerializer;

import io.swagger.v3.oas.annotations.media.Schema;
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
 * 客商档案VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "客商档案VO")
@AllArgsConstructor
@NoArgsConstructor
public class CustomerGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "客商档案主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "客商编号")
    private String code;

    @Schema(description = "客商名称")
    private String name;

    @Schema(description = "客商简称")
    private String simpleName;

    @Schema(description = "客商类型")
    private String customerType;

    @Schema(description = "统一社会信用代码")
    private String uscc;

    @Schema(description = "国家")
    private String countryId;

    @Schema(description = "固定电话")
    private String mobile;

    @Schema(description = "地址")
    private String registerAddress;

    @Schema(description = "注册资金")
    private BigDecimal registerCapital;

    @Schema(description = "开户银行名称")
    private String bankName;

    @Schema(description = "开户银行账号")
    private String bankCode;

//    @Schema(description = "办公省", position = 130)
//    private String officeProvince;
//
//    @Schema(description = "办公市", position = 140)
//    private String officeCity;
//
//    @Schema(description = "办公区", position = 150)
//    private String officeArea;

    @Schema(description = "办公省市区")
    private List<String> areaList;

    @Schema(description = "办公详细地址")
    private String officeAddress;

    @Schema(description = "企业性质")
    private String companyNature;

    @Schema(description = "法人代表")
    private String legalPerson;

    @Schema(description = "工商状态")
    private String businessStatus;

    @Schema(description = "终端客户")
    private String termCustomer;

    @Schema(description = "客户来源")
    private String customerSource;

    @Schema(description = "老客商编号")
    private String oldCode;

    @Schema(description = "数据来源")
    private String source;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;


    @Schema(description = "客商类型字典主键")
    private String customerTypeDictId;

    @Schema(description = "客商来源字典主键")
    private String customerSourceDictId;

    @Schema(description = "客商类型名称")
    private String customerTypeName;

    @Schema(description = "国家名称")
    private String countryName;

    @Schema(description = "客户来源名称")
    private String customerSourceName;

    @Schema(description = "地区字符串")
    private String areaStr;

    @Schema(description = "前端所需字段")
    private Integer btnsStatus;

    @Schema(description = "来源名称")
    private String sourceName;

    @Schema(description = "国家代码")
    private String countryCode;

    @Schema(description = "关联账户 例:1,2,3,4")
    private String relatedAccounts;

    @Schema(description = "关联账户集合")
    private List<String> relatedAccountsList;

    @Schema(description = "供应商appid")
    private String appId;

}
