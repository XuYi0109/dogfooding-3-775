# Spring Boot 充电桩项目学习笔记

## 一、项目概述

这是一个基于 Spring Boot 2.7.0 的充电桩信息查询 API 项目，采用标准的三层架构设计（Controller - Service - Mapper），使用 MyBatis 进行数据库操作。

**项目技术栈：**
- Spring Boot 2.7.0
- Java 8
- MySQL 数据库
- MyBatis 持久层框架
- Maven 项目管理
- Gson JSON 序列化

---

## 二、项目结构

```
src/main/java/com/example/chargingstation/
├── ChargingStationApplication.java  # Spring Boot 启动类
├── config/                          # 配置类
│   └── GsonConfig.java              # Gson 配置
├── controller/                      # 控制层（接收请求、返回响应）
│   ├── AreaController.java
│   ├── ChargingStationController.java
│   ├── ChargingStationInfoController.java
│   ├── RouteInfoController.java
│   └── GlobalExceptionHandler.java  # 全局异常处理器
├── entity/                          # 实体层（数据模型）
│   ├── ApiResponse.java             # 统一响应结果封装
│   ├── Area.java                    # 区域实体
│   ├── ChargingStation.java         # 充电桩实体
│   └── RouteInfo.java               # 路程信息实体
├── mapper/                          # 数据访问层（MyBatis Mapper）
│   ├── AreaMapper.java
│   ├── ChargingStationMapper.java
│   └── RouteInfoMapper.java
└── service/                         # 业务逻辑层
    ├── AreaService.java
    ├── ChargingStationInfoService.java
    ├── ChargingStationService.java
    └── RouteInfoService.java

src/main/resources/
├── application.yml                  # 主配置文件
├── application-test.yml             # 测试环境配置
├── schema.sql                       # 数据库建表脚本
├── data.sql                         # 测试数据脚本
└── mapper/                          # MyBatis XML映射文件
```

---

## 三、核心知识点详解

### 3.1 Spring Boot 启动类

**文件：** `ChargingStationApplication.java:6-11`

```java
@SpringBootApplication
public class ChargingStationApplication {
    public static void main(String[] args) {
        SpringApplication.run(ChargingStationApplication.class, args);
    }
}
```

**知识点：**
1. `@SpringBootApplication`：是 Spring Boot 的核心注解，包含：
   - `@Configuration`：标记为配置类
   - `@EnableAutoConfiguration`：启用自动配置
   - `@ComponentScan`：自动扫描组件
2. `SpringApplication.run()`：启动 Spring 应用的静态方法

---

### 3.2 配置文件详解

**文件：** `application.yml`

**核心配置项：**
```yaml
server:
  port: 8080                    # 服务器端口
  servlet:
    context-path: /api          # 应用上下文路径，所有接口前缀为 /api

spring:
  datasource:                   # 数据库连接配置
    url: jdbc:mysql://localhost:3306/charging_station_db
    username: root
    password: xxxx
    driver-class-name: com.mysql.cj.jdbc.Driver

mybatis:
  mapper-locations: classpath:mapper/*.xml  # Mapper XML文件位置
  type-aliases-package: com.example.chargingstation.entity  # 实体类别名
  configuration:
    map-underscore-to-camel-case: true  # 下划线转驼峰命名（数据库字段 -> Java属性）
    log-impl: org.apache.ibatis.logging.stdout.StdOutImpl  # 打印SQL日志
```

**知识点：**
1. YAML 配置文件语法：缩进表示层级关系
2. `map-underscore-to-camel-case: true`：自动映射 `user_name` 到 `userName`
3. 多环境配置：`application.yml`（主） + `application-test.yml`（测试环境）

---

### 3.3 Entity 实体层（数据模型）

#### 3.3.1 统一响应结果 ApiResponse

**文件：** `ApiResponse.java:3-73`

**核心设计：**
```java
public class ApiResponse<T> {              // 使用泛型<T>支持任意数据类型
    private int code;                      // 状态码：200成功，500错误，404不存在
    private String message;                // 提示信息
    private T data;                        // 返回的数据
    private long timestamp;                // 时间戳
    
    // 静态工厂方法：便于创建对象
    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(200, "Success", data);
    }
    
    public static <T> ApiResponse<T> error(String message) {
        return new ApiResponse<>(500, message, null);
    }
}
```

