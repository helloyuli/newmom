package com.cnatii.mom.data.remote;

import com.cnatii.mom.common.data.dto.query.DataDictionaryQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryViewDto;
import com.cnatii.mom.data.biz.DataDictionaryBiz;
import com.cnatii.mom.data.entity.Dictionary;
import com.cnatii.mom.data.mapper.DataDictionaryMapper;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 * 数据字典表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@RestController
@RequestMapping("/remote/dispatch")
public class DictionaryRemote {

    private final DataDictionaryBiz dataDictionaryBiz;

    public DictionaryRemote(DataDictionaryBiz dataDictionaryBiz) {
        this.dataDictionaryBiz = dataDictionaryBiz;
    }

    /**
     * 查询字典
     * @param queryDto 查询dto
     * @return 字典信息
     */
    @PostMapping(value = "/queryByModel")
    public DataDictionaryViewDto queryByModel(@RequestBody DataDictionaryQueryDto queryDto) {
        Dictionary dictionary = dataDictionaryBiz.queryByModel(queryDto);
        if (dictionary == null){
            return null;
        }
        return DataDictionaryMapper.INSTANCE.entity2ViewDto(dictionary);
    }
}
