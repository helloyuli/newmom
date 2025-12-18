package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.SampleClothingLoanAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SampleClothingLoanModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SampleClothingLoanQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SampleClothingLoanViewDto;
import com.cnatii.mom.pdm.entity.SampleClothingLoan;
import com.cnatii.mom.pdm.vo.input.SampleClothingLoanPostVo;
import com.cnatii.mom.pdm.vo.input.SampleClothingLoanPutVo;
import com.cnatii.mom.pdm.vo.output.SampleClothingLoanGetVo;
import com.cnatii.mom.pdm.vo.query.SampleClothingLoanQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 样衣借出表 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface SampleClothingLoanMapper {

    SampleClothingLoanMapper INSTANCE = Mappers.getMapper(SampleClothingLoanMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link SampleClothingLoanAddDto }
     */
    SampleClothingLoanAddDto postVo2Dto(SampleClothingLoanPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link SampleClothingLoan }
     */
    SampleClothingLoan addDto2Entity(SampleClothingLoanAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link SampleClothingLoan }>
     */
    List<SampleClothingLoan> addDtoList2Entity(List<SampleClothingLoanAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link SampleClothingLoanModifyDto }
     */
    SampleClothingLoanModifyDto putVo2Dto(SampleClothingLoanPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link SampleClothingLoan }
     */
    SampleClothingLoan modifyDto2Entity(SampleClothingLoanModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link SampleClothingLoanQueryDto }
     */
    SampleClothingLoanQueryDto queryVo2Dto(SampleClothingLoanQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link SampleClothingLoanViewDto }
     */
    SampleClothingLoanViewDto entity2ViewDto(SampleClothingLoan source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link SampleClothingLoanViewDto }>
     */
    List<SampleClothingLoanViewDto> entityList2ViewDtoList(List<SampleClothingLoan> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link SampleClothingLoanGetVo }
     */
    SampleClothingLoanGetVo entity2Vo(SampleClothingLoan source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SampleClothingLoanGetVo }>
     */
    List<SampleClothingLoanGetVo> entityList2VoList(List<SampleClothingLoan> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link SampleClothingLoanGetVo }
     */
    SampleClothingLoanGetVo viewDto2Vo(SampleClothingLoanViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SampleClothingLoanGetVo }>
     */
    List<SampleClothingLoanGetVo> viewDtoList2Vo(List<SampleClothingLoanViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link SampleClothingLoanViewDto }>
     */
    PageInfo<SampleClothingLoanViewDto> entityPage2ViewPage(PageInfo<SampleClothingLoan> source);

}
