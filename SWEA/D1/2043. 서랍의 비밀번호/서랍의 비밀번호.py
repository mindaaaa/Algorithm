target, start = map(int, input().split())

count = 0
for _ in range(start, target+1):
    count+=1
    
print(count)