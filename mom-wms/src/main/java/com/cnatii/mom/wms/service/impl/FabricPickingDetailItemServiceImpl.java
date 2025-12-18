package com.cnatii.mom.wms.service.impl;

import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.SystemUtils;
import com.cnatii.mom.common.enums.wms.Coefficient;
import com.cnatii.mom.common.product.client.ProductModelBomClient;
import com.cnatii.mom.common.resource.client.ResourceOssClient;
import com.cnatii.mom.common.wms.dto.add.FabricPickingDetailItemAddDto;
import com.cnatii.mom.common.wms.dto.modify.FabricPickingDetailItemModifyDto;
import com.cnatii.mom.common.wms.dto.modify.FabricPickingDetailModifyDto;
import com.cnatii.mom.common.wms.dto.query.FabricPickingDetailItemQueryDto;
import com.cnatii.mom.wms.biz.FabricPickingBiz;
import com.cnatii.mom.wms.biz.FabricPickingDetailBiz;
import com.cnatii.mom.wms.biz.FabricPickingDetailItemBiz;
import com.cnatii.mom.wms.entity.FabricPickingDetailItem;
import com.cnatii.mom.wms.service.FabricPickingDetailItemService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/**
 * <p>
 * 发货单明细 服务实现类
 * </p>
 *
 * @author fyname
 * @since 2023-10-13
 */
@Slf4j
@Transactional(rollbackFor = Exception.class)
@Service
public class FabricPickingDetailItemServiceImpl implements FabricPickingDetailItemService {

    @Resource
    private FabricPickingDetailItemBiz biz;

    @Resource
    private FabricPickingBiz fabricPickingBiz;

    @Resource
    private FabricPickingDetailBiz fabricPickingDetailBiz;

    @Resource
    private ProductModelBomClient productModelBomClient;

    @Resource
    ResourceOssClient resourceOssClient;


    //写指令单锁
    private static Lock lock = new ReentrantLock();

    //修改序号锁
    private static Lock lockUpdate = new ReentrantLock();

    @Override
    public boolean add(FabricPickingDetailItemAddDto fabricPickingDetailItemAddDto) {
        BigDecimal inventoryNumber = fabricPickingDetailItemAddDto.getInventoryNumber();
        BigDecimal issuedNumber = fabricPickingDetailItemAddDto.getIssuedNumber();
        BigDecimal diff = inventoryNumber.subtract(issuedNumber);
        if (fabricPickingDetailItemAddDto.getIssuedNumber().compareTo(BigDecimal.ZERO) <= 0) {
            throw new ServiceException("发货数量小于等于0");
        }
        fabricPickingDetailItemAddDto.setSurplusNumber(diff);
        Boolean addFlg = biz.add(fabricPickingDetailItemAddDto);
        if (!addFlg) {
            throw new ServiceException("保存发货明细失败");
        }

        List<FabricPickingDetailItem> fabricPickingDetailItemList = biz.queryList(FabricPickingDetailItemQueryDto.builder().fabricPickingDetailId(fabricPickingDetailItemAddDto.getFabricPickingDetailId()).build());
        //应用数,四舍五入
        BigDecimal count = fabricPickingDetailItemList.stream().map(aa -> aa.getIssuedNumber()).reduce(BigDecimal.ZERO, BigDecimal::add).setScale(3, RoundingMode.HALF_UP);

        Boolean upFlg = fabricPickingDetailBiz.update(FabricPickingDetailModifyDto.builder().id(fabricPickingDetailItemAddDto.getFabricPickingDetailId()).issuedNumber(count).build());
        if (!upFlg) {
            throw new ServiceException("修改领料单明细，已使用量失败");
        }

        return true;
    }

