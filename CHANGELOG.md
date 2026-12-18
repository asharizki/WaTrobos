# Riwayat WaTrobos

## 1.0.21 — 18 Desember 2026

- Tambahkan dukungan tepat WhatsApp Messenger 2.26.49.93 tanpa mengizinkan build lain yang belum diperiksa.
- Sesuaikan adapter status audio dengan builder statis 11 parameter, metadata/media, audiens, dan callback tampilan baru.
- Migrasikan key pesan asli, formatter waktu/detik, getter daftar Chat/Grup, dan hook anti-hapus status masuk.
- Hilangkan ketergantungan tab pada anchor free-space usang yang tidak dipakai untuk memasang hook badge.
- Pertahankan perbaikan unduh/bagikan status dan pemetaan WhatsApp versi sebelumnya.
- 39 unit test lulus. Batas uji perangkat dicatat di docs/compat-2.26.49.93.md.

## 1.0.20 — 17 Desember 2026

- Sesuaikan hook anti-hapus status masuk pada WhatsApp Messenger 2.26.48.74; jangan lagi memilih helper penghapusan status sendiri.
- Ambil key status asli, bukan key amplop perintah hapus.
- Pertahankan status meskipun pembuatan penanda penghapusan gagal; mode nonaktif dan status sendiri tetap mengikuti WhatsApp.

## 1.0.19 — 17 Desember 2026

- Pulihkan menu Unduh dan Bagikan status pada WhatsApp Messenger 2.26.48.74 dengan membaca objek status langsung maupun pembungkus versi sebelumnya.
- Pilih status berdasarkan indeks asli; objek yang tidak dikenali tidak menggeser sasaran unduhan.
- Cegah satu penyedia menu bermasalah membatalkan seluruh menu tambahan status.

## 1.0.18 — 10 Desember 2026

- Tambahkan dukungan tepat WhatsApp Messenger 2.26.48.74.
- Sesuaikan adapter audio status, key pesan asli, dan getter daftar percakapan yang berpindah lagi.
- Perbaiki resolver formatter waktu/detik yang tidak lagi memakai anchor angka lama.
- Pertahankan perbaikan ruang kosong Chat/Grup dan dukungan versi sebelumnya.
- 28 unit test lulus; draf audio 90 detik berhasil dibagi menjadi tiga grup native tanpa publikasi status.

## 1.0.17 — 26 November 2026

- Hilangkan ruang kosong bekas baris filter di tab Chat/Grup pada WhatsApp 2.26.46.82 saat filter dinonaktifkan.
- Pertahankan pencarian, Diarsipkan, isi percakapan, dan layout saat filter diaktifkan.

## 1.0.16 — 26 November 2026

- Tambahkan dukungan tepat WhatsApp Messenger 2.26.46.82; versi lain tidak otomatis diizinkan.
- Migrasikan kelas pembuat media dan adapter audiens/durasi status audio ke struktur WA baru.
- Perbaiki resolver daftar percakapan yang pindah ke superclass, crash tab Grup, dan helper key asli pesan.
- Periksa resolver sebelum mengubah daftar tab agar kegagalan tidak menyisakan pemasangan parsial.
- Pertahankan pemetaan WhatsApp versi lama dan perbarui daftar dukungan/panduan penjadwal.
- Tambahkan regresi untuk menolak build 2.26.46 lain yang belum diperiksa.

## 1.0.15 — 21 November 2026

- Tambahkan dukungan untuk WhatsApp Messenger 2.26.44.92.
- Pemetaan kelas status suara otomatis, unduh dan bagikan status, serta penjadwal pesan
  diverifikasi ulang pada 2.26.44.92 dan tetap memakai pemetaan 2.26.44.90.
- Modul sebelumnya menolak berjalan pada 2.26.44.92 sehingga seluruh hook tidak dimuat.

## 1.0.14 — 16 November 2026

- Perbaiki pencarian media untuk Unduh Status dan Bagikan Status pada WhatsApp Messenger 2.26.44.90.
- Lewati file media kosong, sementara, atau yang masih berubah.
- Ganti toast setelah unduhan berhasil menjadi **Status sudah kedonlod tod**.

