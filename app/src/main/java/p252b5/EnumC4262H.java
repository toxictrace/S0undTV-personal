package p252b5;

/* JADX INFO: renamed from: b5.H */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC4262H {
    DEVELOPER(1),
    USER_SIDELOAD(2),
    TEST_DISTRIBUTION(3),
    APP_STORE(4);


    /* JADX INFO: renamed from: n */
    private final int f19986n;

    EnumC4262H(int i8) {
        this.f19986n = i8;
    }

    /* JADX INFO: renamed from: f */
    public static EnumC4262H m22413f(String str) {
        return str != null ? APP_STORE : DEVELOPER;
    }

    /* JADX INFO: renamed from: i */
    public int m22414i() {
        return this.f19986n;
    }

    @Override // java.lang.Enum
    public String toString() {
        return Integer.toString(this.f19986n);
    }
}
