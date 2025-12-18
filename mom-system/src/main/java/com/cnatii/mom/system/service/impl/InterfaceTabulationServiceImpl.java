package com.cnatii.mom.system.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.system.dto.add.InterfaceTabulationAddDto;
import com.cnatii.mom.common.system.dto.modify.InterfaceTabulationModifyDto;
import com.cnatii.mom.common.system.dto.query.InterfaceTabulationQueryDto;
import com.cnatii.mom.common.system.dto.view.InterfaceTabulationViewDto;
import com.cnatii.mom.system.biz.InterfaceTabulationBiz;
import com.cnatii.mom.system.entity.InterfaceTabulation;
import com.cnatii.mom.system.service.InterfaceTabulationService;
import com.github.pagehelper.PageInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 接口列表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-09-24
 */
@Service
@RequiredArgsConstructor
public class InterfaceTabulationServiceImpl implements InterfaceTabulationService {

    private final InterfaceTabulationBiz biz;
    private final DataDictionaryDetailClient dataDictionaryDetailClient;


    /**
     * 添加
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/09/24 14:23:53
     */
    @Override
    public Boolean add(InterfaceTabulationAddDto addDto) {

        // 校验接口名称是否重复
        verifyInterfaceName(addDto.getInterfaceName(),null);

        // 保存数据
        return biz.add(addDto.setTenantId(TenantEnum.CHANGTING.getCode()));
    }

    /**
     * 验证接口名称
     *
     * @param interfaceName 需要验证的接口名称
     * @author lifuhao
     * @date 2024/09/24 14:27:56
     */
    private void verifyInterfaceName(String interfaceName,String id) {
        if (StrUtil.isNotBlank(interfaceName)){
            List<InterfaceTabulation> interfaceTabulations = biz.queryList(InterfaceTabulationQueryDto.builder().neId(id).interfaceName(interfaceName).build());
            if (CollUtil.isNotEmpty(interfaceTabulations)){
                throw new ServiceException("接口名称已存在，请重新输入！");
            }
        }
    }

    /**
     * 更新
     *
     * @param modifyDto 修改数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/09/24 14:26:20
     */
    @Override
    public Boolean update(InterfaceTabulationModifyDto modifyDto) {
        // 校验接口名称是否重复
        verifyInterfaceName(modifyDto.getInterfaceName(),modifyDto.getId());

        // 更新数据
        return biz.update(modifyDto);
    }

    /**
     * 查询界面制表页面
     *
     * @param queryInterfaceTabulationDto 查询界面制表数据
     * @return {@link PageInfo }<{@link InterfaceTabulationViewDto }>
     * @author lifuhao
     * @date 2024/09/24 16:53:24
     */
    @Override
    public PageInfo<InterfaceTabulationViewDto> queryInterfaceTabulationPage(InterfaceTabulationQueryDto queryInterfaceTabulationDto) {

        // 1.查询数据
        PageInfo<InterfaceTabulationViewDto> interfaceTabulationViewDtoPageInfo = biz.queryInterfaceTabulationPage(queryInterfaceTabulationDto);
        if(interfaceTabulationViewDtoPageInfo == null){
            return null;
        }

        // 2.获取数据字典 请求方式键值对
        Map<String, DataDictionaryDetailViewDto> dataDictionaryDetailViewDtoMap = new HashMap<>();
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient
                .queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.REQUEST_TYPE.getCode()).build());
        if (CollUtil.isNotEmpty(dataDictionaryDetailViewDtos)){
            dataDictionaryDetailViewDtoMap = dataDictionaryDetailViewDtos.stream().collect(Collectors.toMap(DataDictionaryDetailViewDto::getDictCode, Function.identity()));
        }

        // 3.处理数据
        for (InterfaceTabulationViewDto interfaceTabulationViewDto : interfaceTabulationViewDtoPageInfo.getList()) {

            // 请求方式名称
            if (dataDictionaryDetailViewDtoMap.containsKey(interfaceTabulationViewDto.getRequestType())){
                DataDictionaryDetailViewDto dataDictionaryDetailViewDto = dataDictionaryDetailViewDtoMap.get(interfaceTabulationViewDto.getRequestType());
                interfaceTabulationViewDto.setRequestTypeName(dataDictionaryDetailViewDto.getDictName());
            }
        }

        return interfaceTabulationViewDtoPageInfo;
    }
}