## 1.0.12 — 15 November 2026

- Arahkan tautan di halaman Tentang ke komunitas WaTrobos Indonesia dan repo GitHub WaTrobos.
- Tampilkan nama pengelola asHDEV.

## 1.0.11 — 15 November 2026

- Kelompokkan daftar kompatibilitas di Beranda berdasarkan seri dan tampilkan nomor build yang didukung.

## 1.0.10 — 15 November 2026

- Tambahkan dukungan untuk WhatsApp Messenger 2.26.44.90.
- Sesuaikan pemetaan status suara otomatis dan aktifkan penjadwal untuk versi ini.

## 1.0.9 — 7 November 2026

- Tambahkan dukungan khusus untuk WhatsApp Messenger 2.26.43.76.
- Sesuaikan adapter pemotongan status suara otomatis dan aktifkan penjadwal pada versi ini.

## 1.0.8 — 6 November 2026

- Pilih video dari galeri thumbnail Android, menggantikan pemilih dokumen.
- Filter hanya video; Photo Picker pada Android 13+, galeri ACTION_PICK pada perangkat lama.
- Label tombol diperbarui menjadi Pilih video dari galeri.
- Pemotongan, pratinjau dan batch status tetap sama.

## 1.0.7 — 6 November 2026

- Pemotong video status dengan pilihan 30/60/90 detik.
- Pemilih rentang angka/geser, pratinjau sumber, dan pembagian seluruh video otomatis.
- MP4 H.264/AAC; semua bagian diteruskan berurutan ke pratinjau status WhatsApp.
- Akses melalui Media dan menu tiga titik WhatsApp; sakelar aktif secara bawaan.
- Diuji dengan sumber 185 detik, pemotongan manual, dan batch tiga video di pratinjau.

## 1.0.6 — 6 November 2026

- Pemotong audio manual dengan titik mulai/selesai dan pratinjau rentang.
- Pembagian otomatis maksimal 30 detik per bagian, maksimal 20 bagian.
- Satu tindakan kirim WhatsApp mengantrekan semua bagian melalui kelompok native terpisah.
- Mempertahankan audiens, warna dan konteks kirim native; tidak menerbitkan saat impor.
- Verifikasi audio 90 detik dan potongan manual 40–50 detik pada perangkat.

## 1.0.5 — 5 November 2026

- Audio lokal menjadi draf status suara melalui tombol musik jingga.
- Konversi Opus mono 48 kHz dan waveform dari audio sumber.
- Batas 50 MB dan 30 detik pertama dengan konfirmasi untuk audio panjang.
- Diuji impor dan pemutaran draf pada WhatsApp 2.26.43.74; tidak menerbitkan status.

## 1.0.4 — 5 November 2026

- Chat terbaru pada pemilih tujuan jadwal menampilkan foto, nama, preview, waktu.

## 1.0.3 — 5 November 2026

- Pesan Terjadwal untuk chat pribadi pada WhatsApp 2.26.43.74.

## 1.0.2 — 5 November 2026

- Bagian Kontributor hanya menampilkan ASHA RIZKI dengan tautan Telegram
  https://t.me/ashrizki.
- Mengganti judul bagian menjadi Kontributor dan ikon tombol menjadi Telegram.
- Tidak mengubah hook atau aturan kompatibilitas WhatsApp dari 1.0.1.

## 1.0.1 — 5 November 2026

- Target baru: WhatsApp Messenger 2.26.43.74.
- Memperbaiki crash startup ketika tab Grup ditambahkan pada host baru.
- Memperbaiki pencarian judul tab dan menu pencarian pada struktur kelas Kotlin.
- Menambahkan pemeriksaan indeks pada pemetaan fragment tab.
- Mempertahankan package dan signing key untuk pembaruan tanpa uninstall.

## 1.0.0 — 5 November 2026

- Identitas WaTrobos dan Created by ASHA RIZKI.
- Dashboard dan ikon biru gelap–jingga.
- Basis WaEnhancer lokal dengan dukungan Messenger 2.26.42.74.
