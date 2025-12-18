package com.cnatii.mom.common.product.dto.view;

import com.cnatii.mom.common.product.dto.view.other.CommonSelectDto;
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
 * 唛架配比批次表DTO
 * </p>
 *
 * @author WangY
 * @since 2023-09-25
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class MarkerPropBatchViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 唛架配比批次表主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式主键
     */
    private String styleId;

    /**
     * 批次编码
     */
    private String batchNo;

    /**
     * 批次名称
     * */
    private String batchName;


    /**
     * 批次备注
     */
    private String memo;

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
     * 货号列表
     * */
    private List<String> articleNoList;

    /**
     * 下拉数据集合
     * */
    private List<CommonSelectDto> selectList;


    /**
     * 合并规则品牌表id
     */
    private String mergingRuleBrandId;

    /**
     * 布种
     */
    private String partCode;

    /**
     * 推送并检查(0-未推送  1-已检查推送)
     */
    private Boolean checkPushStatus;

    /**
     * 检查推送人员
     */
    private String checkPushUser;
}
