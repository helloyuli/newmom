package com.cnatii.mom.product.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.account.client.AccountDeptClient;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.data.client.DataBrandClient;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.client.DataStyleClassifyClient;
import com.cnatii.mom.common.data.dto.query.DataBrandQueryDto;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.query.DataStyleClassifyQueryDto;
import com.cnatii.mom.common.data.dto.view.DataBrandViewDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.data.dto.view.DataStyleClassifyViewDto;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.product.AttributeEnum;
import com.cnatii.mom.common.enums.product.DetailCodeEnum;
import com.cnatii.mom.common.hanger.client.HangerLineClient;
import com.cnatii.mom.common.hanger.dto.query.HangerLineQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerLineViewDto;
import com.cnatii.mom.common.product.dto.add.TeamPositioningAddDto;
import com.cnatii.mom.common.product.dto.modify.OrderEfficiencyModifyDto;
import com.cnatii.mom.common.product.dto.modify.TeamPositioningModifyDto;
import com.cnatii.mom.common.product.dto.query.OrderEfficiencyQueryDto;
import com.cnatii.mom.common.product.dto.query.TeamPositioningQueryDto;
import com.cnatii.mom.common.product.dto.query.TeamPositioningStyleClassifyQueryDto;
import com.cnatii.mom.common.product.dto.view.OrderEfficiencyViewDto;
import com.cnatii.mom.common.product.dto.view.SchedulingLineDateViewDto;
import com.cnatii.mom.common.product.dto.view.TeamPositioningStyleClassifyViewDto;
import com.cnatii.mom.common.product.dto.view.TeamPositioningViewDto;
import com.cnatii.mom.product.biz.TeamPositioningBiz;
import com.cnatii.mom.product.biz.TeamPositioningStyleClassifyBiz;
import com.cnatii.mom.product.entity.TeamPositioning;
import com.cnatii.mom.product.entity.TeamPositioningStyleClassify;
import com.cnatii.mom.product.mapper.OrderEfficiencyMapper;
import com.cnatii.mom.product.service.OrderEfficiencyService;
import com.cnatii.mom.product.service.TeamPositioningService;
import com.cnatii.mom.product.vo.input.OrderEfficiencyPutVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 班组定位 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
@Service
public class TeamPositioningServiceImpl implements TeamPositioningService {

    @Resource
    private TeamPositioningBiz biz;

    @Resource
    private OrderEfficiencyService orderEfficiencyService;

    @Resource
    private AccountDeptClient accountDeptClient;

    @Resource
    private HangerLineClient hangerLineClient;

    @Resource
    private DataBrandClient brandClient;

    @Resource
    private DataStyleClassifyClient dataStyleClassifyClient;

    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;

    @Resource
    private TeamPositioningStyleClassifyBiz positioningStyleClassifyBiz;


    /**
     * 添加
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/05/24 14:30:19
     */
    @Override
    public Boolean add(TeamPositioningAddDto addDto) {

        if (CollUtil.isEmpty(addDto.getLineIdList())) {
            return false;
        }

        // 1.查询当前车间
        List<AccountDeptViewDto> accountDeptViewDtos = accountDeptClient.getAll(AccountDeptQueryDto.builder().idList(addDto.getLineIdList()).build());

        if (CollUtil.isEmpty(accountDeptViewDtos)) {
            return false;
        }
        Map<String, List<HangerLineViewDto>> hangerLineViewDtoMap =
                hangerLineClient.queryList(HangerLineQueryDto.builder().build()).stream().collect(Collectors.groupingBy(HangerLineViewDto::getDeptId));

        // 2.查询已存在的班组定位
        List<TeamPositioning> teamPositionings = biz.queryList(TeamPositioningQueryDto.builder().deptIdList(addDto.getLineIdList()).build());
        Map<String, List<TeamPositioning>> teamPositioningMap = new HashMap<>();
        if (CollUtil.isNotEmpty(teamPositionings)) {
            teamPositioningMap = teamPositionings.stream().collect(Collectors.groupingBy(TeamPositioning::getDeptId));
        }

        // 4.批量新增
        List<TeamPositioningAddDto> addTeamPositioningDtoList = new ArrayList<>();
        for (AccountDeptViewDto accountDeptViewDto : accountDeptViewDtos) {
            // 已存在的班组定位 不做处理
            if (teamPositioningMap.containsKey(accountDeptViewDto.getId())) {
                throw new ServiceException(accountDeptViewDto.getName() + "该车间已存在班组定位信息，请勿重复添加");
            }

            TeamPositioningAddDto teamPositioningAddDto = new TeamPositioningAddDto();
            if (addDto.getPeopleNumber() != null) {
                teamPositioningAddDto.setPeopleNumber(addDto.getPeopleNumber());
            }
            if (hangerLineViewDtoMap.containsKey(accountDeptViewDto.getId())) {
                String id = hangerLineViewDtoMap.get(accountDeptViewDto.getId()).get(0).getId();
                String lineCode = hangerLineViewDtoMap.get(accountDeptViewDto.getId()).get(0).getLineCode();
                teamPositioningAddDto.setLineId(id);
                teamPositioningAddDto.setLineCode(lineCode);
            } else {
                teamPositioningAddDto.setLineId(accountDeptViewDto.getId());
            }
            teamPositioningAddDto.setLineName(accountDeptViewDto.getName());
            teamPositioningAddDto.setSequence(addDto.getSequence());
            teamPositioningAddDto.setDeptId(accountDeptViewDto.getId());
            addTeamPositioningDtoList.add(teamPositioningAddDto);
        }
        return biz.batchAdd(addTeamPositioningDtoList);
    }

