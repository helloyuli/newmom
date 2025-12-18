package com.cnatii.mom.data.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.query.DataSizeQueryDto;
import com.cnatii.mom.common.data.dto.view.DataSizeViewDto;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.data.Source;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.third.client.ThirdSapClient;
import com.cnatii.mom.common.third.dto.sap.ThirdSapDictionaryDto;
import com.cnatii.mom.data.biz.DataDictionaryDetailBiz;
import com.cnatii.mom.data.biz.SizeBiz;
import com.cnatii.mom.data.entity.DictionaryDetail;
import com.cnatii.mom.data.entity.Size;
import com.cnatii.mom.data.mapper.SizeMapper;
import com.cnatii.mom.data.service.SizeService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 尺码表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Component
public class SizeServiceImpl implements SizeService {

    @Resource
    private SizeBiz sizeBiz;

    @Resource
    private DataDictionaryDetailBiz detailBiz;

    @Resource
    private ThirdSapClient thirdSapClient;


    @Override
    public void syncSap() {
        List<ThirdSapDictionaryDto> sapList = thirdSapClient.getSize();
        if (sapList.isEmpty()) {
            return;
        }
        syncSapData(LoginHelper.getTenantId(), sapList);
    }

    private void syncSapData(String tenantId, List<ThirdSapDictionaryDto> sapList) {
        List<DictionaryDetail> typeList = detailBiz.queryList(DataDictionaryDetailQueryDto
                .builder()
                .tenantId(tenantId)
                .dictionaryCode(SelectDataSource.SIZE_TYPE.getCode())
                .build());
        List<Size> list = sizeBiz.list(new LambdaQueryWrapper<Size>().eq(Size::getTenantId, tenantId));
        List<Size> addList = new ArrayList<>();

        for (ThirdSapDictionaryDto data : sapList) {
            DictionaryDetail type = typeList.stream().filter(s -> s.getDictName().equals(data.getValue02())).findFirst().orElse(null);
            if (type == null) {
                throw new ServiceException("租户：" + tenantId + ";找不到尺码类型：" + data.getValue02() + ";请先添加");
            }
            Size oldData = list.stream().filter(s -> s.getSizeTypeDictId().equals(type.getId())
                    && s.getName().equals(data.getValue01())).findFirst().orElse(null);
            if (oldData == null) {
                Size add = Size.builder()
                        .name(data.getValue01())
                        .sizeType(type.getDictCode())
                        .sizeTypeDictId(type.getId())
                        .source(Source.SAP.getCode())
                        .delFlag(false)
                        .build();
                add.setTenantId(tenantId);
                addList.add(add);
            }
        }

        if (!addList.isEmpty()) {
            VOUtil.fillCreateListSpecial(addList);
            sizeBiz.saveBatch(addList);
        }
    }

    /**
     * 通过主键查询对应的尺码对象   实现类
     *
     * @param id id
     * @return {@link DataSizeViewDto}
     */
    @Override
    public DataSizeViewDto querySizeById(String id) {
        Size size = sizeBiz.queryById(id);
        if (size == null) {
            return null;
        }
        DataSizeViewDto dataSizeViewDto = SizeMapper.INSTANCE.entity2ViewDto(size);

        initVoResult(dataSizeViewDto);

        return dataSizeViewDto;
    }

    /**
     * 查询尺码对象列表    实现类
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataSizeViewDto}>
     */
    @Override
    public List<DataSizeViewDto> querySizeList(DataSizeQueryDto queryDto) {
        List<Size> sizeList = sizeBiz.queryList(queryDto);
        if (CollUtil.isEmpty(sizeList)) {
            return null;
        }
        List<DataSizeViewDto> dataSizeViewDtoList = SizeMapper.INSTANCE.entityList2ViewDtoList(sizeList);

        initListResult(dataSizeViewDtoList);

        return dataSizeViewDtoList;
    }

    /**
     * 分页查询尺码对象列表    实现类
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link DataSizeViewDto}>
     */
    @Override
    public PageInfo<DataSizeViewDto> querySizePage(DataSizeQueryDto queryDto) {

        PageInfo<DataSizeViewDto> sizeViewDtoPageInfo = sizeBiz.querySizePage(queryDto);
        if (sizeViewDtoPageInfo == null) {
            return null;
        }

        initListResult(sizeViewDtoPageInfo.getList());

        return sizeViewDtoPageInfo;
    }


    /**
     * 查询子集数据
     *
     * @return
     */
    @Override
    public List<DataSizeViewDto> queryTree() {
        //新增尺码排序
        DataSizeQueryDto queryDto = new DataSizeQueryDto();
        queryDto.setSortColumn("+sort");
        List<Size> sizeList = sizeBiz.queryList(queryDto);
        if (CollUtil.isEmpty(sizeList)) {
            return null;
        }

        return getDataSizeViewDtoChildren(sizeList);
    }


