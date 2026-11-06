package p186U5;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import p424t6.C7364h;
import p424t6.C7365i;

/* JADX INFO: renamed from: U5.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2551b implements SensorEventListener {

    /* JADX INFO: renamed from: a */
    private C7364h f10846a;

    /* JADX INFO: renamed from: b */
    private C7365i f10847b;

    /* JADX INFO: renamed from: c */
    private Sensor f10848c;

    /* JADX INFO: renamed from: d */
    private Context f10849d;

    /* JADX INFO: renamed from: e */
    private Handler f10850e = new Handler();

    public C2551b(Context context, C7364h c7364h, C7365i c7365i) {
        this.f10849d = context;
        this.f10846a = c7364h;
        this.f10847b = c7365i;
    }

    /* JADX INFO: renamed from: b */
    private void m12134b(final boolean z8) {
        this.f10850e.post(new Runnable() { // from class: U5.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f10844n.f10846a.m34673t(z8);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public void m12135c() {
        if (this.f10847b.m34681d()) {
            SensorManager sensorManager = (SensorManager) this.f10849d.getSystemService("sensor");
            Sensor defaultSensor = sensorManager.getDefaultSensor(5);
            this.f10848c = defaultSensor;
            if (defaultSensor != null) {
                sensorManager.registerListener(this, defaultSensor, 3);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m12136d() {
        if (this.f10848c != null) {
            ((SensorManager) this.f10849d.getSystemService("sensor")).unregisterListener(this);
            this.f10848c = null;
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        float f9 = sensorEvent.values[0];
        if (this.f10846a != null) {
            if (f9 <= 45.0f) {
                m12134b(true);
            } else if (f9 >= 450.0f) {
                m12134b(false);
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i8) {
    }
}
