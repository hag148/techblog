#!/usr/bin/env python3
# -*- coding: utf-8 -*-

import os
import zipfile

skill_path = '.codebuddy/skills/techblog'
output_path = '.codebuddy/skills/techblog.zip'

# 确保输出目录存在
output_dir = os.path.dirname(output_path)
if output_dir and not os.path.exists(output_dir):
    os.makedirs(output_dir)

# 打包skill
with zipfile.ZipFile(output_path, 'w', zipfile.ZIP_DEFLATED) as zipf:
    for root, dirs, files in os.walk(skill_path):
        # 跳过.gitignore和__pycache__
        dirs[:] = [d for d in dirs if d not in ['__pycache__', '.git']]

        for file in files:
            # 跳过隐藏文件
            if file.startswith('.'):
                continue

            file_path = os.path.join(root, file)
            arcname = os.path.join('techblog', os.path.relpath(file_path, skill_path))
            zipf.write(file_path, arcname)

print(f'Skill packaged successfully: {output_path}')
print(f'Size: {os.path.getsize(output_path) / 1024:.2f} KB')
