#!/usr/bin/env python3
import os

os.chdir('c:\\Users\\MY PC\\OneDrive\\Desktop\\front - Copy')

# Check customer-dashboard.html around "dashboard-logo"
with open('customer-dashboard.html', 'rb') as f:
    content = f.read()

idx = content.find(b'dashboard-logo')
if idx != -1:
    section = content[idx:idx+100]
    print("=== customer-dashboard.html (dashboard-logo) ===")
    print("Hex:", section.hex())
    print("Raw:", section)
    print()

# Check worker-dashboard.html around "notification-badge"
with open('worker-dashboard.html', 'rb') as f:
    content = f.read()

idx = content.find(b'notification-badge')
if idx > 50:
    section = content[idx-50:idx+50]
    print("=== worker-dashboard.html (notification-badge) ===")
    print("Hex:", section.hex())
    print("Raw:", section)
    print()

# Check skill-test.html around "Test Failed"
with open('skill-test.html', 'rb') as f:
    content = f.read()

idx = content.find(b'Test Failed')
if idx > 50:
    section = content[idx-50:idx+50]
    print("=== skill-test.html (Test Failed) ===")
    print("Hex:", section.hex())
    print("Raw:", section)
