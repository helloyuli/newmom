package com.cnatii.mom.common.hanger.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 检修疵点记录表DTO
 * </p>
 *
 * @author csy
 * @since 2023-12-04
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class OverhaulFlawQueryDto extends CommonQueryDto implements Serializable {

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
     * 检修疵点工序主键
     */
    private String id;

    /**
     * 检修疵点工序主键列表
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
     * 产线ID
     */
    private String lineId;

    /**
     * 产线ID
     */
    private List<String> lineIdList;
    /**
     * 工序对应人机排位站位ID
     */
    private String stationId;
    /**
     * 精准匹配
     */
    private String eqStationId;

    /**
     * 工序对应人机排位站位编码
     */
    private String stationCode;
    /**
     * 精准匹配
     */
    private String eqStationCode;

    /**
     * 工序对应人机排位站位名称
     */
    private String stationName;
    /**
     * 精准匹配
     */
    private String eqStationName;

    /**
     * 检修ID
     */
    private String overhaulId;
    /**
     * 精准匹配
     */
    private String eqOverhaulId;

    /**
     * 检修工序ID
     */
    private String processLibId;

    private List<String> processLibIdList;
    /**
     * 精准匹配
     */
    private String eqProcessLibId;

    /**
     * 检修工序名称
     */
    private String processLibName;
    /**
     * 精准匹配
     */
    private String eqProcessLibName;

    /**
     * 检修工序编码
     */
    private String processLibCode;
    /**
     * 精准匹配
     */
    private String eqProcessLibCode;

    /**
     * 工序顺序号
     */
    private Integer sortNum;

    /**
     * 检修疵点ID
     */
    private String flawId;
    /**
     * 精准匹配
     */
    private String eqFlawId;
    /**
     * 检修疵点IDs
     */
    private List<String> flawIdList;

    /**
     * 检修疵点名称
     */
    private String flawName;
    /**
     * 精准匹配
     */
    private String eqFlawName;

    /**
     * 检修疵点编码
     */
    private String flawCode;
    /**
     * 精准匹配
     */
    private String eqFlawCode;

    /**
     * 检修是否完成(0:否|1:是)
     */
    private Boolean finishStatus;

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
     * 产线类型
     */
    private Integer lineType;

    /**
     * 款号
     */
    private String modelCode;


    /**
     * 款号集合
     */
    private List<String> modelCodeList;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 尺码
     */
    private String measures;

    private String workNo;
    private String userName;

}
