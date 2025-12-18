package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.dto.add.DataTopicAddDto;
import com.cnatii.mom.common.data.dto.modify.DataTopicModifyDto;
import com.cnatii.mom.common.data.dto.query.DataTopicQueryDto;
import com.cnatii.mom.common.data.dto.view.DataTopicViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.data.biz.TopicBiz;
import com.cnatii.mom.data.dao.TopicDao;
import com.cnatii.mom.data.entity.Topic;
import com.cnatii.mom.data.mapper.TopicMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 业务板块库 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@Service
public class TopicBizImpl extends ServiceImpl<TopicDao, Topic> implements TopicBiz {

    private final TopicDao dao;

    @Autowired(required = false)
    public TopicBizImpl(TopicDao dao) {
        this.dao = dao;
    }


    /**
     * 新增业务板块库信息
     *
     * @param addTopicDto 新增业务板块库信息
     * @return 新增业务板块库信息
     */
    @Override
    public String add(DataTopicAddDto addTopicDto) {
        Topic info = TopicMapper.INSTANCE.addDto2Entity(addTopicDto);

        info.setId(StringUtils.defaultString(info.getId()));
        
        info.setCode(StringUtils.defaultString(info.getCode()));
        info.setName(StringUtils.defaultString(info.getName()));
        info.setSource(StringUtils.defaultString(info.getSource()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));


        if (dao.insert(info) > 0) {
            return info.getId();
        }
        return null;
    }


    /**
     * 批量新增业务板块库信息
     *
     * @param addTopicDtoList 批量新增业务板块库信息
     * @return 批量新增业务板块库信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DataTopicAddDto> addTopicDtoList) {
        List<Topic> infoList = TopicMapper.INSTANCE.addDtoList2Entity(addTopicDtoList);

        int size = infoList.size();
        int count = 0;
        for (Topic info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            
            info.setCode(StringUtils.defaultString(info.getCode()));
            info.setName(StringUtils.defaultString(info.getName()));
            info.setSource(StringUtils.defaultString(info.getSource()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新业务板块库信息
     *
     * @param modifyTopicDto 更新业务板块库信息
     * @return 更新业务板块库信息
     */
    @Override
    public Boolean update(DataTopicModifyDto modifyTopicDto) {
        Topic info = TopicMapper.INSTANCE.modifyDto2Entity(modifyTopicDto);

        UpdateWrapper<Topic> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(Topic::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除业务板块库信息
     *
     * @param id 业务板块库Id
     * @return 删除业务板块库信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<Topic> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Topic::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询业务板块库 信息
     *
     * @param queryTopicDto 查询业务板块库dto
     * @return 业务板块库 信息
     */
    @Override
    public Topic queryByModel(DataTopicQueryDto queryTopicDto) {
        QueryWrapper<Topic> queryWrapper = buildQueryWrapper(queryTopicDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据业务板块库ID查询业务板块库信息
     *
     * @param id 业务板块库ID
     * @return 根据业务板块库ID查询业务板块库信息
     */
    @Override
    public Topic queryById(String id) {
        QueryWrapper<Topic> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Topic::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询业务板块库列表（不分页）
     *
     * @param queryTopicDto 查询业务板块库dto
     * @return 业务板块库列表
     */
    @Override
    public List<Topic> queryList(DataTopicQueryDto queryTopicDto) {

        // 1、查询业务板块库列表信息
        return dao.selectList(buildQueryWrapper(queryTopicDto));
    }


    /**
     * 分页查询业务板块库列表
     *
     * @param queryTopicDto 查询业务板块库dto
     * @return 业务板块库列表
     */
    @Override
    public PageInfo<DataTopicViewDto> queryTopicPage(DataTopicQueryDto queryTopicDto) {
        if (queryTopicDto.getIndex() != null && queryTopicDto.getSize() != null) {
            PageHelper.startPage(queryTopicDto.getIndex(), queryTopicDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询业务板块库列表信息
        List<Topic> infoList = dao.selectList(buildQueryWrapper(queryTopicDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<Topic> srcPageInfo = new PageInfo<>(infoList);

        return TopicMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询业务板块库条件信息
     *
     * @param queryTopicDto 查询业务板块库dto
     * @return 查询业务板块库条件
     */
    private QueryWrapper<Topic> buildQueryWrapper(DataTopicQueryDto queryTopicDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryTopicDto);
    }
}
