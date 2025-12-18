package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.core.http.Page;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.factory.Mappers;

/**
 * 页面映射器
 *
 * @author WangY
 * @date 2024/07/04
 */
@Mapper
public interface PageMapper {

    PageMapper INSTANCE = Mappers.getMapper(PageMapper.class);

    /**
     * 映射
     *
     * @param source 来源
     * @return {@link Page }
     */
    @Mappings({
            @Mapping(source = "pageNum", target = "index"),
            @Mapping(source = "pages", target = "total"),
            @Mapping(source = "total", target = "count"),
            @Mapping(source = "pageSize", target = "size")
    })
    Page mapping(PageInfo source);
}
