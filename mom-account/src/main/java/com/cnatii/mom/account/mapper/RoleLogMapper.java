package com.cnatii.mom.account.mapper;

import com.cnatii.mom.common.account.dto.add.RoleLogAddDto;
import com.cnatii.mom.common.account.dto.modify.RoleLogModifyDto;
import com.cnatii.mom.common.account.dto.query.RoleLogQueryDto;
import com.cnatii.mom.common.account.dto.view.RoleLogViewDto;
import com.cnatii.mom.account.entity.RoleLog;
import com.cnatii.mom.account.vo.input.RoleLogPostVo;
import com.cnatii.mom.account.vo.input.RoleLogPutVo;
import com.cnatii.mom.account.vo.output.RoleLogGetVo;
import com.cnatii.mom.account.vo.query.RoleLogQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 角色调整记录表 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-03-11
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface RoleLogMapper {

    RoleLogMapper INSTANCE = Mappers.getMapper(RoleLogMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link RoleLogAddDto }
     */
    RoleLogAddDto postVo2Dto(RoleLogPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link RoleLog }
     */
    RoleLog addDto2Entity(RoleLogAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link RoleLog }>
     */
    List<RoleLog> addDtoList2Entity(List<RoleLogAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link RoleLogModifyDto }
     */
    RoleLogModifyDto putVo2Dto(RoleLogPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link RoleLog }
     */
    RoleLog modifyDto2Entity(RoleLogModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link RoleLogQueryDto }
     */
    RoleLogQueryDto queryVo2Dto(RoleLogQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link RoleLogViewDto }
     */
    RoleLogViewDto entity2ViewDto(RoleLog source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link RoleLogViewDto }>
     */
    List<RoleLogViewDto> entityList2ViewDtoList(List<RoleLog> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link RoleLogGetVo }
     */
    RoleLogGetVo entity2Vo(RoleLog source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link RoleLogGetVo }>
     */
    List<RoleLogGetVo> entityList2VoList(List<RoleLog> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link RoleLogGetVo }
     */
    RoleLogGetVo viewDto2Vo(RoleLogViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link RoleLogGetVo }>
     */
    List<RoleLogGetVo> viewDtoList2Vo(List<RoleLogViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link RoleLogViewDto }>
     */
    PageInfo<RoleLogViewDto> entityPage2ViewPage(PageInfo<RoleLog> source);
}
