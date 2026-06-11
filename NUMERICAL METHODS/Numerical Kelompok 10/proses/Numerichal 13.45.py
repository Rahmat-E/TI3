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

# Penjelasan Metode
print("Program ini menggunakan empat metode pencarian akar, yaitu Biseksi, Newton-Raphson, Fixed Point, dan Regula Falsi.\n")

print("1. **Metode Biseksi**:")
print("   - Metode Biseksi bekerja dengan cara membagi dua interval setiap iterasi. Jika f(a) * f(b) < 0, maka terdapat akar di antara titik a dan b.")
print("   - Metode ini dijamin konvergen selama intervalnya valid, namun sering kali lambat dibandingkan metode lain karena membutuhkan banyak iterasi untuk mendekati akar.\n")

print("2. **Metode Newton-Raphson**:")
print("   - Newton-Raphson merupakan metode yang cepat karena menggunakan turunan untuk memperkirakan akar baru.")
print("   - Kecepatan konvergensi sangat tinggi, terutama jika titik awal (x0) berada dekat dengan akar. Namun, metode ini tidak selalu stabil, terutama jika titik awal terlalu jauh dari akar atau jika nilai turunan mendekati nol, yang dapat membuat metode ini gagal.\n")

print("3. **Metode Fixed Point**:")
print("   - Fixed Point adalah metode yang mengubah bentuk fungsi sehingga x = g(x), dan akar ditemukan dengan mencari titik tetap dari fungsi g.")
print("   - Metode ini dapat sangat sederhana, tetapi konvergensinya bergantung pada pemilihan fungsi g dan titik awal. Jika tidak dipilih dengan tepat, metode ini bisa divergen atau lambat.\n")

print("4. **Metode Regula Falsi**:")
print("   - Regula Falsi (Posisi Salah) lebih cepat dari Biseksi dan menjaga akar tetap berada dalam interval, mirip seperti Biseksi namun lebih efisien dalam mempersempit interval.")
print("   - Cocok untuk kasus di mana stabilitas penting, dan memiliki potensi konvergensi yang lebih cepat daripada Biseksi, tetapi tetap aman dari masalah konvergensi yang mungkin muncul di metode Newton-Raphson dan Fixed Point.\n")

print("**Kesimpulan:**")
print("   - Dari keempat metode ini, Newton-Raphson biasanya yang paling cepat jika perkiraan awal cukup dekat dengan akar.")
print("   - Biseksi dan Regula Falsi memberikan stabilitas lebih baik dengan memastikan akar tetap berada dalam interval.")
print("   - Fixed Point dapat menjadi pilihan sederhana tetapi harus hati-hati dalam memilih bentuk g agar konvergen.")
print("   - Grafik error memperlihatkan tingkat konvergensi relatif dari setiap metode. Metode dengan error yang turun lebih cepat menunjukkan konvergensi lebih efisien, sementara metode dengan kurva error lebih lambat biasanya lebih stabil.") 