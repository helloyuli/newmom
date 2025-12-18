package com.cnatii.mom.common.excel.utils;

import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.io.resource.ClassPathResource;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.support.ExcelTypeEnum;
import com.alibaba.excel.write.builder.ExcelWriterSheetBuilder;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.alibaba.excel.write.metadata.fill.FillConfig;
import com.alibaba.excel.write.metadata.fill.FillWrapper;
import com.alibaba.excel.write.style.column.LongestMatchColumnWidthStyleStrategy;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.core.utils.file.FileUtils;
import com.cnatii.mom.common.excel.convert.ExcelBigNumberConvert;
import com.cnatii.mom.common.excel.core.CellMergeStrategy;
import com.cnatii.mom.common.excel.core.DefaultExcelListener;
import com.cnatii.mom.common.excel.core.ExcelListener;
import com.cnatii.mom.common.excel.core.ExcelResult;
import com.cnatii.mom.common.oss.utils.ImageUtils;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.*;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.core.io.support.ResourcePatternResolver;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.*;
import java.net.URL;
import java.nio.file.Files;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * Excel相关处理
 *
 * @author Lion Li
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@Slf4j
public class ExcelUtil {
    public static <E> List<E> getImportExcelList(MultipartFile file, Class<E> pojoClass) {
        InputStream fileStream;
        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new CheckedException("文件损坏，无法导入");
        }
        ImportParams params = new ImportParams();
        List<E> importList = null;
        try {
            importList = ExcelImportUtil.importExcel(fileStream, pojoClass, params);
        } catch (Exception e) {
            log.error("Excel导入失败：{}", e.getMessage());
        }
        return importList;
    }

    /**
     * 同步导入(适用于小数据量)
     *
     * @param is 输入流
     * @return 转换后集合
     */
    public static <T> List<T> importExcel(InputStream is, Class<T> clazz) {
        return EasyExcel.read(is).head(clazz).autoCloseStream(false).sheet().doReadSync();
    }


    /**
     * 使用校验监听器 异步导入 同步返回
     *
     * @param is         输入流
     * @param clazz      对象类型
     * @param isValidate 是否 Validator 检验 默认为是
     * @return 转换后集合
     */
    public static <T> ExcelResult<T> importExcel(InputStream is, Class<T> clazz, boolean isValidate) {
        DefaultExcelListener<T> listener = new DefaultExcelListener<>(isValidate);
        EasyExcel.read(is, clazz, listener).sheet().doRead();
        return listener.getExcelResult();
    }

    /**
     * 使用自定义监听器 异步导入 自定义返回
     *
     * @param is       输入流
     * @param clazz    对象类型
     * @param listener 自定义监听器
     * @return 转换后集合
     */
    public static <T> ExcelResult<T> importExcel(InputStream is, Class<T> clazz, ExcelListener<T> listener) {
        EasyExcel.read(is, clazz, listener).sheet().doRead();
        return listener.getExcelResult();
    }

    /**
     * 导出excel
     *
     * @param list      导出数据集合
     * @param sheetName 工作表的名称
     * @param clazz     实体类
     * @param response  响应体
     */
    public static <T> void exportExcel(List<T> list, String sheetName, Class<T> clazz, HttpServletResponse response) {
        if (CollUtil.isEmpty(list)) {
            throw new CheckedException("无数据，无法导出excel");
        }
        try {
            resetResponse(sheetName, response);
            ServletOutputStream os = response.getOutputStream();
            exportExcel(list, sheetName, clazz, false, os);
        } catch (IOException e) {
            throw new ServiceException("导出Excel异常");
        }
    }

    /**
     * 导出excel
     *
     * @param list      导出数据集合
     * @param sheetName 工作表的名称
     * @param clazz     实体类
     * @param merge     是否合并单元格
     * @param response  响应体
     */
    public static <T> void exportExcel(List<T> list, String sheetName, Class<T> clazz, boolean merge, HttpServletResponse response) {
        try {
            resetResponse(sheetName, response);
            ServletOutputStream os = response.getOutputStream();
            exportExcel(list, sheetName, clazz, merge, os);
        } catch (IOException e) {
            throw new ServiceException("导出Excel异常");
        }
    }

    /**
     * 导出excel
     *
     * @param list      导出数据集合
     * @param sheetName 工作表的名称
     * @param clazz     实体类
     * @param os        输出流
     */
    public static <T> void exportExcel(List<T> list, String sheetName, Class<T> clazz, OutputStream os) {
        exportExcel(list, sheetName, clazz, false, os);
    }

    public static <T> void dynamicHeadWrite(List<List<String>> head, List<T> list, String sheetName, HttpServletResponse response) {
        if (CollUtil.isEmpty(list)) {
            throw new CheckedException("无数据，无法导出excel");
        }
        try {
            resetResponse(sheetName, response);
            ServletOutputStream os = response.getOutputStream();
            ExcelWriterSheetBuilder builder = EasyExcel.write(os)
                    .head(head)
                    .autoCloseStream(false)
                    // 自动适配
                    .registerWriteHandler(new LongestMatchColumnWidthStyleStrategy())
                    // 大数值自动转换 防止失真
                    .registerConverter(new ExcelBigNumberConvert())
                    .sheet(sheetName);
            // 当然这里数据也可以用 List<List<String>> 去传入
            builder.doWrite(list);
        } catch (IOException e) {
            throw new ServiceException("导出Excel异常");
        }
    }

    /**
     * 导出excel
     *
     * @param list      导出数据集合
     * @param sheetName 工作表的名称
     * @param clazz     实体类
     * @param merge     是否合并单元格
     * @param os        输出流
     */
    public static <T> void exportExcel(List<T> list, String sheetName, Class<T> clazz, boolean merge, OutputStream os) {
        ExcelWriterSheetBuilder builder = EasyExcel.write(os, clazz)
                .autoCloseStream(false)
                // 自动适配
                .registerWriteHandler(new LongestMatchColumnWidthStyleStrategy())
                // 大数值自动转换 防止失真
                .registerConverter(new ExcelBigNumberConvert())
                .sheet(sheetName);
        if (merge) {
            // 合并处理器
            builder.registerWriteHandler(new CellMergeStrategy(list, true));
        }
        builder.doWrite(list);
    }

    /**
     * 单表多数据模板导出 模板格式为 {.属性}
     *
     * @param filename     文件名
     * @param templatePath 模板路径 resource 目录下的路径包括模板文件名
     *                     例如: excel/temp.xlsx
     *                     重点: 模板文件必须放置到启动类对应的 resource 目录下
     * @param data         模板需要的数据
     * @param response     响应体
     */
    public static void exportTemplate(List<Object> data, String filename, String templatePath, HttpServletResponse response) {
        try {
            resetResponse(filename, response);
            ServletOutputStream os = response.getOutputStream();
            exportTemplate(data, templatePath, os);
        } catch (IOException e) {
            throw new ServiceException("导出Excel异常");
        }
    }

    /**
     * 单表多数据模板导出 模板格式为 {.属性}
     *
     * @param templatePath 模板路径 resource 目录下的路径包括模板文件名
     *                     例如: excel/temp.xlsx
     *                     重点: 模板文件必须放置到启动类对应的 resource 目录下
     * @param data         模板需要的数据
     * @param os           输出流
     */
    public static void exportTemplate(List<Object> data, String templatePath, OutputStream os) {
        ClassPathResource templateResource = new ClassPathResource(templatePath);
        ExcelWriter excelWriter = EasyExcel.write(os)
                .withTemplate(templateResource.getStream())
                .autoCloseStream(false)
                // 大数值自动转换 防止失真
                .registerConverter(new ExcelBigNumberConvert())
                .build();
        WriteSheet writeSheet = EasyExcel.writerSheet().build();
        if (CollUtil.isEmpty(data)) {
            throw new IllegalArgumentException("数据为空");
        }
        // 单表多数据导出 模板格式为 {.属性}
        for (Object d : data) {
            excelWriter.fill(d, writeSheet);
        }
        excelWriter.finish();
    }

    /**
     * 多表多数据模板导出 模板格式为 {key.属性}
     *
     * @param filename     文件名
     * @param templatePath 模板路径 resource 目录下的路径包括模板文件名
     *                     例如: excel/temp.xlsx
     *                     重点: 模板文件必须放置到启动类对应的 resource 目录下
     * @param data         模板需要的数据
     * @param response     响应体
     */
    public static void exportTemplateMultiList(Map<String, Object> data, String filename, String templatePath, HttpServletResponse response) {
        try {
            resetResponse(filename, response);
            ServletOutputStream os = response.getOutputStream();
            exportTemplateMultiList(data, templatePath, os);
        } catch (IOException e) {
            throw new ServiceException("导出Excel异常");
        }
    }

    /**
     * 多表多数据模板导出 模板格式为 {key.属性}
     *
     * @param templatePath 模板路径 resource 目录下的路径包括模板文件名
     *                     例如: excel/temp.xlsx
     *                     重点: 模板文件必须放置到启动类对应的 resource 目录下
     * @param data         模板需要的数据
     * @param os           输出流
     */
    public static void exportTemplateMultiList(Map<String, Object> data, String templatePath, OutputStream os) {
        ClassPathResource templateResource = new ClassPathResource(templatePath);
        ExcelWriter excelWriter = EasyExcel.write(os)
                .withTemplate(templateResource.getStream())
                .autoCloseStream(false)
                // 大数值自动转换 防止失真
                .registerConverter(new ExcelBigNumberConvert())
                .build();
        WriteSheet writeSheet = EasyExcel.writerSheet().build();
        if (CollUtil.isEmpty(data)) {
            throw new IllegalArgumentException("数据为空");
        }
        for (Map.Entry<String, Object> map : data.entrySet()) {
            // 设置列表后续还有数据
            FillConfig fillConfig = FillConfig.builder().forceNewRow(Boolean.TRUE).build();
            if (map.getValue() instanceof Collection) {
                // 多表导出必须使用 FillWrapper
                excelWriter.fill(new FillWrapper(map.getKey(), (Collection<?>) map.getValue()), fillConfig, writeSheet);
            } else {
                excelWriter.fill(map.getValue(), writeSheet);
            }
        }
        excelWriter.finish();
    }

    /**
     * 重置响应体
     */
    private static void resetResponse(String sheetName, HttpServletResponse response) throws UnsupportedEncodingException {
        String filename = encodingFilename(sheetName);
        FileUtils.setAttachmentResponseHeader(response, filename);
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=UTF-8");
    }

    /**
     * 解析导出值 0=男,1=女,2=未知
     *
     * @param propertyValue 参数值
     * @param converterExp  翻译注解
     * @param separator     分隔符
     * @return 解析后值
     */
    public static String convertByExp(String propertyValue, String converterExp, String separator) {
        StringBuilder propertyString = new StringBuilder();
        String[] convertSource = converterExp.split(CommonStringUtils.SEPARATOR);
        for (String item : convertSource) {
            String[] itemArray = item.split("=");
            if (CommonStringUtils.containsAny(propertyValue, separator)) {
                for (String value : propertyValue.split(separator)) {
                    if (itemArray[0].equals(value)) {
                        propertyString.append(itemArray[1]).append(separator);
                        break;
                    }
                }
            } else {
                if (itemArray[0].equals(propertyValue)) {
                    return itemArray[1];
                }
            }
        }
        return CommonStringUtils.stripEnd(propertyString.toString(), separator);
    }

    /**
     * 反向解析值 男=0,女=1,未知=2
     *
     * @param propertyValue 参数值
     * @param converterExp  翻译注解
     * @param separator     分隔符
     * @return 解析后值
     */
    public static String reverseByExp(String propertyValue, String converterExp, String separator) {
        StringBuilder propertyString = new StringBuilder();
        String[] convertSource = converterExp.split(CommonStringUtils.SEPARATOR);
        for (String item : convertSource) {
            String[] itemArray = item.split("=");
            if (CommonStringUtils.containsAny(propertyValue, separator)) {
                for (String value : propertyValue.split(separator)) {
                    if (itemArray[1].equals(value)) {
                        propertyString.append(itemArray[0]).append(separator);
                        break;
                    }
                }
            } else {
                if (itemArray[1].equals(propertyValue)) {
                    return itemArray[0];
                }
            }
        }
        return CommonStringUtils.stripEnd(propertyString.toString(), separator);
    }

    /**
     * 编码文件名
     */
    public static String encodingFilename(String filename) {
        return filename + ".xls";
    }


    /**
     * 导出excel
     *
     * @param response controller方法入参response
     * @param fileName 导出文件名称
     * @param filePath excel模板路径
     * @param map      数据map
     * @param list     数据集合list
     * @throws IOException
     */
    public static void templateExcelExport(HttpServletResponse response, String fileName, String filePath, Map<String, Object> map, List<?> list) throws IOException {
        //1.response设置
        response.setContentType("application/vnd.ms-excel");
        response.setCharacterEncoding("utf-8");
        // 这里URLEncoder.encode可以防止中文乱码
        response.setHeader("Content-disposition", "attachment; filename=" + java.net.URLEncoder.encode(fileName, "UTF-8"));

        //2.获取文件下载输出流
        ServletOutputStream out = response.getOutputStream();
        BufferedOutputStream bos = new BufferedOutputStream(out);

        //3.获取模板文件输出流
        ResourcePatternResolver resolver = new PathMatchingResourcePatternResolver();
        Resource[] resources = resolver.getResources(filePath);
        Resource resource = resources[0];
        boolean exists = resource.exists();
        System.out.println(exists);
        //获得文件流，因为在jar文件中，不能直接通过文件资源路径拿到文件，但是可以在jar包中拿到文件流
        InputStream is = resource.getInputStream();

        //4.读取Excel
        ExcelWriter excelWriter = EasyExcel.write(bos).withTemplate(is).excelType(ExcelTypeEnum.XLSX).build();
        WriteSheet writeSheet = EasyExcel.writerSheet().build();

        //5.填充数据
        FillConfig fillConfig = FillConfig.builder().forceNewRow(Boolean.TRUE).build();
        //填充 list 数据
        excelWriter.fill(list, fillConfig, writeSheet);
        // 填充 map 数据
        excelWriter.fill(map, writeSheet);
        // 写入图片
//        writerImage(map, excelWriter,out);
        // 保存 Excel 文件  自定义本地 测试使用
//        String fileNamea = "C:\\Users\\R9000P\\Desktop\\测试22.xls";
//        FileOutputStream fileOut = new FileOutputStream(fileNamea);
//        workbook.write(fileOut);

        excelWriter.finish();
        bos.flush();

        //6.关闭流
        if (is != null) {
            try {
                is.close();
            } catch (IOException e) {
                log.error("导出excel异常：" + e.getMessage());
            }
        }

    }

    /**
     * 写入网络图片到excel
     *
     * @param map         地图
     * @param excelWriter excel作家
     * @author lifuhao
     * @date 2025/01/16 18:58:41
     */
    private static void writerImage(Map<String, Object> map, ExcelWriter excelWriter,OutputStream out) {
        // 获取工作簿和工作表对象
        Workbook workbook = excelWriter.writeContext().writeWorkbookHolder().getWorkbook();
        Sheet sheet = workbook.getSheetAt(0);
        try {
            // 遍历 map 数据
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if (entry.getValue() instanceof String && ((String) entry.getValue()).endsWith(".jpg")) {
                    // 对于值为图片文件路径的项，添加图片
                    String imagePath = (String) entry.getValue();
                    try{
                        byte[] imageBytes = ImageUtils.getImage(imagePath);
                        // 将图片添加到工作簿中
                        int pictureIdx = workbook.addPicture(imageBytes, Workbook.PICTURE_TYPE_JPEG);
                        // 创建一个绘图对象
                        CreationHelper helper = workbook.getCreationHelper();
                        Drawing<?> drawing = sheet.createDrawingPatriarch();
                        // 创建一个锚点，确定图片的位置 在6列5行插入
                        ClientAnchor anchor = helper.createClientAnchor();
                        anchor.setCol1(6);
                        anchor.setRow1(5);
                        // 创建图片对象
                        Picture picture = drawing.createPicture(anchor, pictureIdx);
                        // 按比例缩放图片，缩小到原来的 20%
                        double scaleFactor = 0.2;
                        picture.resize(scaleFactor);
                    } catch (Exception e) {
                        log.error("图片添加异常：{}", e.getMessage());
                    }
                }
            }
            workbook.write(out);
            workbook.close();
        } catch (Exception e) {

        }

    }

    /**
     * 在指定单元格插入图片，支持居中显示和指定尺寸
     *
     * @param workbook 工作簿
     * @param sheet 工作表
     * @param imageUrl 图片URL
     * @param rowIndex 行索引（从0开始）
     * @param cellIndex 列索引（从0开始）
     */
    public static void insertImageToCell(XSSFWorkbook workbook, XSSFSheet sheet, String imageUrl,
                                         int rowIndex, int cellIndex, List<Integer> colWidthList) {
        try {
            byte[] imageBytes = getImageBytesFromUrl(imageUrl);
            if (imageBytes == null || imageBytes.length == 0) {
                return;
            }

            // 创建绘图对象
            XSSFDrawing drawing = sheet.createDrawingPatriarch();

            // 创建客户端锚点
            XSSFClientAnchor anchor = new XSSFClientAnchor();
            anchor.setAnchorType(ClientAnchor.AnchorType.MOVE_AND_RESIZE);

            // 设置锚点位置，覆盖合并区域
            if (CollUtil.isNotEmpty(colWidthList)) {
                Integer colWidth = colWidthList.get(0);
                Integer rowHeight = colWidthList.get(1);
                anchor.setCol1(cellIndex);
                anchor.setRow1(rowIndex);
                anchor.setCol2(cellIndex + colWidth);
                anchor.setRow2(rowIndex + rowHeight);

                // 获取图片尺寸并计算居中偏移量
                BufferedImage srcImg = ImageIO.read(new ByteArrayInputStream(imageBytes));
                if (srcImg != null) {
                    int imgWidth = srcImg.getWidth();
                    int imgHeight = srcImg.getHeight();

                    // 计算单元格宽度和高度（以像素为单位）
                    double cellWidth = getCellWidth(sheet, cellIndex, colWidth);
                    double cellHeight = getCellHeight(sheet, rowIndex, rowHeight);

                    // 计算居中偏移量（EMUs单位）
                    double dx1 = (cellWidth - imgWidth) * 50;
                    // 计算垂直偏移量，向下移动50个像素
                    double dy1 = (cellHeight - imgHeight) / 2 + 50 * 12700;

                    anchor.setDx1((int)dx1);
                    anchor.setDy1((int)dy1);
                }
            }


            // 自动检测图片类型
            String lowerCaseUrl = imageUrl.toLowerCase();
            int pictureType = Workbook.PICTURE_TYPE_PNG;
            if (lowerCaseUrl.endsWith(".jpg") || lowerCaseUrl.endsWith(".jpeg")
                    || lowerCaseUrl.endsWith(".gif")) {
                pictureType = Workbook.PICTURE_TYPE_JPEG;
            }

            // 添加图片到工作簿
            int pictureIdx = workbook.addPicture(imageBytes, pictureType);
            XSSFPicture picture = drawing.createPicture(anchor, pictureIdx);

            // 调整图片大小以适应单元格
//            picture.resize(0.8, 0.8);

        } catch (Exception e) {
            log.error("插入图片失败: " + e.getMessage(), e);
        }
    }

    /**
     * 从URL获取图片字节数据
     *
     * @param imageUrl 图片URL
     * @return 图片字节数据
     */
    private static byte[] getImageBytesFromUrl(String imageUrl) {
        try {
            // 这里需要根据实际的图片存储方式实现
            // 如果是本地文件路径
            if (imageUrl.startsWith("file:")) {
                File imageFile = new File(imageUrl.substring(5));
                return Files.readAllBytes(imageFile.toPath());
            }
            // 如果是网络URL
            else if (imageUrl.startsWith("http")) {
                URL url = new URL(imageUrl);
                try (InputStream in = url.openStream()) {
                    return in.readAllBytes();
                }
            }
        } catch (Exception e) {
            log.error("获取图片数据失败: " + e.getMessage(), e);
        }
        return new byte[0];
    }

    /**
     * 获取单元格宽度（像素）
     */
    private static double getCellWidth(XSSFSheet sheet, int colIndex, int colWidth) {
        // 获取列宽（单位：字符宽度）
        double columnWidth = sheet.getColumnWidth(colIndex);
        // 转换为像素（大约1字符宽度=7像素）
        return columnWidth * 7 * colWidth;
    }

    /**
     * 获取单元格高度（像素）
     */
    private static double getCellHeight(XSSFSheet sheet, int rowIndex, int rowHeight) {
        // 获取行高（单位：点）
        double rowHeightPoints = sheet.getRow(rowIndex).getHeightInPoints();
        // 转换为像素（1点≈0.3527像素）
        return rowHeightPoints * 0.3527 * rowHeight;
    }
}
