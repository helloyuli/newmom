package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.SewingPickMaterialAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SewingPickMaterialModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SewingPickMaterialQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SewingPickMaterialViewDto;
import com.cnatii.mom.pdm.entity.SewingPickMaterial;
import com.cnatii.mom.pdm.vo.input.SewingPickMaterialPostVo;
import com.cnatii.mom.pdm.vo.input.SewingPickMaterialPutVo;
import com.cnatii.mom.pdm.vo.output.SewingPickMaterialGetVo;
import com.cnatii.mom.pdm.vo.query.SewingPickMaterialQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 领料缝制表 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface SewingPickMaterialMapper {

    SewingPickMaterialMapper INSTANCE = Mappers.getMapper(SewingPickMaterialMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link SewingPickMaterialAddDto }
     */
    SewingPickMaterialAddDto postVo2Dto(SewingPickMaterialPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link SewingPickMaterial }
     */
    SewingPickMaterial addDto2Entity(SewingPickMaterialAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link SewingPickMaterial }>
     */
    List<SewingPickMaterial> addDtoList2Entity(List<SewingPickMaterialAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link SewingPickMaterialModifyDto }
     */
    SewingPickMaterialModifyDto putVo2Dto(SewingPickMaterialPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link SewingPickMaterial }
     */
    SewingPickMaterial modifyDto2Entity(SewingPickMaterialModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link SewingPickMaterialQueryDto }
     */
    SewingPickMaterialQueryDto queryVo2Dto(SewingPickMaterialQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link SewingPickMaterialViewDto }
     */
    SewingPickMaterialViewDto entity2ViewDto(SewingPickMaterial source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link SewingPickMaterialViewDto }>
     */
    List<SewingPickMaterialViewDto> entityList2ViewDtoList(List<SewingPickMaterial> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link SewingPickMaterialGetVo }
     */
    SewingPickMaterialGetVo entity2Vo(SewingPickMaterial source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SewingPickMaterialGetVo }>
     */
    List<SewingPickMaterialGetVo> entityList2VoList(List<SewingPickMaterial> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link SewingPickMaterialGetVo }
     */
    SewingPickMaterialGetVo viewDto2Vo(SewingPickMaterialViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SewingPickMaterialGetVo }>
     */
    List<SewingPickMaterialGetVo> viewDtoList2Vo(List<SewingPickMaterialViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link SewingPickMaterialViewDto }>
     */
    PageInfo<SewingPickMaterialViewDto> entityPage2ViewPage(PageInfo<SewingPickMaterial> source);
}
