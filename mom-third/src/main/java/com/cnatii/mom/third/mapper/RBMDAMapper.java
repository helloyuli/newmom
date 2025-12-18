package com.cnatii.mom.third.mapper;

import com.cnatii.mom.third.dto.add.RBMDAAddDto;
import com.cnatii.mom.third.dto.modify.RBMDAModifyDto;
import com.cnatii.mom.third.dto.query.RBMDAQueryDto;
import com.cnatii.mom.third.dto.view.RBMDAViewDto;
import com.cnatii.mom.third.entity.RBMDA;
import com.cnatii.mom.third.vo.input.RBMDAPostVo;
import com.cnatii.mom.third.vo.input.RBMDAPutVo;
import com.cnatii.mom.third.vo.output.RBMDAGetVo;
import com.cnatii.mom.third.vo.query.RBMDAQueryVo;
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
public interface RBMDAMapper {

    RBMDAMapper INSTANCE = Mappers.getMapper(RBMDAMapper.class);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link RBMDAViewDto }>
     */
    PageInfo<RBMDAViewDto> entityPage2ViewPage(PageInfo<RBMDA> source);
}
