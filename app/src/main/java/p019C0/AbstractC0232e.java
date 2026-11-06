package p019C0;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p010B0.C0118I;

/* JADX INFO: renamed from: C0.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0232e {

    /* JADX INFO: renamed from: a */
    public final int f750a;

    /* JADX INFO: renamed from: C0.e$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b extends AbstractC0232e {

        /* JADX INFO: renamed from: b */
        public final long f751b;

        /* JADX INFO: renamed from: c */
        public final List f752c;

        /* JADX INFO: renamed from: d */
        public final List f753d;

        public b(int i8, long j8) {
            super(i8);
            this.f751b = j8;
            this.f752c = new ArrayList();
            this.f753d = new ArrayList();
        }

        /* JADX INFO: renamed from: b */
        public void m868b(b bVar) {
            this.f753d.add(bVar);
        }

        /* JADX INFO: renamed from: c */
        public void m869c(c cVar) {
            this.f752c.add(cVar);
        }

        /* JADX INFO: renamed from: d */
        public b m870d(int i8) {
            int size = this.f753d.size();
            for (int i9 = 0; i9 < size; i9++) {
                b bVar = (b) this.f753d.get(i9);
                if (bVar.f750a == i8) {
                    return bVar;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: e */
        public c m871e(int i8) {
            int size = this.f752c.size();
            for (int i9 = 0; i9 < size; i9++) {
                c cVar = (c) this.f752c.get(i9);
                if (cVar.f750a == i8) {
                    return cVar;
                }
            }
            return null;
        }

        @Override // p019C0.AbstractC0232e
        public String toString() {
            return AbstractC0232e.m867a(this.f750a) + " leaves: " + Arrays.toString(this.f752c.toArray()) + " containers: " + Arrays.toString(this.f753d.toArray());
        }
    }

    /* JADX INFO: renamed from: C0.e$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class c extends AbstractC0232e {

        /* JADX INFO: renamed from: b */
        public final C0118I f754b;

        public c(int i8, C0118I c0118i) {
            super(i8);
            this.f754b = c0118i;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m867a(int i8) {
        return "" + ((char) ((i8 >> 24) & 255)) + ((char) ((i8 >> 16) & 255)) + ((char) ((i8 >> 8) & 255)) + ((char) (i8 & 255));
    }

    public String toString() {
        return m867a(this.f750a);
    }

    private AbstractC0232e(int i8) {
        this.f750a = i8;
    }
}
