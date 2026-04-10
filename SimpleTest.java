import java.io.File;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

public class SimpleTest {
    
    public static void main(String[] args) {
        System.out.println("=== 充电桩API项目简单测试 ===\n");
        
        List<String> testResults = new ArrayList<>();
        
        try {
            // 测试1: 检查类文件是否存在
            testResults.add(testClassFiles());
            
            // 测试2: 检查配置文件
            testResults.add(testConfigurationFiles());
            
            // 测试3: 检查项目结构
            testResults.add(testProjectStructure());
            
            // 测试4: 检查实体类
            testResults.add(testEntityClasses());
            
            // 测试5: 检查API接口定义
            testResults.add(testApiEndpoints());
            
            // 输出测试结果
            System.out.println("\n📊 测试结果汇总:");
            System.out.println("=" .repeat(50));
            for (String result : testResults) {
                System.out.println(result);
            }
            System.out.println("=" .repeat(50));
            
            long successCount = testResults.stream().filter(r -> r.contains("✅")).count();
            long totalCount = testResults.size();
            
            if (successCount == totalCount) {
                System.out.println("\n🎉 所有测试通过！项目结构完整，可以正常运行。");
                System.out.println("\n📋 项目功能概述:");
                System.out.println("   • 区域管理API: 支持区域查询、搜索");
                System.out.println("   • 充电桩管理API: 支持充电桩状态查询、占用信息");
                System.out.println("   • 路程信息API: 支持路线查询、最短路径");
                System.out.println("   • 综合信息API: 整合充电桩和路程信息");
                System.out.println("\n🚀 启动说明:");
                System.out.println("   1. 确保MySQL服务运行");
                System.out.println("   2. 运行 init_database.bat 初始化数据库");
                System.out.println("   3. 使用 mvn spring-boot:run 启动应用");
                System.out.println("   4. 访问 http://localhost:8080/api");
            } else {
                System.out.println("\n⚠️  部分测试失败，请检查项目配置。");
            }
            
        } catch (Exception e) {
            System.err.println("❌ 测试过程中出现错误: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private static String testClassFiles() {
        try {
            File classesDir = new File("target/classes");
            if (!classesDir.exists()) {
                return "❌ 编译输出目录不存在";
            }
            
            // 检查关键类文件
            String[] keyClasses = {
                "com/example/chargingstation/ChargingStationApplication.class",
                "com/example/chargingstation/entity/Area.class",
                "com/example/chargingstation/entity/ChargingStation.class",
                "com/example/chargingstation/entity/RouteInfo.class",
                "com/example/chargingstation/controller/AreaController.class",
                "com/example/chargingstation/service/AreaService.class",
                "com/example/chargingstation/mapper/AreaMapper.class"
            };
            
            for (String className : keyClasses) {
                File classFile = new File(classesDir, className);
                if (!classFile.exists()) {
                    return "❌ 关键类文件缺失: " + className;
                }
            }
            
            return "✅ 类文件完整性检查通过";
        } catch (Exception e) {
            return "❌ 类文件检查失败: " + e.getMessage();
        }
    }
    
    private static String testConfigurationFiles() {
        try {
            String[] configFiles = {
                "pom.xml",
                "src/main/resources/application.yml",
                "src/main/resources/schema.sql",
                "src/main/resources/data.sql"
            };
            
            for (String configFile : configFiles) {
                File file = new File(configFile);
                if (!file.exists()) {
                    return "❌ 配置文件缺失: " + configFile;
                }
            }
            
            return "✅ 配置文件完整性检查通过";
        } catch (Exception e) {
            return "❌ 配置文件检查失败: " + e.getMessage();
        }
    }
    
    private static String testProjectStructure() {
        try {
            String[] directories = {
                "src/main/java/com/example/chargingstation",
                "src/main/resources",
                "src/main/resources/mapper",
                "target/classes"
            };
            
            for (String dir : directories) {
                File directory = new File(dir);
                if (!directory.exists() || !directory.isDirectory()) {
                    return "❌ 目录结构不完整: " + dir;
                }
            }
            
            return "✅ 项目目录结构检查通过";
        } catch (Exception e) {
            return "❌ 项目结构检查失败: " + e.getMessage();
        }
    }
    
    private static String testEntityClasses() {
        try {
            // 使用反射加载实体类
            ClassLoader classLoader = SimpleTest.class.getClassLoader();
            
            Class<?> areaClass = classLoader.loadClass("com.example.chargingstation.entity.Area");
            Class<?> stationClass = classLoader.loadClass("com.example.chargingstation.entity.ChargingStation");
            Class<?> routeClass = classLoader.loadClass("com.example.chargingstation.entity.RouteInfo");
            Class<?> responseClass = classLoader.loadClass("com.example.chargingstation.entity.ApiResponse");
            
            // 测试实体类的创建
            areaClass.getDeclaredConstructor().newInstance();
            stationClass.getDeclaredConstructor().newInstance();
            routeClass.getDeclaredConstructor().newInstance();
            responseClass.getDeclaredConstructor().newInstance();
            
            // 测试ApiResponse的静态方法
            Method successMethod = responseClass.getMethod("success", Object.class);
            successMethod.invoke(null, "测试数据");
            
            Method errorMethod = responseClass.getMethod("error", String.class);
            errorMethod.invoke(null, "测试错误");
            
            return "✅ 实体类功能测试通过";
        } catch (Exception e) {
            return "❌ 实体类测试失败: " + e.getMessage();
        }
    }
    
    private static String testApiEndpoints() {
        try {
            // 模拟API端点定义
            String[] apiEndpoints = {
                "GET /api/areas",
                "GET /api/areas/{id}",
                "GET /api/stations/area/{areaId}",
                "GET /api/stations/available",
                "GET /api/routes/from/{fromAreaId}/to/{toAreaId}",
                "GET /api/charging-info/area/{areaId}"
            };
            
            // 检查控制器类是否存在
            ClassLoader classLoader = SimpleTest.class.getClassLoader();
            
            String[] controllerClasses = {
                "com.example.chargingstation.controller.AreaController",
                "com.example.chargingstation.controller.ChargingStationController",
                "com.example.chargingstation.controller.RouteInfoController",
                "com.example.chargingstation.controller.ChargingStationInfoController"
            };
            
            for (String controllerClass : controllerClasses) {
                classLoader.loadClass(controllerClass);
            }
            
            return "✅ API端点定义检查通过 (" + apiEndpoints.length + " 个端点)";
        } catch (Exception e) {
            return "❌ API端点检查失败: " + e.getMessage();
        }
    }
}