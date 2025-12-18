package com.cnatii.mom.crop.mapper;

import com.cnatii.mom.common.crop.dto.add.InstructSpreaderDetailAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructSpreaderDetailModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructSpreaderDetailQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructSpreaderDetailViewDto;
import com.cnatii.mom.crop.entity.InstructSpreaderDetail;
import com.cnatii.mom.crop.vo.input.*;
import com.cnatii.mom.crop.vo.output.InstructSpreaderDetailGetVo;
import com.cnatii.mom.crop.vo.query.InstructSpreaderDetailQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 拉布记录详情 转换器
 * </p>
 *
 * @author fyname
 * @since 2023-10-21
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface InstructSpreaderDetailMapper {

    InstructSpreaderDetailMapper INSTANCE = Mappers.getMapper(InstructSpreaderDetailMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link InstructSpreaderDetailAddDto }
     */
    InstructSpreaderDetailAddDto postVo2Dto(InstructSpreaderDetailPostVo source);

    /**
     * postVo列表转换dto
     *
     * @param source 来源
     * @return {@link List }<{@link InstructSpreaderDetailAddDto }>
     */
    List<InstructSpreaderDetailAddDto> postVo2Dto(List<InstructSpreaderDetailPostVo> source);


    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link InstructSpreaderDetail }
     */
    InstructSpreaderDetail addDto2Entity(InstructSpreaderDetailAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link InstructSpreaderDetail }>
     */
    List<InstructSpreaderDetail> addDtoList2Entity(List<InstructSpreaderDetailAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link InstructSpreaderDetailModifyDto }
     */
    InstructSpreaderDetailModifyDto putVo2Dto(InstructSpreaderDetailPutVo source);


    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link InstructSpreaderDetail }
     */
    InstructSpreaderDetail modifyDto2Entity(InstructSpreaderDetailModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link InstructSpreaderDetailQueryDto }
     */
    InstructSpreaderDetailQueryDto queryVo2Dto(InstructSpreaderDetailQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link InstructSpreaderDetailViewDto }
     */
    InstructSpreaderDetailViewDto entity2ViewDto(InstructSpreaderDetail source);

    /**
     * 实体列表转换viewDto
     *
     * @param source 来源
     * @return {@link List }<{@link InstructSpreaderDetailViewDto }>
     */
    List<InstructSpreaderDetailViewDto> entityList2ViewDtoList(List<InstructSpreaderDetail> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link InstructSpreaderDetailGetVo }
     */
    InstructSpreaderDetailGetVo entity2Vo(InstructSpreaderDetail source);

    /**
     * 实体列表转换vo
     *
     * @param source 来源
     * @return {@link List }<{@link InstructSpreaderDetailGetVo }>
     */
    List<InstructSpreaderDetailGetVo> entityList2VoList(List<InstructSpreaderDetail> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link InstructSpreaderDetailGetVo }
     */
    InstructSpreaderDetailGetVo viewDto2Vo(InstructSpreaderDetailViewDto source);

    /**
     * viewDto列表转换vo
     *
     * @param source 来源
     * @return {@link List }<{@link InstructSpreaderDetailGetVo }>
     */
    List<InstructSpreaderDetailGetVo> viewDtoList2Vo(List<InstructSpreaderDetailViewDto> source);

    /**
     * 实体page转换viewDto page
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link InstructSpreaderDetailViewDto }>
     */
    PageInfo<InstructSpreaderDetailViewDto> entityPage2ViewPage(PageInfo<InstructSpreaderDetail> source);
}
