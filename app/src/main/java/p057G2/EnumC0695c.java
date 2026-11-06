package p057G2;

/* JADX INFO: renamed from: G2.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC0695c {
    JSON(".json"),
    ZIP(".zip"),
    GZIP(".gz");


    /* JADX INFO: renamed from: n */
    public final String f2990n;

    EnumC0695c(String str) {
        this.f2990n = str;
    }

    /* JADX INFO: renamed from: f */
    public String m3149f() {
        return ".temp" + this.f2990n;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f2990n;
    }
}
