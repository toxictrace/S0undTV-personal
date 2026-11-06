package p039E2;

import com.airbnb.lottie.C4414o;
import p030D2.C0309b;
import p030D2.InterfaceC0322o;
import p048F2.AbstractC0474b;
import p447w2.C7698i;
import p465y2.C7906n;
import p465y2.InterfaceC7895c;

/* JADX INFO: renamed from: E2.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0385k implements InterfaceC0377c {

    /* JADX INFO: renamed from: a */
    private final String f1543a;

    /* JADX INFO: renamed from: b */
    private final a f1544b;

    /* JADX INFO: renamed from: c */
    private final C0309b f1545c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC0322o f1546d;

    /* JADX INFO: renamed from: e */
    private final C0309b f1547e;

    /* JADX INFO: renamed from: f */
    private final C0309b f1548f;

    /* JADX INFO: renamed from: g */
    private final C0309b f1549g;

    /* JADX INFO: renamed from: h */
    private final C0309b f1550h;

    /* JADX INFO: renamed from: i */
    private final C0309b f1551i;

    /* JADX INFO: renamed from: j */
    private final boolean f1552j;

    /* JADX INFO: renamed from: k */
    private final boolean f1553k;

    /* JADX INFO: renamed from: E2.k$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum a {
        STAR(1),
        POLYGON(2);


        /* JADX INFO: renamed from: n */
        private final int f1557n;

        a(int i8) {
            this.f1557n = i8;
        }

        /* JADX INFO: renamed from: f */
        public static a m1729f(int i8) {
            for (a aVar : values()) {
                if (aVar.f1557n == i8) {
                    return aVar;
                }
            }
            return null;
        }
    }

    public C0385k(String str, a aVar, C0309b c0309b, InterfaceC0322o interfaceC0322o, C0309b c0309b2, C0309b c0309b3, C0309b c0309b4, C0309b c0309b5, C0309b c0309b6, boolean z8, boolean z9) {
        this.f1543a = str;
        this.f1544b = aVar;
        this.f1545c = c0309b;
        this.f1546d = interfaceC0322o;
        this.f1547e = c0309b2;
        this.f1548f = c0309b3;
        this.f1549g = c0309b4;
        this.f1550h = c0309b5;
        this.f1551i = c0309b6;
        this.f1552j = z8;
        this.f1553k = z9;
    }

    @Override // p039E2.InterfaceC0377c
    /* JADX INFO: renamed from: a */
    public InterfaceC7895c mo1306a(C4414o c4414o, C7698i c7698i, AbstractC0474b abstractC0474b) {
        return new C7906n(c4414o, abstractC0474b, this);
    }

    /* JADX INFO: renamed from: b */
    public C0309b m1717b() {
        return this.f1548f;
    }

    /* JADX INFO: renamed from: c */
    public C0309b m1718c() {
        return this.f1550h;
    }

    /* JADX INFO: renamed from: d */
    public String m1719d() {
        return this.f1543a;
    }

    /* JADX INFO: renamed from: e */
    public C0309b m1720e() {
        return this.f1549g;
    }

    /* JADX INFO: renamed from: f */
    public C0309b m1721f() {
        return this.f1551i;
    }

    /* JADX INFO: renamed from: g */
    public C0309b m1722g() {
        return this.f1545c;
    }

    /* JADX INFO: renamed from: h */
    public InterfaceC0322o m1723h() {
        return this.f1546d;
    }

    /* JADX INFO: renamed from: i */
    public C0309b m1724i() {
        return this.f1547e;
    }

    /* JADX INFO: renamed from: j */
    public a m1725j() {
        return this.f1544b;
    }

    /* JADX INFO: renamed from: k */
    public boolean m1726k() {
        return this.f1552j;
    }

    /* JADX INFO: renamed from: l */
    public boolean m1727l() {
        return this.f1553k;
    }
}
