package com.cnatii.mom.data.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.dto.add.DataComponentAddDto;
import com.cnatii.mom.common.data.dto.modify.DataComponentModifyDto;
import com.cnatii.mom.common.data.dto.query.DataComponentQueryDto;
import com.cnatii.mom.common.data.dto.view.DataComponentViewDto;
import com.cnatii.mom.common.enums.data.Source;
import com.cnatii.mom.data.biz.ComponentBiz;
import com.cnatii.mom.data.entity.Component;
import com.cnatii.mom.data.mapper.ComponentMapper;
import com.cnatii.mom.data.service.ComponentService;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 部件 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Service
public class ComponentServiceImpl implements ComponentService {

    private final ComponentBiz biz;

    @Autowired
    public ComponentServiceImpl(ComponentBiz biz) {
        this.biz = biz;
    }


    /**
     * 创建组件
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean createComponent(DataComponentAddDto addDto) {
        checkCode(addDto.getCode(), null);
        return biz.add(addDto);
    }

    /**
     * 修改零部件
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean modifyComponent(DataComponentModifyDto modifyDto) {
        checkCode(modifyDto.getCode(), modifyDto.getId());
        return biz.update(modifyDto);
    }

    /**
     * 列表查询部件    实现方法
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataComponentViewDto}>
     */
    @Override
    public List<DataComponentViewDto> queryList(DataComponentQueryDto queryDto) {

        List<Component> componentList = biz.queryList(queryDto);
        if (CollUtil.isEmpty(componentList)) {
            return null;
        }
        List<DataComponentViewDto> viewDtoList = ComponentMapper.INSTANCE.entityList2ViewDtoList(componentList);
        initListResult(viewDtoList);
        return viewDtoList;
    }

    /**
     * 分页查询部件    实现方法
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link DataComponentViewDto}>
     */
    @Override
    public PageInfo<DataComponentViewDto> queryPage(DataComponentQueryDto queryDto) {

        PageInfo<DataComponentViewDto> pageInfo = biz.queryComponentPage(queryDto);
        if (pageInfo == null) {
            return null;
        }
        initListResult(pageInfo.getList());
        return pageInfo;
    }

    /**
     * 校验代码
     *
     * @param code 密码
     * @param neId ne id
     */
    private void checkCode(String code, String neId) {
        if (StrUtil.isBlank(code)) {
            return;
        }
        List<Component> componentList = biz.queryList(DataComponentQueryDto.builder().eqCode(code).neId(neId).build());
        if (CollUtil.isNotEmpty(componentList)) {
            throw new ServiceException("部件代码重复");
        }
    }


    /**
     * 初始化列表查询结果
     *
     * @param viewDtoList 查看dto列表
     */
    private void initListResult(List<DataComponentViewDto> viewDtoList) {
        if (CollUtil.isNotEmpty(viewDtoList)) {
            for (DataComponentViewDto viewDto : viewDtoList) {
                viewDto.setSourceName(Source.getNameByCode(viewDto.getSource()));
                if (Source.INSERT.getCode().equals(viewDto.getSource())) {
                    viewDto.setNeedOperation(Boolean.TRUE);
                } else {
                    viewDto.setNeedOperation(Boolean.FALSE);
                }
            }
        }
    }
}
