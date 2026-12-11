# Ways to Climb — DP Problem + Auto-Grader

**Topics:** `dynamic-programming` `java` `github-actions`

## Description
Seorang anak dapat naik tangga dengan mengambil **1 atau 2 anak tangga** dalam satu langkah. Diberikan jumlah anak tangga `N`, hitunglah **berapa banyak cara berbeda** untuk naik ke atas tangga tersebut.

**Contoh:**
- N = 1 → 1 cara: `[1]`
- N = 2 → 2 cara: `[1,1]` dan `[2]`
- N = 3 → 3 cara: `[1,1,1]`, `[1,2]`, `[2,1]`

## Input Format
- Baris pertama: integer `T` (jumlah test case, 1 ≤ T ≤ 50)
- T baris berikutnya: integer `N` (0 ≤ N ≤ 40)

## Output Format
Untuk setiap test case, cetak **satu baris** dengan format:

```
N: X cara
```

- `N` adalah jumlah anak tangga dari input, `X` adalah banyaknya cara berbeda.
- Urutan baris output sama dengan urutan input.
- **Tanpa baris kosong di akhir output** (*no trailing blank line*): baris terakhir tidak diikuti newline.

**Contoh** (input `3 1 2 3`):
```
1: 1 cara
2: 2 cara
3: 3 cara
```

## Source Codes
- `App.java` → Class utama untuk menjalankan program
- `Program.java` → **Tempat kamu menulis logika penyelesaian**

## Test Cases
| No | Input (input*.txt)  | Expected Output (expected*.txt)                                                   | Keterangan               | Bobot |
|----|---------------------|-----------------------------------------------------------------------------------|--------------------------|-------|
| 1  | 3 1 2 3             | 1: 1 cara 2: 2 cara 3: 3 cara                                                     | Kasus dasar              | 10%   |
| 2  | 4 4 5 6 7           | 4: 5 cara 5: 8 cara 6: 13 cara 7: 21 cara                                         | Kasus Kecil              | 10%   |
| 3  | 3 0 1 2             | 0: 1 cara 1: 1 cara 2: 2 cara                                                     | Edge case (N=0)          | 12%   |
| 4  | 5 8 9 10 15 20      | 8: 34 cara 9: 55 cara 10: 89 cara 15: 987 cara 20: 10946 cara                     | Kasus Menengah           | 12%   |
| 5  | 3 25 30 35          | 25: 121393 cara 30: 1346269 cara 35: 14930352 cara                                | Angka besar              | 10%   |
| 6  | 2 40 0              | 40: 165580141 cara 0: 1 cara                                                      | Maksimal N + Edge        | 10%   |
| 7  | 6 11 12 13 14 16 18 | 11: 144 cara 12: 233 cara 13: 377 cara 14: 610 cara 16: 1597 cara 18: 4181 cara   | Variasi Menengah         | 9%    |
| 8  | 4 19 21 22 23       | 19: 6765 cara 21: 17711 cara 22: 28657 cara 23: 46368 cara                        | Validasi Fibonacci       | 9%    |
| 9  | 5 24 26 28 32 36    | 24: 75025 cara 26: 196418 cara 28: 514229 cara 32: 3524578 cara 36: 24157817 cara | Angka besar variasi      | 9%    |
| 10 | 3 37 38 39          | 37: 39088169 cara 38: 63245986 cara 39: 102334155 cara                            | Mendekati batas Maksimal | 9%    |

**Total Bobot: 100%**

## Catatan Penting
- Gunakan tipe data **`long`** karena nilai untuk N=40 mencapai 165.580.141
- N = 0 dianggap **1 cara** (tidak melakukan apa-apa)
- Karena N ≤ 40, **wajib** menggunakan Dynamic Programming atau Memoization
- Output harus **persis** sama (termasuk spasi dan kata "cara")
- Jangan gunakan rekursi polos, akan timeout (setiap test case dibatasi **2 detik** oleh `TestScript.sh`)

---

### **weights.txt** (10 baris)
10
10
12
12
10
10
9
9
9
9
