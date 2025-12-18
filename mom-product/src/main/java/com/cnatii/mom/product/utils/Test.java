package com.cnatii.mom.product.utils;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.io.FileTypeUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.product.WorkTimeEnum;
import com.cnatii.mom.common.product.dto.view.CalendarSettingDeptViewDto;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.connection.convert.StringToRedisClientInfoConverter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.stream.ImageInputStream;
import java.awt.image.BufferedImage;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.*;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public class Test {


    public static void main(String[] args) throws Exception {
//        int dailyTargetQuantity = 500;
//        double v = computeTodayEfficiencyNumNew(dailyTargetQuantity, null, LocalDate.now());
//        BigDecimal sah = new BigDecimal(1.39);
//        BigDecimal efficiencyNewTwo = getEfficiencyNewTwo(LocalDate.now(), sah, 76, 45, null);
//        System.out.println(efficiencyNewTwo);
//        System.out.println(v);
        String images = "http://172.20.244.231/fs/service/default/ufiles/83199a26-174f-4e34-aa0c-350348ed4b19?params=5kAfnVCAQUpbIhXC0ixVt-QbftYNZe3bP6ipJfIOzerCbYkKa8VXt2S4AUmOhHBz7ZNcu5JSE6bQ-8jYRw1Gt5L1s8Kc6a4IOuGTUAGlljBwES5pdNvFTRDrsKEShekiXLsgCJE3k91WGc266MBVn0G1wVO5F2Wr3KDnmaIW5RqegRr5GTuLeDMU5wbZt5Geq_O6F4e1aG5d06M2jnY8L5ND0KygLlFGRF05sPfgBlpJsYrEcMcqEA88XoEa3zVp";
        System.out.println("图片类型: " + getFileType(images));

    }

    public static String getFileType(String file) {
        BufferedInputStream bis = null;
        HttpURLConnection urlconnection = null;
        URL url = null;
        try {
            url = new URL(file);
            urlconnection = (HttpURLConnection) url.openConnection();
            urlconnection.connect();
            bis = new BufferedInputStream(urlconnection.getInputStream());
            return HttpURLConnection.guessContentTypeFromStream(bis);
        } catch (IOException e) {

        }
        return null;
    }





    public static String getImageTypeFromHeaders(String imageUrl) {
        try {
            URL url = new URL(imageUrl);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("HEAD"); // 只获取头部信息
            connection.connect();

            String contentType = connection.getContentType();
            connection.disconnect();

            if (contentType != null) {
                // contentType可能是"image/png"、"image/jpeg"等
                if (contentType.contains("image/png")) {
                    return "png";
                } else if (contentType.contains("image/jpeg")) {
                    return "jpg";
                } else if (contentType.contains("image/gif")) {
                    return "gif";
                } else if (contentType.contains("image/bmp")) {
                    return "bmp";
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static String getImageTypeFromFileHeader(String imageUrl) {
        try {
            URL url = new URL(imageUrl);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setConnectTimeout(5000);
            connection.setReadTimeout(5000);

            // 只读取前几个字节来判断文件类型
            connection.setRequestProperty("Range", "bytes=0-10");

            InputStream inputStream = connection.getInputStream();
            byte[] header = new byte[10];
            int bytesRead = inputStream.read(header);
            inputStream.close();
            connection.disconnect();

            if (bytesRead >= 10) {
                // PNG文件头: 89 50 4E 47 0D 0A 1A 0A
                if (header[0] == (byte) 0x89 && header[1] == 0x50 &&
                        header[2] == 0x4E && header[3] == 0x47) {
                    return "png";
                }
                // JPEG文件头: FF D8 FF
                else if (header[0] == (byte) 0xFF && header[1] == (byte) 0xD8 &&
                        header[2] == (byte) 0xFF) {
                    return "jpg";
                }
                // GIF文件头: 47 49 46 38
                else if (header[0] == 0x47 && header[1] == 0x49 &&
                        header[2] == 0x46 && header[3] == 0x38) {
                    return "gif";
                }
                // BMP文件头: 42 4D
                else if (header[0] == 0x42 && header[1] == 0x4D) {
                    return "bmp";
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * 计算效率 (新)
     *
     * @param day                 当天时间
     * @param SAH                 sah值
     * @param realityYield        产量
     * @param efficiencyPeopleNum 上班人数
     * @param calendarSettingDept 日历设置部门 上班时间
     * @return {@link BigDecimal }
     * @author lifuhao
     * @date 2024/11/06 15:17:49
     * 具体规则如当前时间为15:27分时产量为531件，人数30，SAH0.6时。出勤时间=（15:27-8:00）-1小时30分（中午休息时间）=7小时27分-1小时30分=5小时57分=5.95H
     * 效率=（531*0.6）/（30*5.95）=1.79=179%
     */
    private static BigDecimal getEfficiencyNewTwo(LocalDate day, BigDecimal SAH, Integer realityYield, Integer efficiencyPeopleNum, CalendarSettingDeptViewDto calendarSettingDept) {

        // 默认一天工作时间
        LocalTime startTime = LocalTime.of(8, 0);
        LocalTime endTime = LocalTime.of(21, 10);

//        if (!Objects.isNull(calendarSettingDept)) {
//            startTime = calendarSettingDept.getWorkStartTime();
//            endTime = calendarSettingDept.getWorkEndTime();
//        }
        int defaultWorkingMinutes = (int) ChronoUnit.MINUTES.between(startTime, endTime);

        if (defaultWorkingMinutes <= 0) {
            return BigDecimal.ZERO;
        }

        if (day.equals(LocalDate.now())) {
            // 判断当前时间与8点相差多少分钟，最后再判断是否12:00-13:30之后，是的话则扣减掉12:00-13：30分钟   判断是否在17:30-18:10之后，是的话则扣减掉12:00-13:30和17:30-18:10分钟
            // LocalTime.now()当前时间大于endTime 按照endTime计算
            int minutes = (int) ChronoUnit.MINUTES.between(startTime, LocalTime.now().isAfter(endTime) ? endTime : LocalTime.now());
            if (minutes <= 0) {
                return BigDecimal.ZERO;
            }
            if (minutes < 330) {
                defaultWorkingMinutes = minutes;
            }
            // 当时间在下午5:30分钟前，出勤时间=当前时间-8点-中午休息1.5H
            if (minutes >= 330) {
                defaultWorkingMinutes = minutes - 90;
            }
            // 当时间在晚上6:10分后，出勤时间=当前时间-8点-中午休息1.5h-晚上休息40分钟
            if (minutes >= 610) {
                defaultWorkingMinutes = minutes - 90 - 40;
            }
        } else {
            // 扣减掉12:00-13:30，以及17:30-18:10的时间
            defaultWorkingMinutes = defaultWorkingMinutes - 130;
        }
        // 换算成小时
        BigDecimal workingHour = NumberUtil.div(new BigDecimal(defaultWorkingMinutes), new BigDecimal(60), 2);

        // 产量*sah
        BigDecimal total = NumberUtil.mul(realityYield, SAH);
        // 出勤人数*出勤时间
        BigDecimal peopleWorkMinTotal = NumberUtil.mul(efficiencyPeopleNum, workingHour);

        // 返回效率  效率=（产量*SAH）/（出勤人数*出勤时间）
        return peopleWorkMinTotal.compareTo(BigDecimal.ZERO) == 0 ? BigDecimal.ZERO : NumberUtil.mul(NumberUtil.div(total, peopleWorkMinTotal, 2), 100);
    }


    /**
     * 7:30-21:30 10个小数(今日目标数量/【工作时间(h)*60】累计分钟产量和) (新版)
     *
     * @return
     */
    private static double computeTodayEfficiencyNumNew(Integer dailyTargetQuantity, CalendarSettingDeptViewDto calendarSettingDeptViewDto, LocalDate date) {

        // 默认工作时间
        LocalTime startTime = LocalTime.of(8, 0);
        LocalTime endTime = LocalTime.of(21, 10);
//        LocalTime endTime = LocalTime.of(17, 30);
        Integer workTime = 11;

//        if (!Objects.isNull(calendarSettingDeptViewDto)) {
//            startTime = calendarSettingDeptViewDto.getWorkStartTime();
//            endTime = calendarSettingDeptViewDto.getWorkEndTime();
//            workTime = calendarSettingDeptViewDto.getWorkTime();
//        }

        // 1.计算分钟目标数据 减去休息时间130分钟
        long minutesDifferenceTarget = workTime * 60;

        // 2.计算当前分钟数
        if (date.equals(LocalDate.now())) {
            // 当天当前时间超过维护时间，则返回当日目标数即可
            if (LocalTime.now().isAfter(endTime)) {
                return dailyTargetQuantity;
            }
            // 判断当前时间与8点相差多少分钟，最后再判断是否12:00-13:30之后，是的话则扣减掉12:00-13：30分钟   判断是否在17:30-18:10之后，是的话则扣减掉12:00-13:30和17:30-18:10分钟
            long minutes = ChronoUnit.MINUTES.between(startTime, LocalTime.now().isAfter(endTime) ? endTime : LocalTime.now());
            if (minutes <= 0) {
                return 0;
            }
            if (minutes >= 330 && minutes < 610) {
                minutes -= 90; // 减去午休时间 1.5小时
            }
            if (minutes >= 610) {
                minutes -= 130; // 减去晚上休息时间
            }

            // 目标每分钟数
            double minutesPlannedNum = new BigDecimal(Double.toString(dailyTargetQuantity))
                    .divide(new BigDecimal(Double.toString(minutesDifferenceTarget)),
                            2, RoundingMode.HALF_UP).doubleValue();

            // 返回今日分钟目标数
            return minutesPlannedNum * minutes;
        } else {
            return dailyTargetQuantity;
        }
    }


    /**
     * 根据中文字符串生成8位唯一英文code
     * @param chineseStr 中文字符串
     * @return 8位唯一code
     */
    public static String generateUniqueCode(String chineseStr) {
        // 计算字符串的哈希值
        int hash = chineseStr.hashCode();
        // 取绝对值并转换为正数
        long absHash = Math.abs((long) hash);
        // 通过雪花算法获取唯一ID作为补充
        long snowflakeId = IdUtil.getSnowflakeNextId();
        // 组合哈希值和雪花ID
        long combined = absHash ^ snowflakeId;
        // 转换为8位字符串
        String code = String.format("%08d", Math.abs(combined) % 100000000);
        return code.length() > 8 ? code.substring(0, 8) : code;
    }

    public static ObjectNode parseUrlToObjectNode(String urlStr) throws IOException {
        URL url = new URL(urlStr);
        try (InputStream inputStream = url.openStream()) {
            ObjectMapper objectMapper = new ObjectMapper();
            return objectMapper.readValue(inputStream, ObjectNode.class);
        }
    }



    /**
     * 解析URL文件内容并转换为ObjectNode
     * @param fileUrl 文件URL地址
     * @return ObjectNode对象
     * @throws IOException
     */
    private static ObjectNode parseFileUrlToObjectNode(String fileUrl) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        try {
            // 使用RestTemplate获取远程文件内容
            RestTemplate restTemplate = new RestTemplate(); // 手动创建实例
            ResponseEntity<String> response = restTemplate.getForEntity(fileUrl, String.class);





            if (response.getStatusCode() == HttpStatus.OK) {
                String content = response.getBody();


                // 2. 添加JSON格式验证
                try {
                    JsonNode node = mapper.readTree(content);
                    if (node instanceof ObjectNode) {
                        ObjectNode objectNode = (ObjectNode) node;
                        // 处理ObjectNode
                        return objectNode;
                    }
                } catch (JsonProcessingException e) {
                    System.err.println("Invalid JSON format: " + e.getMessage());
                }


                // 转换为ObjectNode
                return mapper.readValue(content, ObjectNode.class);
            } else {
                throw new IOException("Failed to retrieve file from URL: " + fileUrl);
            }
        } catch (Exception e) {
            throw new IOException("Failed to parse URL content to ObjectNode", e);
        }
    }
}