    /**
     * 根据类型分组数据
     *
     * @param sizeList 尺码列表
     * @return
     */
    private List<DataSizeViewDto> getDataSizeViewDtoChildren(List<Size> sizeList) {
        List<String> sizeTypeList = sizeList.stream().map(Size::getSizeType).distinct().toList();
        List<DictionaryDetail> dictionaryDetailList = detailBiz.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.SIZE_TYPE.getCode()).dictCodeList(sizeTypeList).build());

        List<DataSizeViewDto> dataSizeViewDtoList = SizeMapper.INSTANCE.entityList2ViewDtoList(sizeList);
        Map<String, List<DataSizeViewDto>> sizeDictMap = dataSizeViewDtoList.stream().collect(Collectors.groupingBy(DataSizeViewDto::getSizeType));

        List<DataSizeViewDto> arrayList = new ArrayList<>();
        for (DictionaryDetail dictionaryDetail : dictionaryDetailList) {
            List<DataSizeViewDto> dataSizeViewDtos = sizeDictMap.get(dictionaryDetail.getDictCode());
            if (CollUtil.isNotEmpty(dataSizeViewDtos)) {
                List<DataSizeViewDto> sizeViewDtos = dataSizeViewDtos.stream().sorted(Comparator.comparing(DataSizeViewDto::getSort)).toList();
                List<DataSizeViewDto> children = new ArrayList<>(dataSizeViewDtos.size() + 1);
                //新增一个全选选择
                children.add(DataSizeViewDto.builder().id(IdUtil.getSnowflakeNextIdStr()).name("全选").sizeType(sizeViewDtos.get(0).getSizeType()).sizeTypeDictId(sizeViewDtos.get(0).getSizeTypeDictId()).build());
                children.addAll(sizeViewDtos);
                //新增对应尺码类型数据
                DataSizeViewDto sizeViewDtoBuild = DataSizeViewDto.builder().build();
                sizeViewDtoBuild.setSizeTypeName(dictionaryDetail.getDictName());
                sizeViewDtoBuild.setName(dictionaryDetail.getDictName());
                sizeViewDtoBuild.setSizeType(dictionaryDetail.getDictCode());
                sizeViewDtoBuild.setChildren(children);
                arrayList.add(sizeViewDtoBuild);
            }
        }
        return arrayList;
    }

    /**
     * 初始化对象查询结果
     *
     * @param dataSizeViewDto 尺寸视图dto
     */
    private void initVoResult(DataSizeViewDto dataSizeViewDto) {
        if (dataSizeViewDto != null) {
            //需要用枚举进行转换
            DictionaryDetail dictionaryDetail = detailBiz.queryByModel(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.SIZE_TYPE.getCode()).dictCode(dataSizeViewDto.getSizeType()).build());
            if (dictionaryDetail != null) {
                dataSizeViewDto.setSizeTypeName(dictionaryDetail.getDictName());
            }

        }
    }

    /**
     * 初始化列表查询结果
     *
     * @param dataSizeViewDtoList 大小视图dto列表
     */
    private void initListResult(List<DataSizeViewDto> dataSizeViewDtoList) {


        if (CollUtil.isNotEmpty(dataSizeViewDtoList)) {
            //需要枚举进行转换
            List<DictionaryDetail> details = detailBiz.queryList(DataDictionaryDetailQueryDto.builder()
                    .tenantId(dataSizeViewDtoList.get(0).getTenantId())
                    .dictionaryCode(SelectDataSource.SIZE_TYPE.getCode())
                    .build());
            Map<String, String> detailMap = new HashMap<>();
            if (CollUtil.isNotEmpty(details)) {
                detailMap = details.stream().collect(Collectors.toMap(DictionaryDetail::getDictCode, DictionaryDetail::getDictName));
            }

            for (DataSizeViewDto dataSizeViewDto : dataSizeViewDtoList) {
                dataSizeViewDto.setSourceName(Source.getNameByCode(dataSizeViewDto.getSource()));
                if (dataSizeViewDto.getSpecialFlag() != null) {
                    dataSizeViewDto.setSpecialFlagName(BooleanEnum.getNameByIntCode(dataSizeViewDto.getSpecialFlag()));
                }
                if (dataSizeViewDto.getBasicSizeFlag() != null) {
                    dataSizeViewDto.setBasicSizeFlagName(BooleanEnum.getNameByIntCode(dataSizeViewDto.getBasicSizeFlag()));
                }
                //动态按钮展示逻辑修改
//                if (Source.INSERT.getCode().equals(dataSizeViewDto.getSource())) {
//                    dataSizeViewDto.setNeedOperation(Boolean.TRUE);
//                } else {
//                    dataSizeViewDto.setNeedOperation(Boolean.FALSE);
//                }
                if (Source.INSERT.getCode().equals(dataSizeViewDto.getSizeType())) {
                    dataSizeViewDto.setBtnsStatus(0);
                } else {
                    dataSizeViewDto.setBtnsStatus(1);
                }
                if (CollUtil.isNotEmpty(detailMap) && dataSizeViewDto.getSizeType() != null) {
                    dataSizeViewDto.setSizeTypeName(detailMap.get(dataSizeViewDto.getSizeType()));
                }
            }
        }
    }


}
