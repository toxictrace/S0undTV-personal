package p398q7;

import p295f7.InterfaceC6123l;

/* JADX INFO: renamed from: q7.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC7056m extends InterfaceC7004P0 {

    /* JADX INFO: renamed from: q7.m$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements InterfaceC7056m {

        /* JADX INFO: renamed from: a */
        private final InterfaceC6123l f30748a;

        public a(InterfaceC6123l interfaceC6123l) {
            this.f30748a = interfaceC6123l;
        }

        @Override // p398q7.InterfaceC7056m
        /* JADX INFO: renamed from: a */
        public void mo33274a(Throwable th) {
            this.f30748a.mo103a(th);
        }

        public String toString() {
            return "CancelHandler.UserSupplied[" + AbstractC7010T.m33204a(this.f30748a) + '@' + AbstractC7010T.m33205b(this) + ']';
        }
    }

    /* JADX INFO: renamed from: a */
    void mo33274a(Throwable th);
}
