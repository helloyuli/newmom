package com.cnatii.mom.data.service;

import com.cnatii.mom.common.data.dto.add.DataStyleClassifyAddDto;
import com.cnatii.mom.common.data.dto.modify.DataStyleClassifyModifyDto;
import com.cnatii.mom.common.data.dto.query.DataStyleClassifyQueryDto;
import com.cnatii.mom.common.data.dto.view.DataStyleClassifyViewDto;
import com.cnatii.mom.data.entity.StyleClassify;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 款式分类 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
public interface StyleClassifyService {
    /**
     * 新增款式分类
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    Boolean insertStyleClassify(DataStyleClassifyAddDto addDto);

    /**
     * 更新款式分类
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    Boolean updateStyleClassify(DataStyleClassifyModifyDto modifyDto);

    /**
     * 删除款式分类
     *
     * @param id id
     * @return {@link Boolean}
     */
    Boolean deleteStyleClassify(String id);

    /**
     * 根据主键查询款式分类
     *
     * @param id id
     * @return {@link DataStyleClassifyViewDto}
     */
    @GetMapping(value = "/queryById")
    DataStyleClassifyViewDto queryStyleClassifyById(@RequestParam("id")  String id);

    /**
     * 查询款式分类列表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataStyleClassifyViewDto}>
     */
    List<DataStyleClassifyViewDto> queryStyleClassifyList(DataStyleClassifyQueryDto queryDto);


    /**
     * 根据条件查询款式分类信息
     * @param queryDto 查询dto
     * @return 款式分类详情
     */
    DataStyleClassifyViewDto queryByModel(DataStyleClassifyQueryDto queryDto);


    /**
     * 查询列表无子
     *
     * @param queryStyleClassifyDto 查询样式分类dto
     * @return {@link List }<{@link StyleClassify }>
     * @author lifuhao
     * @date 2024/06/03 14:46:52
     */
    List<StyleClassify> queryListNoSon(DataStyleClassifyQueryDto queryStyleClassifyDto);
}
