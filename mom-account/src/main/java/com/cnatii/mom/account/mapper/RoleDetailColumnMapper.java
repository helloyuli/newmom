package com.cnatii.mom.account.mapper;

import com.cnatii.mom.account.entity.RoleDetailColumn;
import com.cnatii.mom.account.vo.input.RoleDetailColumnPostVo;
import com.cnatii.mom.account.vo.input.RoleDetailColumnPutVo;
import com.cnatii.mom.account.vo.output.RoleDetailColumnGetVo;
import com.cnatii.mom.account.vo.query.RoleDetailColumnQueryVo;
import com.cnatii.mom.common.account.dto.add.RoleDetailColumnAddDto;
import com.cnatii.mom.common.account.dto.modify.RoleDetailColumnModifyDto;
import com.cnatii.mom.common.account.dto.query.RoleDetailColumnQueryDto;
import com.cnatii.mom.common.account.dto.view.RoleDetailColumnViewDto;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 权限详情显示列表 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-03-08
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface RoleDetailColumnMapper {

    RoleDetailColumnMapper INSTANCE = Mappers.getMapper(RoleDetailColumnMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link RoleDetailColumnAddDto }
     */
    RoleDetailColumnAddDto postVo2Dto(RoleDetailColumnPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link RoleDetailColumn }
     */
    RoleDetailColumn addDto2Entity(RoleDetailColumnAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link RoleDetailColumn }>
     */
    List<RoleDetailColumn> addDtoList2Entity(List<RoleDetailColumnAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link RoleDetailColumnModifyDto }
     */
    RoleDetailColumnModifyDto putVo2Dto(RoleDetailColumnPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link RoleDetailColumn }
     */
    RoleDetailColumn modifyDto2Entity(RoleDetailColumnModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link RoleDetailColumnQueryDto }
     */
    RoleDetailColumnQueryDto queryVo2Dto(RoleDetailColumnQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link RoleDetailColumnViewDto }
     */
    RoleDetailColumnViewDto entity2ViewDto(RoleDetailColumn source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link RoleDetailColumnViewDto }>
     */
    List<RoleDetailColumnViewDto> entityList2ViewDtoList(List<RoleDetailColumn> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link RoleDetailColumnGetVo }
     */
    RoleDetailColumnGetVo entity2Vo(RoleDetailColumn source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link RoleDetailColumnGetVo }>
     */
    List<RoleDetailColumnGetVo> entityList2VoList(List<RoleDetailColumn> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link RoleDetailColumnGetVo }
     */
    RoleDetailColumnGetVo viewDto2Vo(RoleDetailColumnViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link RoleDetailColumnGetVo }>
     */
    List<RoleDetailColumnGetVo> viewDtoList2Vo(List<RoleDetailColumnViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link RoleDetailColumnViewDto }>
     */
    PageInfo<RoleDetailColumnViewDto> entityPage2ViewPage(PageInfo<RoleDetailColumn> source);

    List<RoleDetailColumn> viewDtoList2EntityList(List<RoleDetailColumnViewDto> source);
}
