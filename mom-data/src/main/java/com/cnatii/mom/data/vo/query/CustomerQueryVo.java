package com.cnatii.mom.data.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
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
public class CustomerQueryVo extends CommonQueryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)", example = "1")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)", example = "20")
    private Integer size;

    @Schema(description = "客商档案主键")
    private String id;

    @Schema(description = "客商档案主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "客商编号")
    private String code;

    @Schema(description = "客商编号-模糊查询")
    private String likeCode;

    @Schema(description = "客商名称")
    private String name;

    @Schema(description = "客商名称-模糊查询")
    private String likeName;

    @Schema(description = "客商简称")
    private String simpleName;

    @Schema(description = "客商简称-模糊查询")
    private String likeSimpleName;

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

    @Schema(description = "办公省")
    private String officeProvince;

    @Schema(description = "办公市")
    private String officeCity;

    @Schema(description = "办公区")
    private String officeArea;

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

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "客商类型字典主键")
    private String customerTypeDictId;

    @Schema(description = "客商来源字典主键")
    private String customerSourceDictId;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

    @Schema(description = "创建时间区间段")
    private List<String> createTimeInterval;

    @Schema(description = "国家代码")
    private String countryCode;

    @Schema(description = "国家名称")
    private String countryName;

    @Schema(description = "关联账户 例:1,2,3,4")
    private String relatedAccounts;

    @Schema(description = "供应商appid")
    private String appId;
}
