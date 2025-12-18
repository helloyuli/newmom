package com.cnatii.mom.data.remote;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.data.dto.add.DataDictionaryDetailAddDto;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.data.biz.DataDictionaryDetailBiz;
import com.cnatii.mom.data.entity.DictionaryDetail;
import com.cnatii.mom.data.mapper.DataDictionaryDetailMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 * 数据字典详情表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@RestController
@RequestMapping("/remote/dictionaryDetail")
public class DictionaryDetailRemote {
    private final DataDictionaryDetailBiz dataDictionaryDetailBiz;

    @Autowired
    public DictionaryDetailRemote(DataDictionaryDetailBiz dataDictionaryDetailBiz) {
        this.dataDictionaryDetailBiz = dataDictionaryDetailBiz;
    }

    /**
     * 添加字典详情
     *
     * @param addDto 查询dto
     * @return 字典详情数据
     */
    @PostMapping(value = "/add")
    public DataDictionaryDetailViewDto add(@RequestBody DataDictionaryDetailAddDto addDto) {
        if (!dataDictionaryDetailBiz.add(addDto)) {
            return null;
        }
        DictionaryDetail dictionaryDetail = dataDictionaryDetailBiz.queryByModel(DataDictionaryDetailQueryDto.builder()
                .dictCode(addDto.getDictCode())
                .build());
        if (dictionaryDetail == null) {
            return null;
        }
        return DataDictionaryDetailMapper.INSTANCE.entity2ViewDto(dictionaryDetail);
    }

    /**
     * 查询字典详情
     *
     * @param queryDto 查询dto
     * @return 字典详情数据
     */
    @PostMapping(value = "/queryByModel")
    public DataDictionaryDetailViewDto queryByModel(@RequestBody DataDictionaryDetailQueryDto queryDto) {
        DictionaryDetail dictionaryDetail = dataDictionaryDetailBiz.queryByModel(queryDto);
        if (dictionaryDetail == null) {
            return null;
        }
        return DataDictionaryDetailMapper.INSTANCE.entity2ViewDto(dictionaryDetail);
    }


    /**
     * 查询字典详情列表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataDictionaryDetailViewDto}>
     */
    @PostMapping("/queryDict")
    public List<DataDictionaryDetailViewDto> queryDict(@RequestBody DataDictionaryDetailQueryDto queryDto) {
        List<DictionaryDetail> details = dataDictionaryDetailBiz.queryList(queryDto);
        if (CollUtil.isEmpty(details)) {
            return null;
        }
        return DataDictionaryDetailMapper.INSTANCE.entityList2ViewDtoList(details);
    }


    @PostMapping("/queryList")
    public List<DataDictionaryDetailViewDto> queryList(@RequestBody DataDictionaryDetailQueryDto queryDto) {
        List<DictionaryDetail> dictionaryDetailList = dataDictionaryDetailBiz.queryList(queryDto);
        if (dictionaryDetailList == null) {
            return null;
        }
        return DataDictionaryDetailMapper.INSTANCE.entityList2ViewDtoList(dictionaryDetailList);

    }
}
