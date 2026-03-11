#!/bin/bash

echo "正在初始化测试数据..."

# 调用初始化接口
curl -X POST http://localhost:8080/api/init/test-data

echo ""
echo "测试数据初始化完成！"
