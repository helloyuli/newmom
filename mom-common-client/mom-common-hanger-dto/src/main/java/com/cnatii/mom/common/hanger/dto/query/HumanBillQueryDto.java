package com.cnatii.mom.common.hanger.dto.query;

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
 * 手工打菲DTO
 * </p>
 *
 * @author csy
 * @since 2024-07-06
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class HumanBillQueryDto extends CommonQueryDto implements Serializable {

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
     * 手工打菲主键
     */
    private String id;

    /**
     * 手工打菲主键列表
     */
    @QueryWrapperConfig(field = "id", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;


    /**
     * 吊挂产线ID
     */
    private String lineId;


    /**
     * 吊挂产线名称
     */
    private String lineName;


    /**
     * 吊挂产线编号
     */
    private String lineCode;


    /**
     * 款号
     */
    private String modelCode;

    /**
     * 款号-模糊
     */
    @QueryWrapperConfig(field = "model_code", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String fqModelCode;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 货号列表
     */
    @QueryWrapperConfig(field = "article_no", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> articleNoList;

    /**
     * 货号-模糊
     */
    @QueryWrapperConfig(field = "article_no", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String fqArticleNo;

    /**
     * 尺码
     */
    private String measures;


    /**
     * 颜色
     */
    private String color;

    /**
     * 颜色-模糊
     */
    @QueryWrapperConfig(field = "color", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String fqColor;

    /**
     * 顺序号
     */
    private Integer nextId;
    /**
     * 顺序号列表
     */
    @QueryWrapperConfig(field = "next_id", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<Integer> nextIdList;

    /**
     * 总件数
     */
    private Integer number;

    /**
     * 校准状态(默认0:未同步|1:已同步)
     */
    private Boolean alignStatus;

    /**
     * 同步人
     */
    private String alignUpdater;

    /**
     * 同步时间
     */
    private LocalDateTime alignTime;

    /**
     * 单件流生成状态(默认0:未生成|1:已生成)
     */
    private Boolean makeStatus;

    /**
     * 单件流生成人
     */
    private String makeUpdater;

    /**
     * 单件流生成时间
     */
    private LocalDateTime makeTime;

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
    @QueryWrapperConfig(field = "create_time", queryWrapperEnum = QueryWrapperEnum.GE)
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    @QueryWrapperConfig(field = "create_time", queryWrapperEnum = QueryWrapperEnum.LE)
    private LocalDateTime endCreateTime;
}