    /**
     * 修改
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/05/24 15:40:31
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean update(TeamPositioningModifyDto modifyDto) {

        // 1.初始化数据
        initialization(modifyDto);

        // 2.修改
        biz.update(modifyDto);

        // 2.1 维护款式品类
        positioningStyleClassifyBiz.savePositioningStyleClassify(modifyDto.getId(), modifyDto.getDataStyleClassifyList());

        // 3.修改订单时效信息
        List<OrderEfficiencyModifyDto> orderEfficiencyAddDtos = modifyDto.getOrderEfficiencyList();
        List<OrderEfficiencyPutVo> orderEfficiencyPutVos = OrderEfficiencyMapper.INSTANCE.dtoList2PutVoList(orderEfficiencyAddDtos);
        if (CollUtil.isNotEmpty(orderEfficiencyPutVos)) {
            for (OrderEfficiencyPutVo orderEfficiencyPutVo : orderEfficiencyPutVos) {
                orderEfficiencyPutVo.setLineId(modifyDto.getLineId());
                if (CollUtil.isEmpty(orderEfficiencyPutVo.getDataStyleClassifyIdList())) {
                    throw new ServiceException("款式品类不能为空 请检查");
                }
                orderEfficiencyPutVo.setTeamPositioningId(modifyDto.getId());
                if (CollUtil.isNotEmpty(orderEfficiencyPutVo.getDataStyleClassifyIdList())) {
                    Set<String> dataStyleClassifyIdSet = new HashSet<>(orderEfficiencyPutVo.getDataStyleClassifyIdList());
                    if (dataStyleClassifyIdSet.size() != orderEfficiencyPutVo.getDataStyleClassifyIdList().size()) {
                        throw new ServiceException("款式品类不能重复 请检查");
                    }
                    orderEfficiencyPutVo.setDataStyleClassifyId(String.join(",", orderEfficiencyPutVo.getDataStyleClassifyIdList()));
                }
            }
        }
        orderEfficiencyService.batchUpdate(orderEfficiencyPutVos);

        return Boolean.TRUE;
    }

    /**
     * 查询 分页
     *
     * @param queryTeamPositioningDto 查询 分页dto
     * @return {@link PageInfo }<{@link TeamPositioningViewDto }>
     * @author lifuhao
     * @date 2024/05/24 19:20:19
     */
    @Override
    public PageInfo<TeamPositioningViewDto> queryTeamPositioningPage(TeamPositioningQueryDto queryTeamPositioningDto) {
        PageInfo<TeamPositioningViewDto> teamPositioningViewDtoPageInfo = biz.queryTeamPositioningPage(queryTeamPositioningDto);

        if (teamPositioningViewDtoPageInfo == null) {
            return null;
        }

        // 初始化返回数据
        initData(teamPositioningViewDtoPageInfo);


        return teamPositioningViewDtoPageInfo;
    }

