package com.cnatii.mom.data.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.account.client.AccountDeptClient;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.data.dto.add.DataDeviceAddDto;
import com.cnatii.mom.common.data.dto.add.DataProductFileAddDto;
import com.cnatii.mom.common.data.dto.add.DevicePersonAddDto;
import com.cnatii.mom.common.data.dto.modify.DataDeviceModifyDto;
import com.cnatii.mom.common.data.dto.query.DataDeviceQueryDto;
import com.cnatii.mom.common.data.dto.query.DataDeviceTypeQueryDto;
import com.cnatii.mom.common.data.dto.query.DataProductFileQueryDto;
import com.cnatii.mom.common.data.dto.query.DevicePersonQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDeviceViewDto;
import com.cnatii.mom.common.enums.data.DevicePersonType;
import com.cnatii.mom.common.enums.data.Source;
import com.cnatii.mom.data.biz.*;
import com.cnatii.mom.data.entity.*;
import com.cnatii.mom.data.mapper.DeviceMapper;
import com.cnatii.mom.data.service.DeviceService;
import com.cnatii.mom.data.vo.query.DeviceTypeQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 设备信息表 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-10-07
 */
@Service
public class DeviceServiceImpl implements DeviceService {

    private final DeviceBiz biz;
    private final DevicePositionBiz devicePositionBiz;
    private final ProductFileBiz productFileBiz;
    private final DeviceTypeBiz deviceTypeBiz;
    private final DevicePersonBiz devicePersonBiz;
    @Resource
    AccountDeptClient accountDeptClient;

    @Resource
    AccountUserClient accountUserClient;

    public DeviceServiceImpl(DeviceBiz biz, DevicePositionBiz devicePositionBiz, ProductFileBiz productFileBiz, DeviceTypeBiz deviceTypeBiz, DevicePersonBiz devicePersonBiz) {
        this.biz = biz;
        this.devicePositionBiz = devicePositionBiz;
        this.productFileBiz = productFileBiz;
        this.deviceTypeBiz = deviceTypeBiz;
        this.devicePersonBiz = devicePersonBiz;
    }


    @Override
    public PageInfo<DataDeviceViewDto> queryDevicePage(DataDeviceQueryDto queryDto) {

        PageInfo<DataDeviceViewDto> pageInfo = biz.queryDevicePage(queryDto);
        if (pageInfo == null) {
            return null;
        }

        initListResult(pageInfo.getList());

        return pageInfo;
    }


    /**
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean insertModel(DataDeviceAddDto addDto) {


        //自动生成UUID
        String uuid = IdUtil.getSnowflakeNextIdStr();
        addDto.setId(uuid);

        //处理
        handleAddDto(addDto);

        return biz.add(addDto);
    }


    /**
     * @param modifyDto 更新dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean updateModel(DataDeviceModifyDto modifyDto) {

        //处理更新
        handleUpdateDto(modifyDto);

        return biz.update(modifyDto);
    }

    /**
     * 根据id查询详情
     *
     * @param id 设备id
     * @return 返回dto
     */
    @Override
    public DataDeviceViewDto queryById(String id) {
        Device device = biz.queryById(id);

        if (device == null) {
            return null;
        }

        DataDeviceViewDto deviceViewDto = DeviceMapper.INSTANCE.entity2ViewDto(device);

        handleViewDto(deviceViewDto);

        return deviceViewDto;
    }

    @Override
    public List<DataDeviceViewDto> queryList(DataDeviceQueryDto queryDeviceDto) {
        if (StrUtil.isNotBlank(queryDeviceDto.getDeviceTypeCode())) {
            DeviceType deviceType = deviceTypeBiz.queryByModel(DataDeviceTypeQueryDto.builder().eqTypeCode(queryDeviceDto.getDeviceTypeCode()).build());
            if (deviceType == null) {
                return null;
            }
            queryDeviceDto.setEqDeviceTypeId(deviceType.getId());
        }


        List<Device> devices = biz.queryList(queryDeviceDto);
        if (CollUtil.isEmpty(devices)) {
            return null;
        }

        List<DataDeviceViewDto> deviceViewDtos = DeviceMapper.INSTANCE.entityList2ViewDtoList(devices);
        initListResult(deviceViewDtos);

        return deviceViewDtos;
    }


