package com.cnatii.mom.common.system.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * DTO
 * </p>
 *
 * @author zhuangwj
 * @since 2024-12-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class SystemFunctionQueryDto extends CommonQueryDto implements Serializable {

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
     * 主键列表
     */
    private List<String> idList;
    /**
     * 功能代码
     */
    private String functionPath;
    /**
     * 功能代码
     */
    private List<String> functionPathList;
    /**
     * 功能代码
     */
    @QueryWrapperConfig(field = "function_path", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String likeFunctionPath;


    /**
     * 功能名称
     */
    private String functionName;

    /**
     * 模块类型
     */
    private String moduleType;

}
