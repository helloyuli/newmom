package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.JumpYardAddDto;
import com.cnatii.mom.common.data.dto.modify.JumpYardModifyDto;
import com.cnatii.mom.common.data.dto.query.DataJumpYardQueryDto;
import com.cnatii.mom.common.data.dto.view.DataJumpYardViewDto;
import com.cnatii.mom.data.entity.JumpYard;
import com.cnatii.mom.data.vo.input.JumpYardPostVo;
import com.cnatii.mom.data.vo.input.JumpYardPutVo;
import com.cnatii.mom.data.vo.output.JumpYardGetVo;
import com.cnatii.mom.data.vo.output.JumpYardSettingGetVo;
import com.cnatii.mom.data.vo.query.JumpYardQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 跳码配置主表 转换器
 * </p>
 *
 * @author hucj
 * @since 2025-08-05
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface JumpYardMapper {


    JumpYardMapper INSTANCE = Mappers.getMapper(JumpYardMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link JumpYardAddDto }
     */
    JumpYardAddDto postVo2Dto(JumpYardPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link JumpYard }
     */
    JumpYard addDto2Entity(JumpYardAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link JumpYard }>
     */
    List<JumpYard> addDtoList2Entity(List<JumpYardAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link JumpYardModifyDto }
     */
    JumpYardModifyDto putVo2Dto(JumpYardPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link JumpYard }
     */
    JumpYard modifyDto2Entity(JumpYardModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link DataJumpYardQueryDto }
     */
    DataJumpYardQueryDto queryVo2Dto(JumpYardQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link DataJumpYardViewDto }
     */
    DataJumpYardViewDto entity2ViewDto(JumpYard source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link DataJumpYardViewDto }>
     */
    List<DataJumpYardViewDto> entityList2ViewDtoList(List<JumpYard> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link JumpYardGetVo }
     */
    JumpYardGetVo entity2Vo(JumpYard source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link JumpYardGetVo }>
     */
    List<JumpYardGetVo> entityList2VoList(List<JumpYard> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link JumpYardGetVo }
     */
    JumpYardGetVo viewDto2Vo(DataJumpYardViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link JumpYardGetVo }>
     */
    List<JumpYardGetVo> viewDtoList2Vo(List<DataJumpYardViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link DataJumpYardViewDto }>
     */
    PageInfo<DataJumpYardViewDto> entityPage2ViewPage(PageInfo<JumpYard> source);

    /**
     * 跳码配置主表实体转换跳码配置详情vo
     *
     * @param jumpYard 跳码配置主表实体
     * @return {@link JumpYardSettingGetVo }
     */
    JumpYardSettingGetVo entity2DetailVo(JumpYard jumpYard);
}
