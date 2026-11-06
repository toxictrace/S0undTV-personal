package p330j3;

/* JADX INFO: renamed from: j3.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC6468e {

    /* JADX INFO: renamed from: j3.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum a {
        RUNNING(false),
        PAUSED(false),
        CLEARED(false),
        SUCCESS(true),
        FAILED(true);


        /* JADX INFO: renamed from: n */
        private final boolean f28559n;

        a(boolean z8) {
            this.f28559n = z8;
        }

        /* JADX INFO: renamed from: f */
        boolean m31727f() {
            return this.f28559n;
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo31715a();

    /* JADX INFO: renamed from: b */
    void mo31716b(InterfaceC6467d interfaceC6467d);

    /* JADX INFO: renamed from: c */
    boolean mo31717c(InterfaceC6467d interfaceC6467d);

    /* JADX INFO: renamed from: e */
    boolean mo31719e(InterfaceC6467d interfaceC6467d);

    /* JADX INFO: renamed from: g */
    boolean mo31721g(InterfaceC6467d interfaceC6467d);

    InterfaceC6468e getRoot();

    /* JADX INFO: renamed from: j */
    void mo31724j(InterfaceC6467d interfaceC6467d);
}
