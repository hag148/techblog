#!/bin/bash

# 等待数据库启动
echo "Waiting for DM8 database to start..."
/opt/dm8/bin/disql SYSDBA/SYSDBA@localhost:5236 -S -e "select 1" || exit 1

# 执行初始化脚本
echo "Initializing database..."
/opt/dm8/bin/disql SYSDBA/SYSDBA@localhost:5236 @/opt/dm8/data/init-database.sql

# 启动DM8服务
echo "Starting DM8 server..."
/opt/dm8/bin/DmServiceDM start

# 等待服务完全启动
sleep 5

# 验证连接
echo "Verifying database connection..."
/opt/dm8/bin/disql SYSDBA/SYSDBA@localhost:5236 -S -e "select 1" || exit 1

echo "Database initialized successfully!"
