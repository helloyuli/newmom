package com.cnatii.mom.lower.mapper;

import com.cnatii.mom.common.lower.dto.add.LowerCodeTemplateAddDto;
import com.cnatii.mom.common.lower.dto.modify.LowerCodeTemplateModifyDto;
import com.cnatii.mom.common.lower.dto.query.LowerCodeTemplateQueryDto;
import com.cnatii.mom.common.lower.dto.view.LowerCodeTemplateViewDto;
import com.cnatii.mom.lower.entity.CodeTemplate;
import com.cnatii.mom.lower.vo.input.LowerCodeTemplatePostVo;
import com.cnatii.mom.lower.vo.input.LowerCodeTemplatePutVo;
import com.cnatii.mom.lower.vo.output.LowerCodeTemplateGetVo;
import com.cnatii.mom.lower.vo.query.LowerCodeTemplateQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 导入模板表 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-09-01
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface LowerCodeTemplateMapper {

    LowerCodeTemplateMapper INSTANCE = Mappers.getMapper(LowerCodeTemplateMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link LowerCodeTemplateAddDto }
     */
    LowerCodeTemplateAddDto postVo2Dto(LowerCodeTemplatePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link CodeTemplate }
     */
    CodeTemplate addDto2Entity(LowerCodeTemplateAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link CodeTemplate }>
     */
    List<CodeTemplate> addDtoList2Entity(List<LowerCodeTemplateAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link LowerCodeTemplateModifyDto }
     */
    LowerCodeTemplateModifyDto putVo2Dto(LowerCodeTemplatePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link CodeTemplate }
     */
    CodeTemplate modifyDto2Entity(LowerCodeTemplateModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link LowerCodeTemplateQueryDto }
     */
    LowerCodeTemplateQueryDto queryVo2Dto(LowerCodeTemplateQueryVo source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link LowerCodeTemplateViewDto }>
     */
    List<LowerCodeTemplateViewDto> entityList2ViewDtoList(List<CodeTemplate> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link LowerCodeTemplateGetVo }
     */
    LowerCodeTemplateGetVo viewDto2Vo(LowerCodeTemplateViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link LowerCodeTemplateGetVo }>
     */
    List<LowerCodeTemplateGetVo> viewDtoList2Vo(List<LowerCodeTemplateViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link LowerCodeTemplateViewDto }>
     */
    PageInfo<LowerCodeTemplateViewDto> entityPage2ViewPage(PageInfo<CodeTemplate> source);
}
