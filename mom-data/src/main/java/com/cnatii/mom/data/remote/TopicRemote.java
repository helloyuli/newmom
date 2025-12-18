package com.cnatii.mom.data.remote;

import com.cnatii.mom.common.data.dto.add.DataTopicAddDto;
import com.cnatii.mom.common.data.dto.query.DataTopicQueryDto;
import com.cnatii.mom.common.data.dto.view.DataTopicViewDto;
import com.cnatii.mom.data.biz.TopicBiz;
import com.cnatii.mom.data.entity.Topic;
import com.cnatii.mom.data.mapper.TopicMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 业务板块库 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@RestController
@RequestMapping("/remote/topic")
public class TopicRemote {
    private final TopicBiz topicBiz;

    @Autowired
    public TopicRemote(TopicBiz topicBiz) {
        this.topicBiz = topicBiz;
    }

    /**
     * 新增
     *
     * @param addDto
     * @return {@link DataTopicViewDto}
     */
    @PostMapping(value = "/add")
    public String add(@RequestBody DataTopicAddDto addDto) {
        return topicBiz.add(addDto);
    }

    /**
     * 根据主键查询主题    实现方法
     *
     * @param id id
     * @return {@link DataTopicViewDto}
     */
    @GetMapping(value = "/queryById")
    public DataTopicViewDto queryById(@RequestParam("id") String id) {
        Topic topic = topicBiz.queryById(id);
        if (topic == null) {
            return null;
        }
        return TopicMapper.INSTANCE.entity2ViewDto(topic);
    }


    /**
     * 根据条件查询主题信息
     *
     * @param queryDto 查询dto
     * @return 主题详情
     */
    @PostMapping(value = "/queryByModel")
    public DataTopicViewDto queryByModel(@RequestBody DataTopicQueryDto queryDto) {
        Topic topic = topicBiz.queryByModel(queryDto);
        if (topic == null) {
            return null;
        }

        return TopicMapper.INSTANCE.entity2ViewDto(topic);
    }

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link DataTopicViewDto }>
     */
    @PostMapping(value = "/queryList")
    public List<DataTopicViewDto> queryList(@RequestBody DataTopicQueryDto queryDto){
        List<Topic> topics = topicBiz.queryList(queryDto);
        return TopicMapper.INSTANCE.entityList2ViewDtoList(topics);
    }
}
