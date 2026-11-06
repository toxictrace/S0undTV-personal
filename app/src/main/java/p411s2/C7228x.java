package p411s2;

import android.net.NetworkRequest;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p320i2.AbstractC6340v;

/* JADX INFO: renamed from: s2.x */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7228x {

    /* JADX INFO: renamed from: b */
    public static final a f31375b = new a(null);

    /* JADX INFO: renamed from: c */
    private static final String f31376c;

    /* JADX INFO: renamed from: a */
    private final Object f31377a;

    /* JADX INFO: renamed from: s2.x$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final String m34021a() {
            return C7228x.f31376c;
        }

        private a() {
        }
    }

    static {
        String strM31331i = AbstractC6340v.m31331i("NetworkRequestCompat");
        AbstractC6232n.m31002d(strM31331i, "tagWithPrefix(\"NetworkRequestCompat\")");
        f31376c = strM31331i;
    }

    public C7228x(Object obj) {
        this.f31377a = obj;
    }

    /* JADX INFO: renamed from: b */
    public final NetworkRequest m34020b() {
        return (NetworkRequest) this.f31377a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7228x) && AbstractC6232n.m30999a(this.f31377a, ((C7228x) obj).f31377a);
    }

    public int hashCode() {
        Object obj = this.f31377a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        return "NetworkRequestCompat(wrapped=" + this.f31377a + ')';
    }

    public /* synthetic */ C7228x(Object obj, int i8, AbstractC6226h abstractC6226h) {
        this((i8 & 1) != 0 ? null : obj);
    }
}
