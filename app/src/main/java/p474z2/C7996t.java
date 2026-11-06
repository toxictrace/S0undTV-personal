package p474z2;

import java.util.Collections;
import p093K2.C1387a;
import p093K2.C1389c;

/* JADX INFO: renamed from: z2.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7996t extends AbstractC7977a {

    /* JADX INFO: renamed from: i */
    private final Object f35429i;

    public C7996t(C1389c c1389c) {
        this(c1389c, null);
    }

    @Override // p474z2.AbstractC7977a
    /* JADX INFO: renamed from: c */
    float mo37426c() {
        return 1.0f;
    }

    @Override // p474z2.AbstractC7977a
    /* JADX INFO: renamed from: h */
    public Object mo37430h() {
        C1389c c1389c = this.f35354e;
        Object obj = this.f35429i;
        return c1389c.m6331b(0.0f, 0.0f, obj, obj, m37429f(), m37429f(), m37429f());
    }

    @Override // p474z2.AbstractC7977a
    /* JADX INFO: renamed from: i */
    Object mo37431i(C1387a c1387a, float f9) {
        return mo37430h();
    }

    @Override // p474z2.AbstractC7977a
    /* JADX INFO: renamed from: l */
    public void mo37434l() {
        if (this.f35354e != null) {
            super.mo37434l();
        }
    }

    @Override // p474z2.AbstractC7977a
    /* JADX INFO: renamed from: n */
    public void mo37436n(float f9) {
        this.f35353d = f9;
    }

    public C7996t(C1389c c1389c, Object obj) {
        super(Collections.EMPTY_LIST);
        m37437o(c1389c);
        this.f35429i = obj;
    }
}
