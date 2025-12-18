package com.cnatii.mom.account.mapper;

import com.cnatii.mom.account.entity.UserInfo;
import com.cnatii.mom.account.vo.input.UserInfoPostVo;
import com.cnatii.mom.account.vo.input.UserInfoPutVo;
import com.cnatii.mom.account.vo.output.UserInfoCompleteVo;
import com.cnatii.mom.account.vo.output.UserInfoGetVo;
import com.cnatii.mom.account.vo.query.UserInfoQueryVo;
import com.cnatii.mom.common.account.dto.add.UserInfoAddDto;
import com.cnatii.mom.common.account.dto.modify.UserInfoModifyDto;
import com.cnatii.mom.common.account.dto.query.UserInfoQueryDto;
import com.cnatii.mom.common.account.dto.view.UserInfoViewDto;
import com.cnatii.mom.common.third.dto.wage.ThirdUserSyncDto;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 转换器
 * </p>
 *
 * @author zhuangwj
 * @since 2024-08-30
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface UserInfoMapper {

    UserInfoMapper INSTANCE = Mappers.getMapper(UserInfoMapper.class);

    /**
     * 请求VO转换Dto
     *
     * @param source 来源
     * @return {@link UserInfoAddDto }
     */
    UserInfoAddDto postVo2Dto(UserInfoPostVo source);

    /**
     * 新增Dto转换成实体
     *
     * @param source 来源
     * @return {@link UserInfo }
     */
    UserInfo addDto2Entity(UserInfoAddDto source);

    /**
     * 同步dto2实体
     *
     * @param source 来源
     * @return {@link UserInfo }
     */
    UserInfo syncDto2Entity(ThirdUserSyncDto source);

    /**
     * 新增Dto列表转换成实体列表
     *
     * @param source 来源
     * @return {@link List }<{@link UserInfo }>
     */
    List<UserInfo> addDtoList2Entity(List<UserInfoAddDto> source);

    /**
     * 修改VO修改为DTO
     *
     * @param source 来源
     * @return {@link UserInfoModifyDto }
     */
    UserInfoModifyDto putVo2Dto(UserInfoPutVo source);

    /**
     * 修改Dto转换成实体
     *
     * @param source 来源
     * @return {@link UserInfo }
     */
    UserInfo modifyDto2Entity(UserInfoModifyDto source);

    /**
     * 查询VO转换成DTO
     *
     * @param source 来源
     * @return {@link UserInfoQueryDto }
     */
    UserInfoQueryDto queryVo2Dto(UserInfoQueryVo source);

    /**
     * 实体对象转换视图对象
     *
     * @param source 来源
     * @return {@link UserInfoViewDto }
     */
    UserInfoViewDto entity2ViewDto(UserInfo source);

    /**
     * 实体对象列表转换视图对象列表
     *
     * @param source 来源
     * @return {@link List }<{@link UserInfoViewDto }>
     */
    List<UserInfoViewDto> entityList2ViewDtoList(List<UserInfo> source);

    /**
     * 实体对象转换成VO对象
     *
     * @param source 来源
     * @return {@link UserInfoGetVo }
     */
    UserInfoGetVo entity2Vo(UserInfo source);
    /**
     * 实体对象转换成VO对象
     *
     * @param source 来源
     * @return {@link UserInfoGetVo }
     */
    UserInfoCompleteVo entity2CompleteVo(UserInfo source);
    /**
     * 实体对象列表转换成VO对象列表
     *
     * @param source 来源
     * @return {@link List }<{@link UserInfoGetVo }>
     */
    List<UserInfoGetVo> entityList2VoList(List<UserInfo> source);

    /**
     * 视图DTO转换成VO
     *
     * @param source 来源
     * @return {@link UserInfoGetVo }
     */
    UserInfoGetVo viewDto2Vo(UserInfoViewDto source);

    /**
     * 视图DTO列表转换VO列表
     *
     * @param source 来源
     * @return {@link List }<{@link UserInfoGetVo }>
     */
    List<UserInfoGetVo> viewDtoList2Vo(List<UserInfoViewDto> source);

    /**
     * 实体分页对象转换成视图分页对象
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link UserInfoViewDto }>
     */
    PageInfo<UserInfoViewDto> entityPage2ViewPage(PageInfo<UserInfo> source);
}
