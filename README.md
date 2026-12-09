## Daftar Endpoint

### Auth (Publik)
- `POST /api/auth/register` - Daftar user baru
- `POST /api/auth/login` - Login untuk mendapatkan token JWT

*(Catatan: Untuk semua endpoint di bawah ini, masukkan token pada bagian Authorization -> Bearer Token)*

### Kategori
- `POST /api/kategori` - Tambah kategori baru (`PEMASUKAN` / `PENGELUARAN`)
- `GET /api/kategori` - Lihat daftar kategori
- `PUT /api/kategori/{id}` - Update kategori
- `DELETE /api/kategori/{id}` - Hapus kategori

### Transaksi
- `POST /api/transaksi` - Catat transaksi baru
- `GET /api/transaksi` - Lihat semua riwayat transaksi
- `PUT /api/transaksi/{id}` - Update transaksi
- `DELETE /api/transaksi/{id}` - Hapus transaksi
- `GET /api/transaksi/ringkasan?bulan=12&tahun=2026` - Lihat ringkasan pemasukan, pengeluaran, dan sisa saldo per bulan

### Target Tabungan
- `POST /api/target-tabungan` - Buat target tabungan baru
- `GET /api/target-tabungan` - Lihat daftar target tabungan
- `POST /api/target-tabungan/{id}/setor` - Setor dana ke target tabungan
- `PUT /api/target-tabungan/{id}` - Update target tabungan
- `DELETE /api/target-tabungan/{id}` - Hapus target tabungan
