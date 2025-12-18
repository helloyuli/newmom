package com.cnatii.mom.lower.mapper;

import com.cnatii.mom.common.lower.dto.add.LowerCodePageHeaderAddDto;
import com.cnatii.mom.common.lower.dto.modify.LowerCodePageHeaderModifyDto;
import com.cnatii.mom.common.lower.dto.query.LowerCodePageHeaderQueryDto;
import com.cnatii.mom.common.lower.dto.view.LowerCodePageHeaderViewDto;
import com.cnatii.mom.lower.entity.CodePageHeader;
import com.cnatii.mom.lower.vo.input.LowerCodePageHeaderPostVo;
import com.cnatii.mom.lower.vo.input.LowerCodePageHeaderPutVo;
import com.cnatii.mom.lower.vo.output.LowerCodePageHeaderGetVo;
import com.cnatii.mom.lower.vo.query.LowerCodePageHeaderQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 页面列表 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface LowerCodePageHeaderMapper {

    LowerCodePageHeaderMapper INSTANCE = Mappers.getMapper(LowerCodePageHeaderMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link LowerCodePageHeaderAddDto }
     */
    LowerCodePageHeaderAddDto postVo2Dto(LowerCodePageHeaderPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link CodePageHeader }
     */
    CodePageHeader addDto2Entity(LowerCodePageHeaderAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link CodePageHeader }>
     */
    List<CodePageHeader> addDtoList2Entity(List<LowerCodePageHeaderAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link LowerCodePageHeaderModifyDto }
     */
    LowerCodePageHeaderModifyDto putVo2Dto(LowerCodePageHeaderPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link CodePageHeader }
     */
    CodePageHeader modifyDto2Entity(LowerCodePageHeaderModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link LowerCodePageHeaderQueryDto }
     */
    LowerCodePageHeaderQueryDto queryVo2Dto(LowerCodePageHeaderQueryVo source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link LowerCodePageHeaderViewDto }>
     */
    List<LowerCodePageHeaderViewDto> entityList2ViewDtoList(List<CodePageHeader> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link LowerCodePageHeaderGetVo }
     */
    LowerCodePageHeaderGetVo viewDto2Vo(LowerCodePageHeaderViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link LowerCodePageHeaderGetVo }>
     */
    List<LowerCodePageHeaderGetVo> viewDtoList2Vo(List<LowerCodePageHeaderViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link LowerCodePageHeaderViewDto }>
     */
    PageInfo<LowerCodePageHeaderViewDto> entityPage2ViewPage(PageInfo<CodePageHeader> source);
}
