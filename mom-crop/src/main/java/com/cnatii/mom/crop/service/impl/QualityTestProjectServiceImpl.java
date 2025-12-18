package com.cnatii.mom.crop.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.crop.dto.add.QualityTestProjectAddDto;
import com.cnatii.mom.common.crop.dto.modify.QualityTestProjectModifyDto;
import com.cnatii.mom.common.crop.dto.query.QualityTestProjectQueryDto;
import com.cnatii.mom.common.crop.dto.query.QualityTestTypeQueryDto;
import com.cnatii.mom.common.enums.crop.QualityTypeCode;
import com.cnatii.mom.crop.biz.QualityTestProjectBiz;
import com.cnatii.mom.crop.biz.QualityTestTypeBiz;
import com.cnatii.mom.crop.entity.QualityTestProject;
import com.cnatii.mom.crop.entity.QualityTestType;
import com.cnatii.mom.crop.service.QualityTestProjectService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

/**
 * <p>
 * 检验项目 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-10-13
 */
@Service
public class QualityTestProjectServiceImpl implements QualityTestProjectService {


    private final QualityTestProjectBiz biz;
    private final QualityTestTypeBiz testTypeBiz;

    @Autowired
    public QualityTestProjectServiceImpl(QualityTestProjectBiz biz, QualityTestTypeBiz testTypeBiz) {
        this.biz = biz;
        this.testTypeBiz = testTypeBiz;
    }


    /**
     * 新增质检项
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean createTestProject(QualityTestProjectAddDto addDto) {
        if (StringUtils.isBlank(addDto.getTypeId())) {
            if (StringUtils.isBlank(addDto.getTypeCode())) {
                throw new ServiceException("质检分类不能为空");
            } else {
                QualityTestType qualityTestType = testTypeBiz.queryByModel(QualityTestTypeQueryDto.builder().code(addDto.getTypeCode()).build());
                if (Objects.isNull(qualityTestType)) {
                    throw new ServiceException("质检分类不存在");
                }
                addDto.setTypeId(qualityTestType.getId());
            }
        }
        checkCode(addDto.getTypeId(), addDto.getCode(), null);
        return biz.add(addDto);
    }

    /**
     * 修改质检项
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean updateTestProject(QualityTestProjectModifyDto modifyDto) {
        checkCode(modifyDto.getTypeId(), modifyDto.getCode(), modifyDto.getId());
        return biz.update(modifyDto);
    }

    /**
     * 查询质检项列表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link QualityTestProject}>
     */
    @Override
    public List<QualityTestProject> queryClothingCheckList(QualityTestProjectQueryDto queryDto) {

        QualityTestType qualityTestType = testTypeBiz.queryByModel(QualityTestTypeQueryDto.builder().code(QualityTypeCode.CLOTHING_CHECK.getCode()).build());
        if (Objects.isNull(qualityTestType)) {
            return null;
        }
        return biz.queryList(QualityTestProjectQueryDto.builder().eqTypeId(qualityTestType.getId()).build());
    }


    /**
     * 校验代码是否重复
     *
     * @param typeId 类型id
     * @param code   密码
     * @param neId   ne id
     */
    private void checkCode(String typeId, String code, String neId) {
        List<QualityTestProject> qualityTestProjects = biz.queryList(QualityTestProjectQueryDto.builder().eqCode(code).eqTypeId(typeId).neId(neId).build());
        if (CollUtil.isNotEmpty(qualityTestProjects)) {
            throw new ServiceException("项目编码重复");
        }
    }
}
