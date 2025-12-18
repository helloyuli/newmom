package com.cnatii.mom.lower.mapper;

import com.cnatii.mom.common.lower.dto.add.LowerCodeModelAddDto;
import com.cnatii.mom.common.lower.dto.modify.LowerCodeModelModifyDto;
import com.cnatii.mom.common.lower.dto.query.LowerCodeModelQueryDto;
import com.cnatii.mom.common.lower.dto.view.LowerCodeModelViewDto;
import com.cnatii.mom.lower.entity.CodeModel;
import com.cnatii.mom.lower.vo.input.LowerCodeModelPostVo;
import com.cnatii.mom.lower.vo.input.LowerCodeModelPutVo;
import com.cnatii.mom.lower.vo.output.LowerCodeModelGetVo;
import com.cnatii.mom.lower.vo.query.LowerCodeModelQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 页面模块表 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface LowerCodeModelMapper {

    LowerCodeModelMapper INSTANCE = Mappers.getMapper(LowerCodeModelMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link LowerCodeModelAddDto }
     */
    LowerCodeModelAddDto postVo2Dto(LowerCodeModelPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link CodeModel }
     */
    CodeModel addDto2Entity(LowerCodeModelAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link CodeModel }>
     */
    List<CodeModel> addDtoList2Entity(List<LowerCodeModelAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link LowerCodeModelModifyDto }
     */
    LowerCodeModelModifyDto putVo2Dto(LowerCodeModelPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link CodeModel }
     */
    CodeModel modifyDto2Entity(LowerCodeModelModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link LowerCodeModelQueryDto }
     */
    LowerCodeModelQueryDto queryVo2Dto(LowerCodeModelQueryVo source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link LowerCodeModelViewDto }>
     */
    List<LowerCodeModelViewDto> entityList2ViewDtoList(List<CodeModel> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link LowerCodeModelGetVo }
     */
    LowerCodeModelGetVo viewDto2Vo(LowerCodeModelViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link LowerCodeModelGetVo }>
     */
    List<LowerCodeModelGetVo> viewDtoList2Vo(List<LowerCodeModelViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link LowerCodeModelViewDto }>
     */
    PageInfo<LowerCodeModelViewDto> entityPage2ViewPage(PageInfo<CodeModel> source);
}
