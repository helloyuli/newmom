package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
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
 * 款式工序法分析表DTO
 * </p>
 *
 * @author WangY
 * @since 2023-12-05
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelAnalysisQueryDto extends CommonQueryDto implements Serializable {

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
     * 款式工序分析主键
     */
    private String id;

    /**
     * 款式工序分析主键(前端传入)
     */
    @QueryWrapperConfig(ignore = true)
    private String analysisId;

    /**
     * 款式工序分析主键列表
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
     * 款式主键
     */
    private String modelId;
    /**
     * 精准匹配
     */
    private String eqModelId;

    /**
     * @describe 不等于的款式主键
     **/
    private String neModelId;

    /**
     * 款式主键列表
     */
    private List<String> modelIdList;

    /**
     * 阶段
     */
    private Integer stage;

    /**
     * 阶段列表
     * */
    private List<Integer> stageList;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 状态列表
     * */
    private List<Integer> statusList;

    /**
     * 冻结状态(0未冻结|1已冻结)
     */
    private Boolean freezeStatus;

    /**
     * 创建人
     */
    private String creator;
    /**
     * 精准匹配
     */
    private String eqCreator;

    /**
     * 创建人名称
     */
    private String createName;
    /**
     * 精准匹配
     */
    private String eqCreateName;

    /**
     * 修改人
     */
    private String updater;
    /**
     * 精准匹配
     */
    private String eqUpdater;

    /**
     * 修改人名称
     */
    private String updateName;
    /**
     * 精准匹配
     */
    private String eqUpdateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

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
     * 款号
     */
    @QueryWrapperConfig(ignore = true)
    private String modelCode;

    /**
     * 款式类型
     */
    @QueryWrapperConfig(ignore = true)
    private String styleClassifyName;

    /**
     * 品牌名称
     */
    @QueryWrapperConfig(ignore = true)
    private String brandName;

    /**
     * 季节
     */
    @QueryWrapperConfig(ignore = true)
    private String quarterDictionaryDetailCode;

    /**
     * @describe 品牌主键
     **/
    @QueryWrapperConfig(ignore = true)
    private String brandId;

    /**
     * @describe 创建时间
     **/
    @QueryWrapperConfig(ignore = true)
    private List<LocalDateTime> rangeDatetime;

    /**
     * 不等于的货号
     */
    @QueryWrapperConfig(ignore = true)
    private String articleNo;


    /**
     * 款式类型主键
     */
    @QueryWrapperConfig(ignore = true)
    private String styleClassifyId;

    /**
     * 货号状态
     */
    @QueryWrapperConfig(ignore = true)
    private Integer articleStatus;

    /**
     * 阶段编码
     */
    @QueryWrapperConfig(ignore = true)
    private String stageDictionaryDetailCode;

    /**
     * 工序代码
     */
    @QueryWrapperConfig(ignore = true)
    private String processCode;

    /**
     * 工序名称
     */
    @QueryWrapperConfig(ignore = true)
    private String processName;

    /**
     * 部件
     */
    @QueryWrapperConfig(ignore = true)
    private String component;

    /**
     * 工段
     */
    @QueryWrapperConfig(ignore = true)
    private String workshop;


    /**
     * 禁用启用标志
     */
    @QueryWrapperConfig(ignore = true)
    private Integer disableFlag;


    /**
     * 审核标志
     */
    @QueryWrapperConfig(ignore = true)
    private Integer auditFlag;

    /**
     * 审核状态
     */
    @QueryWrapperConfig(ignore = true)
    private Integer auditStatus;

    /**
     * 审核提交状态(0-未提交,1-已提交)
     * */
    @QueryWrapperConfig(ignore = true)
    private Integer auditSubmitFlag;

    /**
     * 工价创建标志
     * */
    @QueryWrapperConfig(ignore = true)
    private Integer priceCreateFlag;

    /**
     * 工价确认标志
     * */
    @QueryWrapperConfig(ignore = true)
    private Integer priceConfirmFlag;

    /**
     * 同步工价页签标识
     * */
    @QueryWrapperConfig(ignore = true)
    private Integer syncPriceFlag;


    /**
     * 是否存在派工的状态(0-否,1-是,2-部分同步)
     */
    private Integer existDispatchFlag;


    /**
     * 工价创建标签
     */
    @QueryWrapperConfig(ignore = true)
    private String priceCreateTag;

    /**
     * 款号-模糊查询
     */
    @QueryWrapperConfig(ignore = true)
    private String likeModelCode;

    /**
     * 货号-模糊
     */
    @QueryWrapperConfig(ignore = true)
    private String likeArticleNo;

    /**
     * 生产货号
     */
    @QueryWrapperConfig(ignore = true)
    private String produceArticleNo;

    /**
     * 版本号
     */
    @QueryWrapperConfig(ignore = true)
    private Integer versionNumber;

    /**
     * 套装标识单个(T1,T2)
     * */
    private String suit;


    /**
     * 货号状态主键
     */
    @QueryWrapperConfig(ignore = true)
    private String articleStatusId;

    /**
     * 功能类型
     */
    @QueryWrapperConfig(ignore = true)
    private Integer functionType;
}
