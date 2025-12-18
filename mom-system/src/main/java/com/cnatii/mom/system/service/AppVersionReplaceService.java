package com.cnatii.mom.system.service;

import com.cnatii.mom.common.system.dto.add.AppVersionReplaceAddDto;
import com.cnatii.mom.common.system.dto.modify.AppVersionReplaceModifyDto;
import com.cnatii.mom.common.system.dto.query.AppVersionReplaceQueryDto;
import com.cnatii.mom.common.system.dto.view.AppVersionReplaceViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 应用版本更新表 服务类
 * </p>
 *
 * @author hcy
 * @since 2023-10-25
 */
public interface AppVersionReplaceService {
    /**
     * 新增应用版本更新表信息
     *
     * @param addAppVersionReplaceDto 新增应用版本更新表信息
     * @return 新增应用版本更新表信息
     */
    Boolean add(AppVersionReplaceAddDto addAppVersionReplaceDto);
}
