a = int(input())
b = input().strip()

for ch in reversed(b):
    print(a * int(ch))

print(a * int(b))