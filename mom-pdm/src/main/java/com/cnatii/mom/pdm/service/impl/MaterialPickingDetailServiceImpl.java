package com.cnatii.mom.pdm.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.pdm.dto.add.MaterialPickingDetailAddDto;
import com.cnatii.mom.common.pdm.dto.query.MaterialPickingDetailQueryDto;
import com.cnatii.mom.pdm.biz.MaterialBiz;
import com.cnatii.mom.pdm.biz.MaterialPickingDetailBiz;
import com.cnatii.mom.pdm.entity.Material;
import com.cnatii.mom.pdm.entity.MaterialPickingDetail;
import com.cnatii.mom.pdm.service.MaterialPickingDetailService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 物料领料明细 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-07-01
 */
@Service
@RequiredArgsConstructor
public class MaterialPickingDetailServiceImpl implements MaterialPickingDetailService {

    private final MaterialPickingDetailBiz biz;
    private final MaterialBiz materialBiz;
    private final AccountUserClient accountUserClient;

    @Override
    public Boolean add(MaterialPickingDetailAddDto addDto) {

        int outboundSum = 0;
        List<MaterialPickingDetail> pickingDetails = biz.queryList(MaterialPickingDetailQueryDto.builder().pdmMaterialId(addDto.getPdmMaterialId()).build());
        if (CollUtil.isNotEmpty(pickingDetails)){
            outboundSum = pickingDetails.stream().mapToInt(MaterialPickingDetail::getOutboundNumber).sum();
        }

        Material material = materialBiz.queryById(addDto.getPdmMaterialId());

        //校验库存数量是否可领
        if (addDto.getOutboundNumber() + outboundSum > material.getInventoryNumber()){
            throw new ServiceException("可用库存不足");
        }

        //领料人
        AccountUserViewDto userViewDto = accountUserClient.getUserById(addDto.getPicker());
        if (ObjectUtil.isNotEmpty(userViewDto)){
            addDto.setPickerName(userViewDto.getName());
        }

        //数量赋值
        addDto.setInventoryNumber(material.getInventoryNumber());
        //剩余数量
        addDto.setSurplusNumber(material.getInventoryNumber() - outboundSum - addDto.getOutboundNumber());

        return biz.add(addDto);
    }
}
