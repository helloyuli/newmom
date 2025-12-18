package com.cnatii.mom.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.system.dto.add.AppVersionReplaceAddDto;
import com.cnatii.mom.system.biz.AppVersionReplaceBiz;
import com.cnatii.mom.system.entity.AppVersionReplace;
import com.cnatii.mom.system.service.AppVersionReplaceService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.Arrays;

/**
 * <p>
 * 应用版本更新表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2023-10-25
 */
@Service
public class AppVersionReplaceServiceImpl implements AppVersionReplaceService {

    @Resource
    private AppVersionReplaceBiz biz;

    @Override
    public Boolean add(AppVersionReplaceAddDto addAppVersionReplaceDto) {
        if (CommonStringUtils.isBlank(addAppVersionReplaceDto.getVersion())) {
            throw new ServiceException("版本号不能为空");
        }
        int[] split = Arrays.stream(addAppVersionReplaceDto.getVersion().split("\\.")).mapToInt(Integer::parseInt).toArray();
        if (split.length != 3) {
            throw new ServiceException("版本号格式不正确");
        }
        Arrays.stream(split).filter(s -> s > 99).findAny().ifPresent(s -> {
            throw new ServiceException("版本号格式不正确,最大位数99");
        });
        addAppVersionReplaceDto.setVersionNum(split[0] * 10000 + split[1] * 100 + split[2]);

        AppVersionReplace one = biz.getOne(new LambdaQueryWrapper<>(AppVersionReplace.class)
                .eq(AppVersionReplace::getClient, addAppVersionReplaceDto.getClient())
                .eq(AppVersionReplace::getClientId, addAppVersionReplaceDto.getClientId())
                .ge(AppVersionReplace::getVersionNum, addAppVersionReplaceDto.getVersionNum()));
        if (one != null) {
            throw new ServiceException("版本号不能降级，请检查版本号是否正确");
        }
        biz.add(addAppVersionReplaceDto);
        return true;
    }
}
