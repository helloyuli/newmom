package com.cnatii.mom.hanger.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import com.cnatii.mom.common.core.domain.model.LoginUser;
import com.cnatii.mom.common.enums.hanger.ChangeType;
import com.cnatii.mom.common.hanger.dto.add.RankLogAddDto;
import com.cnatii.mom.common.hanger.dto.add.RankLogBatchAddDto;
import com.cnatii.mom.common.hanger.dto.query.RankLogQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankLogViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.hanger.biz.RankLogBiz;
import com.cnatii.mom.hanger.entity.RankLog;
import com.cnatii.mom.hanger.mapper.RankLogMapper;
import com.cnatii.mom.hanger.service.RankLogService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 人机排位日志表 服务实现类
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
@Service
@Slf4j
public class RankLogServiceImpl implements RankLogService {

    private final RankLogBiz rankLogBiz;


    @Autowired
    public RankLogServiceImpl(RankLogBiz rankLogBiz) {
        this.rankLogBiz = rankLogBiz;
    }


    /**
     * 人机排位日志列表接口
     *
     * @param queryRankLogDto 查询秩日志dto
     * @return {@link List}<{@link RankLogViewDto}>
     */
    @Override
    public List<RankLogViewDto> queryList(RankLogQueryDto queryRankLogDto) {
        initQuery(queryRankLogDto);
        List<RankLog> rankLogs = rankLogBiz.queryList(queryRankLogDto);
        if (CollUtil.isEmpty(rankLogs)) {
            return null;
        }
        List<RankLogViewDto> viewDtoList = RankLogMapper.INSTANCE.entityList2ViewDtoList(rankLogs);
        initListResult(viewDtoList);
        return viewDtoList;
    }

    /**
     * 保存日志
     *
     * @param rankId       等级id
     * @param changeField  变更字段
     * @param changeBefore 更改之前
     * @param changeAfter  之后更改
     */
    @Override
    public void saveLog(String rankId, String changeField, String changeBefore, String changeAfter) {
        RankLogAddDto addDto = getLogInfo(rankId, changeField, changeBefore, changeAfter);
        rankLogBiz.add(addDto);
    }



    /**
     * 批量保存日志
     *
     * @param addList 添加列表
     */
    @Override
    public void batchSaveLog(List<RankLogBatchAddDto> addList) {
        List<RankLogAddDto> batchSave = new ArrayList<>();
        if (CollUtil.isNotEmpty(addList)) {
            for (RankLogBatchAddDto logInfo : addList) {
                batchSave.add(getLogInfo(logInfo.getRankId(), logInfo.getChangeField(), logInfo.getChangeBefore(), logInfo.getChangeAfter()));
            }
        }
        if (CollUtil.isNotEmpty(batchSave)) {
            rankLogBiz.batchAdd(batchSave);
        }
    }

    /**
     * 获取日志信息
     *
     * @param rankId       排名id
     * @param changeField  更改字段
     * @param changeBefore 更改之前
     * @param changeAfter  更改后
     * @return {@link RankLogAddDto }
     */
    private RankLogAddDto getLogInfo(String rankId, String changeField, String changeBefore, String changeAfter) {
        //设置logNo
        String logNo = "LOG" + DateUtil.current();
        //拼装日志对象
        RankLogAddDto addDto = new RankLogAddDto();
        addDto.setLogNo(logNo);
        addDto.setRankId(rankId);
        addDto.setChengeTime(LocalDateTime.now());
        LoginUser loginUser = LoginHelper.getLoginUser();
        if (loginUser == null) {
            addDto.setChengePersonId("admin");
            addDto.setChangePersonName("admin");
        }else {
            addDto.setChengePersonId(loginUser.getUserId());
            addDto.setChangePersonName(loginUser.getUsername());
        }
        addDto.setChangeType(ChangeType.USER_UPDATE.getCode().byteValue());
        addDto.setChangeField(changeField);
        addDto.setChangeBefore(changeBefore);
        addDto.setChangeAfter(changeAfter);
        return addDto;
    }

    /**
     * 初始化查询条件
     *
     * @param queryRankLogDto 查询秩日志dto
     */
    private void initQuery(RankLogQueryDto queryRankLogDto){
        if (CollUtil.isNotEmpty(queryRankLogDto.getChangeTimeInterval())) {
            queryRankLogDto.setChangeTimeBegin(LocalDateTimeUtil.parse(queryRankLogDto.getChangeTimeInterval().get(0)));
            queryRankLogDto.setChangeTimeTo(LocalDateTimeUtil.parse(queryRankLogDto.getChangeTimeInterval().get(1)));
        }
    }


    /**
     * 初始化列表查询结果
     *
     * @param viewDtoList 查看dto列表
     */
    private void initListResult(List<RankLogViewDto> viewDtoList){
        if (CollUtil.isNotEmpty(viewDtoList)) {

            for (RankLogViewDto rankLogViewDto : viewDtoList) {
                rankLogViewDto.setChangeTypeName(ChangeType.getNameByCode(Integer.valueOf(rankLogViewDto.getChangeType())));
            }
        }
    }


}
