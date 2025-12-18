package com.cnatii.mom.data.service;

import com.cnatii.mom.common.data.dto.add.DataDictionaryDetailAddDto;
import com.cnatii.mom.common.data.dto.modify.DataDictionaryDetailModifyDto;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 * 数据字典详情表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
public interface DataDictionaryDetailService {


    /**
     * 新增字典详情
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    Boolean insertDetail(DataDictionaryDetailAddDto addDto);


    /**
     * 修改字典详情
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    Boolean updateDetail(DataDictionaryDetailModifyDto modifyDto);


    /**
     * 查询字典详情列表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataDictionaryDetailViewDto}>
     */
    List<DataDictionaryDetailViewDto> queryList(DataDictionaryDetailQueryDto queryDto);


    /**
     * 分页查询字典详情列表
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link DataDictionaryDetailViewDto}>
     */
    PageInfo<DataDictionaryDetailViewDto> queryPage(DataDictionaryDetailQueryDto queryDto);

    /**
     * 根据条件查询字段详情
     * @param queryDto 查询dto
     * @return 字段详情
     */
    @PostMapping(value = "queryByModel")
    DataDictionaryDetailViewDto queryByModel(@RequestBody DataDictionaryDetailQueryDto queryDto);

}
