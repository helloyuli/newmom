package com.cnatii.mom.data.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.DataTopicAddDto;
import com.cnatii.mom.common.data.dto.modify.DataTopicModifyDto;
import com.cnatii.mom.common.data.dto.query.DataTopicQueryDto;
import com.cnatii.mom.common.data.dto.view.DataTopicViewDto;
import com.cnatii.mom.data.entity.Topic;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 业务板块库 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
public interface TopicBiz extends IService<Topic> {

    /**
     * 新增业务板块库信息
     *
     * @param addTopicDto 新增业务板块库信息
     * @return 新增业务板块库信息
     */
    String add(DataTopicAddDto addTopicDto);


    /**
     * 批量新增业务板块库信息
     *
     * @param addTopicDtoList 批量新增业务板块库信息
     * @return 批量新增业务板块库信息
     */
    Boolean batchAdd(List<DataTopicAddDto> addTopicDtoList);


    /**
     * 更新业务板块库信息
     *
     * @param modifyTopicDto 更新业务板块库信息
     * @return 更新业务板块库信息
     */
    Boolean update(DataTopicModifyDto modifyTopicDto);


    /**
     * 删除业务板块库信息
     *
     * @param id 业务板块库Id
     * @return 删除业务板块库信息
     */
    Boolean delete(String id);


    /**
     * 根据业务板块库ID查询业务板块库信息
     *
     * @param id 业务板块库ID
     * @return 根据业务板块库ID查询业务板块库信息
     */
    Topic queryById(String id);


    /**
     * 根据条件查询业务板块库 信息
     *
     * @param queryTopicDto 查询业务板块库dto
     * @return 业务板块库 信息
     */
    Topic queryByModel(DataTopicQueryDto queryTopicDto);


    /**
     * 查询业务板块库列表（不分页）
     *
     * @param queryTopicDto 查询业务板块库dto
     * @return 业务板块库列表
     */
    List<Topic> queryList(DataTopicQueryDto queryTopicDto);


    /**
     * 分页查询业务板块库列表
     *
     * @param queryTopicDto 查询业务板块库dto
     * @return 业务板块库列表
     */
    PageInfo<DataTopicViewDto> queryTopicPage(DataTopicQueryDto queryTopicDto);

}
