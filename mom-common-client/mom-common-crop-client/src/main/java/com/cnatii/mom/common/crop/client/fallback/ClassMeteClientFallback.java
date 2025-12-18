package com.cnatii.mom.common.crop.client.fallback;

import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.crop.client.ClassMeteClient;
import com.cnatii.mom.common.crop.dto.add.ClassMeteAddDto;
import com.cnatii.mom.common.crop.dto.query.ClassMeteQueryDto;
import com.cnatii.mom.common.crop.dto.view.ClassMeteViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 裁剪班组分配
 * </p>
 *
 * @author leon
 * @since 2023-10-12
 */
@Component
public class ClassMeteClientFallback implements ClassMeteClient {

    @Override
    public Boolean batchAdd(List<ClassMeteAddDto> list) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public Boolean delByCropPlanId(String cropPlanId) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public ClassMeteViewDto queryByCropPlanId(String cropPlanId) {
        throw new ServiceException();
    }

    @Override
    public List<ClassMeteViewDto> queryList(ClassMeteQueryDto queryDto) {
            throw new RuntimeException("访问接口异常");
    }


}
