package p446w1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p010B0.AbstractC0144e0;
import p010B0.AbstractC0172u;
import p086J4.AbstractC1315o;
import p086J4.InterfaceC1306f;
import p095K4.AbstractC1399E;
import p095K4.AbstractC1415V;
import p095K4.AbstractC1451w;

/* JADX INFO: renamed from: w1.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C7666g implements InterfaceC7670k {

    /* JADX INFO: renamed from: p */
    private static final AbstractC1415V f32938p = AbstractC1415V.m6526d().m6530f(new InterfaceC1306f() { // from class: w1.f
        @Override // p086J4.InterfaceC1306f
        public final Object apply(Object obj) {
            return Long.valueOf(C7666g.m35331d(((C7664e) obj).f32935b));
        }
    });

    /* JADX INFO: renamed from: n */
    private final AbstractC1451w f32939n;

    /* JADX INFO: renamed from: o */
    private final long[] f32940o;

    /* JADX WARN: Code duplicated, block: B:24:0x00b0  */
    public C7666g(List list) {
        if (list.size() == 1) {
            C7664e c7664e = (C7664e) AbstractC1399E.m6388g(list);
            long jM35331d = m35331d(c7664e.f32935b);
            if (c7664e.f32936c == -9223372036854775807L) {
                this.f32939n = AbstractC1451w.m6716C(c7664e.f32934a);
                this.f32940o = new long[]{jM35331d};
                return;
            } else {
                this.f32939n = AbstractC1451w.m6717D(c7664e.f32934a, AbstractC1451w.m6715B());
                this.f32940o = new long[]{jM35331d, c7664e.f32936c + jM35331d};
                return;
            }
        }
        long[] jArr = new long[list.size() * 2];
        this.f32940o = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        AbstractC1451w abstractC1451wM6723J = AbstractC1451w.m6723J(f32938p, list);
        int i8 = 0;
        for (int i9 = 0; i9 < abstractC1451wM6723J.size(); i9++) {
            C7664e c7664e2 = (C7664e) abstractC1451wM6723J.get(i9);
            long jM35331d2 = m35331d(c7664e2.f32935b);
            long j8 = c7664e2.f32936c + jM35331d2;
            if (i8 != 0) {
                int i10 = i8 - 1;
                long j9 = this.f32940o[i10];
                if (j9 < jM35331d2) {
                    this.f32940o[i8] = jM35331d2;
                    arrayList.add(c7664e2.f32934a);
                    i8++;
                } else if (j9 == jM35331d2 && ((AbstractC1451w) arrayList.get(i10)).isEmpty()) {
                    arrayList.set(i10, c7664e2.f32934a);
                } else {
                    AbstractC0172u.m613h("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                    this.f32940o[i10] = jM35331d2;
                    arrayList.set(i10, c7664e2.f32934a);
                }
            } else {
                this.f32940o[i8] = jM35331d2;
                arrayList.add(c7664e2.f32934a);
                i8++;
            }
            if (c7664e2.f32936c != -9223372036854775807L) {
                this.f32940o[i8] = j8;
                arrayList.add(AbstractC1451w.m6715B());
                i8++;
            }
        }
        this.f32939n = AbstractC1451w.m6729x(arrayList);
    }

    /* JADX INFO: renamed from: d */
    private static long m35331d(long j8) {
        if (j8 == -9223372036854775807L) {
            return 0L;
        }
        return j8;
    }

    @Override // p446w1.InterfaceC7670k
    /* JADX INFO: renamed from: b */
    public int mo1059b(long j8) {
        int iM381d = AbstractC0144e0.m381d(this.f32940o, j8, false, false);
        if (iM381d < this.f32939n.size()) {
            return iM381d;
        }
        return -1;
    }

    @Override // p446w1.InterfaceC7670k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public AbstractC1451w mo1061i(long j8) {
        int iM393h = AbstractC0144e0.m393h(this.f32940o, j8, true, false);
        return iM393h == -1 ? AbstractC1451w.m6715B() : (AbstractC1451w) this.f32939n.get(iM393h);
    }

    @Override // p446w1.InterfaceC7670k
    /* JADX INFO: renamed from: f */
    public long mo1060f(int i8) {
        AbstractC1315o.m5650d(i8 < this.f32939n.size());
        return this.f32940o[i8];
    }

    @Override // p446w1.InterfaceC7670k
    /* JADX INFO: renamed from: j */
    public int mo1062j() {
        return this.f32939n.size();
    }
}
