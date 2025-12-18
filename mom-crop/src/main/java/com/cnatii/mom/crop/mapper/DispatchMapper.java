package com.cnatii.mom.crop.mapper;

import com.cnatii.mom.common.crop.dto.add.CropDispatchAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropDispatchModifyDto;
import com.cnatii.mom.common.crop.dto.query.CropDispatchQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropDispatchViewDto;
import com.cnatii.mom.crop.entity.Dispatch;
import com.cnatii.mom.crop.vo.input.DispatchPostVo;
import com.cnatii.mom.crop.vo.input.DispatchPutVo;
import com.cnatii.mom.crop.vo.output.DispatchGetVo;
import com.cnatii.mom.crop.vo.query.DispatchQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 裁片收发 转换器
 * </p>
 *
 * @author csy
 * @since 2023-10-31
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface DispatchMapper {

    DispatchMapper INSTANCE = Mappers.getMapper(DispatchMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link CropDispatchAddDto }
     */
    CropDispatchAddDto postVo2Dto(DispatchPostVo source);

    /**
     * postVo列表转换dto列表
     *
     * @param sources 来源
     * @return {@link List }<{@link CropDispatchAddDto }>
     */
    List<CropDispatchAddDto> postVoList2Dto(List<DispatchPostVo> sources);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link Dispatch }
     */
    Dispatch addDto2Entity(CropDispatchAddDto source);

    /**
     * addDto列表转换实体列表
     *
     * @param source 来源
     * @return {@link List }<{@link Dispatch }>
     */
    List<Dispatch> addDtoList2Entity(List<CropDispatchAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link CropDispatchModifyDto }
     */
    CropDispatchModifyDto putVo2Dto(DispatchPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link Dispatch }
     */
    Dispatch modifyDto2Entity(CropDispatchModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link CropDispatchQueryDto }
     */
    CropDispatchQueryDto queryVo2Dto(DispatchQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link CropDispatchViewDto }
     */
    CropDispatchViewDto entity2ViewDto(Dispatch source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link CropDispatchViewDto }>
     */
    List<CropDispatchViewDto> entityList2ViewDtoList(List<Dispatch> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link DispatchGetVo }
     */
    DispatchGetVo entity2Vo(Dispatch source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link DispatchGetVo }>
     */
    List<DispatchGetVo> entityList2VoList(List<Dispatch> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link DispatchGetVo }
     */
    DispatchGetVo viewDto2Vo(CropDispatchViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link DispatchGetVo }>
     */
    List<DispatchGetVo> viewDtoList2Vo(List<CropDispatchViewDto> source);

    /**
     * 实体分页转换viewDto分页
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link CropDispatchViewDto }>
     */
    PageInfo<CropDispatchViewDto> entityPage2ViewPage(PageInfo<Dispatch> source);

    /**
     * modifyDto列表转换实体列表
     *
     * @param modifyDtos 修改dto
     * @return {@link List }<{@link Dispatch }>
     */
    List<Dispatch> modifyDtoList2Entity(List<CropDispatchModifyDto> modifyDtos);

    /**
     * putVo列表转换dto列表
     *
     * @param putDispatchVos 发出调度vos
     * @return {@link List }<{@link CropDispatchModifyDto }>
     */
    List<CropDispatchModifyDto> putVoList2Dto(List<DispatchPutVo> putDispatchVos);
}
