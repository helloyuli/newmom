package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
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
 * 采购申请DTO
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
public class PurchaseRequestQueryDto extends CommonQueryDto implements Serializable {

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
     * 采购申请主键
     */
    private String id;

    /**
     * 采购申请主键列表
     */
    private List<String> idList;

    /**
     * 采购申请单号
     */
    private String requestNumber;
    /**
     * 精准匹配
     */
    private String eqRequestNumber;

    /**
     * 待采购订单主键
     */
    private String procurementOrderId;
    /**
     * 精准匹配
     */
    private String eqProcurementOrderId;

    /**
     * 待采购订单主键列表
     */
    private List<String> procurementOrderIdList;

    /**
     * 采购订单编号
     */
    private String purchaseNumber;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式编号
     */
    private String modelCode;

    /**
     * 季度-字典表详情-name
     */
    private String quarterDictionaryDetailName;

    /**
     * 季度-字典表详情-code
     */
    private String quarterDictionaryDetailCode;

    /**
     * 季度查询集合
     */
    private List<String> quarterDictionaryDetailCodeList;

    /**
     * 品名
     */
    private String styleClassifyName;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 材料厂
     */
    private String materialsFactory;

    /**
     * 材料厂查询集合
     */
    private List<String> materialsFactoryList;

    /**
     * 申请人
     */
    private String applicantName;

    /**
     * 申请时间
     */
    private LocalDateTime applicationTime;

    /**
     * 状态(1:待审批 2:通过 3:已取消 4:驳回)
     */
    private Integer requestStatus;
    /**
     * 精准匹配
     */

    /**
     * 状态查询集合
     */
    private List<Integer> requestStatusList;

    /**
     * 联查条件
     */
    @QueryWrapperConfig(field = "select_param",queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String selectParam;
    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 品牌id
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> brandIdList;

    /**
     * 阶段
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> stageDictionaryDetailCodeList;

    /**
     * 申请类型(0:普通 1:让步接收)
     */
    private Integer requestType;

    /**
     * 让步接收检验id
     */
    private String qualityId;

}
