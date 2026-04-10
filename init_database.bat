@echo off
echo 正在初始化充电桩数据库...

REM 连接到MySQL并创建数据库和表
mysql -u root -pxuyi2633 -e "SOURCE src/main/resources/schema.sql"

if %errorlevel% neq 0 (
    echo 数据库创建失败，请检查MySQL服务是否启动
    pause
    exit /b 1
)

echo 数据库创建成功！

REM 插入测试数据
echo 正在插入测试数据...
mysql -u root -pxuyi2633 -D charging_station_db -e "SOURCE src/main/resources/data.sql"

if %errorlevel% neq 0 (
    echo 测试数据插入失败
    pause
    exit /b 1
)

echo 测试数据插入成功！
echo 数据库初始化完成！
pause