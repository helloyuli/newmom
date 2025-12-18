package com.cnatii.mom.data.service;

import com.cnatii.mom.common.data.dto.add.DataDictionaryAddDto;
import com.cnatii.mom.common.data.dto.modify.DataDictionaryModifyDto;
import com.cnatii.mom.common.data.dto.query.DataDictionaryQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryViewDto;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 数据字典表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
public interface DataDictionaryService {


    /**
     * 插入字典
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    Boolean insertDictionary(DataDictionaryAddDto addDto);


    /**
     * 更新词典
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    Boolean updateDictionary(DataDictionaryModifyDto modifyDto);


    /**
     * 根据条件查询字典表
     * @param queryDto 查询dto
     * @return 字典信息
     */
    DataDictionaryViewDto queryByModel(DataDictionaryQueryDto queryDto);
}
