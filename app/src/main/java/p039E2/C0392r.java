package p039E2;

import com.airbnb.lottie.C4414o;
import p030D2.C0315h;
import p048F2.AbstractC0474b;
import p447w2.C7698i;
import p465y2.C7910r;
import p465y2.InterfaceC7895c;

/* JADX INFO: renamed from: E2.r */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0392r implements InterfaceC0377c {

    /* JADX INFO: renamed from: a */
    private final String f1582a;

    /* JADX INFO: renamed from: b */
    private final int f1583b;

    /* JADX INFO: renamed from: c */
    private final C0315h f1584c;

    /* JADX INFO: renamed from: d */
    private final boolean f1585d;

    public C0392r(String str, int i8, C0315h c0315h, boolean z8) {
        this.f1582a = str;
        this.f1583b = i8;
        this.f1584c = c0315h;
        this.f1585d = z8;
    }

    @Override // p039E2.InterfaceC0377c
    /* JADX INFO: renamed from: a */
    public InterfaceC7895c mo1306a(C4414o c4414o, C7698i c7698i, AbstractC0474b abstractC0474b) {
        return new C7910r(c4414o, abstractC0474b, this);
    }

    /* JADX INFO: renamed from: b */
    public String m1756b() {
        return this.f1582a;
    }

    /* JADX INFO: renamed from: c */
    public C0315h m1757c() {
        return this.f1584c;
    }

    /* JADX INFO: renamed from: d */
    public boolean m1758d() {
        return this.f1585d;
    }

    public String toString() {
        return "ShapePath{name=" + this.f1582a + ", index=" + this.f1583b + '}';
    }
}
