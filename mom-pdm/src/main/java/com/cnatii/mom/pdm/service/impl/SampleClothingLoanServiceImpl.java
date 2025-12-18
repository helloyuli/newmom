package com.cnatii.mom.pdm.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cnatii.mom.common.account.client.AccountDeptClient;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.pdm.LendStatus;
import com.cnatii.mom.common.enums.pdm.StockStatus;
import com.cnatii.mom.common.pdm.dto.add.SampleClothingLoanAddDto;
import com.cnatii.mom.common.pdm.dto.query.*;
import com.cnatii.mom.common.pdm.dto.view.SampleClothingLoanViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.pdm.biz.ModelDetailBarcodeBiz;
import com.cnatii.mom.pdm.biz.SampleClothingFlowLogBiz;
import com.cnatii.mom.pdm.biz.SampleClothingLoanBiz;
import com.cnatii.mom.pdm.biz.SampleClothingLocalBiz;
import com.cnatii.mom.pdm.entity.ModelDetailBarcode;
import com.cnatii.mom.pdm.entity.SampleClothingFlowLog;
import com.cnatii.mom.pdm.entity.SampleClothingLoan;
import com.cnatii.mom.pdm.entity.SampleClothingLocal;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.mapper.SampleClothingLoanMapper;
import com.cnatii.mom.pdm.service.SampleClothingLoanService;
import com.cnatii.mom.pdm.service.SampleClothingLocalService;
import com.cnatii.mom.pdm.service.WarehouseLocalService;
import com.cnatii.mom.pdm.vo.output.SampleClothingLoanGetVo;
import com.cnatii.mom.pdm.vo.output.SampleClothingLocalGetVo;
import com.cnatii.mom.pdm.vo.query.SampleClothingLoanQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 样衣借出表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
@Transactional(rollbackFor = Exception.class)
public class SampleClothingLoanServiceImpl implements SampleClothingLoanService {

    @Resource
    private AccountUserClient accountUserClient;

    @Resource
    private AccountDeptClient accountDeptClient;

    @Resource
    private SampleClothingLoanBiz biz;
    @Resource
    private SampleClothingLocalBiz clothingLocalBiz;
    @Resource
    private SampleClothingLocalService sampleClothingLocalService;

    @Resource
    private SampleClothingFlowLogBiz sampleClothingFlowLogBiz;

    @Resource
    private WarehouseLocalService warehouseLocalService;

    @Resource
    private ModelDetailBarcodeBiz modelDetailBarcodeBiz;



    /**
     * 新增借出
     * @param addDto
     * @return
     */
    @Override
    public Boolean add(SampleClothingLoanAddDto addDto) {

        //校验是否是借出给自己
        if (addDto.getLoanPersonId().equals(LoginHelper.getUserId())){
            throw new ServiceException("不可以借给自己");
        }
        //校验是否已借出
        SampleClothingLoan sampleClothingLoan = biz.queryByModel(SampleClothingLoanQueryDto.builder().sampleNo(addDto.getSampleNo()).loanPersonId(LoginHelper.getUserId()).build());
        if (ObjectUtil.isNotEmpty(sampleClothingLoan)){
            if (sampleClothingLoan.getLoanStatus().equals(LendStatus.LEND.getCode())){
                throw new ServiceException("已借出样衣不可重复借出");
            }
            if (sampleClothingLoan.getLoanStatus().equals(LendStatus.RETURN.getCode())){
                throw new ServiceException("已归还样衣不可借出");
            }
            sampleClothingLoan.setLoanStatus(LendStatus.LEND.getCode());
            biz.updateById(sampleClothingLoan);
        }


        return lend(addDto,sampleClothingLoan);
    }

