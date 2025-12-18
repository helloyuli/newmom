package com.cnatii.mom.crop.task;

import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.lang.UUID;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.QRCodeCreateUtil;
import com.cnatii.mom.common.enums.data.ScanCodeType;
import com.cnatii.mom.crop.vo.output.InstructFormPrintGetVo;
import com.freewayso.image.combiner.ImageCombiner;
import com.freewayso.image.combiner.enums.OutputFormat;
import com.freewayso.image.combiner.enums.ZoomMode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.ClassPathResource;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.InputStream;
import java.time.Clock;
import java.time.Instant;
import java.util.concurrent.Callable;

import static org.apache.commons.lang3.StringUtils.defaultString;

/**
 * @ClassName ThreadPicture
 * @Description 批量生产图片
 * @Author fyname
 * @Date 2023-10-30 10:49
 * @Version 1.0
 */
@Slf4j
public class ThreadPicture implements Callable<Boolean> {

    private InstructFormPrintGetVo instructFormPrintGetVo;

    private String path;

    public ThreadPicture(InstructFormPrintGetVo instructFormPrintGetVo, String path) {
        this.instructFormPrintGetVo = instructFormPrintGetVo;
        this.path = path;
    }

    @Override
    public Boolean call() throws Exception {

        try {
            Qr(instructFormPrintGetVo, path);
        } catch (Exception e) {
            log.error("生产图片异常", e);
            throw new ServiceException("生产图片异常");
        }
        return true;
    }


