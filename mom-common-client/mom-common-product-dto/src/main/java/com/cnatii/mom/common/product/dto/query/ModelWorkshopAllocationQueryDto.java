package com.cnatii.mom.common.product.dto.query;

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
 * 款式-加工方案-工段分配表DTO
 * </p>
 *
 * @author hcy
 * @since 2023-12-07
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelWorkshopAllocationQueryDto extends CommonQueryDto implements Serializable {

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
     * 排序
     */
    private Integer sort;
    /**
     * 款式加工方案裁片流向主键
     */
    private String id;

    /**
     * 款式加工方案裁片流向主键列表
     */
    private List<String> idList;

    /**
     * 款式基础信息主键
     */
    private String modelId;

    /**
     * 款式主键列表
     * */
    private List<String> modelIdList;
    /**
     * 精准匹配
     */
    private String eqModelId;

    /**
     * 款式加工方案主键
     */
    private String workSchemeId;
    /**
     * 精准匹配
     */
    private String eqWorkSchemeId;

    /**
     * 责任人id
     */
    private String accountUserId;
    /**
     * 精准匹配
     */
    private String eqAccountUserId;

    /**
     * 责任人name
     */
    private String accountUserName;

    /**
     * 分配类型(1-工段, 2-包装备注 --> type=2,工段相关的数据为空)
     */
    private Integer type;

    /**
     * 基础数据工段code
     */
    private String dataWorkshopCode;
    /**
     * 精准匹配
     */
    private String eqDataWorkshopCode;

    /**
     * 工段代码列表
     * */
    private List<String> dataWorkshopCodeList;

    /**
     * 基础数据工段主键
     */
    private String dataWorkshopId;

    /**
     * 基础数据工段主键
     */
    private List<String> dataWorkshopIdList;
    /**
     * 精准匹配
     */
    private String eqDataWorkshopId;

    /**
     * 基础数据工段名称
     */
    private String dataWorkshopName;

    /**
     * 基础数据工段-简称(缩写)
     */
    private String dataWorkshopAbbreviation;

    /**
     * 状态(1-待完善,2-待审核, 3-审核通过(已审核),4-审核不通过(拒绝))
     */
    private Integer status;
    /**
     * 状态(1-待完善,2-待审核, 3-审核通过(已审核),4-审核不通过(拒绝))
     */
    private Integer neStatus;
    /**
     * 状态列表
     */
    private List<Integer> statusList;

    /**
     * statuus=3,拒绝原因
     */
    private String rejectReason;

    /**
     * 完善时间(填写时间)
     */
    private LocalDateTime perfectTime;

    /**
     * 确认时间(审核确认时间)
     */
    private LocalDateTime confirmTime;

    /**
     * 确认时间开始
     * */
    private LocalDateTime startConfirmTime;

    /**
     * 确认时间结束
     * */
    private LocalDateTime endConfirmTime;

    /**
     * 计划完成时间
     */
    private LocalDateTime planCompleteTime;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;
}
