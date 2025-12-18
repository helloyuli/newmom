package com.cnatii.mom.common.product.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 款式信息-车缝派工DTO
 * </p>
 *
 * @author LiYang
 * @since 2024-06-12
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelDispatchHangerViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式基础信息主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 工序主键
     */
    private String processId;

    /**
     * 工序代码
     */
    private String processCode;

    /**
     * 工序名称
     */
    private String processName;

    /**
     * 派工人id,多个逗号隔开
     */
    private String userIds;

    /**
     * 派工人name,多个逗号隔开
     */
    private String userNames;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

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

    private String lineId;
    /**
     * 产线名称
     */
    private String lineName;


    private List<String> userIdList = new ArrayList<>();

    private List<String> userNameList = new ArrayList<>();

    private transient List<Map<String, Object>> userList = new ArrayList<>();

    private String deptId;

    /**
     * 颜色
     * */
    private String colourDetails;

    /**
     * 品牌
     * */
    private String brandName;

    /**
     * 季度
     * */
    private String quarterDictionaryDetailName;
}
