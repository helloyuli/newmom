package com.cnatii.mom.third.es.mapper;

import com.cnatii.mom.third.dto.view.RBMDAViewDto;
import com.cnatii.mom.third.es.entity.TaHangerWorkDetailEs;
import com.cnatii.mom.third.thirdparty.tahanger.WorkDetailVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 转换器
 * </p>
 *
 * @author fyname
 * @since 2023-09-22
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface TaHangerWorkDetailEsMapper {

    TaHangerWorkDetailEsMapper INSTANCE = Mappers.getMapper(TaHangerWorkDetailEsMapper.class);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link RBMDAViewDto }>
     */
    List<TaHangerWorkDetailEs> voList2EntityList(List<WorkDetailVo> source);
}
