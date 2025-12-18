package com.cnatii.mom.report.mapper;

import com.cnatii.mom.common.report.dto.add.MatingStatisticPartOperateAddDto;
import com.cnatii.mom.common.report.dto.modify.MatingStatisticPartOperateModifyDto;
import com.cnatii.mom.common.report.dto.query.MatingStatisticPartOperateQueryDto;
import com.cnatii.mom.common.report.dto.view.MatingStatisticPartOperateViewDto;
import com.cnatii.mom.report.entity.MatingStatisticPartOperate;
import com.cnatii.mom.report.vo.input.MatingStatisticPartOperatePostVo;
import com.cnatii.mom.report.vo.input.MatingStatisticPartOperatePutVo;
import com.cnatii.mom.report.vo.output.MatingStatisticPartOperateGetVo;
import com.cnatii.mom.report.vo.query.MatingStatisticPartOperateQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 报工记录配套裁片参与表 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-03-21
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface MatingStatisticPartOperateMapper {

    MatingStatisticPartOperateMapper INSTANCE = Mappers.getMapper(MatingStatisticPartOperateMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link MatingStatisticPartOperateAddDto }
     */
    MatingStatisticPartOperateAddDto postVo2Dto(MatingStatisticPartOperatePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link MatingStatisticPartOperate }
     */
    MatingStatisticPartOperate addDto2Entity(MatingStatisticPartOperateAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link MatingStatisticPartOperate }>
     */
    List<MatingStatisticPartOperate> addDtoList2Entity(List<MatingStatisticPartOperateAddDto> source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link MatingStatisticPartOperate }
     */
    MatingStatisticPartOperate modifyDto2Entity(MatingStatisticPartOperateModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link MatingStatisticPartOperateQueryDto }
     */
    MatingStatisticPartOperateQueryDto queryVo2Dto(MatingStatisticPartOperateQueryVo source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link MatingStatisticPartOperateViewDto }>
     */
    List<MatingStatisticPartOperateViewDto> entityList2ViewDtoList(List<MatingStatisticPartOperate> source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MatingStatisticPartOperateGetVo }>
     */
    List<MatingStatisticPartOperateGetVo> viewDtoList2Vo(List<MatingStatisticPartOperateViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link MatingStatisticPartOperateViewDto }>
     */
    PageInfo<MatingStatisticPartOperateViewDto> entityPage2ViewPage(PageInfo<MatingStatisticPartOperate> source);
}
