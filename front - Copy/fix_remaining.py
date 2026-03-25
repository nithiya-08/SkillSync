import os
os.chdir('c:\\Users\\MY PC\\OneDrive\\Desktop\\front - Copy')

# customer-dashboard.html
with open('customer-dashboard.html', 'r', encoding='utf-8') as f:
    content = f.read()
content = content.replace('ðŸ"—', '')
content = content.replace('âœ"', '<span style="font-size:48px; color:#00bfa5;">&#10003;</span>')
content = content.replace('âš ', 'Warning')
with open('customer-dashboard.html', 'w', encoding='utf-8') as f:
    f.write(content)

# skill-test.html  
with open('skill-test.html', 'r', encoding='utf-8') as f:
    content = f.read()
content = content.replace('ðŸ"´ Test Failed', 'Test Failed')
content = content.replace('âš ', 'Warning')
with open('skill-test.html', 'w', encoding='utf-8') as f:
    f.write(content)

# worker-dashboard.html
with open('worker-dashboard.html', 'r', encoding='utf-8') as f:
    content = f.read()
content = content.replace('ðŸ""<span class="notification-badge"', '<span class="notification-badge"')
content = content.replace('<span class="bell-ring">ðŸ""</span> <strong>', '<strong>')
content = content.replace('ðŸ"°  Beginner', 'Beginner')
content = content.replace('<span class="emergency-banner-icon">ðŸ""</span>', '<span class="emergency-banner-icon"></span>')
content = content.replace('>âœ" Accept Job', '>✓ Accept Job')
with open('worker-dashboard.html', 'w', encoding='utf-8') as f:
    f.write(content)

print('All files fixed successfully!')
