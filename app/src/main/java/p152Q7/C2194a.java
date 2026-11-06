package p152Q7;

import p098K7.AbstractC1487h;
import p276d8.C5926h;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p379o7.C6815l;

/* JADX INFO: renamed from: Q7.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2194a {

    /* JADX INFO: renamed from: c */
    public static final a f9273c = new a(null);

    /* JADX INFO: renamed from: d */
    private static final C6815l f9274d = new C6815l("(\\..*)|(.*\\.)|((.*\\.)?[0-9]+)|((.*\\.)?0[xX][0-9a-fA-F]*)");

    /* JADX INFO: renamed from: a */
    private final String f9275a;

    /* JADX INFO: renamed from: b */
    private final C5926h f9276b;

    /* JADX INFO: renamed from: Q7.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C2194a m10339a(String str, C5926h c5926h) {
            AbstractC6232n.m31003e(str, "publicName");
            String strM6910k = AbstractC1487h.m6910k(str);
            AbstractC6226h abstractC6226h = null;
            if (strM6910k == null || AbstractC1487h.m6900a(strM6910k) || C2194a.f9274d.m32592b(strM6910k)) {
                return null;
            }
            return new C2194a(str, c5926h, abstractC6226h);
        }

        private a() {
        }
    }

    public /* synthetic */ C2194a(String str, C5926h c5926h, AbstractC6226h abstractC6226h) {
        this(str, c5926h);
    }

    /* JADX INFO: renamed from: b */
    public final C5926h m10337b() {
        return this.f9276b;
    }

    /* JADX INFO: renamed from: c */
    public final String m10338c() {
        return this.f9275a;
    }

    private C2194a(String str, C5926h c5926h) {
        this.f9275a = str;
        this.f9276b = c5926h;
    }
}
