package com.cnatii.mom.data.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.dto.add.DataDictionaryDetailAddDto;
import com.cnatii.mom.common.data.dto.modify.DataDictionaryDetailModifyDto;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.data.biz.DataDictionaryDetailBiz;
import com.cnatii.mom.data.entity.DictionaryDetail;
import com.cnatii.mom.data.mapper.DataDictionaryDetailMapper;
import com.cnatii.mom.data.service.DataDictionaryDetailService;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 数据字典详情表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Service
public class DataDictionaryDetailServiceImpl implements DataDictionaryDetailService {


    private final DataDictionaryDetailBiz biz;

    @Autowired
    public DataDictionaryDetailServiceImpl(DataDictionaryDetailBiz biz) {
        this.biz = biz;
    }


    /**
     * 新增字典详情     实现方法
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean insertDetail(DataDictionaryDetailAddDto addDto) {
        checkCode(addDto.getDictionaryCode(), null, addDto.getDictCode(), addDto.getDictName());
        return biz.add(addDto);
    }

    /**
     * 修改字典详情    实现方法
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean updateDetail(DataDictionaryDetailModifyDto modifyDto) {
        checkCode(modifyDto.getDictionaryCode(), modifyDto.getId(), modifyDto.getDictCode(), modifyDto.getDictName());
        return biz.update(modifyDto);
    }

    /**
     * 查询字典详情列表   实现方法
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataDictionaryDetailViewDto}>
     */
    @Override
    public List<DataDictionaryDetailViewDto> queryList(DataDictionaryDetailQueryDto queryDto) {
        List<DictionaryDetail> details = biz.queryList(queryDto);
        if (CollUtil.isEmpty(details)) {
            return null;
        }
        List<DataDictionaryDetailViewDto> viewDtoList = DataDictionaryDetailMapper.INSTANCE.entityList2ViewDtoList(details);
        initListResult(viewDtoList);
        return viewDtoList;
    }

    /**
     * 分页查询字典详情列表    实现方法
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link DataDictionaryDetailViewDto}>
     */
    @Override
    public PageInfo<DataDictionaryDetailViewDto> queryPage(DataDictionaryDetailQueryDto queryDto) {
        PageInfo<DataDictionaryDetailViewDto> pageInfo = biz.queryDataDictionaryDetailPage(queryDto);
        if (pageInfo == null) {
            return null;
        }
        initListResult(pageInfo.getList());
        return pageInfo;
    }

    /**
     * 查询字典详情
     *
     * @param queryDto 查询dto
     * @return 字典详情数据
     */
    @Override
    public DataDictionaryDetailViewDto queryByModel(DataDictionaryDetailQueryDto queryDto) {
        DictionaryDetail dictionaryDetail = biz.queryByModel(queryDto);
        if (dictionaryDetail == null) {
            return null;
        }
        return DataDictionaryDetailMapper.INSTANCE.entity2ViewDto(dictionaryDetail);
    }

    /**
     * 初始化列表结果
     *
     * @param viewDtoList 查看dto列表
     */
    private void initListResult(List<DataDictionaryDetailViewDto> viewDtoList) {
        if (CollUtil.isNotEmpty(viewDtoList)) {
            for (DataDictionaryDetailViewDto viewDto : viewDtoList) {
                if (Boolean.TRUE.equals(viewDto.getDefaultFlag())) {
                    viewDto.setNeedOperation(Boolean.FALSE);
                } else {
                    viewDto.setNeedOperation(Boolean.TRUE);
                }
            }
        }
    }

    /**
     * 校验代码是否唯一
     *
     * @param dictionaryCode dict id
     * @param neId           ne id
     * @param code           密码
     * @param dictName
     */
    private void checkCode(String dictionaryCode, String neId, String code, String dictName) {
        // 检查 CODE 是否重复
        List<DictionaryDetail> codeList = biz.queryList(
                DataDictionaryDetailQueryDto.builder()
                        .dictionaryCode(dictionaryCode)
                        .dictCode(code)
                        .neId(neId)
                        .build()
        );

        if (CollUtil.isNotEmpty(codeList)) {
            throw new ServiceException("代码重复");
        }

        // 检查 NAME 是否重复
        List<DictionaryDetail> nameList = biz.queryList(
                DataDictionaryDetailQueryDto.builder()
                        .dictionaryCode(dictionaryCode)
                        .eqDictName(dictName)
                        .neId(neId)
                        .build()
        );

        if (CollUtil.isNotEmpty(nameList)) {
            throw new ServiceException("名称重复");
        }
    }
}
