package com.cnatii.mom.crop.mapper;

import com.cnatii.mom.common.crop.dto.add.InstructBindDetailAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructBindDetailModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructBindDetailQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructBindDetailViewDto;
import com.cnatii.mom.crop.entity.InstructBindDetail;
import com.cnatii.mom.crop.vo.input.InstructBindDetailPostVo;
import com.cnatii.mom.crop.vo.input.InstructBindDetailPutVo;
import com.cnatii.mom.crop.vo.output.InstructBindDetailGetVo;
import com.cnatii.mom.crop.vo.query.InstructBindDetailQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 裁剪拉布菲票B布种绑定,尺码对应顺序号 转换器
 * </p>
 *
 * @author fyname
 * @since 2023-12-11
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface InstructBindDetailMapper {

    InstructBindDetailMapper INSTANCE = Mappers.getMapper(InstructBindDetailMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link InstructBindDetailAddDto }
     */
    InstructBindDetailAddDto postVo2Dto(InstructBindDetailPostVo source);

    /**
     * postVo列表转换dto列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructBindDetailAddDto }>
     */
    List<InstructBindDetailAddDto> postVo2Dto(List<InstructBindDetailPostVo> source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link InstructBindDetail }
     */
    InstructBindDetail addDto2Entity(InstructBindDetailAddDto source);

    /**
     * addDto列表转换实体列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructBindDetail }>
     */
    List<InstructBindDetail> addDtoList2Entity(List<InstructBindDetailAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link InstructBindDetailModifyDto }
     */
    InstructBindDetailModifyDto putVo2Dto(InstructBindDetailPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link InstructBindDetail }
     */
    InstructBindDetail modifyDto2Entity(InstructBindDetailModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link InstructBindDetailQueryDto }
     */
    InstructBindDetailQueryDto queryVo2Dto(InstructBindDetailQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link InstructBindDetailViewDto }
     */
    InstructBindDetailViewDto entity2ViewDto(InstructBindDetail source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructBindDetailViewDto }>
     */
    List<InstructBindDetailViewDto> entityList2ViewDtoList(List<InstructBindDetail> source);


    /**
     * 实体转换addDto
     *
     * @param source 来源
     * @return {@link InstructBindDetailAddDto }
     */
    InstructBindDetailAddDto entity2AddDto(InstructBindDetail source);

    /**
     * 实体列表转换addDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructBindDetailAddDto }>
     */
    List<InstructBindDetailAddDto> entity2AddDto(List<InstructBindDetail> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link InstructBindDetailGetVo }
     */
    InstructBindDetailGetVo entity2Vo(InstructBindDetail source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructBindDetailGetVo }>
     */
    List<InstructBindDetailGetVo> entityList2VoList(List<InstructBindDetail> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link InstructBindDetailGetVo }
     */
    InstructBindDetailGetVo viewDto2Vo(InstructBindDetailViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructBindDetailGetVo }>
     */
    List<InstructBindDetailGetVo> viewDtoList2Vo(List<InstructBindDetailViewDto> source);

    /**
     * 实体page转viewDto page
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link InstructBindDetailViewDto }>
     */
    PageInfo<InstructBindDetailViewDto> entityPage2ViewPage(PageInfo<InstructBindDetail> source);
}
