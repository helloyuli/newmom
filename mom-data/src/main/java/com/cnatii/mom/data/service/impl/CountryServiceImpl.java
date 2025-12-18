package com.cnatii.mom.data.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.dto.add.DataCountryAddDto;
import com.cnatii.mom.common.data.dto.modify.DataCountryModifyDto;
import com.cnatii.mom.common.data.dto.query.DataCountryQueryDto;
import com.cnatii.mom.common.data.dto.view.DataCountryViewDto;
import com.cnatii.mom.common.enums.data.Source;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.third.client.ThirdSapClient;
import com.cnatii.mom.common.third.dto.sap.ThirdSapDictionaryDto;
import com.cnatii.mom.data.biz.CountryBiz;
import com.cnatii.mom.data.entity.Brand;
import com.cnatii.mom.data.entity.Country;
import com.cnatii.mom.data.mapper.CountryMapper;
import com.cnatii.mom.data.service.CountryService;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 国家 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Service
public class CountryServiceImpl implements CountryService {


    private final CountryBiz biz;
    private final ThirdSapClient thirdSapClient;

    @Autowired
    public CountryServiceImpl(CountryBiz biz, ThirdSapClient thirdSapClient) {
        this.biz = biz;
        this.thirdSapClient = thirdSapClient;
    }


    @Override
    public Boolean syncSap() {
        List<ThirdSapDictionaryDto> sapList = thirdSapClient.getCountry();
        if (sapList.size() == 0) {
            return true;
        }
        List<Country> list = biz.list();
        List<Country> addList = new ArrayList<>();
        List<Country> updateList = new ArrayList<>();

        LocalDateTime now = LocalDateTime.now();
        for (ThirdSapDictionaryDto data : sapList) {
            Country oldData = list.stream().filter(s -> s.getCode().equals(data.getValue01())).findFirst().orElse(null);
            if (oldData == null) {
                Country add = Country.builder()
                        .code(data.getValue01())
                        .name(data.getValue02())
                        .source(Source.SAP.getCode())
                        .delFlag(false)
                        .build();
                addList.add(add);
            } else {
                oldData.setName(data.getValue02());
                oldData.setUpdateTime(now);
                updateList.add(oldData);
            }
        }

        if (addList.isEmpty() && updateList.isEmpty()) {
            return false;
        } else {
            if (!addList.isEmpty()) {
                VOUtil.fillCreateList(addList);
                biz.saveBatch(addList);
            }

            if (!updateList.isEmpty()) {
                VOUtil.fillUpdateList(updateList);
                biz.updateBatchById(updateList);
            }
            return true;
        }
    }

    /**
     * 列表查询国家    实现方法
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataCountryViewDto}>
     */
    @Override
    public List<DataCountryViewDto> queryList(DataCountryQueryDto queryDto) {

        List<Country> countryList = biz.queryList(queryDto);
        if (CollUtil.isEmpty(countryList)) {
            return null;
        }
        List<DataCountryViewDto> viewDtoList = CountryMapper.INSTANCE.entityList2ViewDtoList(countryList);
        initListResult(viewDtoList);
        return viewDtoList;
    }

    /**
     * 分页查询国家
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link DataCountryViewDto}>
     */
    @Override
    public PageInfo<DataCountryViewDto> queryPage(DataCountryQueryDto queryDto) {
        PageInfo<DataCountryViewDto> pageInfo = biz.queryCountryPage(queryDto);
        if (pageInfo == null) {
            return null;
        }
        initListResult(pageInfo.getList());
        return pageInfo;
    }

    /**
     * 创建国家
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean createCountry(DataCountryAddDto addDto) {
        checkCode(addDto.getCode(), null);
        return biz.add(addDto);
    }

    /**
     * 修改国家
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean modifyCountry(DataCountryModifyDto modifyDto) {
        checkCode(modifyDto.getCode(), modifyDto.getId());
        return biz.update(modifyDto);
    }

    /**
     * 校验代码
     *
     * @param code 密码
     * @param neId ne id
     */
    private void checkCode(String code, String neId) {
        List<Country> countryList = biz.queryList(DataCountryQueryDto.builder().eqCode(code).neId(neId).build());
        if (CollUtil.isNotEmpty(countryList)) {
            throw new ServiceException("国家代码重复");
        }
    }


    /**
     * 初始化列表查询结果
     *
     * @param viewDtoList 查看dto列表
     */
    private void initListResult(List<DataCountryViewDto> viewDtoList) {
        if (CollUtil.isNotEmpty(viewDtoList)) {
            for (DataCountryViewDto viewDto : viewDtoList) {
                viewDto.setSourceName(Source.getNameByCode(viewDto.getSource()));
                if (Source.INSERT.getCode().equals(viewDto.getSource())) {
                    viewDto.setNeedOperation(Boolean.TRUE);
                } else {
                    viewDto.setNeedOperation(Boolean.FALSE);
                }
            }
        }
    }
}
