package p039E2;

import com.airbnb.lottie.C4414o;
import p030D2.C0313f;
import p030D2.InterfaceC0322o;
import p048F2.AbstractC0474b;
import p447w2.C7698i;
import p465y2.C7898f;
import p465y2.InterfaceC7895c;

/* JADX INFO: renamed from: E2.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0376b implements InterfaceC0377c {

    /* JADX INFO: renamed from: a */
    private final String f1472a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC0322o f1473b;

    /* JADX INFO: renamed from: c */
    private final C0313f f1474c;

    /* JADX INFO: renamed from: d */
    private final boolean f1475d;

    /* JADX INFO: renamed from: e */
    private final boolean f1476e;

    public C0376b(String str, InterfaceC0322o interfaceC0322o, C0313f c0313f, boolean z8, boolean z9) {
        this.f1472a = str;
        this.f1473b = interfaceC0322o;
        this.f1474c = c0313f;
        this.f1475d = z8;
        this.f1476e = z9;
    }

    @Override // p039E2.InterfaceC0377c
    /* JADX INFO: renamed from: a */
    public InterfaceC7895c mo1306a(C4414o c4414o, C7698i c7698i, AbstractC0474b abstractC0474b) {
        return new C7898f(c4414o, abstractC0474b, this);
    }

    /* JADX INFO: renamed from: b */
    public String m1671b() {
        return this.f1472a;
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC0322o m1672c() {
        return this.f1473b;
    }

    /* JADX INFO: renamed from: d */
    public C0313f m1673d() {
        return this.f1474c;
    }

    /* JADX INFO: renamed from: e */
    public boolean m1674e() {
        return this.f1476e;
    }

    /* JADX INFO: renamed from: f */
    public boolean m1675f() {
        return this.f1475d;
    }
}
