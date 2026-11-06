package p056G1;

import android.util.SparseArray;
import java.util.Collections;
import java.util.List;
import p010B0.C0118I;
import p010B0.C0128T;
import p226Z0.InterfaceC3034u;

/* JADX INFO: renamed from: G1.M */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0663M {

    /* JADX INFO: renamed from: G1.M$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f2639a;

        /* JADX INFO: renamed from: b */
        public final int f2640b;

        /* JADX INFO: renamed from: c */
        public final byte[] f2641c;

        public a(String str, int i8, byte[] bArr) {
            this.f2639a = str;
            this.f2640b = i8;
            this.f2641c = bArr;
        }
    }

    /* JADX INFO: renamed from: G1.M$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f2642a;

        /* JADX INFO: renamed from: b */
        public final String f2643b;

        /* JADX INFO: renamed from: c */
        public final int f2644c;

        /* JADX INFO: renamed from: d */
        public final List f2645d;

        /* JADX INFO: renamed from: e */
        public final byte[] f2646e;

        public b(int i8, String str, int i9, List list, byte[] bArr) {
            this.f2642a = i8;
            this.f2643b = str;
            this.f2644c = i9;
            this.f2645d = list == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(list);
            this.f2646e = bArr;
        }

        /* JADX INFO: renamed from: a */
        public int m2988a() {
            int i8 = this.f2644c;
            if (i8 != 2) {
                return i8 != 3 ? 0 : 512;
            }
            return 2048;
        }
    }

    /* JADX INFO: renamed from: G1.M$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface c {
        /* JADX INFO: renamed from: a */
        SparseArray mo2989a();

        /* JADX INFO: renamed from: b */
        InterfaceC0663M mo2990b(int i8, b bVar);
    }

    /* JADX INFO: renamed from: G1.M$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class d {

        /* JADX INFO: renamed from: a */
        private final String f2647a;

        /* JADX INFO: renamed from: b */
        private final int f2648b;

        /* JADX INFO: renamed from: c */
        private final int f2649c;

        /* JADX INFO: renamed from: d */
        private int f2650d;

        /* JADX INFO: renamed from: e */
        private String f2651e;

        public d(int i8, int i9) {
            this(Integer.MIN_VALUE, i8, i9);
        }

        /* JADX INFO: renamed from: d */
        private void m2991d() {
            if (this.f2650d == Integer.MIN_VALUE) {
                throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
            }
        }

        /* JADX INFO: renamed from: a */
        public void m2992a() {
            int i8 = this.f2650d;
            this.f2650d = i8 == Integer.MIN_VALUE ? this.f2648b : i8 + this.f2649c;
            this.f2651e = this.f2647a + this.f2650d;
        }

        /* JADX INFO: renamed from: b */
        public String m2993b() {
            m2991d();
            return this.f2651e;
        }

        /* JADX INFO: renamed from: c */
        public int m2994c() {
            m2991d();
            return this.f2650d;
        }

        public d(int i8, int i9, int i10) {
            String str;
            if (i8 != Integer.MIN_VALUE) {
                str = i8 + "/";
            } else {
                str = "";
            }
            this.f2647a = str;
            this.f2648b = i9;
            this.f2649c = i10;
            this.f2650d = Integer.MIN_VALUE;
            this.f2651e = "";
        }
    }

    /* JADX INFO: renamed from: a */
    void mo2947a(C0118I c0118i, int i8);

    /* JADX INFO: renamed from: b */
    void mo2948b();

    /* JADX INFO: renamed from: c */
    void mo2949c(C0128T c0128t, InterfaceC3034u interfaceC3034u, d dVar);
}
