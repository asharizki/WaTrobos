# WhatsApp 2.26.48.74 — WaTrobos 1.0.18

10 Desember 2026. Messenger com.whatsapp, bukan Business. Dukungan tepat build
2.26.48.74 (264807411); versi lain tidak otomatis diizinkan.

## Migrasi yang diperiksa pada DEX dari perangkat

- Builder audio X.7wp.A05; metadata X.1ad.
- Media X.7PN menggunakan constructor tanpa argumen, lalu A07(File).
- Durasi X.OZw.A01(File); grup X.9GH; antrean X.8kN.A02.
- Composer delivery berpindah ke A0h, provider X.8k9.A05 bertipe X.00v.
- Composer privacy berpindah ke A0g; resolver X.7P2.A0I dan audiens X.8zR.A07(X.4oc).
- Pengendali X.9DH memakai A09(File, byte[], long), dideteksi berdasarkan signature.
- Key pesan asli X.18A.A00(X.19Y), static, mempertahankan key asli pesan edit.
- Getter chat A31 kembali ke ConversationsFragment, berdampingan dengan B2s.
- Formatter waktu X.Hep.A04(X.0Ea, Calendar); anchor angka lama dipindah ke helper.
- Native DirectReplyService.onHandleIntent(Intent) tetap tersedia; penjadwal
  dibatasi pada versi host yang diperiksa. Pemetaan versi lama tetap dipertahankan.

## Hasil uji lokal

Xiaomi 13T / Android 16 / Vector. APK bertanda tangan kunci yang sama dipasang
sebagai pembaruan, tanpa uninstall atau hapus data. 28 unit test lulus.
69 entri FeatureRegistry dipertahankan; 6 library native identik dengan 1.0.17.
Ini membuktikan implementasi dipertahankan, bukan bahwa seluruh fitur diuji end-to-end.

- Proses terakhir berhasil memuat hook tanpa exception modul yang teramati,
  tanpa dialog ketidakcocokan versi.
- Chat -> Grup -> Chat: proses tetap, 8 baris terlihat di masing-masing tab,
  tidak ada irisan nama terlihat; daftar Chat sama saat kembali.
- Tidak ada wrapper filter kosong; jarak pencarian ke Diarsipkan 48 piksel.
- Format detik teramati pada 8 baris timestamp. Tidak mencatat nama/isi chat.
- Audio sintetis 90 detik berhasil dikonversi ke 3 draf 30 detik. Preflight native
  mencatat native groups=3; pergantian pratinjau ke bagian kedua berhasil.
  Tidak menekan tombol Kirim. Draf dibuang dan WAV uji dihapus.
- Penjadwal menampilkan Siap • WhatsApp 2.26.48.74; tidak membuat jadwal/pesan uji.
- Panel pemotong video berhasil dibuka. Tidak menjalankan pemotongan/publikasi video baru.

## Belum diuji end-to-end

Unduh/bagikan status, pengiriman pesan terjadwal, publikasi status audio/video,
rekaman panggilan, dan efek privasi terhadap tanda terima jaringan belum diuji
secara menyeluruh. Tidak menghubungi orang lain atau membuat status untuk pengujian.
Fitur yang dinonaktifkan pada pengaturan pengguna tidak dipaksa aktif untuk uji.

## Pemulihan

Nonaktifkan WaTrobos di Vector lalu mulai ulang WhatsApp bila bermasalah.
Backup APK 1.0.17, source yang diubah, dan pengaturan pribadi disimpan lokal
pada folder kerja compat-2.26.48.74; tidak disertakan pada ZIP source.
Jangan menghapus data WhatsApp. Android dapat menolak downgrade versionCode.
