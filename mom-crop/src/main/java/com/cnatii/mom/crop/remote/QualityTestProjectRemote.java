package com.cnatii.mom.crop.remote;

import com.cnatii.mom.common.crop.dto.query.QualityTestProjectQueryDto;
import com.cnatii.mom.common.crop.dto.view.QualityTestProjectViewDto;
import com.cnatii.mom.crop.biz.QualityTestProjectBiz;
import com.cnatii.mom.crop.entity.QualityTestProject;
import com.cnatii.mom.crop.mapper.QualityTestProjectMapper;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * 质检项
 *
 * @author csy
 */
@RestController
@RequestMapping("/remote/cropQualityTestProject")
public class QualityTestProjectRemote {

    @Resource
    private QualityTestProjectBiz qualityTestProjectBiz;

    /**
     * 根据ID查询对应的质检项
     *
     * @param id
     * @return
     */
    @GetMapping("/queryById/{id}")
    public QualityTestProjectViewDto queryById(@PathVariable("id") String id) {
        QualityTestProject qualityTestProject = qualityTestProjectBiz.queryById(id);

        if (qualityTestProject == null || Optional.ofNullable(qualityTestProject).isEmpty()) {
            return null;
        }

        return QualityTestProjectMapper.INSTANCE.entity2ViewDto(qualityTestProject);
    }

    /**
     * 根据类型代码查询质检信息列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link QualityTestProjectViewDto }>
     */
    @PostMapping("/queryListByCode")
    public List<QualityTestProjectViewDto> queryListByCode(@RequestBody QualityTestProjectQueryDto queryDto){
        return qualityTestProjectBiz.queryListByCode(queryDto);
    }

}