    /**
     * 查询班组排版设置日期
     * @param queryTeamPositioningDto
     * @return
     */
    @Override
    public List<SchedulingLineDateViewDto> querySchedulingList(TeamPositioningQueryDto queryTeamPositioningDto) {


        TeamPositioningQueryDto queryDto = TeamPositioningQueryDto.builder().build();
        queryDto.setSortColumn("+lineCode");
        List<TeamPositioning> teamPositionings = biz.queryList(queryDto);
        if (CollUtil.isEmpty(teamPositionings)){
            throw new ServiceException("班组定位未设置班组产线数据");
        }

        List<SchedulingLineDateViewDto> dateViewDtos = new ArrayList<>(teamPositionings.size());
        for (TeamPositioning teamPositioning : teamPositionings) {
            SchedulingLineDateViewDto lineDateViewDto = SchedulingLineDateViewDto.builder().build();
            dateViewDtos.add(lineDateViewDto);
            lineDateViewDto.setLineId(teamPositioning.getLineId());
            lineDateViewDto.setLineCode(teamPositioning.getLineCode());
            lineDateViewDto.setLineName(teamPositioning.getLineName());
            lineDateViewDto.setLineAttribute(teamPositioning.getLineAttribute());
            lineDateViewDto.setLineAttributeName(AttributeEnum.getNameByCode(teamPositioning.getLineAttribute()));
            lineDateViewDto.setCustomizeTime(teamPositioning.getCustomizeTime());
            lineDateViewDto.setStartTime(teamPositioning.getStartTime());
            lineDateViewDto.setId(teamPositioning.getId());
        }



        return dateViewDtos;
    }


    /**
     * 保存班组排产日期设置表
     * @param modifyDtoList
     * @return
     */
    @Override
    public Boolean saveSchedulingList(List<TeamPositioningModifyDto> modifyDtoList) {

        //校验产线自定义时间是否为空
        modifyDtoList.forEach(f -> {
            if (f.getCustomizeTime() == null){
                throw new ServiceException(f.getLineName() + ":自定义时间为空");
            }
        });

        List<TeamPositioning> schedulingLineDates = BeanUtil.copyToList(modifyDtoList, TeamPositioning.class);
        schedulingLineDates.forEach(f -> {
            f.setCreateName(null);
            f.setUpdateName(null);
            f.setCreateTime(null);
            f.setUpdateTime(null);
            f.setCreator(null);
            f.setUpdater(null);
        });

        //批量新增或者修改数据
        return biz.saveOrUpdateBatch(schedulingLineDates);
    }

    @Override
    public List<TeamPositioning> queryOptionList(BigDecimal productionCapacity, Set<String> dataStyleClassifyIdSet, Set<String> quarterDictionaryDetailCodeSet) {
        List<TeamPositioning> allTeamPositioningList = biz.queryList(TeamPositioningQueryDto.builder().build());
        if (CollUtil.isEmpty(allTeamPositioningList)) {
            throw new ServiceException("请先维护班组定位数据");
        }

        // 根据产能过滤
        List<TeamPositioning> teamPositioningList = allTeamPositioningList.stream()
                .filter(f -> {
                    int peopleNum = Optional.ofNullable(f.getPeopleNumber()).orElse(0);
                    if (peopleNum < 1) {
                        // 班组人数不能小于1
                        return false;
                    }
                    if (ObjUtil.isNull(f.getProductionCapacity()) || ObjUtil.isNull(f.getProductionCapacityType())) {
                        return false;
                    }
                    if (f.getProductionCapacityType() == -1) {
                        return productionCapacity.compareTo(f.getProductionCapacity()) < 0;
                    } else if (ObjUtil.equals(f.getProductionCapacityType(), 0)) {
                        return ObjUtil.equals(f.getProductionCapacity(), productionCapacity);
                    } else if (f.getProductionCapacityType() == 1) {
                        return productionCapacity.compareTo(f.getProductionCapacity()) > 0;
                    } else {
                        return false;
                    }
                })
                .collect(Collectors.toList());
        if (CollUtil.isEmpty(teamPositioningList)) {
            return teamPositioningList;
        }

        List<String> teamPositionIds = teamPositioningList.stream().map(TeamPositioning::getId).toList();
        List<TeamPositioningStyleClassify> positioningStyleClassifyList = positioningStyleClassifyBiz.queryList(TeamPositioningStyleClassifyQueryDto.builder()
                .teamPositioningIdList(teamPositionIds).build());
        if (CollUtil.isEmpty(positioningStyleClassifyList)) {
            return teamPositioningList;
        }

        Map<String, TeamPositioning> teamPositioningMap = teamPositioningList.stream().collect(Collectors.toMap(TeamPositioning::getId, f -> f));
        List<TeamPositioning> resList = new ArrayList<>();
        for (TeamPositioningStyleClassify positioningStyleClassify : positioningStyleClassifyList) {
            List<String> styleClassifyIdList = StrUtil.split(Optional.ofNullable(positioningStyleClassify.getDataStyleClassifyId()).orElse(StrUtil.EMPTY), StrUtil.COMMA);
            if (CollUtil.isEmpty(styleClassifyIdList)) {
                continue;
            }
            List<String> quarterDictionaryDetailCodes = StrUtil.split(Optional.ofNullable(positioningStyleClassify.getQuarterDictionaryDetailCode()).orElse(StrUtil.EMPTY), StrUtil.COMMA);
            if (CollUtil.isEmpty(quarterDictionaryDetailCodes)) {
                continue;
            }

            // 款式品类：精确匹配
            // 季度：后缀匹配（数据库存储宽泛格式如 Q1，查询参数传入完整格式如 25Q1）
            boolean styleMatched = styleClassifyIdList.stream().anyMatch(dataStyleClassifyIdSet::contains);
            boolean quarterMatched = quarterDictionaryDetailCodes.stream()
                    .anyMatch(dbQuarter -> quarterDictionaryDetailCodeSet.stream()
                            .anyMatch(inputQuarter -> inputQuarter.endsWith(dbQuarter)));
            if (styleMatched && quarterMatched) {
                resList.add(teamPositioningMap.get(positioningStyleClassify.getTeamPositioningId()));
            }
        }

        if (CollUtil.isEmpty(resList)) {
            throw new ServiceException("当前计划未匹配到班组定位");
        }

        return resList;
    }


