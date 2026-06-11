import numpy as np
from scipy.interpolate import CubicSpline

# Soal 1: Interpolasi
# Data
x = np.array([100, 200, 300, 400, 500])
y = np.array([12, 14, 25, 27, 29])
x_target = 350

# 1. Newton Interpolation
def divided_diff(x, y):
    n = len(y)
    coef = np.zeros([n, n])
    coef[:, 0] = y

    for j in range(1, n):
        for i in range(n - j):
            coef[i, j] = (coef[i + 1, j - 1] - coef[i, j - 1]) / (x[i + j] - x[i])

    return coef[0, :]


def newton_interpolation(x, y, x_target):
    coef = divided_diff(x, y)
    n = len(coef)
    result = coef[0]
    for i in range(1, n):
        term = coef[i]
        for j in range(i):
            term *= (x_target - x[j])
        result += term
    return result


newton_result = newton_interpolation(x, y, x_target)

# 2. Lagrange Interpolation
def lagrange_interpolation(x, y, x_target):
    n = len(x)
    result = 0
    for i in range(n):
        term = y[i]
        for j in range(n):
            if i != j:
                term *= (x_target - x[j]) / (x[i] - x[j])
        result += term
    return result


lagrange_result = lagrange_interpolation(x, y, x_target)

# 3. Cubic Spline (Menggunakan library)
spline = CubicSpline(x, y)
spline_result = spline(x_target)

# Soal 2: SPL
# Matrices
m = 11
A = np.array([
    [m, 1, 1],
    [1, m, 1],
    [1, 1, m]
], dtype=float)
b = np.array([13, 13, 13], dtype=float)

# 1. Gauss Elimination with Back Substitution
def gauss_elimination_with_back_substitution(A, b):
    n = len(b)
    U = A.copy()
    b_upper = b.copy()

    # Eliminasi Gauss
    for i in range(n):
        for j in range(i + 1, n):
            factor = U[j, i] / U[i, i]
            U[j, i:] -= factor * U[i, i:]
            b_upper[j] -= factor * b_upper[i]

    # Substitusi Balik
    x = np.zeros_like(b)
    for i in range(n - 1, -1, -1):
        x[i] = (b_upper[i] - sum(U[i, j] * x[j] for j in range(i + 1, n))) / U[i, i]

    return x

gauss_elimination_result = gauss_elimination_with_back_substitution(A, b)

# 2. Gauss-Seidel Method
def gauss_seidel(A, b, tol=0.01, max_iter=100):
    n = len(b)
    x = np.zeros_like(b)
    for k in range(max_iter):
        x_new = np.copy(x)
        for i in range(n):
            s = sum(A[i, j] * x_new[j] for j in range(n) if j != i)
            x_new[i] = (b[i] - s) / A[i, i]
        if np.allclose(x, x_new, atol=tol, rtol=0):
            return x_new
        x = x_new
    return x


gauss_seidel_result = gauss_seidel(A.copy(), b.copy())

# 3. LU Decomposition
def lu_decomposition(A, b):
    n = len(A)
    L = np.zeros_like(A)
    U = np.zeros_like(A)

    for i in range(n):
        L[i, i] = 1
        for j in range(i, n):
            U[i, j] = A[i, j] - sum(L[i, k] * U[k, j] for k in range(i))
        for j in range(i + 1, n):
            L[j, i] = (A[j, i] - sum(L[j, k] * U[k, i] for k in range(i))) / U[i, i]

    # Solve Ly = b
    y = np.zeros_like(b)
    for i in range(n):
        y[i] = b[i] - sum(L[i, j] * y[j] for j in range(i))

    # Solve Ux = y
    x = np.zeros_like(b)
    for i in range(n - 1, -1, -1):
        x[i] = (y[i] - sum(U[i, j] * x[j] for j in range(i + 1, n))) / U[i, i]

    return x


lu_result = lu_decomposition(A.copy(), b.copy())

# Output Results
print("Soal 1: Interpolasi")
print(f"Newton: {newton_result:.4f} - (Menggunakan metode Newton, hasil ini didapatkan dengan membangun polinom interpolasi Newton berdasarkan perhitungan koefisien divided difference).")
print(f"Lagrange: {lagrange_result:.4f} - (Menggunakan metode Lagrange, hasil ini didapatkan dengan membangun polinom Lagrange tanpa membentuk matriks eksplisit).")
print(f"Spline: {spline_result:.4f} - (Menggunakan metode cubic spline, hasil ini lebih halus karena mempertimbangkan kontinuitas derivatif pertama dan kedua antara segmen data).")

print("\nSoal 2: SPL")
print(f"Gauss-Elimination with Back Substitution: {gauss_elimination_result} - (Hasil ini diperoleh dengan mengubah matriks menjadi bentuk segitiga atas melalui eliminasi Gauss, lalu menyelesaikan sistem dengan substitusi balik).")
print(f"Gauss-Seidel: {gauss_seidel_result} - (Hasil ini diperoleh melalui iterasi, di mana nilai-nilai solusi diperbarui hingga mendekati solusi dengan toleransi 1%. Perbedaan kecil dari hasil lain karena sifat metode ini yang mendekati solusi secara numerik).")
print(f"Dekomposisi LU: {lu_result} - (Hasil ini diperoleh dengan memecah matriks koefisien menjadi dua matriks (lower dan upper triangular) dan menyelesaikan dua sistem persamaan berturut-turut).")