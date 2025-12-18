package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.JumpYardSizeDetailAddDto;
import com.cnatii.mom.common.data.dto.modify.JumpYardSizeDetailModifyDto;
import com.cnatii.mom.common.data.dto.query.DataJumpYardSizeDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataJumpYardSizeDetailViewDto;
import com.cnatii.mom.data.entity.JumpYardSizeDetail;
import com.cnatii.mom.data.vo.input.JumpYardSizeDetailPostVo;
import com.cnatii.mom.data.vo.input.JumpYardSizeDetailPutVo;
import com.cnatii.mom.data.vo.output.JumpYardSizeDetailGetVo;
import com.cnatii.mom.data.vo.query.JumpYardSizeDetailQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 跳码配置基础码详情表 转换器
 * </p>
 *
 * @author hucj
 * @since 2025-08-05
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface JumpYardSizeDetailMapper {


    JumpYardSizeDetailMapper INSTANCE = Mappers.getMapper(JumpYardSizeDetailMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link JumpYardSizeDetailAddDto }
     */
    JumpYardSizeDetailAddDto postVo2Dto(JumpYardSizeDetailPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link JumpYardSizeDetail }
     */
    JumpYardSizeDetail addDto2Entity(JumpYardSizeDetailAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link JumpYardSizeDetail }>
     */
    List<JumpYardSizeDetail> addDtoList2Entity(List<JumpYardSizeDetailAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link JumpYardSizeDetailModifyDto }
     */
    JumpYardSizeDetailModifyDto putVo2Dto(JumpYardSizeDetailPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link JumpYardSizeDetail }
     */
    JumpYardSizeDetail modifyDto2Entity(JumpYardSizeDetailModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link DataJumpYardSizeDetailQueryDto }
     */
    DataJumpYardSizeDetailQueryDto queryVo2Dto(JumpYardSizeDetailQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link DataJumpYardSizeDetailViewDto }
     */
    DataJumpYardSizeDetailViewDto entity2ViewDto(JumpYardSizeDetail source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link DataJumpYardSizeDetailViewDto }>
     */
    List<DataJumpYardSizeDetailViewDto> entityList2ViewDtoList(List<JumpYardSizeDetail> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link JumpYardSizeDetailGetVo }
     */
    JumpYardSizeDetailGetVo entity2Vo(JumpYardSizeDetail source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link JumpYardSizeDetailGetVo }>
     */
    List<JumpYardSizeDetailGetVo> entityList2VoList(List<JumpYardSizeDetail> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link JumpYardSizeDetailGetVo }
     */
    JumpYardSizeDetailGetVo viewDto2Vo(DataJumpYardSizeDetailViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link JumpYardSizeDetailGetVo }>
     */
    List<JumpYardSizeDetailGetVo> viewDtoList2Vo(List<DataJumpYardSizeDetailViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link DataJumpYardSizeDetailViewDto }>
     */
    PageInfo<DataJumpYardSizeDetailViewDto> entityPage2ViewPage(PageInfo<JumpYardSizeDetail> source);

    /**
     * postVo转换实体
     *
     * @param sizeDetailPostVo 来源
     * @return {@link JumpYardSizeDetail }
     */
    JumpYardSizeDetail postVoEntity(JumpYardSizeDetailPutVo sizeDetailPostVo);
}
