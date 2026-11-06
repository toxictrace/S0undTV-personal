package p039E2;

import com.airbnb.lottie.C4414o;
import p030D2.C0309b;
import p030D2.InterfaceC0322o;
import p048F2.AbstractC0474b;
import p447w2.C7698i;
import p465y2.C7907o;
import p465y2.InterfaceC7895c;

/* JADX INFO: renamed from: E2.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0386l implements InterfaceC0377c {

    /* JADX INFO: renamed from: a */
    private final String f1558a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC0322o f1559b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC0322o f1560c;

    /* JADX INFO: renamed from: d */
    private final C0309b f1561d;

    /* JADX INFO: renamed from: e */
    private final boolean f1562e;

    public C0386l(String str, InterfaceC0322o interfaceC0322o, InterfaceC0322o interfaceC0322o2, C0309b c0309b, boolean z8) {
        this.f1558a = str;
        this.f1559b = interfaceC0322o;
        this.f1560c = interfaceC0322o2;
        this.f1561d = c0309b;
        this.f1562e = z8;
    }

    @Override // p039E2.InterfaceC0377c
    /* JADX INFO: renamed from: a */
    public InterfaceC7895c mo1306a(C4414o c4414o, C7698i c7698i, AbstractC0474b abstractC0474b) {
        return new C7907o(c4414o, abstractC0474b, this);
    }

    /* JADX INFO: renamed from: b */
    public C0309b m1730b() {
        return this.f1561d;
    }

    /* JADX INFO: renamed from: c */
    public String m1731c() {
        return this.f1558a;
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC0322o m1732d() {
        return this.f1559b;
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC0322o m1733e() {
        return this.f1560c;
    }

    /* JADX INFO: renamed from: f */
    public boolean m1734f() {
        return this.f1562e;
    }

    public String toString() {
        return "RectangleShape{position=" + this.f1559b + ", size=" + this.f1560c + '}';
    }
}
