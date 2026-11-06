package p186U5;

import android.app.Activity;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.os.Vibrator;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: renamed from: U5.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2554e {

    /* JADX INFO: renamed from: d */
    private static final String f10851d = "e";

    /* JADX INFO: renamed from: a */
    private final Context f10852a;

    /* JADX INFO: renamed from: b */
    private boolean f10853b = true;

    /* JADX INFO: renamed from: c */
    private boolean f10854c = false;

    public C2554e(Activity activity) {
        activity.setVolumeControlStream(3);
        this.f10852a = activity.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m12137a(MediaPlayer mediaPlayer) {
        mediaPlayer.stop();
        mediaPlayer.reset();
        mediaPlayer.release();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m12138b(MediaPlayer mediaPlayer, int i8, int i9) {
        Log.w(f10851d, "Failed to beep " + i8 + ", " + i9);
        mediaPlayer.stop();
        mediaPlayer.reset();
        mediaPlayer.release();
        return true;
    }

    /* JADX INFO: renamed from: c */
    public MediaPlayer m12139c() {
        MediaPlayer mediaPlayer = new MediaPlayer();
        mediaPlayer.setAudioAttributes(new AudioAttributes.Builder().setContentType(2).build());
        mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: U5.c
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer2) {
                C2554e.m12137a(mediaPlayer2);
            }
        });
        mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: U5.d
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer2, int i8, int i9) {
                return C2554e.m12138b(mediaPlayer2, i8, i9);
            }
        });
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = this.f10852a.getResources().openRawResourceFd(AbstractC2562m.f10893a);
            try {
                mediaPlayer.setDataSource(assetFileDescriptorOpenRawResourceFd.getFileDescriptor(), assetFileDescriptorOpenRawResourceFd.getStartOffset(), assetFileDescriptorOpenRawResourceFd.getLength());
                assetFileDescriptorOpenRawResourceFd.close();
                mediaPlayer.setVolume(0.1f, 0.1f);
                mediaPlayer.prepare();
                mediaPlayer.start();
                return mediaPlayer;
            } catch (Throwable th) {
                assetFileDescriptorOpenRawResourceFd.close();
                throw th;
            }
        } catch (IOException e9) {
            Log.w(f10851d, e9);
            mediaPlayer.reset();
            mediaPlayer.release();
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public synchronized void m12140d() {
        Vibrator vibrator;
        try {
            if (this.f10853b) {
                m12139c();
            }
            if (this.f10854c && (vibrator = (Vibrator) this.f10852a.getSystemService("vibrator")) != null) {
                vibrator.vibrate(200L);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m12141e(boolean z8) {
        this.f10853b = z8;
    }
}
