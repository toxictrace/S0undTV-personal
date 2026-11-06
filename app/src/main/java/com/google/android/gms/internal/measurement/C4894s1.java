package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.s1 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4894s1 {

    /* JADX INFO: renamed from: a */
    final C4955z f21560a;

    /* JADX INFO: renamed from: b */
    final C4676T1 f21561b;

    /* JADX INFO: renamed from: c */
    final C4676T1 f21562c;

    /* JADX INFO: renamed from: d */
    final C4932w3 f21563d;

    public C4894s1() {
        C4955z c4955z = new C4955z();
        this.f21560a = c4955z;
        C4676T1 c4676t1 = new C4676T1(null, c4955z);
        this.f21562c = c4676t1;
        this.f21561b = c4676t1.m23998c();
        C4932w3 c4932w3 = new C4932w3();
        this.f21563d = c4932w3;
        c4676t1.m24000e("require", new C4647P7(c4932w3));
        c4932w3.m25047a("internal.platform", CallableC4741b1.f21298a);
        c4676t1.m24000e("runtime.counter", new C4811j(Double.valueOf(0.0d)));
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC4883r m24764a(C4676T1 c4676t1, C4517B3... c4517b3Arr) {
        InterfaceC4883r interfaceC4883rM24044b = InterfaceC4883r.f21544c;
        for (C4517B3 c4517b3 : c4517b3Arr) {
            interfaceC4883rM24044b = AbstractC4693V2.m24044b(c4517b3);
            AbstractC4913u2.m24973l(this.f21562c);
            if ((interfaceC4883rM24044b instanceof C4892s) || (interfaceC4883rM24044b instanceof C4874q)) {
                interfaceC4883rM24044b = this.f21560a.m25108b(c4676t1, interfaceC4883rM24044b);
            }
        }
        return interfaceC4883rM24044b;
    }
}