    @Override
    public boolean update(FabricPickingDetailItemModifyDto fabricPickingDetailItemPutVo) {

        Boolean updateFlg = biz.update(fabricPickingDetailItemPutVo);
        if (!updateFlg) {
            throw new ServiceException("保存发货明细失败");
        }

        List<FabricPickingDetailItem> fabricPickingDetailItemList = biz.queryList(FabricPickingDetailItemQueryDto.builder().fabricPickingDetailId(fabricPickingDetailItemPutVo.getFabricPickingDetailId()).build());

        //应用数,四舍五入
        BigDecimal count = fabricPickingDetailItemList.stream().map(aa -> aa.getIssuedNumber()).reduce(BigDecimal.ZERO, BigDecimal::add).setScale(3, RoundingMode.HALF_UP);

        Boolean upFlg = fabricPickingDetailBiz.update(FabricPickingDetailModifyDto.builder().id(fabricPickingDetailItemPutVo.getFabricPickingDetailId()).issuedNumber(count).build());
        if (!upFlg) {
            throw new ServiceException("修改领料单明细，已使用量失败");
        }

        return true;
    }

    //废弃，后面删除

//    private String saveQr(FabricPickingDetailItemAddDto fabricPickingDetailItemAddDto) throws Exception {
//        FabricPicking fabricPicking = new FabricPicking();
//        FabricPickingDetail fabricPickingDetail = fabricPickingDetailBiz.queryById(fabricPickingDetailItemAddDto.getFabricPickingDetailId());
//        if (fabricPickingDetail != null){
//            fabricPicking = fabricPickingBiz.queryById(fabricPickingDetail.getFabricPickingId());
//        }
//
//        //图片元素可以是Url（支持file协议），也可以是BufferImage对象
//        org.springframework.core.io.Resource resource1 = new ClassPathResource("bg\\bg.png");
//        InputStream bg = resource1.getInputStream();
//
//        BufferedImage bgImageUrl = ImageIO.read(bg);
//
//        String title = "长汀安踏体育用品有限公司-物料卡";                                       //标题文本
//
//        String modelNuKey = "款号: ";
//        String modelNuValue = defaultString(fabricPicking.getModelCode());
//
//        String articleNoKey = "货号: ";
//        String articleNoValue = defaultString(fabricPicking.getArticleNo());
//
//        String materialCodeKey = "物料编码: ";
//        String materialCodeValue = defaultString(fabricPickingDetailItemAddDto.getMaterialCode());
//
//        String materialNameKey = "物料名称：";
//        String materialNameValue = defaultString(fabricPickingDetailItemAddDto.getMaterialName());
//
//        String colorKey = "颜色：";
//        String colorValue = defaultString(fabricPickingDetailItemAddDto.getMaterialColor());
//
//        String partCodeKey = "布种：";
//        String partCodeValue = defaultString(fabricPicking.getPartCode());
//
//        String ghKey = "缸号：";
//        String ghValue = defaultString(fabricPickingDetailItemAddDto.getCylinderNumber().toString());
//
//        String sendNuKey = "发货总数：";
//        String sendNuValue = defaultString(fabricPickingDetailItemAddDto.getIssuedNumber().toString());
//
//        String unitKey = "单位：";
//        String unitValue = defaultString(fabricPickingDetailItemAddDto.getUnit());
//
//        String code = ScanCodeType.WL.getValue()+materialCodeValue;
//
//        String er = "er";
//        String path =  getPath(er);
//        BufferedImage qrCodeUrl = ImageIO.read(QRCodeCreateUtil.getQRCode(code,path));
//
//        int y =130;
//
//        int x = 100;
//
//        Font font = new Font("STSONG",Font.BOLD,30);
//
//        //创建合成器（指定背景图和输出格式，整个图片的宽高和相关计算依赖于背景图，所以背景图的大小是个基准）
//        ImageCombiner combiner = new ImageCombiner(bgImageUrl, 1000, 800, ZoomMode.Height, OutputFormat.PNG);  //v1.1.4之后可以指定背景图新宽高了（不指定则默认用图片原宽高）
//
//        //针对背景和整图的设置
//        combiner.setQuality(.1f);           //设置图片保存质量（0.0~1.0，Java9以下仅jpg格式有效）
//
//        //内容（设置文本自动换行，需要指定最大宽度（超出则换行）、最大行数（超出则丢弃）、行高）
//        combiner.addTextElement(modelNuKey,  font, x, y);                      //字间距
//        combiner.addTextElement(modelNuValue, font, 210, y);
//
//        //内容（设置文本自动换行，需要指定最大宽度（超出则换行）、最大行数（超出则丢弃）、行高）
//        y = y+60;
//        combiner.addTextElement(articleNoKey,  font, x, y);                      //字间距
//        combiner.addTextElement(articleNoValue, font, 210, y);                      //字间距//字间距
//
//        //内容（设置文本自动换行，需要指定最大宽度（超出则换行）、最大行数（超出则丢弃）、行高）
//        y = y+60;
//        combiner.addTextElement(materialCodeKey,  font, x, y);                      //字间距
//        combiner.addTextElement(materialCodeValue, font, 290, y);
//
//
//        //内容（设置文本自动换行，需要指定最大宽度（超出则换行）、最大行数（超出则丢弃）、行高）
//        y = y+60;
//        combiner.addTextElement(materialNameKey,  font, x, y);                      //字间距
//        combiner.addTextElement(materialNameValue, font, 290, y);
//
//        //内容（设置文本自动换行，需要指定最大宽度（超出则换行）、最大行数（超出则丢弃）、行高）
//        y = y+60;
//        combiner.addTextElement(colorKey,  font, x, y);                          //字间距
//        combiner.addTextElement(colorValue,  font, 210, y);
//
//
//        //内容（设置文本自动换行，需要指定最大宽度（超出则换行）、最大行数（超出则丢弃）、行高）
//        y = y+60;
//        combiner.addTextElement(partCodeKey,  font, x, y);                      //字间距
//        combiner.addTextElement(partCodeValue,  font, 210, y);
//
//
//        //内容（设置文本自动换行，需要指定最大宽度（超出则换行）、最大行数（超出则丢弃）、行高）
//        y = y+60;
//        combiner.addTextElement(ghKey,  font, x, y);                      //字间距
//        combiner.addTextElement(ghValue,  font, 210, y);
//
//        //内容（设置文本自动换行，需要指定最大宽度（超出则换行）、最大行数（超出则丢弃）、行高）
//        y = y+60;
//        combiner.addTextElement(sendNuKey, font, x, y);                      //字间距
//        combiner.addTextElement(sendNuValue, font, 290, y);
//
//
//        //内容（设置文本自动换行，需要指定最大宽度（超出则换行）、最大行数（超出则丢弃）、行高）
//        y = y+60;
//        combiner.addTextElement(unitKey,  font, x, y);                      //字间距
//        combiner.addTextElement(unitValue, font, 210, y);
//
//        //二维码（强制按指定宽度、高度缩放）
//        combiner.addImageElement(qrCodeUrl, 500, 400, 300, 300, ZoomMode.WidthHeight);
//
//        //执行图片合并
//        combiner.combine();
//
//        //可以获取流（并上传oss等）
//        InputStream is = combiner.getCombinedImageStream();
//
//        //也可以保存到本地
//        //combiner.save("d://image.jpg");
//
//        String fileName = fabricPicking.getArticleNo()+fabricPickingDetailItemAddDto.getMaterialCode()+".png";
//
//        byte[] bytes =  FileUtils.toByteArray(is);
//
//        String imageUrl =  resourceOssClient.remoteUploadFile(fileName, "images/png", bytes);
//        return imageUrl;
//    }


    public String getPath(String ph) {
        String path = null;
        if (SystemUtils.isWindows()) {

            path = Coefficient.WPATH.getValue() + ph + "/";
            File file = new File(path);
            if (!file.exists()) {
                try {
                    org.apache.commons.io.FileUtils.forceMkdir(new File(path));
                } catch (IOException e) {
                    log.error(e.getMessage(), e);
                    throw new ServiceException(e.getMessage());
                }
            }

        }
        if (SystemUtils.isLinux()) {
            path = Coefficient.LPATH.getValue() + ph + "/";
            File file = new File(path);
            if (!file.exists()) {
                try {
                    org.apache.commons.io.FileUtils.forceMkdir(new File(path));
                } catch (IOException e) {
                    log.error("出现异常：", e);
                    throw new ServiceException(e.getMessage());
                }
            }
        }
        return path;
    }

}
