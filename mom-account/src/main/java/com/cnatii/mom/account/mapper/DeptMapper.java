package com.cnatii.mom.account.mapper;

import com.cnatii.mom.account.entity.Dept;
import com.cnatii.mom.account.vo.input.DeptPostVo;
import com.cnatii.mom.account.vo.input.DeptPutVo;
import com.cnatii.mom.account.vo.output.DeptGetVo;
import com.cnatii.mom.account.vo.output.GetCommonSimplePropertyVo;
import com.cnatii.mom.account.vo.query.DeptQueryVo;
import com.cnatii.mom.common.account.dto.add.AccountDeptAddDto;
import com.cnatii.mom.common.account.dto.modify.AccountDeptModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptSimpleViewDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 部门数据转换器接口，使用MapStruct实现从视图对象到数据实体及反之的转换。
 * <p>
 * 该接口定义了各种转换方法，用于在部门管理功能中，将前端视图层对象转换为后端数据存储层对象，
 * 以及将后端数据存储层对象转换为前端视图层对象。这包括了新增、修改、查询等操作涉及的对象转换。
 *
 * @author liyang
 * @since 2023-09-11
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface DeptMapper {

    DeptMapper INSTANCE = Mappers.getMapper(DeptMapper.class);
    /**
     * 实体对象列表转换成VO对象列表
     *
     * @param source 来源
     * @return {@link List }<{@link DeptGetVo }>
     */
    List<AccountDeptSimpleViewDto> entityList2SimpleList(List<Dept> source);
    /**
     * 将新增部门的视图对象转换为新增部门的数据传输对象。
     *
     * @param source 新增部门的视图对象
     * @return 新增部门的数据传输对象
     */
    AccountDeptAddDto postVo2Dto(DeptPostVo source);

    /**
     * 将新增部门的数据传输对象转换为部门实体。
     *
     * @param source 新增部门的数据传输对象
     * @return 部门实体
     */
    Dept addDto2Entity(AccountDeptAddDto source);

    /**
     * 将批量新增部门的数据传输对象列表转换为部门实体列表。
     *
     * @param source 新增部门的数据传输对象列表
     * @return 部门实体列表
     */
    List<Dept> addDtoList2Entity(List<AccountDeptAddDto> source);

    /**
     * 将修改部门的视图对象转换为修改部门的数据传输对象。
     *
     * @param source 修改部门的视图对象
     * @return 修改部门的数据传输对象
     */
    AccountDeptModifyDto putVo2Dto(DeptPutVo source);

    /**
     * 将修改部门的数据传输对象转换为部门实体。
     *
     * @param source 修改部门的数据传输对象
     * @return 部门实体
     */
    Dept modifyDto2Entity(AccountDeptModifyDto source);

    /**
     * 将查询部门的视图对象转换为查询部门的数据传输对象。
     *
     * @param source 查询部门的视图对象
     * @return 查询部门的数据传输对象
     */
    AccountDeptQueryDto queryVo2Dto(DeptQueryVo source);

    /**
     * 将部门实体转换为查询结果的视图对象。
     *
     * @param source 部门实体
     * @return 查询结果的视图对象
     */
    AccountDeptViewDto entity2ViewDto(Dept source);

    /**
     * 将部门实体列表转换为查询结果的视图对象列表。
     *
     * @param source 部门实体列表
     * @return 查询结果的视图对象列表
     */
    List<AccountDeptViewDto> entityList2ViewDtoList(List<Dept> source);

    /**
     * 将部门实体转换为获取部门信息的视图对象。
     *
     * @param source 部门实体
     * @return 获取部门信息的视图对象
     */
    DeptGetVo entity2Vo(Dept source);

    /**
     * 将部门实体列表转换为获取部门信息的视图对象列表。
     *
     * @param source 部门实体列表
     * @return 获取部门信息的视图对象列表
     */
    List<DeptGetVo> entityList2VoList(List<Dept> source);

    /**
     * 将查询结果的视图对象转换为获取部门信息的视图对象。
     *
     * @param source 查询结果的视图对象
     * @return 获取部门信息的视图对象
     */
    DeptGetVo viewDto2Vo(AccountDeptViewDto source);

    /**
     * 将查询结果的视图对象列表转换为获取部门信息的视图对象列表。
     *
     * @param source 查询结果的视图对象列表
     * @return 获取部门信息的视图对象列表
     */
    List<DeptGetVo> viewDtoList2Vo(List<AccountDeptViewDto> source);


    List<AccountDeptViewDto> list2VoViewDto(List<DeptGetVo> source);

    /**
     * 将分页查询结果的部门实体页面信息转换为分页查询结果的视图对象页面信息。
     *
     * @param source 分页查询结果的部门实体页面信息
     * @return 分页查询结果的视图对象页面信息
     */
    PageInfo<AccountDeptViewDto> entityPage2ViewPage(PageInfo<Dept> source);

    /**
     * 将查询结果的视图对象列表转换为通用的下拉选择视图对象列表。
     *
     * @param source 查询结果的视图对象列表
     * @return 通用的下拉选择视图对象列表
     */
    List<GetCommonSimplePropertyVo> viewDtoList2CommonSelectVoList(List<AccountDeptViewDto> source);
}