    /**
     * 初始化数据
     *
     * @param teamPositioningViewDtoPageInfo 团队定位视图dto页面信息
     * @author lifuhao
     * @date 2024/06/03 10:10:26
     */
    private void initData(PageInfo<TeamPositioningViewDto> teamPositioningViewDtoPageInfo) {
        List<DataBrandViewDto> dataBrandViewDtos = brandClient.queryList(DataBrandQueryDto.builder().build());
        List<String> brandIdList = dataBrandViewDtos.stream().map(DataBrandViewDto::getId).distinct().collect(Collectors.toList());
        Map<String, String> brandNameMap = dataBrandViewDtos.stream().collect(Collectors.toMap(DataBrandViewDto::getId, DataBrandViewDto::getBrandName));

        // 查询订单时效信息
        List<OrderEfficiencyViewDto> orderEfficiencyViewDtos = orderEfficiencyService
                .queryList(OrderEfficiencyQueryDto.builder().teamPositioningIdList(teamPositioningViewDtoPageInfo.getList()
                        .stream().map(TeamPositioningViewDto::getId).collect(Collectors.toList())).build());

        Map<String, List<OrderEfficiencyViewDto>> orderEfficiencyMap = new HashMap<>();
        if (CollUtil.isNotEmpty(orderEfficiencyViewDtos)) {
            orderEfficiencyMap = orderEfficiencyViewDtos.stream().collect(Collectors.groupingBy(OrderEfficiencyViewDto::getTeamPositioningId, Collectors.toList()));
        }

        // 查询款式品类名称
        List<DataStyleClassifyViewDto> dataStyleClassifyViewDtos = dataStyleClassifyClient.queryList(DataStyleClassifyQueryDto.builder().build());
        List<String> styleClassifyIdList = dataStyleClassifyViewDtos.stream().map(DataStyleClassifyViewDto::getId).collect(Collectors.toList());
        List<String> styleClassifyNameList = dataStyleClassifyViewDtos.stream().map(DataStyleClassifyViewDto::getName).collect(Collectors.toList());
        Map<String, String> dataStyleNameMap = dataStyleClassifyClient.queryList(DataStyleClassifyQueryDto.builder().build())
                .stream().collect(Collectors.toMap(DataStyleClassifyViewDto::getId, DataStyleClassifyViewDto::getName));

        //上下装
        Map<String, String> clothingNameMap = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.CLOTHING_TYPE.getCode()).build())
                .stream().collect(Collectors.toMap(DataDictionaryDetailViewDto::getDictCode, DataDictionaryDetailViewDto::getDictName));

        // 针梭织
        Map<String, String> knitWovenNameMap = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.KNITTING.getCode()).build())
                .stream().collect(Collectors.toMap(DataDictionaryDetailViewDto::getDictCode, DataDictionaryDetailViewDto::getDictName));
