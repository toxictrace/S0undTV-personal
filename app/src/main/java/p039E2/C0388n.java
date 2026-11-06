package p039E2;

import com.airbnb.lottie.C4414o;
import p030D2.InterfaceC0322o;
import p048F2.AbstractC0474b;
import p447w2.C7698i;
import p465y2.C7909q;
import p465y2.InterfaceC7895c;

/* JADX INFO: renamed from: E2.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0388n implements InterfaceC0377c {

    /* JADX INFO: renamed from: a */
    private final String f1568a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC0322o f1569b;

    public C0388n(String str, InterfaceC0322o interfaceC0322o) {
        this.f1568a = str;
        this.f1569b = interfaceC0322o;
    }

    @Override // p039E2.InterfaceC0377c
    /* JADX INFO: renamed from: a */
    public InterfaceC7895c mo1306a(C4414o c4414o, C7698i c7698i, AbstractC0474b abstractC0474b) {
        return new C7909q(c4414o, abstractC0474b, this);
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC0322o m1740b() {
        return this.f1569b;
    }

    /* JADX INFO: renamed from: c */
    public String m1741c() {
        return this.f1568a;
    }
}
