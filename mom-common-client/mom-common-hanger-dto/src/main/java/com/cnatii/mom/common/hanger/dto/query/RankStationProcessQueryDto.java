package com.cnatii.mom.common.hanger.dto.query;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.io.Serial;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 人机排位站位工序表DTO
 * </p>
 *
 * @author WangY
 * @since 2023-11-26
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class RankStationProcessQueryDto extends CommonQueryDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 人机排位站位表
     */
    private String id;

    /**
     * 人机排位站位表列表
     */
    private List<String> idList;

    private String neId;

    /**
     * 租户号
     */
    private String tenantId;
    /**
    * 精准匹配
    */
    private String  eqTenantId;

    /**
     * 人机排位主表主键
     */
    private String rankId;
    /**
    * 精准匹配
    */
    private String  eqRankId;

    /**
     * 人机排位主表主键
     * */
    private List<String> rankIdList;

    /**
     * 人机排位站位表主键
     */
    private String rankStationId;
    /**
    * 精准匹配
    */
    private String  eqRankStationId;

    /**
     * 人机排位站位表主键
     * */
    private List<String> rankStationIdList;

    /**
     * 不等于的人机排位站位表主键
     * */
    private String neRankStationId;

    /**
     * 款式主键
     */
    private String modelId;
    /**
    * 精准匹配
    */
    private String  eqModelId;

    /**
     * 款式代码
     */
    private String modelCode;
    /**
    * 精准匹配
    */
    private String  eqModelCode;

    /**
     * 货号
     */
    private String articleNo;
    /**
    * 精准匹配
    */
    private String  eqArticleNo;

    /**
     * 工序主键
     */
    private String processId;
    /**
    * 精准匹配
    */
    private String  eqProcessId;

    /**
     * 工序主键列表
     * */
    private List<String> processIdList;

    /**
     * 工序名称
     */
    private String processName;
    /**
    * 精准匹配
    */
    private String  eqProcessName;

    /**
     * 产线类型
     */
    private Integer lineType;

    /**
     * 工序顺序号
     */
    private Integer sortNum;

    /**
     * 标准工时
     */
    private Integer standTime;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 创建人
     */
    private String creator;
    /**
    * 精准匹配
    */
    private String  eqCreator;

    /**
     * 创建人名称
     */
    private String createName;
    /**
    * 精准匹配
    */
    private String  eqCreateName;

    /**
     * 修改人
     */
    private String updater;
    /**
    * 精准匹配
    */
    private String  eqUpdater;

    /**
     * 修改人名称
     */
    private String updateName;
    /**
    * 精准匹配
    */
    private String  eqUpdateName;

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
     * 下一道工序主键
     * */
    private String nextProcessId;

    /**
     * 上一个工序的主键
     * */
    private String beforeProcessId;

    /**
     * 工序顺序号 集合
     */
    private List<Integer> sortNumList;

    /**
     * 工序代码
     */
    private String processCode;

    /**
     * 工序代码列表
     * */
    private List<String> processCodeList;
}
