package com.cnatii.mom.common.system.dto.view;

import com.alibaba.fastjson2.JSONObject;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 消息预警规则表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-08-05
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class WarningRoleViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 规则代码
     */
    private String roleCode;

    /**
     * 规则名称
     */
    private String roleName;

    /**
     * 规则内容
     */
    private JSONObject roleItem;

    /**
     * 通知岗位
     */
    private List<String> noticePost;

    /**
     * 指定用户
     */
    private List<String> noticeUser;

    /**
     * 指定用户对象列表
     * */
    private transient List<Map<String, Object>> noticeUserVoList;

    /**
     * 是否通知目标班组长(0-否,1-是)
     */
    private Integer noticeTeamLeaderFlag;

    /**
     * 规则开关(0-关闭,1-开启)
     */
    private Integer openFlag;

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


    /**
     * 时间区间列表
     */
    private List<WarningRoleTimeViewDto> timeList;

    /**
     * 预警周期
     * */
    private Integer warningCycle;

    /**
     * 预警周期单位
     * */
    private String warningCycleUnit;

    /**
     * 所有区间时长
     * */
    private Long sumAreaHour;


    /**
     * 最后警告时间
     */
    private LocalDateTime lastWarningTime;

    /**
     * 规则选项列表
     */
    private List<Map<String, String>> roleItemList;
}
