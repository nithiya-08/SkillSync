#!/usr/bin/env python3
# -*- coding: utf-8 -*-
import os

os.chdir('c:\\Users\\MY PC\\OneDrive\\Desktop\\front - Copy')

files_to_fix = {
    'customer-dashboard.html': [
        (b'\xd0\xbf\xd0\xb8\xc2\xb1\xc2\xad', b''),  # briefcase emoji bytes
        (b'\xc3\xa2\xc2\x9c\xc2\x93', b'<span style="font-size:48px; color:#00bfa5;">&#10003;</span>'),  # checkmark bytes
        (b'\xc3\xa2\xc2\x9a\xa0 ', b'Warning '),  # warning sign bytes
    ],
    'skill-test.html': [
        (b'\xd0\xbf\xd0\xb8\xc2\xb0\xc2\xb4 Test Failed', b'Test Failed'),  # red badge bytes
        (b'\xc3\xa2\xc2\x9a\xa0 ', b'Warning '),  # warning sign bytes  
    ],
    'worker-dashboard.html': [
        (b'\xd0\xbf\xd0\xb8\xc2\xb1\xc2\xb1<span class="notification-badge"', b'<span class="notification-badge"'),  # notification bell
        (b'<span class="bell-ring">\xd0\xbf\xd0\xb8\xc2\xb1\xc2\xb1</span> <strong>', b'<strong>'),  # bell ring
        (b'\xd0\xbf\xd0\xb8\xc2\xb0\xc2\xb0  Beginner', b'Beginner'),  # red badge
        (b'<span class="emergency-banner-icon">\xd0\xbf\xd0\xb8\xc2\xb1\xc2\xb1</span>', b'<span class="emergency-banner-icon"></span>'),  # emergency icon
        (b'>\xc3\xa2\xc2\x9c\xc2\x93 Accept Job', b'>✓ Accept Job'),  # checkmark accept
    ]
}

for filename, replacements in files_to_fix.items():
    if os.path.exists(filename):
        with open(filename, 'rb') as f:
            content = f.read()
        
        for old_bytes, new_bytes in replacements:
            content = content.replace(old_bytes, new_bytes)
        
        with open(filename, 'wb') as f:
            f.write(content)
        
        print(f'Fixed: {filename}')
    else:
        print(f'Not found: {filename}')

print('\nDone!')
