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
 * 研发机构属性库DTO
 * </p>
 *
 * @author csy
 * @since 2025-06-05
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class AgencyNatureQueryDto extends CommonQueryDto implements Serializable {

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
     * 用户ID
     */
    private String userId;

    /**
     * 用户ID列表
     */
    private List<String> userIdList;

    /**
     * 用户名称
     */
    private String userName;

    /**
     * 员工名称(模糊)
     */
    @QueryWrapperConfig(field = "user_name", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String likeUserName;

    /**
     * 员工工号
     */
    private String workNo;

    /**
     * 员工工号(模糊)
     */
    @QueryWrapperConfig(field = "work_no", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String likeWorkNo;

    /**
     * 姓名|工号组合查询(模糊)
     */
    @QueryWrapperConfig(ignore = true)
    private String userNameNo;

    /**
     * 机构编号
     */
    private String agencyCode;

    /**
     * 品牌ID组
     */
    private String brandId;


    /**
     * 品名ID组
     */
    private String styleClassifyId;


    /**
     * 针梭织类型(字典)
     */
    private String knittingCode;


    /**
     * 上下装类型(字典)
     */
    private String clothingTypeCode;


    /**
     * 性别类型(字典)
     */
    private String genderTypeCode;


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

}
