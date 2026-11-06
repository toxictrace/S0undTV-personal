package p039E2;

import android.graphics.Path;
import com.airbnb.lottie.C4414o;
import p030D2.C0308a;
import p030D2.C0311d;
import p048F2.AbstractC0474b;
import p447w2.C7698i;
import p465y2.C7899g;
import p465y2.InterfaceC7895c;

/* JADX INFO: renamed from: E2.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0390p implements InterfaceC0377c {

    /* JADX INFO: renamed from: a */
    private final boolean f1573a;

    /* JADX INFO: renamed from: b */
    private final Path.FillType f1574b;

    /* JADX INFO: renamed from: c */
    private final String f1575c;

    /* JADX INFO: renamed from: d */
    private final C0308a f1576d;

    /* JADX INFO: renamed from: e */
    private final C0311d f1577e;

    /* JADX INFO: renamed from: f */
    private final boolean f1578f;

    public C0390p(String str, boolean z8, Path.FillType fillType, C0308a c0308a, C0311d c0311d, boolean z9) {
        this.f1575c = str;
        this.f1573a = z8;
        this.f1574b = fillType;
        this.f1576d = c0308a;
        this.f1577e = c0311d;
        this.f1578f = z9;
    }

    @Override // p039E2.InterfaceC0377c
    /* JADX INFO: renamed from: a */
    public InterfaceC7895c mo1306a(C4414o c4414o, C7698i c7698i, AbstractC0474b abstractC0474b) {
        return new C7899g(c4414o, abstractC0474b, this);
    }

    /* JADX INFO: renamed from: b */
    public C0308a m1748b() {
        return this.f1576d;
    }

    /* JADX INFO: renamed from: c */
    public Path.FillType m1749c() {
        return this.f1574b;
    }

    /* JADX INFO: renamed from: d */
    public String m1750d() {
        return this.f1575c;
    }

    /* JADX INFO: renamed from: e */
    public C0311d m1751e() {
        return this.f1577e;
    }

    /* JADX INFO: renamed from: f */
    public boolean m1752f() {
        return this.f1578f;
    }

    public String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.f1573a + '}';
    }
}