    /**
     * 初始化列表结果
     *
     * @param list 设备视图dto列表
     */
    private void initListResult(List<DataDeviceViewDto> list) {
        if (CollUtil.isNotEmpty(list)) {

            Map<String, DeviceType> deviceTypeMap = null;
            List<String> deviceTypeIdList = list.stream().map(DataDeviceViewDto::getDeviceTypeId).filter(Objects::nonNull).distinct().toList();
            List<DeviceType> deviceTypes = deviceTypeBiz.queryList(DataDeviceTypeQueryDto.builder().idList(deviceTypeIdList).build());
            if (CollUtil.isNotEmpty(deviceTypes)) {
                deviceTypeMap = deviceTypes.stream().collect(Collectors.toMap(DeviceType::getId, Function.identity()));
            }

            Map<String, List<ProductFile>> linkIdGroup = new HashMap<>();
            List<String> idList = list.stream().map(DataDeviceViewDto::getId).distinct().toList();
            List<ProductFile> productFileList = productFileBiz.queryList(DataProductFileQueryDto.builder().linkIdList(idList).build());
            if (CollUtil.isNotEmpty(productFileList)) {
                linkIdGroup = productFileList.stream().collect(Collectors.groupingBy(ProductFile::getLinkId));
            }

            //查询设备操作人员
            Map<String, Map<String, List<DevicePerson>>> devicePersonMap;
            List<DevicePerson> devicePersonList = devicePersonBiz.queryList(DevicePersonQueryDto.builder().deviceIdList(idList).build());
            if (CollUtil.isNotEmpty(devicePersonList)){
                devicePersonMap = devicePersonList.stream().collect(Collectors.groupingBy(DevicePerson::getDeviceId, Collectors.groupingBy(DevicePerson::getPersonType, Collectors.toList())));
            }else {
                devicePersonMap = new HashMap<>();
            }

            for (DataDeviceViewDto viewDto : list) {
                viewDto.setSourceName(Source.getNameByCode(viewDto.getSource()));
                if (!Source.INSERT.getCode().equals(viewDto.getSource())) {
                    viewDto.setNeedOperation(Boolean.FALSE);
                } else {
                    viewDto.setNeedOperation(Boolean.TRUE);
                }

                //设备类型
                if (deviceTypeMap != null && viewDto.getDeviceTypeId() != null) {
                    DeviceType deviceType = deviceTypeMap.get(viewDto.getDeviceTypeId());
                    if (deviceType != null) {
                        viewDto.setDeviceTypeName(deviceType.getTypeName());
                    }
                }

                //图片
                List<ProductFile> productFiles = linkIdGroup.get(viewDto.getId());
                if (CollUtil.isNotEmpty(productFiles)) {
                    List<String> imgUrlList = productFiles.stream().map(ProductFile::getUrl).toList();
                    viewDto.setImgUrlList(imgUrlList);
                }

                //设备操作人员
                if  (devicePersonMap.containsKey(viewDto.getId())) {
                    Map<String, List<DevicePerson>> personTypeMap = devicePersonMap.get(viewDto.getId());
                    handleDevicePerSonDto(viewDto, personTypeMap);
                }

            }
        }
    }

    /**
     * 处理设备操作人员
     * @param viewDto
     * @param personTypeMap
     */
    private static void handleDevicePerSonDto(DataDeviceViewDto viewDto, Map<String, List<DevicePerson>> personTypeMap) {
        if (personTypeMap.containsKey(DevicePersonType.SPREADER_PERSON.getCode())){
            viewDto.setSpreaderPersonList(personTypeMap.get(DevicePersonType.SPREADER_PERSON.getCode()).stream().map(DevicePerson::getUserId).toList());
        }
        if (personTypeMap.containsKey(DevicePersonType.CROP_PERSON.getCode())){
            viewDto.setCropPersonList(personTypeMap.get(DevicePersonType.CROP_PERSON.getCode()).stream().map(DevicePerson::getUserId).toList());
        }
        if (personTypeMap.containsKey(DevicePersonType.SUB_PACKAGE_PERSON.getCode())){
            viewDto.setSubPackagePersonList(personTypeMap.get(DevicePersonType.SUB_PACKAGE_PERSON.getCode()).stream().map(DevicePerson::getUserId).toList());
        }
        if (personTypeMap.containsKey(DevicePersonType.OTHER_PERSON.getCode())){
            viewDto.setOtherPersonList(personTypeMap.get(DevicePersonType.OTHER_PERSON.getCode()).stream().map(DevicePerson::getUserId).toList());
        }
    }