    private boolean lend(SampleClothingLoanAddDto addDto,SampleClothingLoan sampleClothingLoan) {



        SampleClothingLocal sampleClothingLocal = clothingLocalBiz.queryByModel(SampleClothingLocalQueryDto.builder().sampleNo(addDto.getSampleNo()).build());
        //根据样衣编号填充数据
        addDto.setLocalId(sampleClothingLocal.getLocalId());
        addDto.setLocalCode(sampleClothingLocal.getLocalCode());
        addDto.setModelId(sampleClothingLocal.getModelId());
        addDto.setModelCode(sampleClothingLocal.getModelCode());
        if (ObjectUtil.isNotEmpty(sampleClothingLoan)){
            addDto.setReturnTime(sampleClothingLoan.getReturnTime());
        }else {
            addDto.setReturnTime(LocalDate.now());
        }
        //借出人
        AccountUserViewDto userViewDto = accountUserClient.getUserById(addDto.getLoanPersonId());
        if (ObjectUtil.isEmpty(userViewDto)){
            throw new ServiceException("没有选择出借人");
        }
        addDto.setLoanPersonName(userViewDto.getName());
        //新增为借入状态
        addDto.setLoanStatus(LendStatus.BORROW.getCode());
        Boolean addFlg = biz.add(addDto);

        //新增借出记录
        SampleClothingFlowLog flowLogAddDto = SampleClothingFlowLog.builder().build();
        BeanUtil.copyProperties(addDto,flowLogAddDto);
        //日志记录表谁创建的相当于谁是借出人，这里特殊处理一下，因为扫码的人都是操作人

        flowLogAddDto.setCreator(userViewDto.getId());
        flowLogAddDto.setCreateName(userViewDto.getName());
        flowLogAddDto.setCreateTime(LocalDateTime.now());
        flowLogAddDto.setUpdater(userViewDto.getCreator());
        flowLogAddDto.setUpdateName(userViewDto.getName());
        flowLogAddDto.setUpdateTime(LocalDateTime.now());
        flowLogAddDto.setStatus(StockStatus.LEND.getCode());
        QueryWrapper<SampleClothingFlowLog> logQueryWrapper = new QueryWrapper<>();
        logQueryWrapper.in("status",Arrays.asList(StockStatus.OUTBOUND.getCode(), StockStatus.LEND.getCode()));
        //编号变更(递增)
        long count = sampleClothingFlowLogBiz.count(logQueryWrapper)+1;
        flowLogAddDto.setLogCode("CK"+count);
        Boolean addFlg2 = sampleClothingFlowLogBiz.save(flowLogAddDto);

        return addFlg && addFlg2;
    }

    /**
     * 查询样衣借出详情
     * @param id
     * @return
     */
    @Override
    public SampleClothingLoanGetVo queryById(String id) {

        SampleClothingLoan sampleClothingLoan = biz.queryById(id);
        if (ObjectUtil.isEmpty(sampleClothingLoan)){
            return null;
        }

        SampleClothingLoanGetVo clothingLoanGetVo = SampleClothingLoanMapper.INSTANCE.entity2Vo(sampleClothingLoan);
        //返回数据初始化
        initListResult(Collections.singletonList(clothingLoanGetVo));

        //查看样衣位置
        SampleClothingFlowLogQueryDto logQueryDto = SampleClothingFlowLogQueryDto.builder().build();
        logQueryDto.setSampleNo(sampleClothingLoan.getSampleNo());
        SampleClothingFlowLog clothingFlowLog = sampleClothingFlowLogBiz.queryByModel(logQueryDto);
        //最后操作人部门名称
        String creator = clothingFlowLog.getCreator();
        AccountUserViewDto userViewDto = accountUserClient.getUserById(creator);
        AccountDeptViewDto accountDept = accountDeptClient.getAccountDept(AccountDeptQueryDto.builder().id(userViewDto.getDeptId()).build());
        if (ObjectUtil.isNotEmpty(accountDept)){
            //操作人所在部门
            clothingLoanGetVo.setPosition(clothingFlowLog.getCreateName()+"/"+accountDept.getName());
            //操作时间
            clothingLoanGetVo.setOperateTime(clothingFlowLog.getCreateTime());
        }

        return clothingLoanGetVo;
    }

