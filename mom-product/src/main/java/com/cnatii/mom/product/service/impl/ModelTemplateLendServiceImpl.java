package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.enums.product.LendType;
import com.cnatii.mom.common.enums.product.TemplateStatusEnum;
import com.cnatii.mom.common.product.dto.add.ModelTemplateAddDto;
import com.cnatii.mom.common.product.dto.add.ModelTemplateDetailAddDto;
import com.cnatii.mom.common.product.dto.add.ModelTemplateLendAddDto;
import com.cnatii.mom.common.product.dto.add.ModelTemplateLendDetailAddDto;
import com.cnatii.mom.common.product.dto.query.ModelTemplateLendDetailQueryDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.product.biz.ModelTemplateBiz;
import com.cnatii.mom.product.biz.ModelTemplateLendBiz;
import com.cnatii.mom.product.biz.ModelTemplateLendDetailBiz;
import com.cnatii.mom.product.entity.ModelTemplate;
import com.cnatii.mom.product.entity.ModelTemplateLendDetail;
import com.cnatii.mom.product.mapper.ModelTemplateLendDetailMapper;
import com.cnatii.mom.product.service.ModelTemplateLendService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 模板管理出借记录表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
@Service
public class ModelTemplateLendServiceImpl implements ModelTemplateLendService {

    @Resource
    private ModelTemplateLendBiz biz;

    @Resource
    private ModelTemplateLendDetailBiz detailBiz;

    @Resource
    private ModelTemplateBiz modelTemplateBiz;

    @Resource
    private AccountUserClient accountUserClient;

    /**
     * 领用模板
     *
     * @param addDto 添加dto
     */
    @Override
    public void receive(ModelTemplateAddDto addDto) {
        if (CollUtil.isEmpty(addDto.getLendUserIdList())) {
            addDto.setLendUserIdList(Arrays.asList(LoginHelper.getUserId()));
        }
        List<ModelTemplateDetailAddDto> detailList = checkParam(addDto);
        //插入出借主表数据
        ModelTemplateLendAddDto lendAddDto = new ModelTemplateLendAddDto();
        lendAddDto.setId(IdUtil.getSnowflakeNextIdStr());
        lendAddDto.setTemplateId(addDto.getTemplateId());
        lendAddDto.setLendDate(LocalDateTime.now());
        lendAddDto.setLendPerson(StrUtil.join(",", addDto.getLendUserIdList()));
        List<AccountUserViewDto> userViewDtoList = accountUserClient.queryList(AccountUserQueryDto.builder().idList(addDto.getLendUserIdList()).build());
        if (CollUtil.isNotEmpty(userViewDtoList)) {
            lendAddDto.setLendPersonName(userViewDtoList.stream().map(AccountUserViewDto::getName).collect(Collectors.joining(",")));
        }
        lendAddDto.setLendType(addDto.getLendType());
        biz.add(lendAddDto);

        //修改主表领用时间
        modelTemplateBiz.update(new LambdaUpdateWrapper<ModelTemplate>().set(ModelTemplate::getReceiveDate, LocalDate.now())
                .eq(ModelTemplate::getId, addDto.getTemplateId()));

        //插入出借明细数据
        List<ModelTemplateLendDetailAddDto> detailSaveList = new ArrayList<>();
        for (ModelTemplateDetailAddDto modelTemplateDetailAddDto : detailList) {
            ModelTemplateLendDetailAddDto tmpAdd = ModelTemplateLendDetailMapper.INSTANCE.detailAdd2LendDetailAddDto(modelTemplateDetailAddDto);
            tmpAdd.setTemplateId(addDto.getTemplateId());
            tmpAdd.setTemplateDetailId(modelTemplateDetailAddDto.getId());
            tmpAdd.setLendId(lendAddDto.getId());
            tmpAdd.setLendType(addDto.getLendType());
            detailSaveList.add(tmpAdd);
        }
        detailBiz.batchAdd(detailSaveList);
        //如果全部领用完成，则更新模板状态
        List<ModelTemplateLendDetail> lendDetailList = detailBiz.queryList(ModelTemplateLendDetailQueryDto.builder().templateId(addDto.getTemplateId())
                .lendType(addDto.getLendType()).build());
        Map<String, List<ModelTemplateLendDetail>> afterLendDetailMap = lendDetailList.stream().collect(Collectors.groupingBy(ModelTemplateLendDetail::getTemplateDetailId));

        handle(addDto, detailList, afterLendDetailMap);

    }

    @Override
    public void taReturnTemplate(ModelTemplateAddDto addDto) {
        addDto.setLendType(LendType.RETURN.getCode());

        // 1. 参数准备和校验
        prepareLendUsers(addDto);

        // 1.1. 参数校验和数据准备
        List<ModelTemplateDetailAddDto> validDetailList = checkParam(addDto);

        // 1.2. 校验重复归还
        checkDuplicateReturn(addDto.getTemplateId());

        // 2. 创建出借记录（主表+明细）
        createLendRecord(addDto, validDetailList);

        // 3. 更新模板状态
        updateTemplateStatus(addDto.getTemplateId(), addDto.getLendType());
    }

