package p210X2;

import java.util.Queue;
import p366n3.AbstractC6726l;
import p366n3.C6722h;

/* JADX INFO: renamed from: X2.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2806m {

    /* JADX INFO: renamed from: a */
    private final C6722h f11782a;

    /* JADX INFO: renamed from: X2.m$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends C6722h {
        a(long j8) {
            super(j8);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p366n3.C6722h
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void mo12279k(b bVar, Object obj) {
            bVar.m13268c();
        }
    }

    /* JADX INFO: renamed from: X2.m$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b {

        /* JADX INFO: renamed from: d */
        private static final Queue f11784d = AbstractC6726l.m32310g(0);

        /* JADX INFO: renamed from: a */
        private int f11785a;

        /* JADX INFO: renamed from: b */
        private int f11786b;

        /* JADX INFO: renamed from: c */
        private Object f11787c;

        private b() {
        }

        /* JADX INFO: renamed from: a */
        static b m13266a(Object obj, int i8, int i9) {
            b bVar;
            Queue queue = f11784d;
            synchronized (queue) {
                bVar = (b) queue.poll();
            }
            if (bVar == null) {
                bVar = new b();
            }
            bVar.m13267b(obj, i8, i9);
            return bVar;
        }

        /* JADX INFO: renamed from: b */
        private void m13267b(Object obj, int i8, int i9) {
            this.f11787c = obj;
            this.f11786b = i8;
            this.f11785a = i9;
        }

        /* JADX INFO: renamed from: c */
        public void m13268c() {
            Queue queue = f11784d;
            synchronized (queue) {
                queue.offer(this);
            }
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f11786b == bVar.f11786b && this.f11785a == bVar.f11785a && this.f11787c.equals(bVar.f11787c)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((this.f11785a * 31) + this.f11786b) * 31) + this.f11787c.hashCode();
        }
    }

    public C2806m(long j8) {
        this.f11782a = new a(j8);
    }

    /* JADX INFO: renamed from: a */
    public Object m13263a(Object obj, int i8, int i9) {
        b bVarM13266a = b.m13266a(obj, i8, i9);
        Object objM32290h = this.f11782a.m32290h(bVarM13266a);
        bVarM13266a.m13268c();
        return objM32290h;
    }

    /* JADX INFO: renamed from: b */
    public void m13264b(Object obj, int i8, int i9, Object obj2) {
        this.f11782a.m32292l(b.m13266a(obj, i8, i9), obj2);
    }
}
