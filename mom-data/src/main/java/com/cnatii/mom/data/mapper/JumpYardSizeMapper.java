package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.JumpYardSizeAddDto;
import com.cnatii.mom.common.data.dto.modify.JumpYardSizeModifyDto;
import com.cnatii.mom.common.data.dto.query.DataJumpYardSizeQueryDto;
import com.cnatii.mom.common.data.dto.view.DataJumpYardSizeViewDto;
import com.cnatii.mom.data.entity.JumpYardSize;
import com.cnatii.mom.data.vo.input.JumpYardSizePostVo;
import com.cnatii.mom.data.vo.input.JumpYardSizePutVo;
import com.cnatii.mom.data.vo.output.JumpYardSizeGetVo;
import com.cnatii.mom.data.vo.query.JumpYardSizeQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 跳码配置基础码表 转换器
 * </p>
 *
 * @author hucj
 * @since 2025-08-05
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface JumpYardSizeMapper {


    JumpYardSizeMapper INSTANCE = Mappers.getMapper(JumpYardSizeMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link JumpYardSizeAddDto }
     */
    JumpYardSizeAddDto postVo2Dto(JumpYardSizePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link JumpYardSize }
     */
    JumpYardSize addDto2Entity(JumpYardSizeAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link JumpYardSize }>
     */
    List<JumpYardSize> addDtoList2Entity(List<JumpYardSizeAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link JumpYardSizeModifyDto }
     */
    JumpYardSizeModifyDto putVo2Dto(JumpYardSizePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link JumpYardSize }
     */
    JumpYardSize modifyDto2Entity(JumpYardSizeModifyDto source);

    /**
     * putDto转换实体
     *
     * @param source 来源
     * @return {@link JumpYardSize }
     */
    JumpYardSize putDto2Entity(JumpYardSizePutVo source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link DataJumpYardSizeQueryDto }
     */
    DataJumpYardSizeQueryDto queryVo2Dto(JumpYardSizeQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link DataJumpYardSizeViewDto }
     */
    DataJumpYardSizeViewDto entity2ViewDto(JumpYardSize source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link DataJumpYardSizeViewDto }>
     */
    List<DataJumpYardSizeViewDto> entityList2ViewDtoList(List<JumpYardSize> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link JumpYardSizeGetVo }
     */
    JumpYardSizeGetVo entity2Vo(JumpYardSize source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link JumpYardSizeGetVo }>
     */
    List<JumpYardSizeGetVo> entityList2VoList(List<JumpYardSize> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link JumpYardSizeGetVo }
     */
    JumpYardSizeGetVo viewDto2Vo(DataJumpYardSizeViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link JumpYardSizeGetVo }>
     */
    List<JumpYardSizeGetVo> viewDtoList2Vo(List<DataJumpYardSizeViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link DataJumpYardSizeViewDto }>
     */
    PageInfo<DataJumpYardSizeViewDto> entityPage2ViewPage(PageInfo<JumpYardSize> source);
}
