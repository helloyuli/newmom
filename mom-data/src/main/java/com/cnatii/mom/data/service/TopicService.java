package com.cnatii.mom.data.service;

import com.cnatii.mom.common.data.dto.add.DataTopicAddDto;
import com.cnatii.mom.common.data.dto.modify.DataTopicModifyDto;
import com.cnatii.mom.common.data.dto.query.DataTopicQueryDto;
import com.cnatii.mom.common.data.dto.view.DataTopicViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 业务板块库 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
public interface TopicService {


    /**
     * 新增主题
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    Boolean insertTopic(DataTopicAddDto addDto);


    /**
     * 更新主题
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    Boolean updateTopic(DataTopicModifyDto modifyDto);


    /**
     * 通过主键删除主题信息
     *
     * @param topicId 主题id
     * @return {@link Boolean}
     */
    Boolean deleteTopic(String topicId);

    /**
     * 根据主键查询主题
     *
     * @param id id
     * @return {@link DataTopicViewDto}
     */
    @GetMapping(value = "/queryById")
    DataTopicViewDto queryById(@RequestParam("id") String id);

    /**
     * 列表查询主题
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataTopicViewDto}>
     */
    List<DataTopicViewDto> queryList(DataTopicQueryDto queryDto);


    /**
     * 分页查询主题
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link DataTopicViewDto}>
     */
    PageInfo<DataTopicViewDto> queryPage(DataTopicQueryDto queryDto);

    /**
     * 根据条件查询主题信息
     * @param queryDto 查询dto
     * @return 主题详情
     */
    DataTopicViewDto queryByModel(DataTopicQueryDto queryDto);
}
