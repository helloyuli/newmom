package com.cnatii.mom.data.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.dto.add.DataWorkshopAddDto;
import com.cnatii.mom.common.data.dto.modify.DataWorkshopModifyDto;
import com.cnatii.mom.common.data.dto.query.DataWorkshopQueryDto;
import com.cnatii.mom.common.data.dto.view.DataWorkshopViewDto;
import com.cnatii.mom.common.enums.data.Source;
import com.cnatii.mom.common.enums.data.WorkshopPhaseEnum;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.data.biz.WorkshopBiz;
import com.cnatii.mom.data.entity.Workshop;
import com.cnatii.mom.data.mapper.WorkshopMapper;
import com.cnatii.mom.data.service.WorkshopService;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * <p>
 * 工段表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Component
public class WorkshopServiceImpl implements WorkshopService {

    private final WorkshopBiz biz;

    @Autowired
    public WorkshopServiceImpl(WorkshopBiz biz) {
        this.biz = biz;
    }


    /**
     * 列表查询工段    实现方法
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataWorkshopViewDto}>
     */
    @Override
    public List<DataWorkshopViewDto> queryList(DataWorkshopQueryDto queryDto) {

        List<Workshop> workshops = biz.queryList(queryDto);
        if (CollUtil.isEmpty(workshops)) {
            return null;
        }
        List<DataWorkshopViewDto> viewDtoList = WorkshopMapper.INSTANCE.entityList2ViewDtoList(workshops);
        initListResult(viewDtoList);

        return viewDtoList;
    }

    /**
     * 分页查询工段   实现方法
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link DataWorkshopViewDto}>
     */
    @Override
    public PageInfo<DataWorkshopViewDto> queryPage(DataWorkshopQueryDto queryDto) {

        PageInfo<DataWorkshopViewDto> pageInfo = biz.queryWorkshopPage(queryDto);
        if (pageInfo == null) {
            return null;
        }

        initListResult(pageInfo.getList());

        return pageInfo;
    }

    @Override
    public Boolean add(DataWorkshopAddDto addDto) {
        var loginUser = LoginHelper.getLoginUser();
        long count = biz.count(new LambdaQueryWrapper<Workshop>()
                .eq(Workshop::getCode, addDto.getCode())
                .eq(Workshop::getDelFlag, false)
                .eq(Workshop::getTenantId, loginUser.getTenantId()));
        if (count > 0) {
            throw new ServiceException("已经存在相同工段代码：" + addDto.getCode());
        }
        if (!Character.isLetter(addDto.getCode().charAt(0))) {
            throw new ServiceException("工段代码首字母只能为字母：" + addDto.getCode());
        }
        if (addDto.getPhilippineTicketShowStatus() && StrUtil.isBlank(addDto.getNameAbbreviation())) {
            throw new ServiceException("菲票展示开启工段简称不能是空的");
        }
        checkCode(addDto.getCode(), null);

        return biz.add(addDto);
    }

    @Override
    public Boolean update(DataWorkshopModifyDto modifyDto) {
        if (Optional.ofNullable(modifyDto).isEmpty()) {
            throw new ServiceException("找不到要修改的数据");
        }

        Workshop data = biz.getById(modifyDto.getId());
        if (!data.getCode().equals(modifyDto.getCode())) {
            throw new ServiceException("工段代码不能修改，只能新增");
        }
        if (modifyDto.getPhilippineTicketShowStatus() && StrUtil.isBlank(modifyDto.getNameAbbreviation())) {
            throw new ServiceException("菲票展示开启工段简称不能是空的");
        }
        checkCode(modifyDto.getCode(), modifyDto.getId());
        return biz.update(modifyDto);
    }


    private void checkCode(String code, String neId){
        List<Workshop> workshops = biz.queryList(DataWorkshopQueryDto.builder().eqCode(code).neId(neId).build());
        if (CollUtil.isNotEmpty(workshops)) {
            throw new ServiceException("工段的代码重复");
        }
    }


    /**
     * 初始化列表查询
     *
     * @param viewDtoList 查看dto列表
     */
    private void initListResult(List<DataWorkshopViewDto> viewDtoList) {
        if (CollUtil.isNotEmpty(viewDtoList)) {
            for (DataWorkshopViewDto dataWorkshopViewDto : viewDtoList) {
                dataWorkshopViewDto.setSourceName(Source.getNameByCode(dataWorkshopViewDto.getSource()));
                if (Source.INSERT.getCode().equals(dataWorkshopViewDto.getSource())) {
                    dataWorkshopViewDto.setNeedOperation(Boolean.TRUE);
                } else {
                    dataWorkshopViewDto.setNeedOperation(Boolean.FALSE);
                }
                if (dataWorkshopViewDto.getCurrencyStatus() != null && dataWorkshopViewDto.getCurrencyStatus()) {
                    dataWorkshopViewDto.setCurrencyStatusName(BooleanEnum.YES.getName());
                } else {
                    dataWorkshopViewDto.setCurrencyStatusName(BooleanEnum.NO.getName());
                }
                if (dataWorkshopViewDto.getPhilippineTicketShowStatus() != null && dataWorkshopViewDto.getPhilippineTicketShowStatus()) {
                    dataWorkshopViewDto.setPhilippineTicketShowStatusName(BooleanEnum.YES.getName());
                } else {
                    dataWorkshopViewDto.setPhilippineTicketShowStatusName(BooleanEnum.NO.getName());
                }

                String nameByCode = WorkshopPhaseEnum.getNameByCode(dataWorkshopViewDto.getWorkshopPhase());
                dataWorkshopViewDto.setWorkshopPhaseName(nameByCode);
            }
        }
    }
}
