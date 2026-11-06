package p039E2;

import com.airbnb.lottie.C4414o;
import p030D2.C0309b;
import p030D2.C0321n;
import p048F2.AbstractC0474b;
import p447w2.C7698i;
import p465y2.C7908p;
import p465y2.InterfaceC7895c;

/* JADX INFO: renamed from: E2.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0387m implements InterfaceC0377c {

    /* JADX INFO: renamed from: a */
    private final String f1563a;

    /* JADX INFO: renamed from: b */
    private final C0309b f1564b;

    /* JADX INFO: renamed from: c */
    private final C0309b f1565c;

    /* JADX INFO: renamed from: d */
    private final C0321n f1566d;

    /* JADX INFO: renamed from: e */
    private final boolean f1567e;

    public C0387m(String str, C0309b c0309b, C0309b c0309b2, C0321n c0321n, boolean z8) {
        this.f1563a = str;
        this.f1564b = c0309b;
        this.f1565c = c0309b2;
        this.f1566d = c0321n;
        this.f1567e = z8;
    }

    @Override // p039E2.InterfaceC0377c
    /* JADX INFO: renamed from: a */
    public InterfaceC7895c mo1306a(C4414o c4414o, C7698i c7698i, AbstractC0474b abstractC0474b) {
        return new C7908p(c4414o, abstractC0474b, this);
    }

    /* JADX INFO: renamed from: b */
    public C0309b m1735b() {
        return this.f1564b;
    }

    /* JADX INFO: renamed from: c */
    public String m1736c() {
        return this.f1563a;
    }

    /* JADX INFO: renamed from: d */
    public C0309b m1737d() {
        return this.f1565c;
    }

    /* JADX INFO: renamed from: e */
    public C0321n m1738e() {
        return this.f1566d;
    }

    /* JADX INFO: renamed from: f */
    public boolean m1739f() {
        return this.f1567e;
    }
}
