#!/usr/bin/env python3
import os

os.chdir('c:\\Users\\MY PC\\OneDrive\\Desktop\\front - Copy')

# worker-dashboard.html - fix the Beginner badge and Accept button
with open('worker-dashboard.html', 'rb') as f:
    content = f.read()

# The correct byte pattern for the red badge emoji in "Beginner"
BADGE_BEGINNER = b'\xc3\xb0\xc5\xb8\xe2\x80\x9d\xc2\xb0'

# Fix all broken emojis
content = content.replace(BADGE_BEGINNER + b'  Beginner', b'Beginner')
content = content.replace(b'>\xc3\xa2\xc2\x9c\xc2\x93 Accept Job', b'>\xe2\x9c\x93 Accept Job')

# Also fix the warning signs and timer
content = content.replace(b'\xc3\xa2\xc2\x9a\xa0 ', b'Warning ')
content = content.replace(b'\xc3\xa2\xc2\xb3  ', b'')

with open('worker-dashboard.html', 'wb') as f:
    f.write(content)

print('Fixed: worker-dashboard.html')
print('All files complete!')
