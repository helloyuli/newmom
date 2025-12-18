package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.DataProcessLibAddDto;
import com.cnatii.mom.common.data.dto.add.DataProcessLibHisAddDto;
import com.cnatii.mom.common.data.dto.modify.DataProcessLibHisModifyDto;
import com.cnatii.mom.common.data.dto.modify.DataProcessLibModifyDto;
import com.cnatii.mom.common.data.dto.query.DataProcessLibHisQueryDto;
import com.cnatii.mom.common.data.dto.view.DataProcessLibHisViewDto;
import com.cnatii.mom.data.entity.ProcessLibHis;
import com.cnatii.mom.data.vo.input.ProcessLibHisPostVo;
import com.cnatii.mom.data.vo.input.ProcessLibHisPutVo;
import com.cnatii.mom.data.vo.output.ProcessLibHisGetVo;
import com.cnatii.mom.data.vo.query.ProcessLibHisQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 工序库历史表 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ProcessLibHisMapper {

    ProcessLibHisMapper INSTANCE = Mappers.getMapper(ProcessLibHisMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link DataProcessLibHisAddDto }
     */
    DataProcessLibHisAddDto postVo2Dto(ProcessLibHisPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ProcessLibHis }
     */
    ProcessLibHis addDto2Entity(DataProcessLibHisAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ProcessLibHis }>
     */
    List<ProcessLibHis> addDtoList2Entity(List<DataProcessLibHisAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link DataProcessLibHisModifyDto }
     */
    DataProcessLibHisModifyDto putVo2Dto(ProcessLibHisPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ProcessLibHis }
     */
    ProcessLibHis modifyDto2Entity(DataProcessLibHisModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link DataProcessLibHisQueryDto }
     */
    DataProcessLibHisQueryDto queryVo2Dto(ProcessLibHisQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link DataProcessLibHisViewDto }
     */
    DataProcessLibHisViewDto entity2ViewDto(ProcessLibHis source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link DataProcessLibHisViewDto }>
     */
    List<DataProcessLibHisViewDto> entityList2ViewDtoList(List<ProcessLibHis> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ProcessLibHisGetVo }
     */
    ProcessLibHisGetVo entity2Vo(ProcessLibHis source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProcessLibHisGetVo }>
     */
    List<ProcessLibHisGetVo> entityList2VoList(List<ProcessLibHis> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ProcessLibHisGetVo }
     */
    ProcessLibHisGetVo viewDto2Vo(DataProcessLibHisViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProcessLibHisGetVo }>
     */
    List<ProcessLibHisGetVo> viewDtoList2Vo(List<DataProcessLibHisViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link DataProcessLibHisViewDto }>
     */
    PageInfo<DataProcessLibHisViewDto> entityPage2ViewPage(PageInfo<ProcessLibHis> source);
}
