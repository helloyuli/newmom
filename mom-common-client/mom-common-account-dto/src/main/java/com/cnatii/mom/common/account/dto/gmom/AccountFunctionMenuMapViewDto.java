package com.cnatii.mom.common.account.dto.gmom;

import com.cnatii.mom.common.entity.vo.BasicVO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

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
public class AccountFunctionMenuMapViewDto extends BasicVO {

    private static final long serialVersionUID = 1L;
    private String id;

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
    private String functionName;

    /**
     * 菜单主键
     */
    private String menuCode;

    /**
     * 菜单名称
     */
    private String menuName;
    /**
     * 是否统计次数
     */
    private Boolean statisticsEnabled;
}
