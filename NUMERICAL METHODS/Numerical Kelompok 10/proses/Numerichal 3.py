# Fungsi dan turunan dengan nilai n = 10
def f1(x, n=10):
    return 500 - x**3 + n * x

def f1_deriv(x, n=10):
    return -3 * x**2 + n

def v(t, n=10):
    return 50 + n * t - 5 * t**2

def v_deriv(t, n=10):
    return n - 10 * t

# Metode Biseksi
def bisection_method(func, a, b, tolerance=0.01, max_iter=1000):
    print("Metode Biseksi")
    print("Iterasi | C       | Error (%)")
    errors = []
    for i in range(max_iter):
        c = (a + b) / 2
        fc = func(c)
        if func(a) * fc < 0:
            b = c
        else:
            a = c
        error = abs((b - a) / c) * 100 if c != 0 else 0
        errors.append(error)
        print(f"{i+1:<8} | {c:<8.5f} | {error:<10.5f}")
        if error < tolerance:
            break
    print("\n")
    return c, errors

# Metode Newton-Raphson
def newton_raphson(func, deriv, x0, tolerance=0.01, max_iter=1000):
    print("Metode Newton-Raphson")
    print("Iterasi | x       | Error (%)")
    errors = []
    x = x0
    for i in range(max_iter):
        x_new = x - func(x) / deriv(x)
        error = abs((x_new - x) / x_new) * 100 if x_new != 0 else 0
        errors.append(error)
        print(f"{i+1:<8} | {x_new:<8.5f} | {error:<10.5f}")
        if error < tolerance:
            break
        x = x_new
    print("\n")
    return x_new, errors

# Metode Fixed point
def fixed_point(func, x0, tolerance=0.01, max_iter=1000):
    print("Metode Fixed point")
    print("Iterasi | x       | Error (%)")
    errors = []
    x = x0
    for i in range(max_iter):
        x_new = func(x)  # Menggunakan fungsi sebagai pembaruan
        error = abs((x_new - x) / x_new) * 100 if x_new != 0 else 0
        errors.append(error)
        print(f"{i+1:<8} | {x_new:<8.5f} | {error:<10.5f}")
        if error < tolerance:
            break
        x = x_new
    print("\n")
    return x_new, errors

# Metode Regula Falsi
def regula_falsi(func, a, b, tolerance=0.01, max_iter=1000):
    print("Metode Regula Falsi")
    print("Iterasi | C       | Error (%)")
    errors = []
    for i in range(max_iter):
        c = b - func(b) * (b - a) / (func(b) - func(a))
        error = abs((c - b) / c) * 100 if c != 0 else 0
        errors.append(error)
        print(f"{i+1:<8} | {c:<8.5f} | {error:<10.5f}")
        if error < tolerance:
            break
        if func(a) * func(c) < 0:
            b = c
        else:
            a = c
    print("\n")
    return c, errors

# Soal 1: Hitung jumlah karyawan
print("### Soal 1: Hitung Jumlah Karyawan ###\n")
a1, b1 = 5, 10
x0 = 5

print("Hasil Metode Biseksi:")
root_biseksi, errors_biseksi = bisection_method(f1, a1, b1)

print("Hasil Metode Newton-Raphson:")
root_newton, errors_newton = newton_raphson(f1, f1_deriv, x0)

# Menentukan fungsi untuk Metode Fixed point
def g(x):
    return (500 + 10 * x)**(1/3)

print("Hasil Metode Fixed point:")
root_fixed_point, errors_fixed_point = fixed_point(g, x0)

print("Hasil Metode Regula Falsi:")
root_regula_falsi, errors_regula_falsi = regula_falsi(f1, a1, b1)

# Soal 2: Hitung waktu roket berhenti
print("### Soal 2: Hitung Waktu Roket Berhenti ###\n")
t0, t1 = 0, 10

print("Hasil Metode Biseksi:")
root_biseksi_2, errors_biseksi_2 = bisection_method(v, t0, t1)

print("Hasil Metode Newton-Raphson:")
root_newton_2, errors_newton_2 = newton_raphson(v, v_deriv, t0)

print("Hasil Metode Fixed point:")
root_fixed_point_2, errors_fixed_point_2 = fixed_point(lambda t: (50 + 10 * t) / 5, t0)

print("Hasil Metode Regula Falsi:")
root_regula_falsi_2, errors_regula_falsi_2 = regula_falsi(v, t0, t1)

# Kesimpulan
print("### Kesimpulan ###")
print("1. Hasil jumlah karyawan untuk tidak ada kelebihan bahan baku:")
print(f" - Biseksi: {root_biseksi:.5f}")
print(f" - Newton-Raphson: {root_newton:.5f}")
print(f" - Fixed point: {root_fixed_point:.5f}")
print(f" - Regula Falsi: {root_regula_falsi:.5f}")
print("\n2. Hasil waktu roket berhenti:")
print(f" - Biseksi: {root_biseksi_2:.5f} detik")
print(f" - Newton-Raphson: {root_newton_2:.5f} detik")
print(f" - Fixed point: {root_fixed_point_2:.5f} detik")
print(f" - Regula Falsi: {root_regula_falsi_2:.5f} detik")
