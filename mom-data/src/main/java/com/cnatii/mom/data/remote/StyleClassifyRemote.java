package com.cnatii.mom.data.remote;

import com.cnatii.mom.common.data.dto.add.DataStyleClassifyAddDto;
import com.cnatii.mom.common.data.dto.query.DataStyleClassifyQueryDto;
import com.cnatii.mom.common.data.dto.view.DataStyleClassifyViewDto;
import com.cnatii.mom.data.biz.StyleClassifyBiz;
import com.cnatii.mom.data.entity.StyleClassify;
import com.cnatii.mom.data.mapper.StyleClassifyMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 款式分类 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@RestController
@RequestMapping("/remote/styleClassify")
public class StyleClassifyRemote {

    private final StyleClassifyBiz styleClassifyBiz;

    @Autowired
    public StyleClassifyRemote(StyleClassifyBiz styleClassifyBiz) {
        this.styleClassifyBiz = styleClassifyBiz;
    }

    /**
     * 根据条件查询款式分类信息
     *
     * @param queryDto 查询dto
     * @return 款式分类详情
     */
    @PostMapping(value = "/queryByModel")
    public DataStyleClassifyViewDto queryByModel(@RequestBody DataStyleClassifyQueryDto queryDto) {
        StyleClassify styleClassify = styleClassifyBiz.queryByModel(queryDto);
        if (styleClassify == null) {
            return null;
        }

        return StyleClassifyMapper.INSTANCE.entity2ViewDto(styleClassify);
    }

    /**
     * 根据主键查询款式分类    实现方法
     *
     * @param id id
     * @return {@link DataStyleClassifyViewDto}
     */
    @GetMapping(value = "/queryById")
    public DataStyleClassifyViewDto queryStyleClassifyById(@RequestParam("id") String id) {
        StyleClassify styleClassify = styleClassifyBiz.queryById(id);
        if (styleClassify == null) {
            return null;
        }

        return StyleClassifyMapper.INSTANCE.entity2ViewDto(styleClassify);
    }

    /**
     * @param addDto
     * @return
     */
    @PostMapping(value = "/add")
    public String add(@RequestBody DataStyleClassifyAddDto addDto) {

        return styleClassifyBiz.add(addDto);
    }

    /**
     * @param queryDto
     * @return
     */
    @PostMapping(value = "/queryList")
    public List<DataStyleClassifyViewDto> queryList(@RequestBody DataStyleClassifyQueryDto queryDto) {
        List<StyleClassify> styleClassifyList = styleClassifyBiz.queryList(queryDto);
        if (styleClassifyList == null) {
            return null;
        }

        return StyleClassifyMapper.INSTANCE.entityList2ViewDtoList(styleClassifyList);
    }
}
