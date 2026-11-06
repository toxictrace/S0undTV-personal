package p145Q0;

import p010B0.AbstractC0144e0;
import p010B0.AbstractC0172u;
import p086J4.InterfaceC1306f;
import p095K4.AbstractC1402H;
import p095K4.AbstractC1451w;
import p463y0.C7857O;

/* JADX INFO: renamed from: Q0.r0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2093r0 {

    /* JADX INFO: renamed from: d */
    public static final C2093r0 f8998d = new C2093r0(new C7857O[0]);

    /* JADX INFO: renamed from: e */
    private static final String f8999e = AbstractC0144e0.m337I0(0);

    /* JADX INFO: renamed from: a */
    public final int f9000a;

    /* JADX INFO: renamed from: b */
    private final AbstractC1451w f9001b;

    /* JADX INFO: renamed from: c */
    private int f9002c;

    public C2093r0(C7857O... c7857oArr) {
        this.f9001b = AbstractC1451w.m6730y(c7857oArr);
        this.f9000a = c7857oArr.length;
        m10016e();
    }

    /* JADX INFO: renamed from: e */
    private void m10016e() {
        int i8 = 0;
        while (i8 < this.f9001b.size()) {
            int i9 = i8 + 1;
            for (int i10 = i9; i10 < this.f9001b.size(); i10++) {
                if (((C7857O) this.f9001b.get(i8)).equals(this.f9001b.get(i10))) {
                    AbstractC0172u.m609d("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i8 = i9;
        }
    }

    /* JADX INFO: renamed from: b */
    public C7857O m10017b(int i8) {
        return (C7857O) this.f9001b.get(i8);
    }

    /* JADX INFO: renamed from: c */
    public AbstractC1451w m10018c() {
        return AbstractC1451w.m6729x(AbstractC1402H.m6425i(this.f9001b, new InterfaceC1306f() { // from class: Q0.q0
            @Override // p086J4.InterfaceC1306f
            public final Object apply(Object obj) {
                return Integer.valueOf(((C7857O) obj).f34542c);
            }
        }));
    }

    /* JADX INFO: renamed from: d */
    public int m10019d(C7857O c7857o) {
        int iIndexOf = this.f9001b.indexOf(c7857o);
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        return -1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C2093r0.class == obj.getClass()) {
            C2093r0 c2093r0 = (C2093r0) obj;
            if (this.f9000a == c2093r0.f9000a && this.f9001b.equals(c2093r0.f9001b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f9002c == 0) {
            this.f9002c = this.f9001b.hashCode();
        }
        return this.f9002c;
    }

    public String toString() {
        return this.f9001b.toString();
    }
}
