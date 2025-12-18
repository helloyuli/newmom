package com.cnatii.mom.common.system.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 功能菜单映射DTO
 * </p>
 *
 * @author WangY
 * @since 2024-12-26
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class SystemFunctionMenuMapQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;

    /**
     * 功能ID
     */
    private String functionId;


    /**
     * 功能代码
     */
    private String functionPath;
    /**
     * 功能代码
     */
    private List<String> functionPathList;


    /**
     * 菜单主键
     */
    private String menuCode;


    /**
     * 菜单名称
     */
    private String menuName;

}
