package p039E2;

import android.graphics.Path;
import com.airbnb.lottie.C4414o;
import p030D2.C0309b;
import p030D2.C0310c;
import p030D2.C0311d;
import p030D2.C0313f;
import p048F2.AbstractC0474b;
import p447w2.C7698i;
import p465y2.C7900h;
import p465y2.InterfaceC7895c;

/* JADX INFO: renamed from: E2.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0379e implements InterfaceC0377c {

    /* JADX INFO: renamed from: a */
    private final EnumC0381g f1479a;

    /* JADX INFO: renamed from: b */
    private final Path.FillType f1480b;

    /* JADX INFO: renamed from: c */
    private final C0310c f1481c;

    /* JADX INFO: renamed from: d */
    private final C0311d f1482d;

    /* JADX INFO: renamed from: e */
    private final C0313f f1483e;

    /* JADX INFO: renamed from: f */
    private final C0313f f1484f;

    /* JADX INFO: renamed from: g */
    private final String f1485g;

    /* JADX INFO: renamed from: h */
    private final C0309b f1486h;

    /* JADX INFO: renamed from: i */
    private final C0309b f1487i;

    /* JADX INFO: renamed from: j */
    private final boolean f1488j;

    public C0379e(String str, EnumC0381g enumC0381g, Path.FillType fillType, C0310c c0310c, C0311d c0311d, C0313f c0313f, C0313f c0313f2, C0309b c0309b, C0309b c0309b2, boolean z8) {
        this.f1479a = enumC0381g;
        this.f1480b = fillType;
        this.f1481c = c0310c;
        this.f1482d = c0311d;
        this.f1483e = c0313f;
        this.f1484f = c0313f2;
        this.f1485g = str;
        this.f1486h = c0309b;
        this.f1487i = c0309b2;
        this.f1488j = z8;
    }

    @Override // p039E2.InterfaceC0377c
    /* JADX INFO: renamed from: a */
    public InterfaceC7895c mo1306a(C4414o c4414o, C7698i c7698i, AbstractC0474b abstractC0474b) {
        return new C7900h(c4414o, c7698i, abstractC0474b, this);
    }

    /* JADX INFO: renamed from: b */
    public C0313f m1683b() {
        return this.f1484f;
    }

    /* JADX INFO: renamed from: c */
    public Path.FillType m1684c() {
        return this.f1480b;
    }

    /* JADX INFO: renamed from: d */
    public C0310c m1685d() {
        return this.f1481c;
    }

    /* JADX INFO: renamed from: e */
    public EnumC0381g m1686e() {
        return this.f1479a;
    }

    /* JADX INFO: renamed from: f */
    public String m1687f() {
        return this.f1485g;
    }

    /* JADX INFO: renamed from: g */
    public C0311d m1688g() {
        return this.f1482d;
    }

    /* JADX INFO: renamed from: h */
    public C0313f m1689h() {
        return this.f1483e;
    }

    /* JADX INFO: renamed from: i */
    public boolean m1690i() {
        return this.f1488j;
    }
}
