package p468y5;

/* JADX INFO: renamed from: y5.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7923b implements InterfaceC7922a {

    /* JADX INFO: renamed from: a */
    private static C7923b f35172a;

    private C7923b() {
    }

    /* JADX INFO: renamed from: b */
    public static C7923b m37206b() {
        if (f35172a == null) {
            f35172a = new C7923b();
        }
        return f35172a;
    }

    @Override // p468y5.InterfaceC7922a
    /* JADX INFO: renamed from: a */
    public long mo37205a() {
        return System.currentTimeMillis();
    }
}
