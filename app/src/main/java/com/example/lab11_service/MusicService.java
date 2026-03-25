package com.example.lab11_service;

import android.app.Service;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.IBinder;

public class MusicService extends Service {
    private MediaPlayer mediaPlayer;

    @Override
    public IBinder onBind(Intent intent) {
        return null; // Dùng cho Bound Service, bài này dùng Started Service nên return null
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        // R.raw.nhac chính là file mp3 bạn vừa ném vào thư mục raw ở Bước 1
        if (mediaPlayer == null) {
            mediaPlayer = MediaPlayer.create(this, R.raw.nhac);
            mediaPlayer.setLooping(true); // Cho lặp đi lặp lại
        }
        mediaPlayer.start();

        // Trả về START_STICKY để lỡ hệ thống có kill service thì nó sẽ tự mọc lại
        return START_STICKY;
    }

    @Override
    public void onDestroy() {
        // Khi người dùng bấm nút Stop, phải tắt nhạc và giải phóng bộ nhớ
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
        }
        super.onDestroy();
    }
}
