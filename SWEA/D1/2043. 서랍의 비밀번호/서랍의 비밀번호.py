target, start = map(int, input().split())

count = 0
while True:
    count += 1
    if start == target:
        break
    start += 1
print(count)