package p398q7;

import p205W6.AbstractC2713a;
import p205W6.InterfaceC2721i;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: q7.N */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6999N extends AbstractC2713a {

    /* JADX INFO: renamed from: p */
    public static final a f30693p = new a(null);

    /* JADX INFO: renamed from: o */
    private final String f30694o;

    /* JADX INFO: renamed from: q7.N$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements InterfaceC2721i.c {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    public C6999N(String str) {
        super(f30693p);
        this.f30694o = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6999N) && AbstractC6232n.m30999a(this.f30694o, ((C6999N) obj).f30694o);
    }

    public int hashCode() {
        return this.f30694o.hashCode();
    }

    public String toString() {
        return "CoroutineName(" + this.f30694o + ')';
    }
}
