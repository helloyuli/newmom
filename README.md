## 全局公共参数

#### 全局Header参数

 参数名 | 示例值 | 参数描述 
-----|-----|------

暂无参数

#### 全局Query参数

 参数名 | 示例值 | 参数描述 
-----|-----|------

暂无参数

#### 全局Body参数

 参数名 | 示例值 | 参数描述 
-----|-----|------

暂无参数

#### 全局认证方式

```text
noauth
```

#### 全局预执行脚本

```javascript
暂无预执行脚本
```

#### 全局后执行脚本

```javascript
暂无后执行脚本
```

## /基础数据

```text
暂无描述
```

#### Header参数

 参数名 | 示例值 | 参数描述 
-----|-----|------

暂无参数

#### Query参数

 参数名 | 示例值 | 参数描述 
-----|-----|------

暂无参数

#### Body参数

 参数名 | 示例值 | 参数描述 
-----|-----|------

暂无参数

#### 认证方式

```text
noauth
```

#### 预执行脚本

```javascript
暂无预执行脚本
```

#### 后执行脚本

```javascript
暂无后执行脚本
```

## /基础数据/品牌管理-新增品牌

```text
暂无描述
```

#### 接口状态

> 开发中

#### 接口URL

> localhost:8020/brand/create

#### 请求方式

> POST

#### Content-Type

> json

#### 请求Body参数

```javascript
{
    "brandCode"
:
    "AA",
        "brandName"
:
    "品牌测试2",
        "sort"
:
    2,
        "memo"
:
    "这是第二个测试"
}
```

 参数名       | 示例值     | 参数类型    | 是否必填 | 参数描述 
-----------|---------|---------|------|------
 brandCode | AA      | String  | 是    | 品牌代码 
 brandName | 品牌测试2   | String  | 是    | 品牌名称 
 sort      | 2       | Integer | 是    | 排序   
 memo      | 这是第二个测试 | String  | 是    | 备注   

#### 认证方式

```text
noauth
```

#### 预执行脚本

```javascript
暂无预执行脚本
```

#### 后执行脚本

```javascript
暂无后执行脚本
```

## /基础数据/品牌管理-更新品牌

```text
暂无描述
```

#### 接口状态

> 开发中

#### 接口URL

> localhost:8020/brand/update

#### 请求方式

> PUT

#### Content-Type

> json

#### 请求Body参数

```javascript
{
    "id"
:
    "ee5247177b389c94e1023f1606448022",
        "brandCode"
:
    "AAB",
        "brandName"
:
    "品牌测试23",
        "sort"
:
    2,
        "memo"
:
    "这是第二个测试"
}
```

 参数名       | 示例值                              | 参数类型    | 是否必填 | 参数描述 
-----------|----------------------------------|---------|------|------
 id        | ee5247177b389c94e1023f1606448022 | String  | 是    | 主键   
 brandCode | AAB                              | String  | 是    | 品牌代码 
 brandName | 品牌测试23                           | String  | 是    | 品牌名称 
 sort      | 2                                | Integer | 是    | 排序   
 memo      | 这是第二个测试                          | String  | 是    | 备注   

#### 认证方式

```text
noauth
```

#### 预执行脚本

```javascript
暂无预执行脚本
```

#### 后执行脚本

```javascript
暂无后执行脚本
```

## /基础数据/品牌管理-删除品牌

```text
暂无描述
```

#### 接口状态

> 开发中

#### 接口URL

> localhost:8020/brand/delete/924ecae6dcac4b9b1f0a935d3d4244b6

#### 请求方式

> DELETE

#### Content-Type

> none

#### 认证方式

```text
noauth
```

#### 预执行脚本

```javascript
暂无预执行脚本
```

#### 后执行脚本

```javascript
暂无后执行脚本
```

## /基础数据/品牌管理-通过主键查询品牌

```text
暂无描述
```

#### 接口状态

> 开发中

#### 接口URL

> localhost:8020/brand/queryById/ee5247177b389c94e1023f1606448022

#### 请求方式

> GET

#### Content-Type

> none

#### 认证方式

```text
noauth
```

#### 预执行脚本

```javascript
暂无预执行脚本
```

#### 后执行脚本

```javascript
暂无后执行脚本
```

#### 成功响应示例

```javascript
{
    "st"
:
    0, "msg"
:
    "success", "timestamp"
:
    1694081861314, "body"
:
    {
        "id"
    :
        "ee5247177b389c94e1023f1606448022", "tenantId"
    :
        "", "brandCode"
    :
        "AAB", "brandName"
    :
        "品牌测试23", "source"
    :
        "insert", "sort"
    :
        2, "memo"
    :
        "这是第二个测试", "creator"
    :
        "", "createTime"
    :
        "2023-09-07 17:31:44", "updater"
    :
        "", "updateTime"
    :
        "2023-09-07 17:34:54"
    }
,
    "errMsg"
:
    "success", "errCode"
:
    "0", "success"
:
    true
}
```

 参数名             | 示例值                              | 参数类型    | 参数描述  
-----------------|----------------------------------|---------|-------
 st              | 0                                | Integer |
 msg             | success                          | String  |
 timestamp       | 1694081861314                    | Integer |
 body            | -                                | Object  |
 body.id         | ee5247177b389c94e1023f1606448022 | String  | 主键    
 body.tenantId   | -                                | String  | 租户号   
 body.brandCode  | AAB                              | String  | 品牌代码  
 body.brandName  | 品牌测试23                           | String  | 品牌名称  
 body.source     | insert                           | String  | 来源    
 body.sort       | 2                                | Integer | 排序    
 body.memo       | 这是第二个测试                          | String  | 备注    
 body.creator    | -                                | String  | 创建人工号 
 body.createTime | 2023-09-07 17:31:44              | String  | 创建时间  
 body.updater    | -                                | String  | 修改人工号 
 body.updateTime | 2023-09-07 17:34:54              | String  | 修改时间  
 errMsg          | success                          | String  |
 errCode         | 0                                | String  |
 success         | true                             | Boolean | 