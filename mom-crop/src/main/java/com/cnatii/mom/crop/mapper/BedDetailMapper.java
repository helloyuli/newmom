package com.cnatii.mom.crop.mapper;

import com.cnatii.mom.common.crop.dto.add.BedDetailAddDto;
import com.cnatii.mom.common.crop.dto.modify.BedDetailModifyDto;
import com.cnatii.mom.common.crop.dto.query.BedDetailQueryDto;
import com.cnatii.mom.common.crop.dto.view.BedDetailViewDto;
import com.cnatii.mom.crop.entity.BedDetail;
import com.cnatii.mom.crop.vo.input.BedDetailPostVo;
import com.cnatii.mom.crop.vo.input.BedDetailPutVo;
import com.cnatii.mom.crop.vo.output.BedDetailGetVo;
import com.cnatii.mom.crop.vo.query.BedDetailQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 裁剪指令床次表 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-11-04
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface BedDetailMapper {

    BedDetailMapper INSTANCE = Mappers.getMapper(BedDetailMapper.class);

    /**
     * 新增VO转换为数据传输新增Dto
     *
     * @param source 来源
     * @return {@link BedDetailAddDto }
     */
    BedDetailAddDto postVo2Dto(BedDetailPostVo source);

    /**
     * 新增dto转换为实体
     *
     * @param source 来源
     * @return {@link BedDetail }
     */
    BedDetail addDto2Entity(BedDetailAddDto source);

    /**
     * 新增dto列表转换为实体列表
     *
     * @param source 来源
     * @return {@link List }<{@link BedDetail }>
     */
    List<BedDetail> addDtoList2Entity(List<BedDetailAddDto> source);

    /**
     * 修改请求对象转换为数据修改dto
     *
     * @param source 来源
     * @return {@link BedDetailModifyDto }
     */
    BedDetailModifyDto putVo2Dto(BedDetailPutVo source);

    /**
     * 修改dto转换为实体
     *
     * @param source 来源
     * @return {@link BedDetail }
     */
    BedDetail modifyDto2Entity(BedDetailModifyDto source);

    /**
     * 查询vo转换dto
     *
     * @param source 来源
     * @return {@link BedDetailQueryDto }
     */
    BedDetailQueryDto queryVo2Dto(BedDetailQueryVo source);

    /**
     * 实体转换为视图dto
     *
     * @param source 来源
     * @return {@link BedDetailViewDto }
     */
    BedDetailViewDto entity2ViewDto(BedDetail source);

    /**
     * 实体列表转换为视图dto列表
     *
     * @param source 来源
     * @return {@link List }<{@link BedDetailViewDto }>
     */
    List<BedDetailViewDto> entityList2ViewDtoList(List<BedDetail> source);

    /**
     * 实体转换显示对象
     *
     * @param source 来源
     * @return {@link BedDetailGetVo }
     */
    BedDetailGetVo entity2Vo(BedDetail source);

    /**
     * 实体对象列表转换为显示对象列表
     *
     * @param source 来源
     * @return {@link List }<{@link BedDetailGetVo }>
     */
    List<BedDetailGetVo> entityList2VoList(List<BedDetail> source);

    /**
     * 视图dto转换为显示对象
     *
     * @param source 来源
     * @return {@link BedDetailGetVo }
     */
    BedDetailGetVo viewDto2Vo(BedDetailViewDto source);

    /**
     * 视图dto列表转换为显示对象列表
     *
     * @param source 来源
     * @return {@link List }<{@link BedDetailGetVo }>
     */
    List<BedDetailGetVo> viewDtoList2Vo(List<BedDetailViewDto> source);

    /**
     * 实体分页对象转换为视图分页对象
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link BedDetailViewDto }>
     */
    PageInfo<BedDetailViewDto> entityPage2ViewPage(PageInfo<BedDetail> source);
}
