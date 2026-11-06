package p217Y0;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.opengl.Matrix;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import p010B0.AbstractC0165p;
import p010B0.AbstractC0172u;
import p010B0.C0127S;
import p086J4.AbstractC1315o;
import p208X0.InterfaceC2780z;
import p463y0.C7889x;

/* JADX INFO: renamed from: Y0.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C2939i implements InterfaceC2780z, InterfaceC2931a {

    /* JADX INFO: renamed from: v */
    private int f12334v;

    /* JADX INFO: renamed from: w */
    private SurfaceTexture f12335w;

    /* JADX INFO: renamed from: z */
    private byte[] f12338z;

    /* JADX INFO: renamed from: n */
    private final AtomicBoolean f12326n = new AtomicBoolean();

    /* JADX INFO: renamed from: o */
    private final AtomicBoolean f12327o = new AtomicBoolean(true);

    /* JADX INFO: renamed from: p */
    private final C2937g f12328p = new C2937g();

    /* JADX INFO: renamed from: q */
    private final C2933c f12329q = new C2933c();

    /* JADX INFO: renamed from: r */
    private final C0127S f12330r = new C0127S();

    /* JADX INFO: renamed from: s */
    private final C0127S f12331s = new C0127S();

    /* JADX INFO: renamed from: t */
    private final float[] f12332t = new float[16];

    /* JADX INFO: renamed from: u */
    private final float[] f12333u = new float[16];

    /* JADX INFO: renamed from: x */
    private volatile int f12336x = 0;

    /* JADX INFO: renamed from: y */
    private int f12337y = -1;

    /* JADX INFO: renamed from: h */
    private void m13656h(byte[] bArr, int i8, long j8) {
        byte[] bArr2 = this.f12338z;
        int i9 = this.f12337y;
        this.f12338z = bArr;
        if (i8 == -1) {
            i8 = this.f12336x;
        }
        this.f12337y = i8;
        if (i9 == i8 && Arrays.equals(bArr2, this.f12338z)) {
            return;
        }
        byte[] bArr3 = this.f12338z;
        C2935e c2935eM13640a = bArr3 != null ? AbstractC2936f.m13640a(bArr3, this.f12337y) : null;
        if (c2935eM13640a == null || !C2937g.m13647c(c2935eM13640a)) {
            c2935eM13640a = C2935e.m13636b(this.f12337y);
        }
        this.f12331s.m276a(j8, c2935eM13640a);
    }

    @Override // p217Y0.InterfaceC2931a
    /* JADX INFO: renamed from: a */
    public void mo13620a(long j8, float[] fArr) {
        this.f12329q.m13628e(j8, fArr);
    }

    /* JADX INFO: renamed from: c */
    public void m13657c(float[] fArr, boolean z8) {
        GLES20.glClear(16384);
        try {
            AbstractC0165p.m555c();
        } catch (AbstractC0165p.a e9) {
            AbstractC0172u.m609d("SceneRenderer", "Failed to draw a frame", e9);
        }
        if (this.f12326n.compareAndSet(true, false)) {
            ((SurfaceTexture) AbstractC1315o.m5662p(this.f12335w)).updateTexImage();
            try {
                AbstractC0165p.m555c();
            } catch (AbstractC0165p.a e10) {
                AbstractC0172u.m609d("SceneRenderer", "Failed to draw a frame", e10);
            }
            if (this.f12327o.compareAndSet(true, false)) {
                AbstractC0165p.m568p(this.f12332t);
            }
            long timestamp = this.f12335w.getTimestamp();
            Long l8 = (Long) this.f12330r.m278g(timestamp);
            if (l8 != null) {
                this.f12329q.m13626c(this.f12332t, l8.longValue());
            }
            C2935e c2935e = (C2935e) this.f12331s.m280j(timestamp);
            if (c2935e != null) {
                this.f12328p.m13650d(c2935e);
            }
        }
        Matrix.multiplyMM(this.f12333u, 0, fArr, 0, this.f12332t, 0);
        this.f12328p.m13648a(this.f12334v, this.f12333u, z8);
    }

    @Override // p208X0.InterfaceC2780z
    /* JADX INFO: renamed from: d */
    public void mo12970d(long j8, long j9, C7889x c7889x, MediaFormat mediaFormat) {
        this.f12330r.m276a(j9, Long.valueOf(j8));
        m13656h(c7889x.f34861G, c7889x.f34862H, j9);
    }

    @Override // p217Y0.InterfaceC2931a
    /* JADX INFO: renamed from: e */
    public void mo13621e() {
        this.f12330r.m277c();
        this.f12329q.m13627d();
        this.f12327o.set(true);
    }

    /* JADX INFO: renamed from: f */
    public SurfaceTexture m13658f() {
        try {
            GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
            AbstractC0165p.m555c();
            this.f12328p.m13649b();
            AbstractC0165p.m555c();
            this.f12334v = AbstractC0165p.m559g();
        } catch (AbstractC0165p.a e9) {
            AbstractC0172u.m609d("SceneRenderer", "Failed to initialize the renderer", e9);
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f12334v);
        this.f12335w = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: Y0.h
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                this.f12325n.f12326n.set(true);
            }
        });
        return this.f12335w;
    }

    /* JADX INFO: renamed from: g */
    public void m13659g(int i8) {
        this.f12336x = i8;
    }
}
