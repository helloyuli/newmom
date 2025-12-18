package com.cnatii.mom.data.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.dto.add.DataDictionaryAddDto;
import com.cnatii.mom.common.data.dto.modify.DataDictionaryModifyDto;
import com.cnatii.mom.common.data.dto.query.DataDictionaryQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryViewDto;
import com.cnatii.mom.data.biz.DataDictionaryBiz;
import com.cnatii.mom.data.entity.Dictionary;
import com.cnatii.mom.data.mapper.DataDictionaryMapper;
import com.cnatii.mom.data.service.DataDictionaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 数据字典表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Component
public class DataDictionaryServiceImpl implements DataDictionaryService {

    private final DataDictionaryBiz biz;

    @Autowired
    public DataDictionaryServiceImpl(DataDictionaryBiz biz) {
        this.biz = biz;
    }

    /**
     * 插入字典    实现方法
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean insertDictionary(DataDictionaryAddDto addDto) {
        this.checkCode(addDto.getCode(), null);
        return biz.add(addDto);
    }


    /**
     * 更新词典    实现方法
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean updateDictionary(DataDictionaryModifyDto modifyDto) {
        checkCode(modifyDto.getCode(), modifyDto.getId());
        return biz.update(modifyDto);
    }

    /**
     * 查询字典
     * @param queryDto 查询dto
     * @return 字典信息
     */
    @Override
    public DataDictionaryViewDto queryByModel(DataDictionaryQueryDto queryDto) {
        Dictionary dictionary = biz.queryByModel(queryDto);
        if (dictionary == null){
            return null;
        }
        return DataDictionaryMapper.INSTANCE.entity2ViewDto(dictionary);
    }


    /**
     * 检验代码是否重复
     *
     * @param code 密码
     * @param neId ne id
     */
    private void checkCode(String code, String neId) {
        List<Dictionary> dataDictionaries = biz.queryList(DataDictionaryQueryDto.builder().neId(neId).code(code).build());
        if (CollUtil.isNotEmpty(dataDictionaries)) {
            throw new ServiceException("代码重复");
        }
    }
}
