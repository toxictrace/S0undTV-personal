package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.L5 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4609L5 implements InterfaceC4952y5 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC4519B5 f21022a;

    /* JADX INFO: renamed from: b */
    private final String f21023b;

    /* JADX INFO: renamed from: c */
    private final Object[] f21024c;

    /* JADX INFO: renamed from: d */
    private final int f21025d;

    C4609L5(InterfaceC4519B5 interfaceC4519B5, String str, Object[] objArr) {
        this.f21022a = interfaceC4519B5;
        this.f21023b = str;
        this.f21024c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f21025d = cCharAt;
            return;
        }
        int i8 = cCharAt & 8191;
        int i9 = 1;
        int i10 = 13;
        while (true) {
            int i11 = i9 + 1;
            char cCharAt2 = str.charAt(i9);
            if (cCharAt2 < 55296) {
                this.f21025d = i8 | (cCharAt2 << i10);
                return;
            } else {
                i8 |= (cCharAt2 & 8191) << i10;
                i10 += 13;
                i9 = i11;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4952y5
    /* JADX INFO: renamed from: a */
    public final boolean mo23780a() {
        return (this.f21025d & 2) == 2;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4952y5
    /* JADX INFO: renamed from: b */
    public final int mo23781b() {
        int i8 = this.f21025d;
        if ((i8 & 1) != 0) {
            return 1;
        }
        return (i8 & 4) == 4 ? 3 : 2;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4952y5
    /* JADX INFO: renamed from: c */
    public final InterfaceC4519B5 mo23782c() {
        return this.f21022a;
    }

    /* JADX INFO: renamed from: d */
    final String m23783d() {
        return this.f21023b;
    }

    /* JADX INFO: renamed from: e */
    final Object[] m23784e() {
        return this.f21024c;
    }
}
