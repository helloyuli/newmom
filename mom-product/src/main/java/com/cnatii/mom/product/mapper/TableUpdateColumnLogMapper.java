package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.TableUpdateColumnLogAddDto;
import com.cnatii.mom.common.product.dto.modify.TableUpdateColumnLogModifyDto;
import com.cnatii.mom.common.product.dto.query.TableUpdateColumnLogQueryDto;
import com.cnatii.mom.common.product.dto.view.TableUpdateColumnLogViewDto;
import com.cnatii.mom.product.entity.TableUpdateColumnLog;
import com.cnatii.mom.product.vo.input.TableUpdateColumnLogPostVo;
import com.cnatii.mom.product.vo.input.TableUpdateColumnLogPutVo;
import com.cnatii.mom.product.vo.output.TableUpdateColumnLogGetVo;
import com.cnatii.mom.product.vo.query.TableUpdateColumnLogQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 表字段更新记录 转换器
 * </p>
 *
 * @author hcy
 * @since 2025-11-24
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface TableUpdateColumnLogMapper {


    TableUpdateColumnLogMapper INSTANCE = Mappers.getMapper(TableUpdateColumnLogMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link TableUpdateColumnLogAddDto }
     */
    TableUpdateColumnLogAddDto postVo2Dto(TableUpdateColumnLogPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link TableUpdateColumnLog }
     */
    TableUpdateColumnLog addDto2Entity(TableUpdateColumnLogAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link TableUpdateColumnLog }>
     */
    List<TableUpdateColumnLog> addDtoList2Entity(List<TableUpdateColumnLogAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link TableUpdateColumnLogModifyDto }
     */
    TableUpdateColumnLogModifyDto putVo2Dto(TableUpdateColumnLogPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link TableUpdateColumnLog }
     */
    TableUpdateColumnLog modifyDto2Entity(TableUpdateColumnLogModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link TableUpdateColumnLogQueryDto }
     */
    TableUpdateColumnLogQueryDto queryVo2Dto(TableUpdateColumnLogQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link TableUpdateColumnLogViewDto }
     */
    TableUpdateColumnLogViewDto entity2ViewDto(TableUpdateColumnLog source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link TableUpdateColumnLogViewDto }>
     */
    List<TableUpdateColumnLogViewDto> entityList2ViewDtoList(List<TableUpdateColumnLog> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link TableUpdateColumnLogGetVo }
     */
    TableUpdateColumnLogGetVo entity2Vo(TableUpdateColumnLog source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link TableUpdateColumnLogGetVo }>
     */
    List<TableUpdateColumnLogGetVo> entityList2VoList(List<TableUpdateColumnLog> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link TableUpdateColumnLogGetVo }
     */
    TableUpdateColumnLogGetVo viewDto2Vo(TableUpdateColumnLogViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link TableUpdateColumnLogGetVo }>
     */
    List<TableUpdateColumnLogGetVo> viewDtoList2Vo(List<TableUpdateColumnLogViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link TableUpdateColumnLogViewDto }>
     */
    PageInfo<TableUpdateColumnLogViewDto> entityPage2ViewPage(PageInfo<TableUpdateColumnLog> source);
}
