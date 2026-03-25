#!/usr/bin/env python3
import os

os.chdir('c:\\Users\\MY PC\\OneDrive\\Desktop\\front - Copy')

# Byte patterns for broken emojis
DASH_BRIEF = b'\xc3\xb0\xc5\xb8\xe2\x80\x9d\xe2\x80\x94'  # briefcase
NOTIFY_BELL = b'\xc3\xb0\xc5\xb8\xe2\x80\x9d\xe2\x80\x9d'  # bell
BADGE_RED = b'\xc3\xb0\xc5\xb8\xe2\x80\x9d\xc2\xb4'  # red badge

# customer-dashboard.html
with open('customer-dashboard.html', 'rb') as f:
    content = f.read()

content = content.replace(DASH_BRIEF, b'')
content = content.replace(b'\xc3\xa2\xc2\x9c\xc2\x93', b'<span style="font-size:48px; color:#00bfa5;">&#10003;</span>')

with open('customer-dashboard.html', 'wb') as f:
    f.write(content)
print('Fixed: customer-dashboard.html')

# skill-test.html
with open('skill-test.html', 'rb') as f:
    content = f.read()

content = content.replace(BADGE_RED + b' Test Failed', b'Test Failed')
content = content.replace(b'\xc3\xa2\xc2\x9a\xa0', b'')

with open('skill-test.html', 'wb') as f:
    f.write(content)
print('Fixed: skill-test.html')

# worker-dashboard.html
with open('worker-dashboard.html', 'rb') as f:
    content = f.read()

content = content.replace(NOTIFY_BELL + b'<span class="notification-badge"', b'<span class="notification-badge"')
content = content.replace(b'<span class="bell-ring">' + NOTIFY_BELL + b'</span> <strong>', b'<strong>')
content = content.replace(BADGE_RED + b'  Beginner', b'Beginner')
content = content.replace(b'<span class="emergency-banner-icon">' + NOTIFY_BELL + b'</span>', b'<span class="emergency-banner-icon"></span>')
content = content.replace(b'>\xc3\xa2\xc2\x9c\xc2\x93 Accept Job', b'>\xe2\x9c\x93 Accept Job')

with open('worker-dashboard.html', 'wb') as f:
    f.write(content)
print('Fixed: worker-dashboard.html')

print('All files fixed!')
