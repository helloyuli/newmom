package com.cnatii.mom.account.remote;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import com.cnatii.mom.account.biz.DeptBiz;
import com.cnatii.mom.account.entity.Dept;
import com.cnatii.mom.account.mapper.DeptMapper;
import com.cnatii.mom.account.service.DeptService;
import com.cnatii.mom.account.vo.output.DeptGetVo;
import com.cnatii.mom.common.account.dto.OrgTreeNode;
import com.cnatii.mom.common.account.dto.add.AccountDeptAddDto;
import com.cnatii.mom.common.account.dto.modify.AccountDeptModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.third.dto.hr.getHrParam;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * @author Coke
 */
@RequiredArgsConstructor
@RestController
@RequestMapping(value = "/remote/dept")
public class DeptRemote {

    private final DeptBiz deptBiz;
    private final DeptService deptService;


    /**
     * 同步件资系统部门
     */
    @PostMapping("/syncDept")
    public Boolean syncDept(@RequestBody getHrParam param) {
        return deptService.syncDept(param);
    }

    /**
     * 同步主数据部门
     */
    @PostMapping("/syncMdpDept")
    public Boolean syncMdpDept(@RequestBody getHrParam param) {
        return deptService.syncDept(param);
    }

    /**
     * 查询所有部门信息
     *
     * @param queryAccountDeptDto
     * @return
     */
    @PostMapping(value = "/get-all")
    public List<AccountDeptViewDto> getAll(@RequestBody AccountDeptQueryDto queryAccountDeptDto) {
        List<Dept> list = deptBiz.queryList(queryAccountDeptDto);
        if (CollectionUtil.isEmpty(list)) {
            return new ArrayList<>();
        }
        return DeptMapper.INSTANCE.entityList2ViewDtoList(list);
    }

    /**
     * 根据条件查询部门信息
     *
     * @param queryAccountDeptDto
     * @return
     */
    @PostMapping(value = "/getDept")
    public AccountDeptViewDto getAccountDept(@RequestBody AccountDeptQueryDto queryAccountDeptDto) {
        // 根据条件查询对应的部门信息
        Dept dept = deptBiz.queryByModel(queryAccountDeptDto);

        if (dept == null || Optional.ofNullable(dept).isEmpty()) {
            return null;
        }

        // 返回对应的部门信息
        return DeptMapper.INSTANCE.entity2ViewDto(dept);
    }

    /**
     * 查询部门树状数据数据
     *
     * @param queryDto
     * @return
     */
    @PostMapping("/queryDeptTree")
    List<AccountDeptViewDto> queryDeptTree(@RequestBody AccountDeptQueryDto queryDto) {

        return deptService.queryDeptTree(queryDto);
    }


    /**
     * 查询部门树状数据数据
     *
     * @param queryDto
     * @return
     */
    @PostMapping("/queryDeptOneList")
    List<AccountDeptViewDto> queryDeptOneList(@RequestBody AccountDeptQueryDto queryDto) {

        //查询单个部门以及下面所有的子节点信息
        Dept dept = deptBiz.queryByModel(queryDto);
        if (ObjectUtil.isEmpty(dept)) {
            return null;
        }
        //查询下级子节点的方案，只需要查询对应的数据即可
        AccountDeptQueryDto deptQueryDto = AccountDeptQueryDto.builder().build();
        //查询包含部门层级代码
        deptQueryDto.setParentId(dept.getId());
        List<Dept> deptList = deptBiz.queryList(deptQueryDto);
        return DeptMapper.INSTANCE.entityList2ViewDtoList(deptList);
    }

    /**
     * 通过主键查询部门记录
     *
     * @param queryDto 查询dto
     * @return {@link AccountDeptViewDto }
     */
    @PostMapping("/queryById")
    AccountDeptViewDto queryById(@RequestBody AccountDeptQueryDto queryDto) {
        Dept dept = deptBiz.queryById(queryDto.getId());
        return DeptMapper.INSTANCE.entity2ViewDto(dept);
    }


    /**
     * 双周计划专用  用于获取特定班组数据
     *
     * @param queryAccountDeptVo 查询账户部门
     * @return {@link RestResult }<{@link List }<{@link DeptGetVo }>>
     * @author lifuhao
     * @date 2025/02/17 20:03:11
     */
    @PostMapping("/queryListByLineId")
    List<AccountDeptViewDto> queryListByLineId(@RequestBody AccountDeptQueryDto queryAccountDeptVo) {
        List<DeptGetVo> deptGetVos = deptService.queryListByLineId(queryAccountDeptVo);
        return DeptMapper.INSTANCE.list2VoViewDto(deptGetVos);
    }

    /**
     * 新增部门
     *
     * @param addDto 新增部门DTO
     * @return 新增结果
     */
    @PostMapping("/add")
    public Boolean add(@RequestBody AccountDeptAddDto addDto) {
        return deptService.add(addDto);
    }

    /**
     * 更新部门
     *
     * @param modifyDto 更新部门DTO
     * @return 更新结果
     */
    @PostMapping("/update")
    public Boolean update(@RequestBody AccountDeptModifyDto modifyDto) {
        return deptService.update(modifyDto);
    }

    /**
     * 同步MDM组织数据到部门
     *
     * @param orgList MDM组织树节点列表
     * @return 同步结果
     */
    @PostMapping("/syncMdmOrgToDept")
    public Boolean syncMdmOrgToDept(@RequestBody List<OrgTreeNode> orgList) {
        return deptService.syncMdmOrgToDept(orgList);
    }
}
