package com.cnatii.mom.lower.mapper;

import com.cnatii.mom.common.lower.dto.add.LowerCodePageComponentAddDto;
import com.cnatii.mom.common.lower.dto.modify.LowerCodePageComponentModifyDto;
import com.cnatii.mom.common.lower.dto.query.LowerCodePageComponentQueryDto;
import com.cnatii.mom.common.lower.dto.view.LowerCodePageComponentViewDto;
import com.cnatii.mom.lower.entity.CodePageComponent;
import com.cnatii.mom.lower.vo.input.LowerCodePageComponentPostVo;
import com.cnatii.mom.lower.vo.input.LowerCodePageComponentPutVo;
import com.cnatii.mom.lower.vo.output.LowerCodePageComponentGetVo;
import com.cnatii.mom.lower.vo.query.LowerCodePageComponentQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 页面组件表 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface LowerCodePageComponentMapper {

    LowerCodePageComponentMapper INSTANCE = Mappers.getMapper(LowerCodePageComponentMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link LowerCodePageComponentAddDto }
     */
    LowerCodePageComponentAddDto postVo2Dto(LowerCodePageComponentPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link CodePageComponent }
     */
    CodePageComponent addDto2Entity(LowerCodePageComponentAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link CodePageComponent }>
     */
    List<CodePageComponent> addDtoList2Entity(List<LowerCodePageComponentAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link LowerCodePageComponentModifyDto }
     */
    LowerCodePageComponentModifyDto putVo2Dto(LowerCodePageComponentPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link CodePageComponent }
     */
    CodePageComponent modifyDto2Entity(LowerCodePageComponentModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link LowerCodePageComponentQueryDto }
     */
    LowerCodePageComponentQueryDto queryVo2Dto(LowerCodePageComponentQueryVo source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link LowerCodePageComponentViewDto }>
     */
    List<LowerCodePageComponentViewDto> entityList2ViewDtoList(List<CodePageComponent> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link LowerCodePageComponentGetVo }
     */
    LowerCodePageComponentGetVo viewDto2Vo(LowerCodePageComponentViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link LowerCodePageComponentGetVo }>
     */
    List<LowerCodePageComponentGetVo> viewDtoList2Vo(List<LowerCodePageComponentViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link LowerCodePageComponentViewDto }>
     */
    PageInfo<LowerCodePageComponentViewDto> entityPage2ViewPage(PageInfo<CodePageComponent> source);
}
