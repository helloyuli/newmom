package com.cnatii.mom.common.system.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.time.LocalDate;
import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * DTO
 * </p>
 *
 * @author zhuangwj
 * @since 2024-09-10
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class UserUsedDailyQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;

    private Integer id;

    /**
     * 账号
     */
    private String workNo;


    /**
     * 用户名
     */
    private String userName;


    /**
     * 用户类型
     */
    private Integer userType;

    /**
     * 菜单名称
     */
    private String moduleName;


    /**
     * 功能路径
     */
    private String functionPath;

    /**
     * 功能名称
     */
    private String functionName;

    /**
     * 使用日期
     */
    private LocalDate usedDate;
    /**
     * 使用日期(年月日)
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> usedDates;

    /**
     * 使用日期
     */
    @QueryWrapperConfig(field = "used_date", queryWrapperEnum = QueryWrapperEnum.GE)
    private LocalDate startUsedDate;

    /**
     * 使用日期
     */
    @QueryWrapperConfig(field = "used_date", queryWrapperEnum = QueryWrapperEnum.LE)
    private LocalDate endUsedDate;

}
