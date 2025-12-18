package com.cnatii.mom.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.system.dto.add.SystemAppWhiteAddDto;
import com.cnatii.mom.system.biz.AppWhiteBiz;
import com.cnatii.mom.system.entity.AppWhite;
import com.cnatii.mom.system.mapper.AppWhiteMapper;
import com.cnatii.mom.system.service.AppWhiteService;
import com.cnatii.mom.system.vo.input.AppWhiteBatchPostVo;
import com.cnatii.mom.system.vo.input.AppWhitePostVo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 应用接口白名单 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-09-20
 */
@Service
@RequiredArgsConstructor
public class AppWhiteServiceImpl implements AppWhiteService {

    private final AppWhiteBiz biz;

    /**
     * 批量添加
     *
     * @param appWhiteBatchPostVo 应用程序白批后vo
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/09/25 15:51:52
     */
    @Override
    public Boolean batchAdd(AppWhiteBatchPostVo appWhiteBatchPostVo) {
        // 先全部删除
        QueryWrapper<AppWhite> updateWrapper = new QueryWrapper<>();
        updateWrapper.eq("authorize_id", appWhiteBatchPostVo.getAuthorizeId());
        biz.remove(updateWrapper);

        // 批量添加
        // 重新组装授权应用ID
        List<AppWhitePostVo> postAppWhiteVos = appWhiteBatchPostVo.getPostAppWhiteVos();
        for (AppWhitePostVo appWhitePostVo:postAppWhiteVos){
            appWhitePostVo.setAuthorizeId(appWhiteBatchPostVo.getAuthorizeId());
        }

        // 批量保存白名单
        List<SystemAppWhiteAddDto> addDto = AppWhiteMapper.INSTANCE.postVo2DtoBatch(postAppWhiteVos);

        for (SystemAppWhiteAddDto systemAppWhiteAddDto : addDto) {
            systemAppWhiteAddDto.setId(null);
            systemAppWhiteAddDto.setTenantId(TenantEnum.CHANGTING.getCode());
        }
        return biz.batchAdd(addDto);
    }
}
