# Fungsi untuk Soal 1: Kelebihan Bahan Baku (f(x))
def f1(x, n=10):
    return 500 - x**3 + n * x

def f1_deriv(x, n=10):
    return -3 * x**2 + n

# Fungsi untuk Soal 2: Kecepatan Roket (v(t))
def v(t, n=10):
    return 50 + n * t - 5 * t**2

def v_deriv(t, n=10):
    return n - 10 * t

# Metode Biseksi
def bisection_method(func, a, b, tolerance=0.01, max_iter=100):
    errors = []
    for i in range(max_iter):
        c = (a + b) / 2
        fc = func(c)
        if func(a) * fc < 0:
            b = c
        else:
            a = c
        error = abs((b - a) / c) * 100
        errors.append(error)
        print(f"Iterasi {i+1}: c = {c}, Error = {error}%")
        if error < tolerance:
            return c, errors
    return c, errors

# Metode Newton-Raphson
def newton_raphson(func, deriv, x0, tolerance=0.01, max_iter=100):
    errors = []
    x = x0
    for i in range(max_iter):
        x_new = x - func(x) / deriv(x)
        error = abs((x_new - x) / x_new) * 100
        errors.append(error)
        print(f"Iterasi {i+1}: x = {x_new}, Error = {error}%")
        if error < tolerance:
            return x_new, errors
        x = x_new
    return x, errors

# Metode Fixed Point
def fixed_point_method(func, g, x0, tolerance=0.01, max_iter=100):
    errors = []
    x = x0
    for i in range(max_iter):
        x_new = g(x)
        error = abs((x_new - x) / x_new) * 100
        errors.append(error)
        print(f"Iterasi {i+1}: x = {x_new}, Error = {error}%")
        if error < tolerance:
            return x_new, errors
        x = x_new
    return x, errors

# Fungsi g(x) untuk metode Fixed Point pada Soal 1
def g1(x):
    return (500 + 10 * x) ** (1 / 3)

# Fungsi g(t) untuk metode Fixed Point pada Soal 2
def g2(t):
    return (50 + 10 * t) / 5

# Metode Regula Falsi
def regula_falsi(func, a, b, tolerance=0.01, max_iter=100):
    errors = []
    for i in range(max_iter):
        c = b - func(b) * (b - a) / (func(b) - func(a))
        error = abs((c - b) / c) * 100
        errors.append(error)
        print(f"Iterasi {i+1}: c = {c}, Error = {error}%")
        if error < tolerance:
            return c, errors
        if func(a) * func(c) < 0:
            b = c
        else:
            a = c
    return c, errors

# Panggilan fungsi untuk Soal 1
a, b = 5, 10  # interval untuk metode Biseksi dan Regula Falsi
x0 = 5  # nilai awal untuk metode Newton-Raphson dan Fixed Point

print("Soal 1: Kelebihan Bahan Baku")
print("\nMetode Biseksi:")
root_bisection, errors_bisection = bisection_method(lambda x: f1(x, 10), a, b)

print("\nMetode Newton-Raphson:")
root_newton, errors_newton = newton_raphson(lambda x: f1(x, 10), lambda x: f1_deriv(x, 10), x0)

print("\nMetode Fixed Point:")
root_fixed_point, errors_fixed_point = fixed_point_method(lambda x: f1(x, 10), g1, x0)

print("\nMetode Regula Falsi:")
root_regula_falsi, errors_regula_falsi = regula_falsi(lambda x: f1(x, 10), a, b)

# Panggilan fungsi untuk Soal 2
t0, t1 = 0, 10  # interval untuk metode Biseksi dan Regula Falsi
t0_nr = 2  # nilai awal untuk Newton-Raphson dan Fixed Point

print("\nSoal 2: Kecepatan Roket")
print("\nMetode Biseksi:")
root_bisection_2, errors_bisection_2 = bisection_method(lambda t: v(t, 10), t0, t1)

print("\nMetode Newton-Raphson:")
root_newton_2, errors_newton_2 = newton_raphson(lambda t: v(t, 10), lambda t: v_deriv(t, 10), t0_nr)

print("\nMetode Fixed Point:")
root_fixed_point_2, errors_fixed_point_2 = fixed_point_method(lambda t: v(t, 10), g2, t0_nr)

print("\nMetode Regula Falsi:")
root_regula_falsi_2, errors_regula_falsi_2 = regula_falsi(lambda t: v(t, 10), t0, t1)