    /**
     * 扫码提交
     * @param param
     * @return
     */
    @Override
    public Boolean scanSubmit(String param) {
        JSONObject parseObject = JSON.parseObject(param);

        if (!parseObject.containsKey("sampleNo")){
            throw new ServiceException("样衣编码必填");
        }
        String sampleNo = parseObject.getString("sampleNo");
        //校验是否已借出
        SampleClothingLoan sampleClothingLoan = biz.queryByModel(SampleClothingLoanQueryDto.builder().sampleNo(sampleNo).loanPersonId(LoginHelper.getUserId()).build());

        if (ObjectUtil.isNotEmpty(sampleClothingLoan)){
            //校验是否是借出给自己
            if (sampleClothingLoan.getLoanPersonId().equals(LoginHelper.getUserId())){
                throw new ServiceException("不可以借给自己");
            }
            sampleClothingLoan.setLoanStatus(LendStatus.LEND.getCode());
            biz.updateById(sampleClothingLoan);
        }

        return lend(SampleClothingLoanAddDto.builder().sampleNo(sampleNo).loanPersonId(LoginHelper.getUserId()).build(),sampleClothingLoan);
    }

    /**
     * 借出样衣数
     * @param queryDto
     * @return
     */
    @Override
    public SampleClothingLoanGetVo queryBorrowedSampleQuantity(SampleClothingLoanQueryDto queryDto) {
        List<SampleClothingLoan> sampleClothingFlowLogs = biz.queryList(SampleClothingLoanQueryDto.builder()
                .loanStatusList(CollUtil.toList(LendStatus.LEND.getCode(), LendStatus.BORROW.getCode())).loanPersonId(LoginHelper.getUserId()).build());
        SampleClothingLoanGetVo sampleClothingLoanGetVo = new SampleClothingLoanGetVo();
        if (CollUtil.isEmpty(sampleClothingFlowLogs)) {
            sampleClothingLoanGetVo.setLoanNumber(0);
        }
        // 借入数-借出数=我的样衣数
        int lendNumber = (int) sampleClothingFlowLogs.stream().filter(loan -> loan.getLoanStatus().equals(LendStatus.LEND.getCode())).count();
        int borrowNumber = (int) sampleClothingFlowLogs.stream().filter(loan -> loan.getLoanStatus().equals(LendStatus.BORROW.getCode())).count();
        sampleClothingLoanGetVo.setLoanNumber(lendNumber);
        sampleClothingLoanGetVo.setMySampleNumber(borrowNumber);
        return sampleClothingLoanGetVo;
    }


