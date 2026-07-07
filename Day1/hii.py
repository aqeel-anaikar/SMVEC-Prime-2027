def isprme(n):
    for i in range(2,n):
        if n%i==0:
            return False
    return True

s=int(input())
e=int(input())
c=0           
for i in range(s,e-5):
    if isprme(i) and isprme(i+6):
        c+=1
print(c)


















# from math import sqrt


# n = 11
# flag = True
# for i in range(2,int(sqrt(n)+1)):
#     if n%i == 0:
#         print("Not a prime ")
#         flag = False;break;
# if flag:
#     print("Prime ")