    /**
     * 处理新增数据
     *
     * @param addDto 新增dto
     */
    private void handleAddDto(DataDeviceAddDto addDto) {
        //设备图片
        if (CollUtil.isNotEmpty(addDto.getImgUrlList())) {
            List<DataProductFileAddDto> fileAddDtoList = new ArrayList<>(addDto.getImgUrlList().size());
            for (String imgUrl : addDto.getImgUrlList()) {
                DataProductFileAddDto dataProductFileAddDto = DataProductFileAddDto.builder().build();
                dataProductFileAddDto.setLinkId(addDto.getId());
                dataProductFileAddDto.setUrl(imgUrl);
                fileAddDtoList.add(dataProductFileAddDto);
            }
            productFileBiz.batchAdd(fileAddDtoList);
        }

        //设备位置冗余一个name字段  (所属区域拼接(对应的是车间))
        if (addDto.getDevicePositionId() != null) {
            DevicePosition devicePosition = devicePositionBiz.queryById(addDto.getDevicePositionId());
            if (devicePosition != null) {
                addDto.setDevicePositionName(devicePosition.getPosRegionCode() + "[" + devicePosition.getPosRegion() + "]");
            }
        }

        //账户部门
        if (StrUtil.isNotBlank(addDto.getAccountDeptId())){
            AccountDeptViewDto accountDept = accountDeptClient.getAccountDept(AccountDeptQueryDto.builder().id(addDto.getAccountDeptId()).build());
            if (accountDept != null){
                addDto.setAccountDeptName(accountDept.getName());
            }
        }


        //设备操作人员
        List<DevicePersonAddDto> personAddDtos = new ArrayList<>();
        //设备操作员
        if (CollUtil.isNotEmpty(addDto.getSpreaderPersonList())) {
            handleDevicePerson(addDto.getId(),addDto.getSpreaderPersonList(), personAddDtos, DevicePersonType.SPREADER_PERSON.getCode());
        }
        //裁剪操作员
        if (CollUtil.isNotEmpty(addDto.getCropPersonList())) {
            handleDevicePerson(addDto.getId(),addDto.getCropPersonList(), personAddDtos, DevicePersonType.CROP_PERSON.getCode());
        }
        //分包操作员
        if (CollUtil.isNotEmpty(addDto.getSubPackagePersonList())) {
            handleDevicePerson(addDto.getId(),addDto.getSubPackagePersonList(), personAddDtos, DevicePersonType.SUB_PACKAGE_PERSON.getCode());
        }
        //其他通知人员
        if (CollUtil.isNotEmpty(addDto.getOtherPersonList())){
            handleDevicePerson(addDto.getId(),addDto.getOtherPersonList(), personAddDtos, DevicePersonType.OTHER_PERSON.getCode());
        }

        //新增操作人员数据
        if (CollUtil.isNotEmpty(personAddDtos)){
            devicePersonBiz.batchAdd(personAddDtos);
        }

    }

    /**
     *  处理设备操作人员
     * @param personList
     * @param personAddDtos
     * @param personCode
     */
    private void handleDevicePerson(String deviceId, List<String> personList, List<DevicePersonAddDto> personAddDtos, String personCode) {
        List<AccountUserViewDto> accountUserViewDtos = accountUserClient.queryList(AccountUserQueryDto.builder().idList(personList).build());
        if (CollUtil.isNotEmpty(accountUserViewDtos)) {
            accountUserViewDtos.forEach(accountUserViewDto -> {
                personAddDtos.add(DevicePersonAddDto.builder()
                        .tenantId(accountUserViewDto.getTenantId())
                        .deviceId(deviceId)
                        .personType(personCode)
                        .userId(accountUserViewDto.getId())
                        .userName(accountUserViewDto.getName())
                        .build());
            });
        }
    }


