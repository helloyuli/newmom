package com.cnatii.mom.system.service;

import com.cnatii.mom.common.system.dto.add.InterfaceTabulationAddDto;
import com.cnatii.mom.common.system.dto.modify.InterfaceTabulationModifyDto;
import com.cnatii.mom.common.system.dto.query.InterfaceTabulationQueryDto;
import com.cnatii.mom.common.system.dto.view.InterfaceTabulationViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 接口列表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-09-24
 */
public interface InterfaceTabulationService {

    /**
     * 添加
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/09/24 14:17:39
     */
    Boolean add(InterfaceTabulationAddDto addDto);

    /**
     * 更新
     *
     * @param modifyDto 修改数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/09/24 14:26:13
     */
    Boolean update(InterfaceTabulationModifyDto modifyDto);

    /**
     * 查询界面制表页面
     *
     * @param queryInterfaceTabulationDto 查询界面制表数据
     * @return {@link PageInfo }<{@link InterfaceTabulationViewDto }>
     * @author lifuhao
     * @date 2024/09/24 16:53:16
     */
    PageInfo<InterfaceTabulationViewDto> queryInterfaceTabulationPage(InterfaceTabulationQueryDto queryInterfaceTabulationDto);
}
