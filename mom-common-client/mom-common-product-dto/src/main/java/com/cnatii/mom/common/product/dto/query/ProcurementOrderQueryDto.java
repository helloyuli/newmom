package com.cnatii.mom.common.product.dto.query;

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
 * 采购销售订单DTO
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ProcurementOrderQueryDto extends CommonQueryDto implements Serializable {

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
     * 采购销售订单表主键
     */
    private String id;

    /**
     * 采购销售订单表主键列表
     */
    private List<String> idList;

    /**
     * 销售订单表主键
     */
    private String productOrderId;


    /**
     * 销售订单表主键集合
     */
    private List<String> productOrderIdList;


    /**
     * 销售订单号
     */
    private String orderNumber;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式编号
     */
    private String modelCode;

    /**
     * 审批状态(0:待提交 1:待审批 2:已通过 3:已取消 4:驳回)
     */
    private Integer approvalStatus;


    /**
     * 品牌
     */
    private String brandId;

    /**
     * 阶段code
     */
    private String stageDictionaryDetailCode;

    /**
     * 订单批次
     */
    private String orderBatch;

    /**
     * 国家主键
     */
    private String countryId;

    /**
     * 国家代码
     * */
    private String countryCode;

    /**
     * 季度code
     */
    private String  quarterDictionaryDetailCode;

    /**
     * 品名id
     */
    private String  styleClassifyName;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 联查条件
     * */
    @QueryWrapperConfig(ignore = true)
    private String selectParam;

    /**
     * 品牌列表
     * */
    private List<String> brandIdList;

    /**
     * 阶段列表
     * */
    @QueryWrapperConfig(field = "stage_dictionary_detail_code",queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> stageList;

    /**
     * 国家列表
     * */
    @QueryWrapperConfig(ignore = true)
    private List<String> countryCodeList;

    /**
     * 季度列表
     * */
    @QueryWrapperConfig(ignore = true)
    private List<String> quarterCodeList;

    /**
     * 状态列表
     * */
    @QueryWrapperConfig(ignore = true)
    private List<Integer> approvalStatusList;

}
