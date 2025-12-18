package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.PurchaseUnitAddDto;
import com.cnatii.mom.common.data.dto.modify.PurchaseUnitModifyDto;
import com.cnatii.mom.common.data.dto.query.PurchaseUnitQueryDto;
import com.cnatii.mom.common.data.dto.view.PurchaseUnitViewDto;
import com.cnatii.mom.data.entity.PurchaseUnit;
import com.cnatii.mom.data.vo.input.PurchaseUnitPostVo;
import com.cnatii.mom.data.vo.input.PurchaseUnitPutVo;
import com.cnatii.mom.data.vo.output.PurchaseUnitGetVo;
import com.cnatii.mom.data.vo.query.PurchaseUnitQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 计量单位采购单位关联表 转换器
 * </p>
 *
 * @author zyj
 * @since 2025-08-02
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface PurchaseUnitMapper {


    PurchaseUnitMapper INSTANCE = Mappers.getMapper(PurchaseUnitMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link PurchaseUnitAddDto }
     */
    PurchaseUnitAddDto postVo2Dto(PurchaseUnitPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link PurchaseUnit }
     */
    PurchaseUnit addDto2Entity(PurchaseUnitAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link PurchaseUnit }>
     */
    List<PurchaseUnit> addDtoList2Entity(List<PurchaseUnitAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link PurchaseUnitModifyDto }
     */
    PurchaseUnitModifyDto putVo2Dto(PurchaseUnitPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link PurchaseUnit }
     */
    PurchaseUnit modifyDto2Entity(PurchaseUnitModifyDto source);

    /**
     * modifyDto转换addDto
     *
     * @param source 来源
     * @return {@link PurchaseUnit }
     */
    PurchaseUnitAddDto modifyDto2addDto(PurchaseUnitModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link PurchaseUnitQueryDto }
     */
    PurchaseUnitQueryDto queryVo2Dto(PurchaseUnitQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link PurchaseUnitViewDto }
     */
    PurchaseUnitViewDto entity2ViewDto(PurchaseUnit source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link PurchaseUnitViewDto }>
     */
    List<PurchaseUnitViewDto> entityList2ViewDtoList(List<PurchaseUnit> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link PurchaseUnitGetVo }
     */
    PurchaseUnitGetVo entity2Vo(PurchaseUnit source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link PurchaseUnitGetVo }>
     */
    List<PurchaseUnitGetVo> entityList2VoList(List<PurchaseUnit> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link PurchaseUnitGetVo }
     */
    PurchaseUnitGetVo viewDto2Vo(PurchaseUnitViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link PurchaseUnitGetVo }>
     */
    List<PurchaseUnitGetVo> viewDtoList2Vo(List<PurchaseUnitViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link PurchaseUnitViewDto }>
     */
    PageInfo<PurchaseUnitViewDto> entityPage2ViewPage(PageInfo<PurchaseUnit> source);
}
