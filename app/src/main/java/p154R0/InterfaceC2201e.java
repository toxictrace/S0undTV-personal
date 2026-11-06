package p154R0;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: R0.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2201e {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC2201e f9293a = new a();

    /* JADX INFO: renamed from: R0.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements InterfaceC2201e {
        a() {
        }

        @Override // p154R0.InterfaceC2201e
        /* JADX INFO: renamed from: a */
        public long mo10353a() {
            throw new NoSuchElementException();
        }

        @Override // p154R0.InterfaceC2201e
        /* JADX INFO: renamed from: b */
        public long mo10354b() {
            throw new NoSuchElementException();
        }

        @Override // p154R0.InterfaceC2201e
        public boolean next() {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    long mo10353a();

    /* JADX INFO: renamed from: b */
    long mo10354b();

    boolean next();
}