//        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode()).build());
        // 阶段
//        Map<String, String> developmentPhaseNameMap = new HashMap<>();
//        List<String> codeList = new ArrayList<>();
//        if (CollUtil.isNotEmpty(dataDictionaryDetailViewDtos)){
//            codeList = dataDictionaryDetailViewDtos.stream().map(DataDictionaryDetailViewDto::getDictCode).collect(Collectors.toList());
//
//            developmentPhaseNameMap = dataDictionaryDetailViewDtos
//                    .stream().collect(Collectors.toMap(DataDictionaryDetailViewDto::getDictCode, DataDictionaryDetailViewDto::getDictName));
//        }

        List<String> teamPositioningIdList = teamPositioningViewDtoPageInfo.getList().stream().map(TeamPositioningViewDto::getId).toList();
        Map<String, List<TeamPositioningStyleClassifyViewDto>> positioningStyleClassifyMap = positioningStyleClassifyBiz.queryMapByTeamPositioningIds(teamPositioningIdList);

        for (TeamPositioningViewDto teamPositioningViewDto : teamPositioningViewDtoPageInfo.getList()) {
            if (orderEfficiencyMap.containsKey(teamPositioningViewDto.getId())) {
                teamPositioningViewDto.setOrderEfficiencyList(orderEfficiencyMap.get(teamPositioningViewDto.getId()));
            }
            teamPositioningViewDto.setLineAttributeName(AttributeEnum.getNameByCode(teamPositioningViewDto.getLineAttribute()));
            if (StrUtil.isNotEmpty(teamPositioningViewDto.getBrandId()) && !"ALL".equals(teamPositioningViewDto.getBrandId())) {
                teamPositioningViewDto.setBrandIdList(Arrays.asList(teamPositioningViewDto.getBrandId().split(",")));
            } else {
                // 为空默认全部品牌
                teamPositioningViewDto.setBrandIdList(brandIdList);
            }
            if (StrUtil.isNotEmpty(teamPositioningViewDto.getDataStyleClassifyId()) && !"ALL".equals(teamPositioningViewDto.getDataStyleClassifyId())) {
                teamPositioningViewDto.setDataStyleClassifyIdList(Arrays.asList(teamPositioningViewDto.getDataStyleClassifyId().split(",")));
            } else {
                // 为空默认全部品类
                teamPositioningViewDto.setDataStyleClassifyIdList(styleClassifyIdList);
            }
            if (StrUtil.isNotEmpty(teamPositioningViewDto.getUdClothingDictionaryDetailCode())) {
                teamPositioningViewDto.setUdClothingDictionaryDetailCodeList(Arrays.asList(teamPositioningViewDto.getUdClothingDictionaryDetailCode().split(",")));
            }
            if (StrUtil.isNotEmpty(teamPositioningViewDto.getKnitWovenDictionaryDetailCode())) {
                teamPositioningViewDto.setKnitWovenDictionaryDetailCodeList(Arrays.asList(teamPositioningViewDto.getKnitWovenDictionaryDetailCode().split(",")));
            }
            if (StrUtil.isNotEmpty(teamPositioningViewDto.getStageDictionaryDetailCode())) {
                teamPositioningViewDto.setStageDictionaryDetailCodeList(Arrays.asList(teamPositioningViewDto.getStageDictionaryDetailCode().split(",")));
            }

            if (ObjUtil.isNotNull(teamPositioningViewDto.getProductionCapacity()) && teamPositioningViewDto.getProductionCapacityType() != null) {
                if (teamPositioningViewDto.getProductionCapacityType() == 0) {
                    teamPositioningViewDto.setProductionCapacityStr("等于" + teamPositioningViewDto.getProductionCapacity());
                } else if (teamPositioningViewDto.getProductionCapacityType() == 1) {
                    teamPositioningViewDto.setProductionCapacityStr("大于" + teamPositioningViewDto.getProductionCapacity());
                } else if (teamPositioningViewDto.getProductionCapacityType() == -1) {
                    teamPositioningViewDto.setProductionCapacityStr("小于" + teamPositioningViewDto.getProductionCapacity());
                }
            }

            teamPositioningViewDto.setDataStyleClassifyList(positioningStyleClassifyMap.getOrDefault(teamPositioningViewDto.getId(), new ArrayList<>()));

            checkHandleStyleClassify(styleClassifyIdList, styleClassifyNameList, dataStyleNameMap, teamPositioningViewDto);

            checkHandleUdClothing(clothingNameMap, teamPositioningViewDto);

            checkHandleKnitWoven(knitWovenNameMap, teamPositioningViewDto);

            checkHandleStage(teamPositioningViewDto);

            checkHandleBrand(brandIdList, brandNameMap, teamPositioningViewDto);

            teamPositioningViewDto.setLineAttributeName(teamPositioningViewDto.getLineAttribute() == null ? "" : AttributeEnum.getNameByCode(teamPositioningViewDto.getLineAttribute()));
        }
    }

    private void checkHandleStyleClassify(List<String> styleClassifyIdList, List<String> styleClassifyNameList, Map<String, String> dataStyleNameMap, TeamPositioningViewDto teamPositioningViewDto) {
        StringBuffer sbfName;
        if (CollUtil.isNotEmpty(teamPositioningViewDto.getDataStyleClassifyIdList())){
            if (teamPositioningViewDto.getDataStyleClassifyIdList().size() == styleClassifyIdList.size()){
                teamPositioningViewDto.setDataStyleClassifyName("全部款式品类");
                teamPositioningViewDto.setDataStyleClassifyNameList(styleClassifyNameList);
            }else {
                sbfName = new StringBuffer();
                List<String> dataStyleClassifyNameList = new ArrayList<>();
                for (int i = 0; i < teamPositioningViewDto.getDataStyleClassifyIdList().size(); i++) {
                    String id = teamPositioningViewDto.getDataStyleClassifyIdList().get(i);

                    if (dataStyleNameMap.containsKey(id)){
                        dataStyleClassifyNameList.add(dataStyleNameMap.get(id));
                        if (i == teamPositioningViewDto.getDataStyleClassifyIdList().size() - 1) {
                            sbfName.append(dataStyleNameMap.get(id));
                        } else {
                            sbfName.append(dataStyleNameMap.get(id)+",");
                        }
                    }

                }
                teamPositioningViewDto.setDataStyleClassifyNameList(dataStyleClassifyNameList);
                teamPositioningViewDto.setDataStyleClassifyName(sbfName.toString());
            }
        }
    }

    private void checkHandleUdClothing(Map<String, String> clothingNameMap, TeamPositioningViewDto teamPositioningViewDto) {
        StringBuffer sbfName;
        if (CollUtil.isNotEmpty(teamPositioningViewDto.getUdClothingDictionaryDetailCodeList())){
            sbfName = new StringBuffer();
            for (int i = 0; i < teamPositioningViewDto.getUdClothingDictionaryDetailCodeList().size(); i++) {
                String id = teamPositioningViewDto.getUdClothingDictionaryDetailCodeList().get(i);
                if (clothingNameMap.containsKey(id)) {
                    if (i == teamPositioningViewDto.getUdClothingDictionaryDetailCodeList().size() - 1) {
                        sbfName.append(clothingNameMap.get(id));
                    } else {
                        sbfName.append(clothingNameMap.get(id) + ",");
                    }
                }
            }
            teamPositioningViewDto.setUdClothingDictionaryDetailName(sbfName.toString());
        }
    }

    private void checkHandleKnitWoven(Map<String, String> knitWovenNameMap, TeamPositioningViewDto teamPositioningViewDto) {
        StringBuffer sbfName;
        if (CollUtil.isNotEmpty(teamPositioningViewDto.getKnitWovenDictionaryDetailCodeList())){
            sbfName = new StringBuffer();
            for (int i = 0; i < teamPositioningViewDto.getKnitWovenDictionaryDetailCodeList().size(); i++) {
                String id = teamPositioningViewDto.getKnitWovenDictionaryDetailCodeList().get(i);
                if (knitWovenNameMap.containsKey(id)) {
                    if (i == teamPositioningViewDto.getKnitWovenDictionaryDetailCodeList().size() - 1) {
                        sbfName.append(knitWovenNameMap.get(id));
                    } else {
                        sbfName.append(knitWovenNameMap.get(id)+",");
                    }
                }

            }
            teamPositioningViewDto.setKnitWovenDictionaryDetailName(sbfName.toString());
        }
    }

    private void checkHandleStage(TeamPositioningViewDto teamPositioningViewDto) {
        StringBuffer sbfName;
        if (CollUtil.isNotEmpty(teamPositioningViewDto.getStageDictionaryDetailCodeList())){
            sbfName = new StringBuffer();
            List<String> detailedCodeList = teamPositioningViewDto.getStageDictionaryDetailCodeList();
            if (detailedCodeList.contains(DetailCodeEnum.DH.getCode())&&detailedCodeList.size()>1){
                sbfName.append(DetailCodeEnum.DH.getName()).append(",").append(DetailCodeEnum.QT.getName());
                teamPositioningViewDto.setStageDictionaryDetailCodeList(Arrays.asList(DetailCodeEnum.DH.getCode(),DetailCodeEnum.QT.getCode()));
            }else if (!detailedCodeList.contains(DetailCodeEnum.DH.getCode())&&detailedCodeList.size()>1){
                sbfName.append(DetailCodeEnum.QT.getName());
                teamPositioningViewDto.setStageDictionaryDetailCodeList(Arrays.asList(DetailCodeEnum.QT.getCode()));
            }else if (detailedCodeList.contains(DetailCodeEnum.DH.getCode())&&detailedCodeList.size()==1){
                sbfName.append(DetailCodeEnum.DH.getName());
                teamPositioningViewDto.setStageDictionaryDetailCodeList(Arrays.asList(DetailCodeEnum.DH.getCode()));
            }
            teamPositioningViewDto.setStageDictionaryDetailCode(CommonStringUtils.join(teamPositioningViewDto.getStageDictionaryDetailCodeList(),","));
            teamPositioningViewDto.setStageDictionaryDetailName(sbfName.toString());
        }
    }

    private void checkHandleBrand(List<String> brandIdList, Map<String, String> brandNameMap, TeamPositioningViewDto teamPositioningViewDto) {
        StringBuffer sbfName;
        if (CollUtil.isNotEmpty(teamPositioningViewDto.getBrandIdList())) {
            sbfName = new StringBuffer();
            if (teamPositioningViewDto.getBrandIdList().size() == brandIdList.size()) {
                teamPositioningViewDto.setBrandName("全部品牌");
            } else {
                for (int i = 0; i < teamPositioningViewDto.getBrandIdList().size(); i++) {
                    String id = teamPositioningViewDto.getBrandIdList().get(i);
                    if (brandNameMap.containsKey(id)) {
                        if (i == teamPositioningViewDto.getBrandIdList().size() - 1) {
                            sbfName.append(brandNameMap.get(teamPositioningViewDto.getBrandIdList().get(i)));
                        } else {
                            sbfName.append(brandNameMap.get(teamPositioningViewDto.getBrandIdList().get(i))+",");
                        }
                    }

                }
                teamPositioningViewDto.setBrandName(sbfName.toString());
            }
        }
    }

    /**
     * 初始化
     *
     * @param modifyDto 修改dto
     * @author lifuhao
     * @date 2024/05/24 16:18:48
     */
    private void initialization(TeamPositioningModifyDto modifyDto) {
        // 1.查询品牌、款式品类
        List<String> styleClassifyIdList = dataStyleClassifyClient.queryList(DataStyleClassifyQueryDto.builder().build())
                .stream()
                .map(DataStyleClassifyViewDto::getId).distinct().toList();
        List<String> brandIdList = brandClient.queryList(DataBrandQueryDto.builder().build())
                .stream().map(DataBrandViewDto::getId).distinct().toList();

        //查询阶段数据字典信息
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode()).build());
        List<String> codeList = new ArrayList<>();
        if (CollUtil.isNotEmpty(dataDictionaryDetailViewDtos)){
            codeList = dataDictionaryDetailViewDtos.stream().map(DataDictionaryDetailViewDto::getDictCode).collect(Collectors.toList());
        }


        // 品牌
        checkHandleBrand(modifyDto, brandIdList);
        // 款式品类
        checkHandleStyleClassify(modifyDto, styleClassifyIdList);
        // 上下装
        checkHandleUdClothing(modifyDto);
        // 针梭织
        checkHandleKnitWoven(modifyDto);
        // 阶段
        checkHandleStage(modifyDto, codeList);

    }

    private void checkHandleUdClothing(TeamPositioningModifyDto modifyDto) {
        if (CollUtil.isNotEmpty(modifyDto.getUdClothingDictionaryDetailCodeList())) {
            Set<String> udClothingDictionaryDetailCodeSet = new HashSet<>(modifyDto.getUdClothingDictionaryDetailCodeList());
            if (udClothingDictionaryDetailCodeSet.size() != modifyDto.getUdClothingDictionaryDetailCodeList().size()) {
                throw new ServiceException("上下装不能重复");
            }
            modifyDto.setUdClothingDictionaryDetailCode(String.join(",", modifyDto.getUdClothingDictionaryDetailCodeList()));
        }
    }

    private void checkHandleKnitWoven(TeamPositioningModifyDto modifyDto) {
        if (CollUtil.isNotEmpty(modifyDto.getKnitWovenDictionaryDetailCodeList())) {
            Set<String> knitWovenDictionaryDetailCodeSet = new HashSet<>(modifyDto.getKnitWovenDictionaryDetailCodeList());
            if (knitWovenDictionaryDetailCodeSet.size() != modifyDto.getKnitWovenDictionaryDetailCodeList().size()) {
                throw new ServiceException("针梭织不能重复");
            }
            modifyDto.setKnitWovenDictionaryDetailCode(String.join(",", modifyDto.getKnitWovenDictionaryDetailCodeList()));
        }
    }

    private void checkHandleStage(TeamPositioningModifyDto modifyDto, List<String> codeList) {
        if (CollUtil.isNotEmpty(modifyDto.getStageDictionaryDetailCodeList())) {
            Set<String> stageDictionaryDetailCodeSet = new HashSet<>(modifyDto.getStageDictionaryDetailCodeList());
            if (stageDictionaryDetailCodeSet.size() != modifyDto.getStageDictionaryDetailCodeList().size()) {
                throw new ServiceException("阶段不能重复");
            }
            List<String> stageDictionaryDetailCodeList = modifyDto.getStageDictionaryDetailCodeList();
            if (stageDictionaryDetailCodeList.contains(DetailCodeEnum.QT.getCode()) && stageDictionaryDetailCodeList.contains(DetailCodeEnum.DH.getCode())){
                modifyDto.setStageDictionaryDetailCode(String.join(",", codeList));
            }
            if (stageDictionaryDetailCodeList.contains(DetailCodeEnum.QT.getCode()) && !stageDictionaryDetailCodeList.contains(DetailCodeEnum.DH.getCode())){
                modifyDto.setStageDictionaryDetailCode(String.join(",", codeList.stream().filter(code -> !DetailCodeEnum.DH.getCode().equals(code)).collect(Collectors.toList())));
            }
            if (!stageDictionaryDetailCodeList.contains(DetailCodeEnum.QT.getCode()) && stageDictionaryDetailCodeList.contains(DetailCodeEnum.DH.getCode())){
                modifyDto.setStageDictionaryDetailCode(DetailCodeEnum.DH.getCode());
            }
        }
    }

    private void checkHandleStyleClassify(TeamPositioningModifyDto modifyDto, List<String> styleClassifyIdList) {
        if (CollUtil.isNotEmpty(modifyDto.getDataStyleClassifyIdList())) {
            Set<String> dataStyleClassifyIdSet = new HashSet<>(modifyDto.getDataStyleClassifyIdList());
            if (dataStyleClassifyIdSet.size() != modifyDto.getDataStyleClassifyIdList().size()) {
                throw new ServiceException("款式品类不能重复");
            }
            if (dataStyleClassifyIdSet.size() == styleClassifyIdList.size()) {
                // 全部品类
                modifyDto.setDataStyleClassifyId("ALL");
            } else {
                modifyDto.setDataStyleClassifyId(String.join(",", modifyDto.getDataStyleClassifyIdList()));
            }

        }
    }

    private void checkHandleBrand(TeamPositioningModifyDto modifyDto, List<String> brandIdList) {
        if (CollUtil.isNotEmpty(modifyDto.getBrandIdList())) {
            Set<String> brandIdSet = new HashSet<>(modifyDto.getBrandIdList());
            if (brandIdSet.size() != modifyDto.getBrandIdList().size()) {
                throw new ServiceException("品牌不能重复");
            }
            if (brandIdSet.size() == brandIdList.size()){
                // 全部品类
                modifyDto.setBrandId("ALL");
            }else {
                modifyDto.setBrandId(String.join(",", modifyDto.getBrandIdList()));
            }
        }
    }
}
