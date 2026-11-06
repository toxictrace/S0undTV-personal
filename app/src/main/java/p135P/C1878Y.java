package p135P;

import android.view.MotionEvent;

/* JADX INFO: renamed from: P.Y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C1878Y {

    /* JADX INFO: renamed from: a */
    private final float[] f8153a = new float[20];

    /* JADX INFO: renamed from: b */
    private final long[] f8154b = new long[20];

    /* JADX INFO: renamed from: c */
    private float f8155c = 0.0f;

    /* JADX INFO: renamed from: d */
    private int f8156d = 0;

    /* JADX INFO: renamed from: e */
    private int f8157e = 0;

    C1878Y() {
    }

    /* JADX INFO: renamed from: b */
    private void m8939b() {
        this.f8156d = 0;
        this.f8155c = 0.0f;
    }

    /* JADX INFO: renamed from: e */
    private float m8940e() {
        long[] jArr;
        long j8;
        int i8 = this.f8156d;
        if (i8 < 2) {
            return 0.0f;
        }
        int i9 = this.f8157e;
        int i10 = ((i9 + 20) - (i8 - 1)) % 20;
        long j9 = this.f8154b[i9];
        while (true) {
            jArr = this.f8154b;
            j8 = jArr[i10];
            if (j9 - j8 <= 100) {
                break;
            }
            this.f8156d--;
            i10 = (i10 + 1) % 20;
        }
        int i11 = this.f8156d;
        if (i11 < 2) {
            return 0.0f;
        }
        if (i11 == 2) {
            int i12 = (i10 + 1) % 20;
            long j10 = jArr[i12];
            if (j8 == j10) {
                return 0.0f;
            }
            return this.f8153a[i12] / (j10 - j8);
        }
        float fAbs = 0.0f;
        int i13 = 0;
        for (int i14 = 0; i14 < this.f8156d - 1; i14++) {
            int i15 = i14 + i10;
            long[] jArr2 = this.f8154b;
            long j11 = jArr2[i15 % 20];
            int i16 = (i15 + 1) % 20;
            if (jArr2[i16] != j11) {
                i13++;
                float fM8941f = m8941f(fAbs);
                float f9 = this.f8153a[i16] / (this.f8154b[i16] - j11);
                fAbs += (f9 - fM8941f) * Math.abs(f9);
                if (i13 == 1) {
                    fAbs *= 0.5f;
                }
            }
        }
        return m8941f(fAbs);
    }

    /* JADX INFO: renamed from: f */
    private static float m8941f(float f9) {
        return (f9 < 0.0f ? -1.0f : 1.0f) * ((float) Math.sqrt(Math.abs(f9) * 2.0f));
    }

    /* JADX INFO: renamed from: a */
    void m8942a(MotionEvent motionEvent) {
        long eventTime = motionEvent.getEventTime();
        if (this.f8156d != 0 && eventTime - this.f8154b[this.f8157e] > 40) {
            m8939b();
        }
        int i8 = (this.f8157e + 1) % 20;
        this.f8157e = i8;
        int i9 = this.f8156d;
        if (i9 != 20) {
            this.f8156d = i9 + 1;
        }
        this.f8153a[i8] = motionEvent.getAxisValue(26);
        this.f8154b[this.f8157e] = eventTime;
    }

    /* JADX INFO: renamed from: c */
    void m8943c(int i8, float f9) {
        float fM8940e = m8940e() * i8;
        this.f8155c = fM8940e;
        if (fM8940e < (-Math.abs(f9))) {
            this.f8155c = -Math.abs(f9);
        } else if (this.f8155c > Math.abs(f9)) {
            this.f8155c = Math.abs(f9);
        }
    }

    /* JADX INFO: renamed from: d */
    float m8944d(int i8) {
        if (i8 != 26) {
            return 0.0f;
        }
        return this.f8155c;
    }
}