    private void handle(ModelTemplateAddDto addDto, List<ModelTemplateDetailAddDto> detailList, Map<String, List<ModelTemplateLendDetail>> afterLendDetailMap) {
        long count = 0L;
        for (ModelTemplateDetailAddDto modelTemplateDetailAddDto : detailList) {
            if (CollUtil.isNotEmpty(afterLendDetailMap) && afterLendDetailMap.containsKey(modelTemplateDetailAddDto.getId())) {
                List<ModelTemplateLendDetail> tmpDetail = afterLendDetailMap.get(modelTemplateDetailAddDto.getId());
                long lendNumber = tmpDetail.stream().mapToLong(ModelTemplateLendDetail::getLendNumber).sum();
                count = count + (modelTemplateDetailAddDto.getFinishNumber() - lendNumber);
            }
        }
        if (count == 0) {
            LambdaUpdateWrapper<ModelTemplate> param = new LambdaUpdateWrapper<ModelTemplate>()
                    .set(ModelTemplate::getDataStatus, TemplateStatusEnum.COMPLETED.getCode())
                    .set(ModelTemplate::getRealFinishDate, LocalDate.now())
                    .eq(ModelTemplate::getId, addDto.getTemplateId());
            if (LendType.LEND.getCode().equals(addDto.getLendType())) {
                param.set(ModelTemplate::getRealFinishDate, LocalDate.now());
                param.set(ModelTemplate::getDataStatus, TemplateStatusEnum.COMPLETED.getCode());
            }
            if (LendType.RETURN.getCode().equals(addDto.getLendType())) {
                param.set(ModelTemplate::getDataStatus, TemplateStatusEnum.RECOVERED.getCode());
            }
            modelTemplateBiz.update(param);
        }
    }

    private static List<ModelTemplateDetailAddDto> checkParam(ModelTemplateAddDto addDto) {
        if (StrUtil.isBlank(addDto.getTemplateId())) {
            throw new CheckedException("模板主键不能为空");
        }
        if (CollUtil.isEmpty(addDto.getDetailList())) {
            throw new CheckedException("领用明细不能为空");
        }
        if (CollUtil.isEmpty(addDto.getLendUserIdList())) {
            throw new CheckedException("领用人没有选择");
        }
        List<ModelTemplateDetailAddDto> detailList = addDto.getDetailList().stream().filter(i -> i.getLendNumber() != null).toList();
        if (CollUtil.isEmpty(detailList)) {
            throw new CheckedException("领用都为空，无法提交，请填写对应的领用数量");
        }
        if (LendType.LEND.getCode().equals(addDto.getLendType())) {
            List<String> checkList = new ArrayList<>();
            List<String> verifyList = new ArrayList<>();
            for (ModelTemplateDetailAddDto modelTemplateDetailAddDto : detailList) {
                if (modelTemplateDetailAddDto.getLendNumber() == 0) {
                    verifyList.add(modelTemplateDetailAddDto.getReceiveTypeName() + "(" + modelTemplateDetailAddDto.getPartName() + ")");
                }

                if (modelTemplateDetailAddDto.getLendNumber() > modelTemplateDetailAddDto.getStockNumber()) {
                    checkList.add(modelTemplateDetailAddDto.getReceiveTypeName() + "(" + modelTemplateDetailAddDto.getPartName() + ")");
                }
            }
            if (CollUtil.isNotEmpty(verifyList)) {
                throw new CheckedException("领用数量不能输入0，请检查：" + StrUtil.join(",", verifyList));
            }

            if (CollUtil.isNotEmpty(checkList)) {
                throw new CheckedException("领用数量不能大于库存数量，请检查：" + StrUtil.join(",", checkList));
            }
        }
        if (LendType.RETURN.getCode().equals(addDto.getLendType())) {
            checkReturnParam(detailList);
        }
        return detailList;
    }

    private static void checkReturnParam(List<ModelTemplateDetailAddDto> detailList) {
        List<String> checkList = new ArrayList<>();
        List<String> verifyList = new ArrayList<>();
        for (ModelTemplateDetailAddDto modelTemplateDetailAddDto : detailList) {
            if (modelTemplateDetailAddDto.getLendNumber() == 0) {
                verifyList.add(modelTemplateDetailAddDto.getReceiveTypeName() + "(" + modelTemplateDetailAddDto.getPartName() + ")");
            }

            if (modelTemplateDetailAddDto.getLendNumber() > modelTemplateDetailAddDto.getReturnNumber()) {
                checkList.add(modelTemplateDetailAddDto.getReceiveTypeName() + "(" + modelTemplateDetailAddDto.getPartName() + ")");
            }
        }

        if (CollUtil.isNotEmpty(verifyList)) {
            throw new CheckedException("归还数量不能输入0，请检查：" + StrUtil.join(",", verifyList));
        }
        if (CollUtil.isNotEmpty(checkList)) {

            throw new CheckedException("归还数量不能大于待归还，请检查：" + StrUtil.join(",", checkList));
        }
    }

