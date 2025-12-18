package com.cnatii.mom.account.service.impl;

import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.account.biz.CommonButtonBiz;
import com.cnatii.mom.account.entity.CommonButton;
import com.cnatii.mom.account.mapper.CommonButtonMapper;
import com.cnatii.mom.account.service.CommonButtonService;
import com.cnatii.mom.account.vo.input.EasyPoiCommonButtonVo;
import com.cnatii.mom.common.account.dto.query.CommonButtonQueryDto;
import com.cnatii.mom.common.account.dto.view.CommonButtonViewDto;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.account.CommonButtonType;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;


/**
 * <p>
 * 公共按钮表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-03-06
 */
@Service
public class CommonButtonServiceImpl implements CommonButtonService {


    private final CommonButtonBiz commonButtonBiz;

    @Autowired
    public CommonButtonServiceImpl(CommonButtonBiz commonButtonBiz) {
        this.commonButtonBiz = commonButtonBiz;
    }


    /**
     * 分页查询公共按钮列表
     *
     * @param queryCommonButtonDto 查询常用按钮dto
     * @return {@link PageInfo}<{@link CommonButtonViewDto}>
     */
    @Override
    public PageInfo<CommonButtonViewDto> queryPage(CommonButtonQueryDto queryCommonButtonDto) {
        PageInfo<CommonButtonViewDto> pageInfo = commonButtonBiz.queryCommonButtonPage(queryCommonButtonDto);

        if (pageInfo == null) {
            return null;
        }
        initListResult(pageInfo.getList());

        return pageInfo;
    }

    /**
     * 导入excel
     *
     * @param file 文件
     * @return {@link Boolean}
     */
    @Override
    public Boolean importExcel(MultipartFile file) {
        InputStream fileStream;

        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new CheckedException("文件损坏，无法导入");
        }
        ImportParams params = new ImportParams();
        List<EasyPoiCommonButtonVo> importList;
        try {
            importList = ExcelImportUtil.importExcel(fileStream, EasyPoiCommonButtonVo.class, params);
        } catch (Exception e) {
            throw new CheckedException("导入excel出错");
        }
        if (CollUtil.isEmpty(importList)) {
            throw new CheckedException("excel为空，无法导入");
        }
        for (EasyPoiCommonButtonVo easyPoiCommonButtonVo : importList) {
            //检查code是否重复
            long count = commonButtonBiz.count(new LambdaQueryWrapper<CommonButton>()
                    .eq(CommonButton::getCommonButtonCode, easyPoiCommonButtonVo.getCommonButtonCode())
            );
            if (count > 0) {
                throw new ServiceException(easyPoiCommonButtonVo.getCommonButtonCode() + ":公共按钮编码已存在，不能重复添加");
            }
        }
        return commonButtonBiz.batchAdd(CommonButtonMapper.INSTANCE.easypoiList2AddList(importList));
    }


    /**
     * 初始化列表查询结果
     *
     * @param list 列表
     */
    private void initListResult(List<CommonButtonViewDto> list) {
        if (CollUtil.isNotEmpty(list)) {

            for (CommonButtonViewDto commonButtonViewDto : list) {
                //公共按钮类型中文转换
                commonButtonViewDto.setCommonButtonTypeName(CommonButtonType.getNameByCode(commonButtonViewDto.getCommonButtonType()));
            }
        }
    }
}
