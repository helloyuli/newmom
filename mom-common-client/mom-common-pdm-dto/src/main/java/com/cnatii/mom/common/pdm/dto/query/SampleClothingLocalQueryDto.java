package com.cnatii.mom.common.pdm.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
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
 * 样衣库位表DTO
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class SampleClothingLocalQueryDto extends CommonQueryDto implements Serializable {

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
     * 款式id
     */
    private String modelId;

    /**
     * 款式id列表
     */
    private List<String> modelIdList;

    /**
     * 款式code
     */
    private String modelCode;

    /**
     * 款式code-模糊
     */
    private String likeModelCode;

    /**
     * 样衣状态 1-在库 2-出库 3-借出
     */
    private Integer status;

    /**
     * 出库备注
     */
    private String memo;


    /**
     * 库位主键
     */
    private String localId;

    /**
     * 库位主键列表
     */
    private List<String> localIdList;


    /**
     * 库位代码
     */
    private String localCode;


    /**
     * 样衣编号
     */
    private String sampleNo;

    /**
     * 样衣编号-模糊
     */
    private String likeSampleNo;

    /**
     * 样衣编号列表
     */
    private List<String> sampleNoList;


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
     * 装箱明细-批量操作
     */
    private List<Integer> statusList;

    /**
     * 装箱码
     */
    private String packingCode;

    /**
     * 是否装箱查询
     */
    @Builder.Default
    @QueryWrapperConfig(ignore = true)
    private Boolean isPackingQuery = false;
}
