import matplotlib.pyplot as plt
import csv

methods = []
times = []

with open('result.csv', 'r') as file:
    reader = csv.DictReader(file)
    for row in reader:
        methods.append(row['Method'])
        times.append(int(row['Time(ms)']))

plt.bar(methods, times)
plt.xlabel("Method")
plt.ylabel("Time (ms)")
plt.title("Single Thread vs Two Threads")
plt.show()
