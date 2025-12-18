package com.cnatii.mom.common.account.dto.query;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.io.Serial;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 公共按钮表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-03-06
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class CommonButtonQueryDto extends CommonQueryDto implements Serializable {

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
     * 订单系数主键
     */
    private String id;

    /**
     * 订单系数主键列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;
    /**
    * 精准匹配
    */
    private String  eqTenantId;

    /**
     * 公共按钮代码
     */
    private String commonButtonCode;
    /**
    * 精准匹配
    */
    private String  eqCommonButtonCode;

    /**
     * 公共按钮名称
     */
    private String commonButtonName;
    /**
    * 精准匹配
    */
    private String  eqCommonButtonName;

    /**
     * 按钮名称列表
     * */
    private List<String> buttonNameList;

    /**
     * 公共按钮类型(1-页面按钮,2-行内按钮)
     */
    private Integer commonButtonType;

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

}
