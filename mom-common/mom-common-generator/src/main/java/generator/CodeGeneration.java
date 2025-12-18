package generator;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baomidou.mybatisplus.generator.AutoGenerator;
import com.baomidou.mybatisplus.generator.config.*;
import com.baomidou.mybatisplus.generator.config.builder.CustomFile;
import com.baomidou.mybatisplus.generator.config.converts.MySqlTypeConvert;
import com.baomidou.mybatisplus.generator.config.querys.MySqlQuery;
import com.baomidou.mybatisplus.generator.config.rules.DateType;
import com.baomidou.mybatisplus.generator.config.rules.NamingStrategy;
import com.baomidou.mybatisplus.generator.keywords.MySqlKeyWordsHandler;

import java.util.*;

/**
 * 代码生成器
 *
 * @author WangY
 * @date 2023/08/29
 */
public class CodeGeneration {
    public static void main(String[] args) {
        /********************************代码生成配置Start**********************************/
        // 项目开发负责人
        String author = "hcy";

        // 项目模块名程
        String module = "product";

        // 需要生成的表(支持"同库"多表批量生成,中间以","逗号分割)
        List<String> stringList = Arrays.asList("pdm_seaming_report_user_summary","pdm_seaming_report_user_summary_hours_wages");

        // 数据库连接URL
        String dataURL = System.getProperty("db.url", "localhost:3306/dbname");

        // 数据库连接账户
        String dataUser = System.getProperty("db.user", "username");

        // 数据库连接密码
        String dataPwd = "zfkc@2023";

        // 代码生成本地路径
        String projectPath = System.getProperty("user.dir") + "\\mom-generation";

//        String projectPath = System.getProperty("user.dir") + "\\mom-pdm";
        /********************************代码生成配置End************************************/

        for (String table : stringList) {
            // 是否生成VO/DTO相关; 默认不生成；因为tables 如果有多个，最后一个table文件会包含前几个table的文件(只是含文件名)；工具bug
            // 如果要vo、dto这些，建议表 tables 设置成1个，分开跑
            boolean generateVo = true;

            //生成代码
            extracted(table, module, author, generateVo, dataURL, dataUser, dataPwd, projectPath);
        }

    }


