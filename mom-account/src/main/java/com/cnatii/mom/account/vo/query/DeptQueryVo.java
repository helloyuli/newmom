package com.cnatii.mom.account.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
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
 * 部门表VO
 * </p>
 *
 * @author liyang
 * @since 2023-09-11
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "部门表VO")
public class DeptQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)", example = "1")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)", example = "20")
    private Integer size;

    @Schema(description = "部门序号")
    private String id;

    @Schema(description = "部门序号列表")
    private List<String> idList;

    @Schema(description = "部门名称")
    private String name;

    @Schema(description = "部门编码")
    private String deptCode;

    @Schema(description = "部门编码集合")
    private List<String> deptCodeList;

    @Schema(description = "部门等级")
    private Byte deptLevel;
    /**
     * 部门类型 DeptTypeEnum
     */
    private Integer deptType;

    @Schema(description = "部门层级代码")
    private String wholeCode;

    @Schema(description = "部门层级代码集合")
    private List<String> wholeCodeList;

    @Schema(description = "上级部门序号")
    private String parentId;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

    /**
     * 工段id
     */
    @Schema(description = "工段id")
    private String workshopId;

    /**
     * 工段名称
     */
    @Schema(description = "工段名称")
    private String workshopName;

    /**
     * 产线id
     */
    @Schema(description = "产线id")
    private String lineId;
}
