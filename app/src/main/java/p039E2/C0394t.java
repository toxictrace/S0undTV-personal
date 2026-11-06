package p039E2;

import com.airbnb.lottie.C4414o;
import p030D2.C0309b;
import p048F2.AbstractC0474b;
import p447w2.C7698i;
import p465y2.C7913u;
import p465y2.InterfaceC7895c;

/* JADX INFO: renamed from: E2.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0394t implements InterfaceC0377c {

    /* JADX INFO: renamed from: a */
    private final String f1606a;

    /* JADX INFO: renamed from: b */
    private final a f1607b;

    /* JADX INFO: renamed from: c */
    private final C0309b f1608c;

    /* JADX INFO: renamed from: d */
    private final C0309b f1609d;

    /* JADX INFO: renamed from: e */
    private final C0309b f1610e;

    /* JADX INFO: renamed from: f */
    private final boolean f1611f;

    /* JADX INFO: renamed from: E2.t$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum a {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        /* JADX INFO: renamed from: f */
        public static a m1780f(int i8) {
            if (i8 == 1) {
                return SIMULTANEOUSLY;
            }
            if (i8 == 2) {
                return INDIVIDUALLY;
            }
            throw new IllegalArgumentException("Unknown trim path type " + i8);
        }
    }

    public C0394t(String str, a aVar, C0309b c0309b, C0309b c0309b2, C0309b c0309b3, boolean z8) {
        this.f1606a = str;
        this.f1607b = aVar;
        this.f1608c = c0309b;
        this.f1609d = c0309b2;
        this.f1610e = c0309b3;
        this.f1611f = z8;
    }

    @Override // p039E2.InterfaceC0377c
    /* JADX INFO: renamed from: a */
    public InterfaceC7895c mo1306a(C4414o c4414o, C7698i c7698i, AbstractC0474b abstractC0474b) {
        return new C7913u(abstractC0474b, this);
    }

    /* JADX INFO: renamed from: b */
    public C0309b m1773b() {
        return this.f1609d;
    }

    /* JADX INFO: renamed from: c */
    public String m1774c() {
        return this.f1606a;
    }

    /* JADX INFO: renamed from: d */
    public C0309b m1775d() {
        return this.f1610e;
    }

    /* JADX INFO: renamed from: e */
    public C0309b m1776e() {
        return this.f1608c;
    }

    /* JADX INFO: renamed from: f */
    public a m1777f() {
        return this.f1607b;
    }

    /* JADX INFO: renamed from: g */
    public boolean m1778g() {
        return this.f1611f;
    }

    public String toString() {
        return "Trim Path: {start: " + this.f1608c + ", end: " + this.f1609d + ", offset: " + this.f1610e + "}";
    }
}
