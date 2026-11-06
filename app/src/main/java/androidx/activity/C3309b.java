package androidx.activity;

import android.window.BackEvent;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: androidx.activity.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3309b {

    /* JADX INFO: renamed from: e */
    public static final a f13342e = new a(null);

    /* JADX INFO: renamed from: a */
    private final float f13343a;

    /* JADX INFO: renamed from: b */
    private final float f13344b;

    /* JADX INFO: renamed from: c */
    private final float f13345c;

    /* JADX INFO: renamed from: d */
    private final int f13346d;

    /* JADX INFO: renamed from: androidx.activity.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    public C3309b(float f9, float f10, float f11, int i8) {
        this.f13343a = f9;
        this.f13344b = f10;
        this.f13345c = f11;
        this.f13346d = i8;
    }

    public String toString() {
        return "BackEventCompat{touchX=" + this.f13343a + ", touchY=" + this.f13344b + ", progress=" + this.f13345c + ", swipeEdge=" + this.f13346d + '}';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C3309b(BackEvent backEvent) {
        AbstractC6232n.m31003e(backEvent, "backEvent");
        C3308a c3308a = C3308a.f13341a;
        this(c3308a.m14787d(backEvent), c3308a.m14788e(backEvent), c3308a.m14785b(backEvent), c3308a.m14786c(backEvent));
    }
}
