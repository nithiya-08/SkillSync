#!/usr/bin/env python3
import os

os.chdir('c:\\Users\\MY PC\\OneDrive\\Desktop\\front - Copy')

files_and_patterns = {
    'customer-dashboard.html': b'<div class="dashboard-logo">',
    'worker-dashboard.html': b'<div id="notificationContainer"',
    'skill-test.html': b"innerHTML = '<div class=\"badge badge-beginner\">",
}

for filename, search_pattern in files_and_patterns.items():
    with open(filename, 'rb') as f:
        content = f.read()
    
    idx = content.find(search_pattern)
    if idx != -1:
        # Show context around the pattern
        start = max(0, idx)
        end = min(len(content), idx + 200)
        section = content[start:end]
        
        print(f"=== {filename} ===")
        print(f"Found at byte offset: {idx}")
        print(f"Hex: {section.hex()}")
        print(f"Raw: {section}")
        print()
