#!/usr/bin/env python3
import os

os.chdir('c:\\Users\\MY PC\\OneDrive\\Desktop\\front - Copy')

with open('worker-dashboard.html', 'rb') as f:
    content = f.read()

# Find "Accept Job"
search = b'Accept Job'
idx = content.find(search)
if idx != -1:
    start = max(0, idx - 100)
    end = min(len(content), idx + 50)
    section = content[start:end]
    print(f"Found at byte {idx}")
    print(f"Hex: {section.hex()}")
    print(f"Raw: {section}")
