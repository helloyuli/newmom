package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 款式工序查询
 * </p>
 *
 * @author WangY
 * @since 2023-12-05
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelAnalysisProcessSimpleQueryDto extends CommonQueryDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;
    /**
     * 款式主键
     */
    private List<String> modelIdList;
    /**
     * 货号列表
     * */
    private List<String> articleNoList;
    /**
     * 工段名称列表
     * */
    private List<String> workshopNameList;
    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 货号
     * */
    private String articleNo;
    /**
     * 工序代码
     */
    private String processCode;
    /**
     * 停用标志(0-启用,1-停用)
     * */
    private Integer disableFlag;

    /**
     * 阶段
     * */
    private Integer stage;

    /**
     * 款式工序分析主键列表
     * */
    private List<String> analysisIdList;

    /**
     * 款式工序分析主键
     * */
    private String analysisId;

    /**
     * 工段主键列表
     * */
    private List<String> workShopIdList;

    /**
     * 款式主键
     * */
    private String modelId;
}
