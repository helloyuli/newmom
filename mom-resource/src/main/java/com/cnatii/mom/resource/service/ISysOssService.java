package com.cnatii.mom.resource.service;

import com.cnatii.mom.common.mybatis.core.page.PageQuery;
import com.cnatii.mom.common.mybatis.core.page.TableDataInfo;
import com.cnatii.mom.resource.domain.bo.SysOssBo;
import com.cnatii.mom.resource.domain.vo.SysOssVo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.List;

/**
 * 文件上传 服务层
 *
 * @author Lion Li
 */
public interface ISysOssService {

    TableDataInfo<SysOssVo> queryPageList(SysOssBo sysOss, PageQuery pageQuery);

    List<SysOssVo> listByIds(Collection<Long> ossIds);

    String selectUrlByIds(String ossIds);

    SysOssVo getById(Long ossId);

    SysOssVo upload(MultipartFile file);

    SysOssVo upload(File file);

    SysOssVo upload(byte[] data, String suffix, String contentType);

    Boolean insertByBo(SysOssBo bo);

    void download(Long ossId, HttpServletResponse response) throws IOException;

    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    SysOssVo upload(byte[] data, String fileName, String suffix, String contentType);
}
