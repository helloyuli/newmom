package com.cnatii.mom.common.system.dto.view;

import com.cnatii.mom.common.entity.vo.BasicVO;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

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
public class UserUsedDailyViewDto extends BasicVO {

    private static final long serialVersionUID = 1L;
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
     * 点击频率
     */
    private Integer clickFrequency;

    /**
     * 登录日期
     */
    private LocalDate usedDate;


    /**
     * 租户编号
     */
    private String tenantId;

}