**知识点：**
1. **泛型设计**：`<T>` 使得 ApiResponse 可以包装任意类型的数据
2. **静态工厂方法**：`success()` / `error() 提供统一的创建方式，简化代码
3. **Java Bean 规范**：私有属性 + getter/setter 方法 + 构造方法

#### 3.3.2 业务实体类

**三个核心实体：**
1. **Area（区域）**：id, areaName, areaCode, latitude, longitude, radius
2. **ChargingStation（充电桩）**：id, stationName, areaId, address, totalSlots, availableSlots, status
3. **RouteInfo（路程）**：id, fromAreaId, toAreaId, distance, estimatedTime, routeType

**知识点：**
- 实体类字段与数据库表字段一一对应
- 使用 `LocalDateTime` 类型处理时间
- 重写 `toString()` 方法便于日志打印和调试

---

### 3.4 Mapper 数据访问层（MyBatis）

**文件：** `AreaMapper.java:10-26`, `ChargingStationMapper.java:10-36`, `RouteInfoMapper.java:10-37`

**示例代码：**
```java
@Mapper
public interface AreaMapper {
    
    @Select("SELECT * FROM area WHERE id = #{id}")
    Area selectById(@Param("id") Long id);
    
    @Select("SELECT * FROM area WHERE area_name LIKE CONCAT('%', #{keyword}, '%')")
    List<Area> selectByKeyword(@Param("keyword") String keyword);
}
```

**知识点：**

1. **`@Mapper` 注解**：标记这是 MyBatis 的 Mapper 接口，Spring 会自动创建代理对象

2. **`@Select` 注解**：直接在接口方法上写 SQL，简单查询非常方便
   - 优点：简单直观，不需要 XML 文件
   - 缺点：复杂 SQL 不好维护

3. **`@Param("id")` 注解**：
   - 单个参数时可以省略
   - 多个参数时必须指定，如 `selectByFromToArea(@Param("from") Long from, @Param("to") Long to)`

4. **常用查询类型：**
   - 单条查询：返回单个对象 `selectById()`
   - 列表查询：返回 `List<T>` `selectAll()`
   - 统计查询：返回 `Integer` `countStationsByAreaId()`
   - 求和查询：`SUM(available_slots)`
   - 关联查询：`LEFT JOIN` 连表查询
   - 模糊查询：`LIKE CONCAT('%', #{keyword}, '%')`

---

### 3.5 Service 业务逻辑层

**文件：** `AreaService.java:10-38`

**示例代码：**
```java
@Service
public class AreaService {
    
    @Autowired
    private AreaMapper areaMapper;          // 依赖注入Mapper
    
    public List<Area> getAllAreas() {
        return areaMapper.selectAll();      // 调用Mapper方法
    }
    
    public boolean validateAreaId(Long areaId) {
        return areaMapper.selectById(areaId) != null;
    }
}
```

**知识点：**

1. **`@Service` 注解**：标记这是业务逻辑层组件，被 Spring 管理

2. **`@Autowired` 自动注入**：Spring 自动创建 AreaMapper 对象并赋值

3. **Service 层的作用：**
   - 封装业务逻辑，如数据校验、计算处理
   - 组合多个 Mapper 操作
   - 为 Controller 层提供业务方法

4. **Service 之间互相调用**：
   `ChargingStationInfoService.java:16-23` 中同时注入了三个 Service，实现复杂业务逻辑

5. **内部类封装复杂数据**：
   ```java
   // ChargingStationService.java:57-85
   public static class ChargingStationOccupancyInfo {
       private Long areaId;
       private Integer totalStations;
       private List<ChargingStation> stations;
   }
   ```
   使用静态内部类封装聚合数据，专门用于返回给前端

6. **Java Stream API 流式处理**：
   **文件：** `RouteInfoService.java:50-55`
   ```java
   return routes.stream()
           .filter(r -> r.getToAreaId().equals(toAreaId))  // 过滤
           .findFirst()                                    // 查找第一个
           .orElse(null);                                  // 找不到返回null
   ```

---

### 3.6 Controller 控制层

**文件：** `AreaController.java:11-55`

**示例代码：**
```java
@RestController
@RequestMapping("/areas")
public class AreaController {
    
    @Autowired
    private AreaService areaService;
    
    @GetMapping("/{id}")
    public ApiResponse<Area> getAreaById(@PathVariable Long id) {
        Area area = areaService.getAreaById(id);
        if (area != null) {
            return ApiResponse.success(area);
        } else {
            return ApiResponse.error(404, "区域不存在");
        }
    }
    
    @GetMapping("/search")
    public ApiResponse<List<Area>> searchAreas(@RequestParam String keyword) {
        List<Area> areas = areaService.searchAreas(keyword);
        return ApiResponse.success(areas);
    }
}
```

**知识点：**

1. **`@RestController` 注解**：
   - `@Controller` + `@ResponseBody` 的组合
   - 所有方法返回值自动序列化为 JSON

2. **`@RequestMapping("/areas")`**：
   - 类上的路径前缀，该类所有接口都以 `/areas` 开头

3. **HTTP 方法注解：**
   - `@GetMapping`：查询（GET 请求）
   - `@PostMapping`：新增/提交（POST 请求）
   - `@PutMapping`：更新（PUT 请求）
   - `@DeleteMapping`：删除（DELETE 请求）

4. **参数获取注解：**
   | 注解 | 作用 | 示例 |
   |------|------|------|
   | `@PathVariable` | 获取URL路径中的变量 | `/areas/{id}` 中的 id |
   | `@RequestParam` | 获取查询参数 | `/search?keyword=ABC` 中的 keyword |
   | `@RequestBody` | 获取请求体中的JSON | POST 提交的复杂对象 |
   | `@RequestParam(defaultValue="10")` | 设置默认值 | 分页参数默认值 |

5. **Controller 层职责：**
   - 接收 HTTP 请求
   - 参数校验
   - 调用 Service 执行业务
   - 封装返回结果（统一 ApiResponse）
   - 不处理复杂业务逻辑

---

### 3.7 全局异常处理

**文件：** `GlobalExceptionHandler.java:10-29`

```java
@RestControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ApiResponse<Object> handleException(Exception e) {
        return ApiResponse.error("服务器内部错误: " + e.getMessage());
    }
}
```

**知识点：**

1. **`@RestControllerAdvice`**：
   - AOP 思想：拦截所有 Controller 的异常
   - 集中处理异常，避免每个方法都写 try-catch

2. **`@ExceptionHandler(Exception.class)`**：
   - 指定要捕获的异常类型
   - 可以写多个方法处理不同类型的异常
   - 精确匹配优先，找不到才用父类 Exception

3. **`@ResponseStatus`**：设置 HTTP 响应状态码

4. **异常分类处理：**
   - `Exception`：兜底处理所有异常
   - `DataAccessException`：数据库访问异常
   - `IllegalArgumentException`：参数非法异常

---

### 3.8 Configuration 配置类

**文件：** `GsonConfig.java:8-18`

```java
@Configuration
public class GsonConfig {
    
    @Bean
    public Gson gson() {
        return new GsonBuilder()
                .setDateFormat("yyyy-MM-dd HH:mm:ss")  // 日期格式
                .serializeNulls()                      // 序列化null字段
                .setPrettyPrinting()                   // 格式化输出
                .create();
    }
}
```

**知识点：**

1. **`@Configuration`**：标记这是 Spring 的配置类

2. **`@Bean`**：
   - 将方法返回值交给 Spring 管理
   - 其他地方可以 `@Autowired` 注入使用
   - 常用于配置第三方组件（Gson、RedisTemplate 等）

3. **Java Config 配置方式**：
   - Spring 推荐使用 Java 代码配置，而不是 XML
   - 类型安全，重构友好

---

### 3.9 数据库设计

**文件：** `schema.sql`

**三张核心表：**
1. **area（区域表）**：存储区域信息
2. **charging_station（充电桩表）**：存储充电桩详情，通过 `area_id` 关联区域表
3. **route_info（路程信息表）**：存储两个区域之间的路程数据

**知识点：**

1. **外键关联**：
   ```sql
   FOREIGN KEY (area_id) REFERENCES area(id) ON DELETE CASCADE
   ```
   删除区域时，该区域下的充电桩也自动删除

2. **枚举类型 ENUM**：
   ```sql
   power_type ENUM('AC', 'DC', 'BOTH') NOT NULL DEFAULT 'AC'
   ```
   限制字段只能是指定的几个值

3. **自动时间戳**：
   ```sql
   created_time DATETIME DEFAULT CURRENT_TIMESTAMP
   updated_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
   ```
   数据库自动维护创建和更新时间

---

## 四、Spring Boot 核心思想总结

### 4.1 三层架构职责清晰

| 层级 | 职责 | 关键注解 |
|------|------|----------|
| Controller | 接收请求、返回响应 | `@RestController` |
| Service | 业务逻辑、数据处理 | `@Service` |
| Mapper | 数据库读写 | `@Mapper` |

**调用链：**
```
HTTP请求 → Controller → Service → Mapper → 数据库
          ←           ←         ←        ←
        JSON响应  ApiResponse   Entity   数据行
```

### 4.2 Spring 核心特性

1. **IoC（控制反转）**：
   - 对象的创建和管理交给 Spring 容器
   - 我们只需要使用 `@Autowired` 注入即可
   - 好处：解耦，便于测试和维护

2. **AOP（面向切面）**：
   - 全局异常处理就是典型的 AOP 应用
   - 不修改业务代码，统一增加功能
   - 还有：日志、事务、权限校验等

3. **约定大于配置**：
   - Spring Boot 提供了很多默认配置
   - 大多数情况下不需要手动配置
   - 特殊需求才需要修改配置

---

## 五、API 接口清单

### 区域相关接口
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | /api/areas | 获取所有区域 |
| GET | /api/areas/{id} | 根据ID获取区域 |
| GET | /api/areas/code/{areaCode} | 根据编码获取区域 |
| GET | /api/areas/search?keyword=xxx | 搜索区域 |
| GET | /api/areas/with-stations | 获取有充电桩的区域 |

### 充电桩相关接口
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | /api/stations/{id} | 根据ID获取充电桩 |
| GET | /api/stations/area/{areaId} | 获取某区域所有充电桩 |
| GET | /api/stations/available | 获取所有可用充电桩 |
| GET | /api/stations/top-available?limit=10 | 获取TOP N可用充电桩 |
| GET | /api/stations/area/{areaId}/occupancy | 获取区域占用情况 |

### 路程相关接口
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | /api/routes/from/{from}/to/{to} | 获取两个区域间的路程 |
| GET | /api/routes/from/{from}/to/{to}/fastest | 获取最快路线 |
| GET | /api/routes/within-distance?maxDistance=20 | 获取指定距离内的路线 |

### 聚合信息接口
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | /api/charging-info/area/{areaId} | 获取区域的充电信息 |
| GET | /api/charging-info/route/from/{from}/to/{to} | 获取路线充电信息 |
| POST | /api/charging-info/area-comparison | 多区域对比分析 |

---

## 六、Java 初学者重点掌握

1. **基础语法**：类、方法、属性、构造方法、getter/setter
2. **集合框架**：List、Map 的使用
3. **Stream API**：filter、map、collect 等流式处理
4. **注解理解**：理解注解的作用，知道常用注解用在哪里
5. **分层思想**：理解为什么要分 Controller/Service/Mapper
6. **调试技巧**：打日志，断点调试，看错误堆栈
7. **SQL 基础**：SELECT、WHERE、JOIN、聚合函数

---

## 七、下一步学习建议

1. 把项目跑起来，用 Postman 调用每个接口，观察返回结果
2. 尝试修改一个接口，增加一个新功能（如分页查询）
3. 学习使用 Postman 或 Swagger 测试 API
4. 理解 MyBatis 的 XML 映射方式，把一个注解 SQL 改成 XML 试试
5. 学习 Lombok，用 `@Data` 简化 Entity 的 getter/setter
6. 学习增加新增/修改/删除接口（本项目只有查询）
7. 学习参数校验（JSR-303 @Valid）
8. 学习日志框架（SLF4J + Logback）
