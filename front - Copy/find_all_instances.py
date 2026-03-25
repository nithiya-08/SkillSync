#!/usr/bin/env python3
import os

os.chdir('c:\\Users\\MY PC\\OneDrive\\Desktop\\front - Copy')

#Search forall instances of 'Beginner' with possible broken chars
with open('worker-dashboard.html', 'rb') as f:
    content = f.read()

# Find all occurrences of "Beginner" and show context
search = b'Beginner'
idx = 0
print("=== worker-dashboard.html: 'Beginner' instances ===")
count = 0
while True:
    idx = content.find(search, idx)
    if idx == -1:
        break
    start = max(0, idx - 80)
    end = min(len(content), idx + 80)
    section = content[start:end]
    print(f"\nOccurrence {count+1} at byte {idx}:")
    print(f"Hex: {section.hex()}")
    print(f"Raw: {section}")
    idx += 1
    count += 1
    if count >= 3:
        break

# Now check skill-test for "Test Failed"
with open('skill-test.html', 'rb') as f:
    content = f.read()

search = b'Test Failed'
idx = 0
print("\n\n=== skill-test.html: 'Test Failed' instances ===")
count = 0
while True:
    idx = content.find(search, idx)
    if idx == -1:
        break
    start = max(0, idx - 80)
    end = min(len(content), idx + 80)
    section = content[start:end]
    print(f"\nOccurrence {count+1} at byte {idx}:")
    print(f"Hex: {section.hex()}")
    print(f"Raw: {section}")
    idx += 1
    count += 1
    if count >= 3:
        break
