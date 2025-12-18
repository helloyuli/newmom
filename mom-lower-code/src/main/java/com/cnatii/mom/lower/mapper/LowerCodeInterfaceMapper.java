package com.cnatii.mom.lower.mapper;

import com.cnatii.mom.common.lower.dto.add.LowerCodeInterfaceAddDto;
import com.cnatii.mom.common.lower.dto.modify.LowerCodeInterfaceModifyDto;
import com.cnatii.mom.common.lower.dto.query.LowerCodeInterfaceQueryDto;
import com.cnatii.mom.common.lower.dto.view.LowerCodeInterfaceViewDto;
import com.cnatii.mom.lower.entity.CodeInterface;
import com.cnatii.mom.lower.vo.input.LowerCodeInterfacePostVo;
import com.cnatii.mom.lower.vo.input.LowerCodeInterfacePutVo;
import com.cnatii.mom.lower.vo.output.LowerCodeInterfaceGetVo;
import com.cnatii.mom.lower.vo.query.LowerCodeInterfaceQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 页面接口表 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface LowerCodeInterfaceMapper {

    LowerCodeInterfaceMapper INSTANCE = Mappers.getMapper(LowerCodeInterfaceMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link LowerCodeInterfaceAddDto }
     */
    LowerCodeInterfaceAddDto postVo2Dto(LowerCodeInterfacePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link CodeInterface }
     */
    CodeInterface addDto2Entity(LowerCodeInterfaceAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link CodeInterface }>
     */
    List<CodeInterface> addDtoList2Entity(List<LowerCodeInterfaceAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link LowerCodeInterfaceModifyDto }
     */
    LowerCodeInterfaceModifyDto putVo2Dto(LowerCodeInterfacePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link CodeInterface }
     */
    CodeInterface modifyDto2Entity(LowerCodeInterfaceModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link LowerCodeInterfaceQueryDto }
     */
    LowerCodeInterfaceQueryDto queryVo2Dto(LowerCodeInterfaceQueryVo source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link LowerCodeInterfaceViewDto }>
     */
    List<LowerCodeInterfaceViewDto> entityList2ViewDtoList(List<CodeInterface> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link LowerCodeInterfaceGetVo }
     */
    LowerCodeInterfaceGetVo viewDto2Vo(LowerCodeInterfaceViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link LowerCodeInterfaceGetVo }>
     */
    List<LowerCodeInterfaceGetVo> viewDtoList2Vo(List<LowerCodeInterfaceViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link LowerCodeInterfaceViewDto }>
     */
    PageInfo<LowerCodeInterfaceViewDto> entityPage2ViewPage(PageInfo<CodeInterface> source);
}