    /**
     * 代码生成映射逻辑
     *
     * @param table       表名
     * @param module      项目名
     * @param author      负责人
     * @param generateVo  是否生成VO/DTO相关,默认不生成
     * @param dataURL     数据库连接URL
     * @param dataUser    数据库连接账户
     * @param dataPwd     数据库连接密码
     * @param projectPath 代码生成本地路径
     */
    private static void extracted(String table, String module, String author, boolean generateVo, String dataURL,
                                  String dataUser, String dataPwd, String projectPath) {
        //设置数据源
        DataSourceConfig dataSourceConfig = new DataSourceConfig.Builder("jdbc:mysql://" + dataURL + "?useSSL=false",
                dataUser, dataPwd)
                .dbQuery(new MySqlQuery())
                .typeConvert(new MySqlTypeConvert())
                .keyWordsHandler(new MySqlKeyWordsHandler())
                .build();

        // 配置策略
        // 1、全局配置
        GlobalConfig gc = new GlobalConfig.Builder()
                .fileOverride()
                .outputDir(projectPath + "/src/main/java")
                .author(author)
                .enableSwagger()
//                .dateType(DateType.SQL_PACK)
                .dateType(DateType.TIME_PACK)
                .commentDate("yyyy-MM-dd")
                .build();

        //3、包的配置
        PackageConfig pc = new PackageConfig.Builder()
                .parent("com.cnatii.mom")
                .moduleName(module)
                .entity("entity")
                .service("biz")
                .serviceImpl("biz.impl")
                .mapper("dao")
                .xml("mapping")
                .controller("controller")
                .pathInfo(Collections.singletonMap(OutputFile.xml, projectPath + "/src/main/resources/mapping"))
                .build();

        //额外包配置
        Map<String, String> map = new HashMap<>();
        List<CustomFile> customFileList = new ArrayList<>();
        customFileList.add(new CustomFile.Builder().fileName("ViewDto.java").templatePath("/templates/viewDto.java.vm").packageName("/dto/view").build());
        customFileList.add(new CustomFile.Builder().fileName("AddDto.java").templatePath("/templates/addDto.java.vm").packageName("/dto/add").build());
        customFileList.add(new CustomFile.Builder().fileName("ModifyDto.java").templatePath("/templates/modifyDto.java.vm").packageName("/dto/modify").build());
        customFileList.add(new CustomFile.Builder().fileName("QueryDto.java").templatePath("/templates/queryDto.java.vm").packageName("/dto/query").build());

        customFileList.add(new CustomFile.Builder().fileName("Service.java").templatePath("/templates/service.java.vm").packageName("/service").build());
        customFileList.add(new CustomFile.Builder().fileName("ServiceImpl.java").templatePath("/templates/serviceImpl.java.vm").packageName("/service/impl").build());

        customFileList.add(new CustomFile.Builder().fileName("Client.java").templatePath("/templates/client.java.vm").packageName("/client").build());
        customFileList.add(new CustomFile.Builder().fileName("ClientFallback.java").templatePath("/templates/fallback.java.vm").packageName("/client/fallback").build());

        customFileList.add(new CustomFile.Builder().fileName("Mapper.java").templatePath("/templates/mapstruct.java.vm").packageName("/mapper").build());

        customFileList.add(new CustomFile.Builder().fileName("PostVo.java").templatePath("/templates/postVo.java.vm").packageName("/vo/input").build());
        customFileList.add(new CustomFile.Builder().fileName("PutVo.java").templatePath("/templates/putVo.java.vm").packageName("/vo/input").build());
        customFileList.add(new CustomFile.Builder().fileName("GetVo.java").templatePath("/templates/getVo.java.vm").packageName("/vo/output").build());
        customFileList.add(new CustomFile.Builder().fileName("QueryVo.java").templatePath("/templates/queryVo.java.vm").packageName("/vo/query").build());

        Map<String, Object> customMap = new HashMap<>();
        customMap.put("clientValue", "${application." + module + ".name}");
        customMap.put("clientPath", "${application." + module + ".version}");
        customMap.put("module", module);
        //注入配置策略
        InjectionConfig ic = new InjectionConfig.Builder()
                .beforeOutputFile((tableInfo, objectMap) -> {
                    System.out.println("tableInfo: " + tableInfo.getEntityName() + " objectMap: " + objectMap.size());
                })
                .customMap(customMap)
                .customFile(customFileList)
                .build();


        //4、策略配置
        StrategyConfig strategy = new StrategyConfig.Builder()
                .addInclude(table)
                .enableCapitalMode()
                .enableSkipView()
                .disableSqlFilter()
                .addTablePrefix("my_", "system_", "data_", "crop_", "pdm_", "product_", "wms_", "hanger_", "report_", "account_")
                .entityBuilder()
//                .superClass("com.pdm.common.base.entity.BaseEntity")
                .enableChainModel()
                .enableLombok()
                .enableRemoveIsPrefix()
                .enableTableFieldAnnotation()
                .enableActiveRecord()
                .naming(NamingStrategy.underline_to_camel)
                .columnNaming(NamingStrategy.underline_to_camel)
//                .addSuperEntityColumns("id","create_time", "update_time","del_flag")
                .formatFileName("%s")
                .controllerBuilder()
//                .superClass("com.pdm.common.base.controller.BaseController")
                .enableHyphenStyle()
                .enableRestStyle()
                .formatFileName("%sController")
                .serviceBuilder()
                .superServiceClass(IService.class)
                .superServiceImplClass(ServiceImpl.class)
                .formatServiceFileName("%sBiz")
                .formatServiceImplFileName("%sBizImpl")
                .mapperBuilder()
                .superClass(BaseMapper.class)
                .enableMapperAnnotation()
                .enableBaseResultMap()
                .enableBaseColumnList()
                .formatMapperFileName("%sDao")
                .formatXmlFileName("%sDao")
                .build();

        //模板生成器
        TemplateConfig tc = new TemplateConfig.Builder()
                .entity("/templates/entity.java")
                .service("/templates/biz.java")
                .serviceImpl("/templates/bizImpl.java")
                .mapper("/templates/mapper.java")
                .xml("/templates/mapper.xml")
                .controller("/templates/controller.java")
                .build();
        //DTO等生成
        AutoGenerator mpg = new AutoGenerator(dataSourceConfig);
        mpg.global(gc)
                .packageInfo(pc)
                .strategy(strategy)
                .injection(ic)
                .template(tc)
                .execute();
    }

}
