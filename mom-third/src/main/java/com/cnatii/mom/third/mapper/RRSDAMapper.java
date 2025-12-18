package com.cnatii.mom.third.mapper;

import com.cnatii.mom.third.dto.add.RRSDAAddDto;
import com.cnatii.mom.third.dto.modify.RRSDAModifyDto;
import com.cnatii.mom.third.dto.query.RRSDAQueryDto;
import com.cnatii.mom.third.dto.view.RRSDAViewDto;
import com.cnatii.mom.third.entity.RRSDA;
import com.cnatii.mom.third.vo.input.RRSDAPostVo;
import com.cnatii.mom.third.vo.input.RRSDAPutVo;
import com.cnatii.mom.third.vo.output.RRSDAGetVo;
import com.cnatii.mom.third.vo.query.RRSDAQueryVo;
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
public interface RRSDAMapper {

    RRSDAMapper INSTANCE = Mappers.getMapper(RRSDAMapper.class);


    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link RRSDAViewDto }>
     */
    PageInfo<RRSDAViewDto> entityPage2ViewPage(PageInfo<RRSDA> source);
}
