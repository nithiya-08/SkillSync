#!/usr/bin/env python3
import os

os.chdir('c:\\Users\\MY PC\\OneDrive\\Desktop\\front - Copy')

# worker-dashboard.html - fix Accept Job button with correct checkmark  pattern
with open('worker-dashboard.html', 'rb') as f:
    content = f.read()

# Fix the correct checkmark pattern
content = content.replace(b'>\xc3\xa2\xc5\x93\xe2\x80\x9c Accept Job', b'>\xe2\x9c\x93 Accept Job')

with open('worker-dashboard.html', 'wb') as f:
    f.write(content)

print('Fixed: worker-dashboard.html - Accept Job button')