    /**
     * 处理更新数据
     *
     * @param modifyDto 更新dto
     */
    private void handleUpdateDto(DataDeviceModifyDto modifyDto) {

        List<ProductFile> workFileList = productFileBiz.queryList(DataProductFileQueryDto.builder().linkId(modifyDto.getId()).build());
        if (CollUtil.isNotEmpty(workFileList)) {
            List<String> workFileIdList = workFileList.stream().map(ProductFile::getId).toList();
            productFileBiz.removeBatchByIds(workFileIdList);
        }

        //图片集合变更
        if (CollUtil.isNotEmpty(modifyDto.getImgUrlList())) {
            List<DataProductFileAddDto> fileAddDtoList = new ArrayList<>(modifyDto.getImgUrlList().size());
            for (String imgUrl : modifyDto.getImgUrlList()) {
                DataProductFileAddDto productFileAddDto = DataProductFileAddDto.builder().build();
                productFileAddDto.setLinkId(modifyDto.getId());
                productFileAddDto.setUrl(imgUrl);
                fileAddDtoList.add(productFileAddDto);
            }
            productFileBiz.batchAdd(fileAddDtoList);
        }

        if (modifyDto.getDevicePositionId() != null) {
            DevicePosition devicePosition = devicePositionBiz.queryById(modifyDto.getDevicePositionId());
            if (devicePosition != null) {
                modifyDto.setDevicePositionName(devicePosition.getPosCode() + "[" + devicePosition.getPosName() + "]");
            }
        }


        //账户部门
        if (StrUtil.isNotBlank(modifyDto.getAccountDeptId())){
            AccountDeptViewDto accountDept = accountDeptClient.getAccountDept(AccountDeptQueryDto.builder().id(modifyDto.getAccountDeptId()).build());
            if (accountDept != null){
                modifyDto.setAccountDeptName(accountDept.getName());
            }
        }

        //先删除全部的设备操作人员
        List<DevicePerson> devicePersonList = devicePersonBiz.queryList(DevicePersonQueryDto.builder().deviceId(modifyDto.getId()).build());
        if (CollUtil.isNotEmpty(devicePersonList)) {
            devicePersonBiz.removeBatchByIds(devicePersonList.stream().map(DevicePerson::getId).toList());
        }
        //设备操作人员
        List<DevicePersonAddDto> personAddDtos = new ArrayList<>();
        //设备操作员
        if (CollUtil.isNotEmpty(modifyDto.getSpreaderPersonList())) {
            handleDevicePerson(modifyDto.getId(),modifyDto.getSpreaderPersonList(), personAddDtos, DevicePersonType.SPREADER_PERSON.getCode());
        }
        //裁剪操作员
        if (CollUtil.isNotEmpty(modifyDto.getCropPersonList())) {
            handleDevicePerson(modifyDto.getId(),modifyDto.getCropPersonList(), personAddDtos, DevicePersonType.CROP_PERSON.getCode());
        }
        //分包操作员
        if (CollUtil.isNotEmpty(modifyDto.getSubPackagePersonList())) {
            handleDevicePerson(modifyDto.getId(),modifyDto.getSubPackagePersonList(), personAddDtos, DevicePersonType.SUB_PACKAGE_PERSON.getCode());
        }
        if (CollUtil.isNotEmpty(modifyDto.getOtherPersonList())){
            handleDevicePerson(modifyDto.getId(),modifyDto.getOtherPersonList(), personAddDtos, DevicePersonType.OTHER_PERSON.getCode());
        }
        //新增操作人员数据
        if (CollUtil.isNotEmpty(personAddDtos)){
            devicePersonBiz.batchAdd(personAddDtos);
        }

    }


    private void handleViewDto(DataDeviceViewDto deviceViewDto) {
        //设备图片
        List<ProductFile> productFiles = productFileBiz.queryList(DataProductFileQueryDto.builder().linkId(deviceViewDto.getId()).build());
        if (CollUtil.isNotEmpty(productFiles)) {
            List<String> imgUrlList = productFiles.stream().map(ProductFile::getUrl).toList();
            deviceViewDto.setImgUrlList(imgUrlList);
        }
        List<DevicePerson> devicePersonList = devicePersonBiz.queryList(DevicePersonQueryDto.builder().deviceId(deviceViewDto.getId()).build());
        if (CollUtil.isNotEmpty(devicePersonList)){
            Map<String, List<DevicePerson>> personTypeMap = devicePersonList.stream().collect(Collectors.groupingBy(DevicePerson::getPersonType));
            handleDevicePerSonDto(deviceViewDto, personTypeMap);
        }
    }
}
