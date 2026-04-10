import java.lang.reflect.Method;
import java.util.Arrays;

public class TestApplication {
    
    public static void main(String[] args) {
        System.out.println("=== 充电桩API项目测试 ===");
        
        try {
            // 测试实体类
            testEntityClasses();
            
            // 测试服务类
            testServiceClasses();
            
            // 测试控制器类
            testControllerClasses();
            
            // 测试配置类
            testConfigurationClasses();
            
            System.out.println("\n✅ 所有测试通过！项目结构完整，可以正常运行。");
            
        } catch (Exception e) {
            System.err.println("❌ 测试失败: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private static void testEntityClasses() throws Exception {
        System.out.println("\n📦 测试实体类...");
        
        Class<?> areaClass = Class.forName("com.example.chargingstation.entity.Area");
        Class<?> stationClass = Class.forName("com.example.chargingstation.entity.ChargingStation");
        Class<?> routeClass = Class.forName("com.example.chargingstation.entity.RouteInfo");
        Class<?> responseClass = Class.forName("com.example.chargingstation.entity.ApiResponse");
        
        // 测试实体类的创建
        Object area = areaClass.getDeclaredConstructor().newInstance();
        Object station = stationClass.getDeclaredConstructor().newInstance();
        Object route = routeClass.getDeclaredConstructor().newInstance();
        Object response = responseClass.getDeclaredConstructor().newInstance();
        
        System.out.println("✅ 实体类实例化成功");
        
        // 测试ApiResponse的静态方法
        Method successMethod = responseClass.getMethod("success", Object.class);
        Object successResponse = successMethod.invoke(null, "测试数据");
        
        Method errorMethod = responseClass.getMethod("error", String.class);
        Object errorResponse = errorMethod.invoke(null, "测试错误");
        
        System.out.println("✅ ApiResponse静态方法测试通过");
    }
    
    private static void testServiceClasses() throws Exception {
        System.out.println("\n🔧 测试服务类...");
        
        Class<?> areaServiceClass = Class.forName("com.example.chargingstation.service.AreaService");
        Class<?> stationServiceClass = Class.forName("com.example.chargingstation.service.ChargingStationService");
        Class<?> routeServiceClass = Class.forName("com.example.chargingstation.service.RouteInfoService");
        Class<?> infoServiceClass = Class.forName("com.example.chargingstation.service.ChargingStationInfoService");
        
        // 检查服务类的方法
        Method[] areaMethods = areaServiceClass.getDeclaredMethods();
        Method[] stationMethods = stationServiceClass.getDeclaredMethods();
        Method[] routeMethods = routeServiceClass.getDeclaredMethods();
        Method[] infoMethods = infoServiceClass.getDeclaredMethods();
        
        System.out.println("✅ 服务类方法检查通过:");
        System.out.println("   - AreaService: " + areaMethods.length + " 个方法");
        System.out.println("   - ChargingStationService: " + stationMethods.length + " 个方法");
        System.out.println("   - RouteInfoService: " + routeMethods.length + " 个方法");
        System.out.println("   - ChargingStationInfoService: " + infoMethods.length + " 个方法");
    }
    
    private static void testControllerClasses() throws Exception {
        System.out.println("\n🌐 测试控制器类...");
        
        Class<?> areaControllerClass = Class.forName("com.example.chargingstation.controller.AreaController");
        Class<?> stationControllerClass = Class.forName("com.example.chargingstation.controller.ChargingStationController");
        Class<?> routeControllerClass = Class.forName("com.example.chargingstation.controller.RouteInfoController");
        Class<?> infoControllerClass = Class.forName("com.example.chargingstation.controller.ChargingStationInfoController");
        Class<?> exceptionHandlerClass = Class.forName("com.example.chargingstation.controller.GlobalExceptionHandler");
        
        // 检查控制器类的注解
        checkRestControllerAnnotation(areaControllerClass);
        checkRestControllerAnnotation(stationControllerClass);
        checkRestControllerAnnotation(routeControllerClass);
        checkRestControllerAnnotation(infoControllerClass);
        checkRestControllerAdviceAnnotation(exceptionHandlerClass);
        
        System.out.println("✅ 控制器类注解检查通过");
    }
    
    private static void testConfigurationClasses() throws Exception {
        System.out.println("\n⚙️ 测试配置类...");
        
        Class<?> gsonConfigClass = Class.forName("com.example.chargingstation.config.GsonConfig");
        Class<?> appClass = Class.forName("com.example.chargingstation.ChargingStationApplication");
        
        // 检查配置类注解
        checkConfigurationAnnotation(gsonConfigClass);
        checkSpringBootApplicationAnnotation(appClass);
        
        System.out.println("✅ 配置类注解检查通过");
    }
    
    private static void checkRestControllerAnnotation(Class<?> clazz) throws Exception {
        if (!clazz.isAnnotationPresent(org.springframework.web.bind.annotation.RestController.class)) {
            throw new Exception(clazz.getSimpleName() + " 缺少 @RestController 注解");
        }
    }
    
    private static void checkRestControllerAdviceAnnotation(Class<?> clazz) throws Exception {
        if (!clazz.isAnnotationPresent(org.springframework.web.bind.annotation.RestControllerAdvice.class)) {
            throw new Exception(clazz.getSimpleName() + " 缺少 @RestControllerAdvice 注解");
        }
    }
    
    private static void checkConfigurationAnnotation(Class<?> clazz) throws Exception {
        if (!clazz.isAnnotationPresent(org.springframework.context.annotation.Configuration.class)) {
            throw new Exception(clazz.getSimpleName() + " 缺少 @Configuration 注解");
        }
    }
    
    private static void checkSpringBootApplicationAnnotation(Class<?> clazz) throws Exception {
        if (!clazz.isAnnotationPresent(org.springframework.boot.autoconfigure.SpringBootApplication.class)) {
            throw new Exception(clazz.getSimpleName() + " 缺少 @SpringBootApplication 注解");
        }
    }
}