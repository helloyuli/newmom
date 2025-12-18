package com.cnatii.mom.resource.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.io.IoUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cnatii.mom.common.core.constant.CacheNames;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.MapstructUtils;
import com.cnatii.mom.common.core.utils.SpringUtils;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.core.utils.file.FileUtils;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.mybatis.core.page.PageQuery;
import com.cnatii.mom.common.mybatis.core.page.TableDataInfo;
import com.cnatii.mom.common.oss.core.OssClient;
import com.cnatii.mom.common.oss.entity.UploadResult;
import com.cnatii.mom.common.oss.enumd.AccessPolicyType;
import com.cnatii.mom.common.oss.factory.OssFactory;
import com.cnatii.mom.common.oss.properties.OssProperties;
import com.cnatii.mom.resource.dao.SysOssDao;
import com.cnatii.mom.resource.domain.bo.SysOssBo;
import com.cnatii.mom.resource.domain.vo.SysOssVo;
import com.cnatii.mom.resource.entity.SysOss;
import com.cnatii.mom.resource.entity.SysOssConfig;
import com.cnatii.mom.resource.properties.FileTypeProperties;
import com.cnatii.mom.resource.service.ISysOssConfigService;
import com.cnatii.mom.resource.service.ISysOssService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 文件上传 服务层实现
 *
 * @author Lion Li
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class SysOssServiceImpl implements ISysOssService {

    private final SysOssDao baseMapper;
    private final ISysOssConfigService sysOssConfigService;
    private final FileTypeProperties fileTypeProperties;

    @Override
    public TableDataInfo<SysOssVo> queryPageList(SysOssBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SysOss> lqw = buildQueryWrapper(bo);
        Page<SysOssVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<SysOssVo> filterResult = result.getRecords().stream().map(i -> this.matchingUrl(i,false)).collect(Collectors.toList());
        result.setRecords(filterResult);
        return TableDataInfo.build(result);
    }

    @Override
    public List<SysOssVo> listByIds(Collection<Long> ossIds) {
        List<SysOssVo> list = new ArrayList<>();
        for (Long id : ossIds) {
            SysOssVo vo = getById(id);
            if (ObjectUtil.isNotNull(vo)) {
                list.add(this.matchingUrl(vo, false));
            }
        }
        return list;
    }

    @Override
    public String selectUrlByIds(String ossIds) {
        List<String> list = new ArrayList<>();
        for (Long id : CommonStringUtils.splitTo(ossIds, Convert::toLong)) {
            SysOssVo vo = SpringUtils.getAopProxy(this).getById(id);
            if (ObjectUtil.isNotNull(vo)) {
                list.add(this.matchingUrl(vo, false).getUrl());
            }
        }
        return String.join(CommonStringUtils.SEPARATOR, list);
    }

    private LambdaQueryWrapper<SysOss> buildQueryWrapper(SysOssBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<SysOss> lqw = Wrappers.lambdaQuery();
        lqw.like(CommonStringUtils.isNotBlank(bo.getFileName()), SysOss::getFileName, bo.getFileName());
        lqw.like(CommonStringUtils.isNotBlank(bo.getOriginalName()), SysOss::getOriginalName, bo.getOriginalName());
        lqw.eq(CommonStringUtils.isNotBlank(bo.getFileSuffix()), SysOss::getFileSuffix, bo.getFileSuffix());
        lqw.eq(CommonStringUtils.isNotBlank(bo.getUrl()), SysOss::getUrl, bo.getUrl());
        lqw.between(params.get("beginCreateTime") != null && params.get("endCreateTime") != null,
                SysOss::getCreateTime, params.get("beginCreateTime"), params.get("endCreateTime"));
        lqw.eq(ObjectUtil.isNotNull(bo.getCreator()), SysOss::getCreator, bo.getCreator());
        lqw.eq(CommonStringUtils.isNotBlank(bo.getService()), SysOss::getService, bo.getService());
        return lqw;
    }

    @Cacheable(cacheNames = CacheNames.SYS_OSS, key = "#ossId")
    @Override
    public SysOssVo getById(Long ossId) {
        return baseMapper.selectVoById(ossId);
    }

    @Override
    public void download(Long ossId, HttpServletResponse response) throws IOException {
        SysOssVo sysOss = SpringUtils.getAopProxy(this).getById(ossId);
        if (ObjectUtil.isNull(sysOss)) {
            throw new ServiceException("文件数据不存在!");
        }
        FileUtils.setAttachmentResponseHeader(response, sysOss.getOriginalName());
        response.setContentType(MediaType.APPLICATION_OCTET_STREAM_VALUE + "; charset=UTF-8");
        OssClient storage = OssFactory.instance(sysOss.getService());
        try (InputStream inputStream = storage.getObjectContent(sysOss.getUrl())) {
            int available = inputStream.available();
            IoUtil.copy(inputStream, response.getOutputStream(), available);
            response.setContentLength(available);
        } catch (Exception e) {
            throw new ServiceException(e.getMessage());
        }
    }

    @Override
    public SysOssVo upload(MultipartFile file) {
        String originalfileName = file.getOriginalFilename();
        String suffix = CommonStringUtils.substring(originalfileName, originalfileName.lastIndexOf("."), originalfileName.length());
        this.checkSuffixType(suffix);
        OssClient storage = null;
        try {
            storage = OssFactory.instance();
        } catch (Exception e) {
            log.error(e.getMessage());
            SysOssConfig ossConfig = sysOssConfigService.queryOne();
            if (Objects.isNull(ossConfig)) {
                throw new ServiceException("默认oss配置不能为空");
            }
            OssProperties properties = JsonUtils.parseObject(JsonUtils.toJsonString(ossConfig), OssProperties.class);
            storage = new OssClient(ossConfig.getConfigKey(), properties);
        }
        UploadResult uploadResult;
        try {
            uploadResult = storage.uploadSuffix(file.getBytes(), suffix, file.getContentType());
        } catch (IOException e) {
            throw new ServiceException(e.getMessage());
        }
        // 保存文件信息
        return buildResultEntity(originalfileName, suffix, storage.getConfigKey(), uploadResult);
    }

    /**
     * 检验文件类型
     * @param suffix
     */
    private void checkSuffixType(String suffix) {
        String typeStr = fileTypeProperties.getTypeList();
        if (CommonStringUtils.isEmpty(typeStr)) {
            throw new ServiceException("请先配置允许上传文件的类型");
        }
        List<String> list = List.of(typeStr.split(";"));
        log.info("支持的文件类型: {}", list);
        if (!list.contains(suffix)) {
            throw new ServiceException("暂不支持该类型的文件上传!");
        }

    }

    @Override
    public SysOssVo upload(File file) {
        String originalfileName = file.getName();
        String suffix = CommonStringUtils.substring(originalfileName, originalfileName.lastIndexOf("."), originalfileName.length());
        OssClient storage = OssFactory.instance();
        UploadResult uploadResult = storage.uploadSuffix(file, suffix);
        // 保存文件信息
        return buildResultEntity(originalfileName, suffix, storage.getConfigKey(), uploadResult);
    }

    @Override
    public SysOssVo upload(byte[] data, String fileName, String contentType) {
        String suffix = CommonStringUtils.substring(fileName, fileName.lastIndexOf("."), fileName.length());
        OssClient storage = null;
        try {
            storage = OssFactory.instance();
        } catch (Exception e) {
            log.error(e.getMessage());
            SysOssConfig ossConfig = sysOssConfigService.queryOne();
            if (Objects.isNull(ossConfig)) {
                throw new ServiceException("默认oss配置不能为空");
            }
            OssProperties properties = JsonUtils.parseObject(JsonUtils.toJsonString(ossConfig), OssProperties.class);
            storage = new OssClient(ossConfig.getConfigKey(), properties);
        }
        UploadResult uploadResult = storage.uploadSuffix(data, suffix, contentType);
        // 保存文件信息
        return buildResultEntity(fileName, suffix, storage.getConfigKey(), uploadResult);
    }

    private SysOssVo buildResultEntity(String originalfileName, String suffix, String configKey, UploadResult uploadResult) {
        SysOss oss = new SysOss();
        oss.setUrl(uploadResult.getUrl());
        oss.setFileSuffix(suffix);
        oss.setFileName(uploadResult.getFilename());
        oss.setOriginalName(originalfileName);
        oss.setService(configKey);
        oss.setCreateName("");
        oss.setCreator("");
        oss.setUpdater("");
        oss.setUpdateName("");
        baseMapper.insert(oss);
        SysOssVo sysOssVo = MapstructUtils.convert(oss, SysOssVo.class);
        return this.matchingUrl(sysOssVo, false);
    }

    @Override
    public Boolean insertByBo(SysOssBo bo) {
        SysOss oss = BeanUtil.toBean(bo, SysOss.class);
        boolean flag = baseMapper.insert(oss) > 0;
        if (flag) {
            bo.setId(oss.getId());
        }
        return flag;
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            // 做一些业务上的校验,判断是否需要校验
        }
        List<SysOss> list = baseMapper.selectBatchIds(ids);
        for (SysOss sysOss : list) {
            OssClient storage = OssFactory.instance(sysOss.getService());
            storage.delete(sysOss.getUrl());
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }

    /**
     * 上传
     *
     * @param data        数据(字节流)
     * @param fileName    文件名(自定义文件名)
     * @param suffix      后缀（文件后缀 例.xls）
     * @param contentType 内容类型
     * @return {@link SysOssVo }
     * @author lifuhao
     * @date 2024/08/16 16:21:01
     */
    @Override
    public SysOssVo upload(byte[] data, String fileName, String suffix, String contentType) {
        OssClient storage = null;
        try {
            storage = OssFactory.instance();
        } catch (Exception e) {
            log.error(e.getMessage());
            SysOssConfig ossConfig = sysOssConfigService.queryOne();
            if (Objects.isNull(ossConfig)) {
                throw new ServiceException("默认oss配置不能为空");
            }
            OssProperties properties = JsonUtils.parseObject(JsonUtils.toJsonString(ossConfig), OssProperties.class);
            storage = new OssClient(ossConfig.getConfigKey(), properties);
        }
        UploadResult uploadResult = storage.uploadSuffix(data,fileName,suffix, contentType);
        // 保存文件信息
        return buildResultEntity(fileName, suffix, storage.getConfigKey(), uploadResult);
    }

    /**
     * 匹配Url
     *
     * @param oss OSS对象
     * @param flag 桶权限类型：false：public， true ： privacy
     * @return oss 匹配Url的OSS对象
     */
    private SysOssVo matchingUrl(SysOssVo oss, boolean flag) {
        if (flag) {
            OssClient storage = OssFactory.instance(oss.getService());
            // 仅修改桶类型为 private 的URL，临时URL时长为120s
            if (AccessPolicyType.PRIVATE == storage.getAccessPolicy()) {
                oss.setUrl(storage.getPrivateUrl(oss.getFileName(), 120));
            }
        }
        return oss;
    }

}
