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

    print("Proses perhitungan divided differences:")
    for j in range(1, n):
        for i in range(n - j):
            coef[i, j] = (coef[i + 1, j - 1] - coef[i, j - 1]) / (x[i + j] - x[i])
            print(f"coef[{i},{j}] = ({coef[i + 1, j - 1]} - {coef[i, j - 1]}) / ({x[i + j]} - {x[i]}) = {coef[i, j]}")

    return coef[0, :]

def newton_interpolation(x, y, x_target):
    coef = divided_diff(x, y)
    n = len(coef)
    result = coef[0]
    print("\nProses perhitungan interpolasi Newton:")
    print(f"P({x_target}) = {coef[0]}")
    for i in range(1, n):
        term = coef[i]
        for j in range(i):
            term *= (x_target - x[j])
            print(f"term *= ({x_target} - {x[j]}) -> term = {term}")
        result += term
        print(f"result += term -> result = {result}")
    return result

newton_result = newton_interpolation(x, y, x_target)

# 2. Lagrange Interpolation
def lagrange_interpolation(x, y, x_target):
    n = len(x)
    result = 0
    print("\nProses perhitungan interpolasi Lagrange:")
    for i in range(n):
        term = y[i]
        print(f"L_{i}(x):")
        for j in range(n):
            if i != j:
                term *= (x_target - x[j]) / (x[i] - x[j])
                print(f"term *= ({x_target} - {x[j]}) / ({x[i]} - {x[j]}) -> term = {term}")
        result += term
        print(f"result += term -> result = {result}")
    return result

lagrange_result = lagrange_interpolation(x, y, x_target)

# 3. Cubic Spline (Menggunakan library)
spline = CubicSpline(x, y)
spline_result = spline(x_target)
print("\nProses perhitungan cubic spline menggunakan library scipy (hasil dihitung langsung).")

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

    print("\nProses eliminasi Gauss:")
    # Eliminasi Gauss
    for i in range(n):
        for j in range(i + 1, n):
            factor = U[j, i] / U[i, i]
            print(f"factor = U[{j},{i}] / U[{i},{i}] = {factor}")
            U[j, i:] -= factor * U[i, i:]
            b_upper[j] -= factor * b_upper[i]
            print(f"U[{j},:] -> {U[j, :]}")
            print(f"b[{j}] -> {b_upper[j]}")

    # Substitusi Balik
    x = np.zeros_like(b)
    print("\nProses substitusi balik:")
    for i in range(n - 1, -1, -1):
        x[i] = (b_upper[i] - sum(U[i, j] * x[j] for j in range(i + 1, n))) / U[i, i]
        print(f"x[{i}] = ({b_upper[i]} - sum(U[{i},:] * x)) / U[{i},{i}] = {x[i]}")

    return x

gauss_elimination_result = gauss_elimination_with_back_substitution(A, b)

# 2. Gauss-Seidel Method
def gauss_seidel(A, b, tol=0.01, max_iter=100):
    n = len(b)
    x = np.zeros_like(b)
    print("\nProses iterasi Gauss-Seidel:")
    for k in range(max_iter):
        x_new = np.copy(x)
        for i in range(n):
            s = sum(A[i, j] * x_new[j] for j in range(n) if j != i)
            x_new[i] = (b[i] - s) / A[i, i]
            print(f"Iterasi {k}, x[{i}] = ({b[i]} - {s}) / {A[i, i]} = {x_new[i]}")
        if np.allclose(x, x_new, atol=tol, rtol=0):
            print("Konvergen pada iterasi ke-", k)
            return x_new
        x = x_new
    return x

gauss_seidel_result = gauss_seidel(A.copy(), b.copy())

# 3. LU Decomposition
def lu_decomposition(A, b):
    n = len(A)
    L = np.zeros_like(A)
    U = np.zeros_like(A)

    print("\nProses dekomposisi LU:")
    for i in range(n):
        L[i, i] = 1
        for j in range(i, n):
            U[i, j] = A[i, j] - sum(L[i, k] * U[k, j] for k in range(i))
            print(f"U[{i},{j}] = {U[i, j]}")
        for j in range(i + 1, n):
            L[j, i] = (A[j, i] - sum(L[j, k] * U[k, i] for k in range(i))) / U[i, i]
            print(f"L[{j},{i}] = {L[j, i]}")

    # Solve Ly = b
    y = np.zeros_like(b)
    print("\nProses penyelesaian Ly = b:")
    for i in range(n):
        y[i] = b[i] - sum(L[i, j] * y[j] for j in range(i))
        print(f"y[{i+1}] = {y[i]}")

    # Solve Ux = y
    x = np.zeros_like(b)
    print("\nProses penyelesaian Ux = y:")
    for i in range(n - 1, -1, -1):
        x[i] = (y[i] - sum(U[i, j] * x[j] for j in range(i + 1, n))) / U[i, i]
        print(f"x[{i+1}] = {x[i]}")

    return x

lu_result = lu_decomposition(A.copy(), b.copy())

# Output Results
print("\nSoal 1: Interpolasi")
print(f"Newton: {newton_result:.4f}")
print(f"Lagrange: {lagrange_result:.4f}")
print(f"Spline: {spline_result:.4f}")

print("\nSoal 2: SPL")
print(f"Gauss-Elimination with Back Substitution: {gauss_elimination_result}")
print(f"Gauss-Seidel: {gauss_seidel_result}")
print(f"Dekomposisi LU: {lu_result}")
