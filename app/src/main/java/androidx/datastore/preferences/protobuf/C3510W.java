package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.W */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3510W implements InterfaceC3496H {

    /* JADX INFO: renamed from: a */
    private final InterfaceC3498J f15168a;

    /* JADX INFO: renamed from: b */
    private final String f15169b;

    /* JADX INFO: renamed from: c */
    private final Object[] f15170c;

    /* JADX INFO: renamed from: d */
    private final int f15171d;

    C3510W(InterfaceC3498J interfaceC3498J, String str, Object[] objArr) {
        this.f15168a = interfaceC3498J;
        this.f15169b = str;
        this.f15170c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f15171d = cCharAt;
            return;
        }
        int i8 = cCharAt & 8191;
        int i9 = 13;
        int i10 = 1;
        while (true) {
            int i11 = i10 + 1;
            char cCharAt2 = str.charAt(i10);
            if (cCharAt2 < 55296) {
                this.f15171d = i8 | (cCharAt2 << i9);
                return;
            } else {
                i8 |= (cCharAt2 & 8191) << i9;
                i9 += 13;
                i10 = i11;
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3496H
    /* JADX INFO: renamed from: a */
    public boolean mo16049a() {
        return (this.f15171d & 2) == 2;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3496H
    /* JADX INFO: renamed from: b */
    public InterfaceC3498J mo16050b() {
        return this.f15168a;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3496H
    /* JADX INFO: renamed from: c */
    public EnumC3507T mo16051c() {
        int i8 = this.f15171d;
        if ((i8 & 1) != 0) {
            return EnumC3507T.PROTO2;
        }
        return (i8 & 4) == 4 ? EnumC3507T.EDITIONS : EnumC3507T.PROTO3;
    }

    /* JADX INFO: renamed from: d */
    Object[] m16150d() {
        return this.f15170c;
    }

    /* JADX INFO: renamed from: e */
    String m16151e() {
        return this.f15169b;
    }
}