    /**
     * 我的样衣列表
     * @param querySampleClothingLoanVo
     * @return
     */
    @Override
    public RestResult<List<SampleClothingLoanGetVo>> mySampleClothingPage(SampleClothingLoanQueryVo querySampleClothingLoanVo) {
        //1、信息转换处理
        SampleClothingLoanQueryDto querySampleClothingLoanDto = SampleClothingLoanMapper.INSTANCE.queryVo2Dto(querySampleClothingLoanVo);

        //只查看但前用户入的样衣
        querySampleClothingLoanDto.setLoanPersonId(LoginHelper.getUserId());
        //我的样衣只查看借入的样衣数据
        querySampleClothingLoanDto.setLoanStatusList(Arrays.asList(LendStatus.BORROW.getCode()));

        //2、查询处理
        PageInfo<SampleClothingLoanViewDto> pageInfo = biz.querySampleClothingLoanPage(querySampleClothingLoanDto);

        if (pageInfo == null) {
            return RestResult.success(null);
        }
        List<SampleClothingLoanGetVo> getVoList =  SampleClothingLoanMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        //返回数据初始化
        initListResult(getVoList);

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    /**
     * 返回数据初始化
     * @param getVoList
     */
    private void initListResult(List<SampleClothingLoanGetVo> getVoList) {

        //查询对应的数据填充
        List<String> sampleNoList = getVoList.stream().map(SampleClothingLoanGetVo::getSampleNo).toList();
        Map<String, SampleClothingLocalGetVo> clothingLocalGetVoMap = new HashMap<>();
        List<SampleClothingLocalGetVo> clothingLocalGetVos = sampleClothingLocalService.queryList(SampleClothingLocalQueryDto.builder().sampleNoList(sampleNoList).build());
        if (CollUtil.isNotEmpty(clothingLocalGetVos)){
            clothingLocalGetVoMap = clothingLocalGetVos.stream().collect(Collectors.toMap(SampleClothingLocalGetVo::getSampleNo, Function.identity()));
        }

        //库区数据
        List<String> localIdList = getVoList.stream().map(SampleClothingLoanGetVo::getLocalId).toList();
        //根据库位id反查仓库、库区数据(需要反查一下数据)
        HashMap<String,HashMap<String,String>> warehouseMap =   warehouseLocalService.queryWarehouseMap(WarehouseLocalQueryDto.builder().idList(localIdList).build());

        //样衣数据
        List<ModelDetailBarcode> modelDetailBarcodes = modelDetailBarcodeBiz.queryList(ModelDetailBarcodeQueryDto.builder().sampleNoList(sampleNoList).build());
        Map<String, ModelDetailBarcode> detailBarcodeMap = modelDetailBarcodes.stream().collect(Collectors.toMap(ModelDetailBarcode::getSampleNo, Function.identity(), (k1, k2) -> k2));


        Map<String, SampleClothingLocalGetVo> finalClothingLocalGetVoMap = clothingLocalGetVoMap;
        getVoList.forEach(f -> {

            //返回组装数据
            SampleClothingLocalGetVo sampleClothingLocalGetVo = finalClothingLocalGetVoMap.get(f.getSampleNo());
            if (ObjectUtil.isNotEmpty(sampleClothingLocalGetVo)){
                f.setModelCode(sampleClothingLocalGetVo.getModelCode());
                f.setStyleClassifyName(sampleClothingLocalGetVo.getStyleClassifyName());
                f.setBrandName(sampleClothingLocalGetVo.getBrandName());
                f.setQuarterDictionaryDetailName(sampleClothingLocalGetVo.getQuarterDictionaryDetailName());
                f.setStageDictionaryDetailName(sampleClothingLocalGetVo.getStageDictionaryDetailName());
                f.setSexDictionaryDetailName(sampleClothingLocalGetVo.getSexDictionaryDetailName());
                f.setUdClothingDictionaryDetailName(sampleClothingLocalGetVo.getUdClothingDictionaryDetailName());
                f.setKnitWovenDictionaryDetailName(sampleClothingLocalGetVo.getKnitWovenDictionaryDetailName());
                f.setImgUrlList(sampleClothingLocalGetVo.getImgUrlList());
            }

            //颜色尺码
            ModelDetailBarcode modelDetailBarcode = detailBarcodeMap.get(f.getSampleNo());
            if (modelDetailBarcode != null) {
                f.setColorName(modelDetailBarcode.getColorName());
                f.setMeasure(modelDetailBarcode.getMeasure());
            }

            //返回仓库
            HashMap<String, String> hashMap = warehouseMap.get(f.getLocalId());
            if (ObjectUtil.isNotEmpty(hashMap)){
                f.setWarehouseName(hashMap.get("warehouseName"));
                f.setWarehouseCode(hashMap.get("warehouseCode"));
                f.setLocalName(hashMap.get("localName"));
                f.setAreaCode(hashMap.get("areaCode"));
                f.setAreaName(hashMap.get("areaName"));
            }

        });
    }


}
