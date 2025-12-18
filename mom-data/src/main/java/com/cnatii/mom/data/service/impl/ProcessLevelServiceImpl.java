package com.cnatii.mom.data.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.data.dto.query.DataProcessLevelQueryDto;
import com.cnatii.mom.common.data.dto.view.DataProcessLevelViewDto;
import com.cnatii.mom.common.enums.data.Source;
import com.cnatii.mom.data.biz.ProcessLevelBiz;
import com.cnatii.mom.data.entity.ProcessLevel;
import com.cnatii.mom.data.mapper.ProcessLevelMapper;
import com.cnatii.mom.data.service.ProcessLevelService;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 工序等级 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Service
public class ProcessLevelServiceImpl implements ProcessLevelService {

    private final ProcessLevelBiz biz;

    @Autowired
    public ProcessLevelServiceImpl(ProcessLevelBiz biz) {
        this.biz = biz;
    }


    /**
     * 查询工序等级列表    实现方法
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataProcessLevelViewDto}>
     */
    @Override
    public List<DataProcessLevelViewDto> queryList(DataProcessLevelQueryDto queryDto) {

        List<ProcessLevel> processLevelList = biz.queryList(queryDto);
        if (CollUtil.isEmpty(processLevelList)) {
            return null;
        }
        List<DataProcessLevelViewDto> dataProcessLevelViewDtoList = ProcessLevelMapper.INSTANCE.entityList2ViewDtoList(processLevelList);
        initListResult(dataProcessLevelViewDtoList);

        return dataProcessLevelViewDtoList;
    }

    /**
     * 分页查询工序等级    实现方法
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link DataProcessLevelViewDto}>
     */
    @Override
    public PageInfo<DataProcessLevelViewDto> queryPage(DataProcessLevelQueryDto queryDto) {
        PageInfo<DataProcessLevelViewDto> pageInfo = biz.queryProcessLevelPage(queryDto);
        if (pageInfo == null) {
            return null;
        }
        initListResult(pageInfo.getList());
        return pageInfo;
    }


    /**
     * 初始化列表查询结果
     *
     * @param viewDtoList 查看dto列表
     */
    private void initListResult(List<DataProcessLevelViewDto> viewDtoList) {
        if (CollUtil.isNotEmpty(viewDtoList)) {
            for (DataProcessLevelViewDto viewDto : viewDtoList) {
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
