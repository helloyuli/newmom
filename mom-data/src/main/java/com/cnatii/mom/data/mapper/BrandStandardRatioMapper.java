package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.BrandStandardRatioAddDto;
import com.cnatii.mom.common.data.dto.modify.BrandStandardRatioModifyDto;
import com.cnatii.mom.common.data.dto.query.BrandStandardRatioQueryDto;
import com.cnatii.mom.common.data.dto.view.BrandStandardRatioViewDto;
import com.cnatii.mom.data.entity.BrandStandardRatio;
import com.cnatii.mom.data.vo.input.BrandStandardRatioPostVo;
import com.cnatii.mom.data.vo.input.BrandStandardRatioPutVo;
import com.cnatii.mom.data.vo.input.TaBrandStandardRatioPostVo;
import com.cnatii.mom.data.vo.input.TaBrandStandardRatioPutVo;
import com.cnatii.mom.data.vo.output.BrandStandardRatioGetVo;
import com.cnatii.mom.data.vo.query.BrandStandardRatioQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 品牌订单标准比例表 转换器
 * </p>
 *
 * @author lfh
 * @since 2025-04-03
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface BrandStandardRatioMapper {

    BrandStandardRatioMapper INSTANCE = Mappers.getMapper(BrandStandardRatioMapper.class);

    /**
     * 添加转换
     *
     * @param source
     */
    BrandStandardRatioAddDto postVo2Dto(BrandStandardRatioPostVo source);

    /**
     * 同安添加转换
     *
     * @param source
     */
    BrandStandardRatioAddDto taPostVo2Dto(TaBrandStandardRatioPostVo source);

    /**
     * 添加转换
     *
     * @param source
     */
    BrandStandardRatio addDto2Entity(BrandStandardRatioAddDto source);

    /**
     * 添加转换
     *
     * @param source
     */
    List<BrandStandardRatio> addDtoList2Entity(List<BrandStandardRatioAddDto> source);

    /**
     * 修改转换
     *
     * @param source
     */
    BrandStandardRatioModifyDto putVo2Dto(BrandStandardRatioPutVo source);

    /**
     * 修改转换
     *
     * @param source
     */
    BrandStandardRatioModifyDto taPutVo2Dto(TaBrandStandardRatioPutVo source);

    /**
     * 修改转换
     *
     * @param source
     */
    BrandStandardRatio modifyDto2Entity(BrandStandardRatioModifyDto source);

    /**
     * 查询转换
     *
     * @param source
     */
    BrandStandardRatioQueryDto queryVo2Dto(BrandStandardRatioQueryVo source);

    /**
     * 详情转换
     *
     * @param source
     */
    BrandStandardRatioViewDto entity2ViewDto(BrandStandardRatio source);

    /**
     * 列表转换
     *
     * @param source
     */
    List<BrandStandardRatioViewDto> entityList2ViewDtoList(List<BrandStandardRatio> source);

    /**
     * 详情转换
     *
     * @param source
     */
    BrandStandardRatioGetVo entity2Vo(BrandStandardRatio source);

    /**
     * 列表转换
     *
     * @param source
     */
    List<BrandStandardRatioGetVo> entityList2VoList(List<BrandStandardRatio> source);

    /**
     * 详情转换
     *
     * @param source
     */
    BrandStandardRatioGetVo viewDto2Vo(BrandStandardRatioViewDto source);

    /**
     * 列表转换
     *
     * @param source
     */
    List<BrandStandardRatioGetVo> viewDtoList2Vo(List<BrandStandardRatioViewDto> source);

    /**
     * 列表转换
     *
     * @param source
     */
    PageInfo<BrandStandardRatioViewDto> entityPage2ViewPage(PageInfo<BrandStandardRatio> source);
}
