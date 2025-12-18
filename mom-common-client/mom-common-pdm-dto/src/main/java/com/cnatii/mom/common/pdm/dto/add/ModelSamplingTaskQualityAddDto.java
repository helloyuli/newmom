package com.cnatii.mom.common.pdm.dto.add;

import cn.hutool.json.JSONObject;
import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 打样管理样衣质检返工表DTO
 * </p>
 *
 * @author hcy
 * @since 2025-06-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelSamplingTaskQualityAddDto implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 是否跳过自动填充数据（更新人，更新时间等）
     */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式id
     */
    private String modelId;

    /**
     * 款式编码
     */
    private String modelCode;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 色域信息
     */
    private String colourDetails;

    /**
     * 打样任务id
     */
    private String sampleingTaskId;

    /**
     * 部位
     */
    private String partName;

    /**
     * 部位编码
     */
    private String partCode;

    /**
     * 其他部位
     */
    private String otherPartName;

    /**
     * 疵点
     */
    private String defectName;

    /**
     * 疵点编码
     */
    private String defectCode;

    /**
     * 其他疵点
     */
    private String otherDefectName;

    /**
     * 备注
     */
    private String memo;

    /**
     * 质检返工时间
     */
    private LocalDate qualityTime;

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
     * 部位代码列表
     * */
    private List<String> partCodeList;

    /**
     * 疵点列表
     * */
    private List<String> defectCodeList;

    /**
     * 疵点列表
     * */
    private List<JSONObject> partDefectRelations;

    /**
     * 套装标识单个
     */
    private String suit;


}