    private void Qr(InstructFormPrintGetVo instructFormPrintGetVo, String ph) throws Exception {

        //图片元素可以是Url（支持file协议），也可以是BufferImage对象

        org.springframework.core.io.Resource resource1 = new ClassPathResource("bg\\bg.png");
        InputStream bg = resource1.getInputStream();
        BufferedImage bgImageUrl = ImageIO.read(bg);

        String modelNuKey = "款号 :";
        String modelNuValue = defaultString(instructFormPrintGetVo.getModelCode());

        String articleNoKey = "货号 :";
        String articleNoValue = defaultString(instructFormPrintGetVo.getArticleNo());

        String measuresKey = "尺码 :";
        String measuresValue = defaultString(instructFormPrintGetVo.getMeasures());

        String colorKey = "颜色 :";
        String colorValue = defaultString(instructFormPrintGetVo.getColor());

        String timesKey = "裁次 :";
        String timesValue = instructFormPrintGetVo.getCropTimes() != null ? instructFormPrintGetVo.getCropTimes().toString() : "";

        String numberKey = "件份 :";
        String numberValue = defaultString(instructFormPrintGetVo.getPiecesCopy());

        String nextKey = "顺序 :";
        String nextValue = defaultString(instructFormPrintGetVo.getNextId().toString());

        String partUseKey = "裁片 :";
        String partUseValue = defaultString(instructFormPrintGetVo.getModelPartName());

        String packageKey = "包次 :";
        String packageValue = defaultString(instructFormPrintGetVo.getPgNumber());

        String numKey = "件数 :";
        String numValue = instructFormPrintGetVo.getNumber() != null ? instructFormPrintGetVo.getNumber().toString() : "";

        String codeKey = "编号 :";
        String codeValue = defaultString(instructFormPrintGetVo.getCode());

        //String id = ScanCodeType.FP.getValue() + instructFormPrintGetVo.getInstructPackageCuttingId();
        String id =ScanCodeType.FP.getValue();
        File fs = new File(ph);

        String path =fs.getParent() +"/er";

        BufferedImage qrCodeUrl = ImageIO.read(QRCodeCreateUtil.getQRCode(id, path));

        Font font = new Font("STSONG", Font.BOLD, 30);

        //创建合成器（指定背景图和输出格式，整个图片的宽高和相关计算依赖于背景图，所以背景图的大小是个基准）
        ImageCombiner combiner = new ImageCombiner(bgImageUrl, 1000, 800, ZoomMode.Height, OutputFormat.PNG);  //v1.1.4之后可以指定背景图新宽高了（不指定则默认用图片原宽高）

        //针对背景和整图的设置
        combiner.setQuality(0.1f);           //设置图片保存质量（0.0~1.0，Java9以下仅jpg格式有效）

        int y = 10;

        int x = 10;

        //内容（设置文本自动换行，需要指定最大宽度（超出则换行）、最大行数（超出则丢弃）、行高）
        combiner.addTextElement(modelNuKey, font, x, y);                      //字间距
        combiner.addTextElement(modelNuValue, font, 100, y);

        //内容（设置文本自动换行，需要指定最大宽度（超出则换行）、最大行数（超出则丢弃）、行高）
        y = y + 50;
        combiner.addTextElement(articleNoKey, font, x, y);                      //字间距
        combiner.addTextElement(articleNoValue, font, 100, y);                      //字间距//字间距

        //内容（设置文本自动换行，需要指定最大宽度（超出则换行）、最大行数（超出则丢弃）、行高）
        y = y + 50;
        combiner.addTextElement(measuresKey, font, x, y);                      //字间距
        combiner.addTextElement(measuresValue, font, 100, y);


        //内容（设置文本自动换行，需要指定最大宽度（超出则换行）、最大行数（超出则丢弃）、行高）
        y = y + 50;
        combiner.addTextElement(colorKey, font, x, y);                      //字间距
        combiner.addTextElement(colorValue, font, 100, y);


        //内容（设置文本自动换行，需要指定最大宽度（超出则换行）、最大行数（超出则丢弃）、行高）
        y = y + 50;
        combiner.addTextElement(timesKey, font, x, y);                      //字间距
        combiner.addTextElement(timesValue, font, 100, y);


        //内容（设置文本自动换行，需要指定最大宽度（超出则换行）、最大行数（超出则丢弃）、行高）
        y = y + 50;
        combiner.addTextElement(numberKey, font, x, y);                      //字间距
        combiner.addTextElement(numberValue, font, 100, y);


        //内容（设置文本自动换行，需要指定最大宽度（超出则换行）、最大行数（超出则丢弃）、行高）
        y = y + 50;
        combiner.addTextElement(nextKey, font, x, y);                      //字间距
        combiner.addTextElement(nextValue, font, 100, y);

        //内容（设置文本自动换行，需要指定最大宽度（超出则换行）、最大行数（超出则丢弃）、行高）
        y = y + 50;
        combiner.addTextElement(partUseKey, font, x, y);                      //字间距
        combiner.addTextElement(partUseValue, font, 100, y);


        //内容（设置文本自动换行，需要指定最大宽度（超出则换行）、最大行数（超出则丢弃）、行高）
        y = y + 50;
        combiner.addTextElement(packageKey, font, x, y);                      //字间距
        combiner.addTextElement(packageValue, font, 100, y);

        //内容（设置文本自动换行，需要指定最大宽度（超出则换行）、最大行数（超出则丢弃）、行高）
        y = y + 50;
        combiner.addTextElement(numKey, font, x, y);                      //字间距
        combiner.addTextElement(numValue, font, 100, y);

        //内容（设置文本自动换行，需要指定最大宽度（超出则换行）、最大行数（超出则丢弃）、行高）
        y = y + 50;
        combiner.addTextElement(codeKey, font, x, y);                      //字间距
        combiner.addTextElement(codeValue, font, 100, y);

        //二维码（强制按指定宽度、高度缩放）
        y = y + 50;
        combiner.addImageElement(qrCodeUrl, 35, 550, 250, 250, ZoomMode.WidthHeight);

        //执行图片合并
        combiner.combine();
        long nano = System.nanoTime();

        String uuid =String.valueOf(nano);

        String fileName = instructFormPrintGetVo.getBedNumber()+"-"+instructFormPrintGetVo.getPackageNumber()+"-"+uuid+".png";

        String psv = ph + fileName;
        log.info("start threadName:{},new file:{}",Thread.currentThread().getName(), psv);
        //也可以保存到本地
        combiner.save(psv);
        log.info("end threadName:{},new file:{}",Thread.currentThread().getName(), psv);
    }
}
