package com.cnatii.mom.account.mapper;

import com.cnatii.mom.account.entity.UserRole;
import com.cnatii.mom.account.vo.input.UserRoleBatchPostVo;
import com.cnatii.mom.account.vo.input.UserRoleDeleteVo;
import com.cnatii.mom.account.vo.input.UserRolePostVo;
import com.cnatii.mom.account.vo.input.UserRolePutVo;
import com.cnatii.mom.account.vo.output.UserRoleGetVo;
import com.cnatii.mom.account.vo.query.UserRoleQueryVo;
import com.cnatii.mom.common.account.dto.add.AccountUserRoleAddDto;
import com.cnatii.mom.common.account.dto.modify.AccountUserRoleModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountUserRoleQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserRoleViewDto;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 用户角色权限表 转换器
 * </p>
 *
 * @author liyang
 * @since 2023-09-11
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface UserRoleMapper {

    UserRoleMapper INSTANCE = Mappers.getMapper(UserRoleMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link AccountUserRoleAddDto }
     */
    AccountUserRoleAddDto postVo2Dto(UserRolePostVo source);

    /**
     * 删除vo2 dto
     *
     * @param source 来源
     * @return {@link AccountUserRoleAddDto }
     */
    AccountUserRoleAddDto deleteVo2Dto(UserRoleDeleteVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link UserRole }
     */
    UserRole addDto2Entity(AccountUserRoleAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link UserRole }>
     */
    List<UserRole> addDtoList2Entity(List<AccountUserRoleAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link AccountUserRoleModifyDto }
     */
    AccountUserRoleModifyDto putVo2Dto(UserRolePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link UserRole }
     */
    UserRole modifyDto2Entity(AccountUserRoleModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link AccountUserRoleQueryDto }
     */
    AccountUserRoleQueryDto queryVo2Dto(UserRoleQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link AccountUserRoleViewDto }
     */
    AccountUserRoleViewDto entity2ViewDto(UserRole source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link AccountUserRoleViewDto }>
     */
    List<AccountUserRoleViewDto> entityList2ViewDtoList(List<UserRole> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link UserRoleGetVo }
     */
    UserRoleGetVo entity2Vo(UserRole source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link UserRoleGetVo }>
     */
    List<UserRoleGetVo> entityList2VoList(List<UserRole> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link UserRoleGetVo }
     */
    UserRoleGetVo viewDto2Vo(AccountUserRoleViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link UserRoleGetVo }>
     */
    List<UserRoleGetVo> viewDtoList2Vo(List<AccountUserRoleViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link AccountUserRoleViewDto }>
     */
    PageInfo<AccountUserRoleViewDto> entityPage2ViewPage(PageInfo<UserRole> source);

    /**
     * 批vo2添加dto
     *
     * @param source 来源
     * @return {@link AccountUserRoleAddDto }
     */
    AccountUserRoleAddDto batchVo2AddDto(UserRoleBatchPostVo source);

    List<UserRole> viewDtoList2EntityList(List<AccountUserRoleViewDto> source);
}
