package com.cnatii.mom.common.hanger.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 派工主表DTO
 * </p>
 *
 * @author WangY
 * @since 2025-03-13
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DispatchQueryDto extends CommonQueryDto implements Serializable {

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
     * 主键
     */
    private String id;

    /**
     * 主键列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;


    /**
     * 部门主键
     */
    private String deptId;

    /**
     * 部门主键集合
     */
    private List<String> deptIdList;


    /**
     * 部门名称
     */
    private String deptName;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款号
     */
    private String modelCode;


    /**
     * 款式分类主键
     */
    private String styleClassifyId;


    /**
     * 款式分类名称
     */
    private String styleClassifyName;


    /**
     * 货号
     */
    private String articleNo;


    /**
     * 颜色
     */
    private String color;


    /**
     * 状态(0-未派工,1-已派工,2-已完成)
     */
    private Integer status;

    /**
     * 状态(0-未派工,1-已派工,2-已完成)
     */
    private List<Integer> statusList;

    /**
     * 不等于的状态
     * */
    private Integer neStatus;

    /**
     * 开始生产日期
     */
    private LocalDateTime productStartDate;

    /**
     * 开始生产日期
     */
    private LocalDateTime leProductStartDate;

    /**
     * 结束生产日期
     */
    private LocalDateTime productEndDate;

    /**
     * 创建人
     */
    private String creator;


    /**
     * 创建人名称
     */
    private String createName;


    /**
     * 修改人
     */
    private String updater;


    /**
     * 修改人名称
     */
    private String updateName;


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
     * 是否为报工查询
     */
    private Boolean reportSelect;

    /**
     * 查询参数(款号，品名，货号)
     * */
    private String selectParam;

    /**
     * 报工用户主键
     * */
    private String userId;


    /**
     * 关键工序标志
     */
    private Integer importantProcessFlag;

    /**
     * 工序代码
     * */
    private String processCode;

    /**
     * 工序代码列表
     * */
    private List<String> processCodeList;

    /**
     * 不等于的工序代码列表
     * */
    private List<String> neProcessCodeList;



    /**
     * 工序名称
     * */
    private String processName;


    /**
     * 菲票主键
     * */
    private String instructFormPrintId;

    /**
     * 人机/派工工序流主键
     * */
    private String rankProcessFlowId;

    /**
     * 货号(模糊查询)
     * */
    @QueryWrapperConfig(field = "article_no",queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String articleNoLike;

    /**
     * 停用标志(0-启用,1-停用)
     * */
    private Integer disableFlag;

    /**
     * 季度-字典表详情-code
     * */
    private String quarterCode;

    /**
     * 品牌Id
     * */
    private String brandId;
}
