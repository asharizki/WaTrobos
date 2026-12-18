# WhatsApp Messenger 2.26.49.93 — WaTrobos 1.0.21

Tanggal pemeriksaan: 18 Desember 2026. Perangkat: Xiaomi 13T, Android 16, Vector.
APK WhatsApp diambil dari perangkat, versionCode 264909300.
Dukungan ini hanya untuk build tepat 2.26.49.93, bukan seluruh seri 2.26.49.xx.

## Pemetaan yang diperiksa di DEX

- FMessage X.17N; key X.1yK; helper key asli X.1Bw.A00.
- FStatus X.Ga3; key X.FE2; media status X.FIm.
- Anti-hapus status masuk X.GLq.A03: key sasaran pada argumen 2; status sendiri tidak diblokir.
- Formatter waktu X.EjS.A04(X.0Ef, Calendar).
- Daftar percakapan ConversationsFragment.A1m, bukan getter delegasi B3A.
- Builder audio X.86Q.A01: statis, 11 argumen; receiver native tetap disimpan pada argumen 5.
- Metadata X.20l, media X.Ehe.A0A(File), durasi X.O0K.A01(File).
- Grup X.ORs, enqueue X.8rG.A02; audiens X.969, distribusi X.3LC lewat X.7kQ.A01.
- Composer: metode kirim A08, penerima A03, delivery A0i, distribusi A0h.
- Callback tampilan composer sekarang (View, Bundle), bukan (Bundle, View).

## Pengujian

39 unit test lulus. 16 kontrak DEX utama diperiksa secara statis.
Hasil pengujian perangkat akhir dicatat bersama paket lokal dalam berkas Hasil-Uji.json.
Pengiriman pesan/status, efek privasi jaringan, rekaman panggilan, dan penghapusan
status dari perangkat pengirim tidak dijalankan otomatis. Tidak ada klaim bahwa
semua fitur telah diuji end-to-end.

## Rollback

APK 1.0.20 disimpan lokal sebelum pembaruan. Backup source sebelum 1.0.21 tersedia
di direktori kerja kompatibilitas. Instal ulang dengan sertifikat asli; jangan hapus
data WhatsApp. Karena WhatsApp di HP sudah 2.26.49.93, modul 1.0.20 akan kembali
menolak build ini. Jangan downgrade WhatsApp secara paksa tanpa backup data.
