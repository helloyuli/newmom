package com.cnatii.mom.account.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.account.biz.RoleLogBiz;
import com.cnatii.mom.account.service.RoleLogService;
import com.cnatii.mom.common.account.dto.add.RoleLogAddDto;
import com.cnatii.mom.common.account.dto.query.RoleLogQueryDto;
import com.cnatii.mom.common.account.dto.view.RoleLogViewDto;
import com.cnatii.mom.common.enums.account.OperateType;
import com.cnatii.mom.common.log.enums.OperatorType;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 角色调整记录表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-03-11
 */
@Service
public class RoleLogServiceImpl implements RoleLogService {

    private final RoleLogBiz roleLogBiz;

    @Autowired
    public RoleLogServiceImpl(RoleLogBiz roleLogBiz) {
        this.roleLogBiz = roleLogBiz;
    }


    /**
     * 分页查询角色调整记录表
     *
     * @param queryRoleLogDto 查询角色日志dto
     * @return {@link PageInfo}<{@link RoleLogViewDto}>
     */
    @Override
    public PageInfo<RoleLogViewDto> queryPage(RoleLogQueryDto queryRoleLogDto) {
        //操作时间起止期条件处理
        if (CollUtil.isNotEmpty(queryRoleLogDto.getOperateTimeList())) {
            for (int i = 0; i < queryRoleLogDto.getOperateTimeList().size(); i++) {
                if (i == 0) {
                    queryRoleLogDto.setStartCreateTime(queryRoleLogDto.getOperateTimeList().get(0));
                }
                if (i == 1) {
                    queryRoleLogDto.setEndCreateTime(queryRoleLogDto.getOperateTimeList().get(0));
                }
            }
        }
        PageInfo<RoleLogViewDto> pageInfo = roleLogBiz.queryRoleLogPage(queryRoleLogDto);

        if (pageInfo != null) {
            initListResult(pageInfo.getList());
        }

        return pageInfo;
    }

    /**
     * 初始化角色调整记录并保存
     *
     * @param roleId       角色主键
     * @param operatorType 操作人类型
     * @param memo         备注
     */
    @Override
    public void initAndSave(String roleId, Integer operatorType, String memo) {
        RoleLogAddDto addDto = new RoleLogAddDto();
        addDto.setRoleId(roleId);
        addDto.setOperatorType(operatorType);
        addDto.setMemo(memo);

        roleLogBiz.add(addDto);
    }


    /**
     * 初始化列表查询结果
     *
     * @param list 列表
     */
    private void initListResult(List<RoleLogViewDto> list) {
        if (CollUtil.isNotEmpty(list)) {

            for (RoleLogViewDto roleLogViewDto : list) {
                roleLogViewDto.setOperatorTypeName(OperateType.getNameByCode(roleLogViewDto.getOperatorType()));
            }
        }
    }
}
