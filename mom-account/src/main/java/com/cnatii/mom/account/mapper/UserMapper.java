package com.cnatii.mom.account.mapper;

import com.cnatii.mom.account.entity.User;
import com.cnatii.mom.account.vo.input.EasyPoiAccountUser;
import com.cnatii.mom.account.vo.input.UserPostVo;
import com.cnatii.mom.account.vo.input.UserPutVo;
import com.cnatii.mom.account.vo.output.ExportUserVo;
import com.cnatii.mom.account.vo.output.UserGetCurrentInfoVo;
import com.cnatii.mom.account.vo.output.UserGetVo;
import com.cnatii.mom.account.vo.query.UserQueryVo;
import com.cnatii.mom.common.account.dto.add.AccountUserAddDto;
import com.cnatii.mom.common.account.dto.modify.AccountUserModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 用户表 转换器
 * </p>
 *
 * @author liyang
 * @since 2023-09-10
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface UserMapper {

    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

    /**
     * 请求VO转换Dto
     *
     * @param source 来源
     * @return {@link AccountUserAddDto }
     */
    AccountUserAddDto postVo2Dto(UserPostVo source);

    /**
     * 新增Dto转换成实体
     *
     * @param source 来源
     * @return {@link User }
     */
    User addDto2Entity(AccountUserAddDto source);

    /**
     * 新增Dto列表转换成实体列表
     *
     * @param source 来源
     * @return {@link List }<{@link User }>
     */
    List<User> addDtoList2Entity(List<AccountUserAddDto> source);

    /**
     * 修改VO修改为DTO
     *
     * @param source 来源
     * @return {@link AccountUserModifyDto }
     */
    AccountUserModifyDto putVo2Dto(UserPutVo source);

    /**
     * 修改Dto转换成实体
     *
     * @param source 来源
     * @return {@link User }
     */
    User modifyDto2Entity(AccountUserModifyDto source);

    /**
     * 查询VO转换成DTO
     *
     * @param source 来源
     * @return {@link AccountUserQueryDto }
     */
    AccountUserQueryDto queryVo2Dto(UserQueryVo source);

    /**
     * 实体对象转换视图对象
     *
     * @param source 来源
     * @return {@link AccountUserViewDto }
     */
    AccountUserViewDto entity2ViewDto(User source);

    /**
     * 实体对象列表转换视图对象列表
     *
     * @param source 来源
     * @return {@link List }<{@link AccountUserViewDto }>
     */
    List<AccountUserViewDto> entityList2ViewDtoList(List<User> source);

    /**
     * 实体对象转换成VO对象
     *
     * @param source 来源
     * @return {@link UserGetVo }
     */
    UserGetVo entity2Vo(User source);

    /**
     * 实体对象转换成VO对象
     *
     * @param source 来源
     * @return {@link UserGetVo }
     */
    UserGetCurrentInfoVo entity2CurrentInfoVo(User source);

    /**
     * 实体对象列表转换成VO对象列表
     *
     * @param source 来源
     * @return {@link List }<{@link UserGetVo }>
     */
    List<UserGetVo> entityList2VoList(List<User> source);

    /**
     * 视图DTO转换成VO
     *
     * @param source 来源
     * @return {@link UserGetVo }
     */
    UserGetVo viewDto2Vo(AccountUserViewDto source);

    /**
     * 视图DTO列表转换VO列表
     *
     * @param source 来源
     * @return {@link List }<{@link UserGetVo }>
     */
    List<UserGetVo> viewDtoList2Vo(List<AccountUserViewDto> source);

    /**
     * 实体分页对象转换成视图分页对象
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link AccountUserViewDto }>
     */
    PageInfo<AccountUserViewDto> entityPage2ViewPage(PageInfo<User> source);

    /**
     * 然后轻松列出2dd数据到列表
     *
     * @param source 来源
     * @return {@link List }<{@link AccountUserAddDto }>
     */
    List<AccountUserAddDto> easyPoiList2addDtoList(List<EasyPoiAccountUser> source);

    /**
     * 查看dto list2导出vo
     *
     * @param source 来源
     * @return {@link List }<{@link ExportUserVo }>
     */
    List<ExportUserVo> viewDtoList2ExportVo(List<AccountUserViewDto> source);

    List<User> viewDtoList2EntityList(List<AccountUserViewDto> source);

}
