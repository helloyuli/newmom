package com.cnatii.mom.system.service;

import com.cnatii.mom.common.system.dto.add.SystemAppAuthorizeAddDto;
import com.cnatii.mom.common.system.dto.modify.SystemAppAuthorizeModifyDto;
import com.cnatii.mom.common.system.dto.query.SystemAppAuthorizeQueryDto;
import com.cnatii.mom.common.system.dto.view.SystemAppAuthorizeViewDto;
import com.cnatii.mom.system.entity.AppAuthorize;
import com.cnatii.mom.system.vo.input.AppAuthorizePutStatusVo;
import com.github.pagehelper.PageInfo;

/**
 * <p>
 * 应用授权 服务类
 * </p>
 *
 * @author csy
 * @since 2023-09-17
 */
public interface AppAuthorizeService {

    /**
     * 添加
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/09/24 14:49:34
     */
    Boolean add(SystemAppAuthorizeAddDto addDto);

    /**
     * 更新
     *
     * @param modifyDto 修改数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/09/24 15:14:14
     */
    Boolean update(SystemAppAuthorizeModifyDto modifyDto);

    /**
     * 查询应用程序授权页面 (分页)
     *
     * @param queryAppAuthorizeDto 查询应用程序授权dto
     * @return {@link PageInfo }<{@link SystemAppAuthorizeViewDto }>
     * @author lifuhao
     * @date 2024/09/24 15:26:46
     */
    PageInfo<SystemAppAuthorizeViewDto> queryAppAuthorizePage(SystemAppAuthorizeQueryDto queryAppAuthorizeDto);

    /**
     * 更新状态
     *
     * @param putStatusVo 修改数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/09/24 16:02:57
     */
    Boolean updateStatus(AppAuthorizePutStatusVo putStatusVo);

    /**
     * 按id查询
     *
     * @param id 身份证件
     * @return {@link AppAuthorize }
     * @author lifuhao
     * @date 2024/09/25 11:14:11
     */
    SystemAppAuthorizeViewDto queryById(String id);
}
