package com.cnatii.mom.account.service;

import com.cnatii.mom.account.entity.Dept;
import com.cnatii.mom.account.vo.output.DeptGetVo;
import com.cnatii.mom.common.account.dto.OrgTreeNode;
import com.cnatii.mom.common.account.dto.add.AccountDeptAddDto;
import com.cnatii.mom.common.account.dto.modify.AccountDeptModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.third.dto.hr.getHrParam;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 部门表 服务类
 * </p>
 *
 * @author liyang
 * @since 2023-09-11
 */
public interface DeptService {
    /**
     * 新增部门列表
     *
     * @param deptAddDto
     * @return
     */
    Boolean add(@RequestBody AccountDeptAddDto deptAddDto);

    /**
     * 查询部门列表
     *
     * @param queryAccountDepartmentDto
     * @return
     */
    List<AccountDeptViewDto> queryList(@RequestBody AccountDeptQueryDto queryAccountDepartmentDto);

    /**
     * 分页查询部门表列表
     *
     * @param queryAccountDepartmentDto 查询部门表dto
     * @return 部门表列表
     */
    PageInfo<AccountDeptViewDto> queryPage(@RequestBody AccountDeptQueryDto queryAccountDepartmentDto);

    /**
     * 删除部门信息
     *
     * @param id
     * @param userId
     * @return
     */
    Boolean delete(String id, String userId);


    /**
     * 同步部门
     *
     * @param param 参数
     */
    Boolean syncDept(getHrParam param);

    /**
     * 根据条件查询二级部门表列表
     * @param queryAccountDeptDto
     * @return
     */
    List<Dept> querySecondList(AccountDeptQueryDto queryAccountDeptDto);

    /**
     * 修改部门信息
     * @param modifyDto
     * @return
     */
    Boolean update(AccountDeptModifyDto modifyDto);

    /**
     * 查询部门树状数据数据
     * @param queryDto
     * @return
     */
    List<AccountDeptViewDto> queryDeptTree(AccountDeptQueryDto queryDto);

    /**
     * 查询单个部门的树状结构
     * @param queryAccountDeptDto
     * @return
     */
    List<AccountDeptViewDto> queryOneDeptTree(AccountDeptQueryDto queryAccountDeptDto);

    /**
     * 查询部门表列表
     *
     * @param queryAccountDeptDto 查询账户部门dto
     * @return {@link PageInfo }<{@link AccountDeptViewDto }>
     * @author lifuhao
     * @date 2024/06/13 21:00:50
     */
    List<AccountDeptViewDto> specifyPage(AccountDeptQueryDto queryAccountDeptDto);


    /**
     * 查询下一级部门列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link AccountDeptViewDto }>
     */
    List<AccountDeptViewDto> queryNextLevelDeptList(AccountDeptQueryDto queryDto);

    List<DeptGetVo> queryListByLineId(AccountDeptQueryDto queryAccountDeptDto);

    /**
     * 根据产线查询关联的部门信息
     *
     * @param queryAccountDeptDto 查询会计部门数据
     * @return {@link List }<{@link DeptGetVo }>
     * @author lifuhao
     * @date 2025/06/10 14:11:33
     */
    List<DeptGetVo> queryLineDeptList(AccountDeptQueryDto queryAccountDeptDto);

    List<DeptGetVo> queryLineDeptListNoChild(AccountDeptQueryDto queryAccountDeptDto);

    /**
     * 同步MDM组织数据到部门
     *
     * @param orgList MDM组织树节点列表
     * @return 同步结果
     */
    Boolean syncMdmOrgToDept(List<OrgTreeNode> orgList);

}