    /**
     * 准备借用用户列表（如果为空则使用当前登录用户）
     */
    private void prepareLendUsers(ModelTemplateAddDto addDto) {
        if (CollUtil.isEmpty(addDto.getLendUserIdList())) {
            addDto.setLendUserIdList(Collections.singletonList(LoginHelper.getUserId()));
        }
    }

    /**
     * 创建出借记录（主表和明细）
     *
     * @param addDto          借用DTO
     * @param validDetailList 有效的明细列表
     * @return 借用记录ID
     */
    private String createLendRecord(ModelTemplateAddDto addDto, List<ModelTemplateDetailAddDto> validDetailList) {
        // 1. 创建主表记录
        String lendId = createLendMasterRecord(addDto);

        // 2. 批量插入明细记录
        batchSaveLendDetails(addDto, validDetailList, lendId);

        return lendId;
    }

    /**
     * 创建出借主表记录
     */
    private String createLendMasterRecord(ModelTemplateAddDto addDto) {
        ModelTemplateLendAddDto lendAddDto = new ModelTemplateLendAddDto();
        lendAddDto.setId(IdUtil.getSnowflakeNextIdStr());
        lendAddDto.setTemplateId(addDto.getTemplateId());
        lendAddDto.setLendDate(LocalDateTime.now());
        lendAddDto.setLendPerson(StrUtil.join(",", addDto.getLendUserIdList()));

        // 查询并设置用户名
        List<AccountUserViewDto> userViewDtoList = accountUserClient.queryList(
                AccountUserQueryDto.builder().idList(addDto.getLendUserIdList()).build()
        );
        if (CollUtil.isNotEmpty(userViewDtoList)) {
            lendAddDto.setLendPersonName(
                    userViewDtoList.stream()
                            .map(AccountUserViewDto::getName)
                            .collect(Collectors.joining(","))
            );
        }

        lendAddDto.setLendType(addDto.getLendType());
        biz.add(lendAddDto);

        return lendAddDto.getId();
    }

    /**
     * 批量插入出借明细
     */
    private void batchSaveLendDetails(ModelTemplateAddDto addDto,
                                      List<ModelTemplateDetailAddDto> validDetailList,
                                      String lendId) {
        List<ModelTemplateLendDetailAddDto> detailSaveList = new ArrayList<>();
        for (ModelTemplateDetailAddDto detailDto : validDetailList) {
            ModelTemplateLendDetailAddDto tmpAdd = ModelTemplateLendDetailMapper.INSTANCE
                    .detailAdd2LendDetailAddDto(detailDto);
            tmpAdd.setTemplateId(addDto.getTemplateId());
            tmpAdd.setTemplateDetailId(detailDto.getId());
            tmpAdd.setLendId(lendId);
            tmpAdd.setLendType(addDto.getLendType());

            // 归还类型时，计算废弃数量
            // 废弃数量 = 累计领用数量 - 累计归还数量 - 本次归还数量
            Long totalLent = queryTotalLendNumber(detailDto.getId(), LendType.LEND.getCode());
            Long totalReturned = queryTotalLendNumber(detailDto.getId(), LendType.RETURN.getCode());
            long discardNumber = totalLent - totalReturned - detailDto.getLendNumber();
            tmpAdd.setDiscardNumber(discardNumber > 0 ? discardNumber : 0);

            detailSaveList.add(tmpAdd);
        }
        detailBiz.batchAdd(detailSaveList);
    }

    /**
     * 更新模板状态
     */
    private void updateTemplateStatus(String templateId, Integer lendType) {
        LambdaUpdateWrapper<ModelTemplate> param = new LambdaUpdateWrapper<ModelTemplate>()
                .eq(ModelTemplate::getId, templateId);

        if (LendType.LEND.getCode().equals(lendType)) {
            param.set(ModelTemplate::getRealFinishDate, LocalDate.now());
            param.set(ModelTemplate::getDataStatus, TemplateStatusEnum.COMPLETED.getCode());
        } else if (LendType.RETURN.getCode().equals(lendType)) {
            param.set(ModelTemplate::getDataStatus, TemplateStatusEnum.RECOVERED.getCode());
        }

        modelTemplateBiz.update(param);
    }

    /**
     * 校验是否已经归还过相同的明细记录
     */
    private void checkDuplicateReturn(String templateId) {
        // 获取当前已归还的记录
        List<ModelTemplateLendDetail> returnedDetails = detailBiz.queryList(
                ModelTemplateLendDetailQueryDto.builder()
                        .templateId(templateId)
                        .lendType(LendType.RETURN.getCode())
                        .build()
        );

        if (CollUtil.isNotEmpty(returnedDetails)) {
            throw new CheckedException("该模板已经归还过，不能重复归还");
        }
    }

    /**
     * 查询某个模板明细的累计出借/归还数量
     */
    private Long queryTotalLendNumber(String templateDetailId, Integer lendType) {
        List<ModelTemplateLendDetail> details = detailBiz.queryList(
                ModelTemplateLendDetailQueryDto.builder()
                        .templateDetailId(templateDetailId)
                        .lendType(lendType)
                        .build()
        );
        return details.stream()
                .mapToLong(ModelTemplateLendDetail::getLendNumber)
                .sum();
    }
}
