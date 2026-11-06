package p365n2;

import p305g7.AbstractC6226h;

/* JADX INFO: renamed from: n2.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6705b {

    /* JADX INFO: renamed from: n2.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a extends AbstractC6705b {

        /* JADX INFO: renamed from: a */
        public static final a f29432a = new a();

        private a() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: n2.b$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b extends AbstractC6705b {

        /* JADX INFO: renamed from: a */
        private final int f29433a;

        public b(int i8) {
            super(null);
            this.f29433a = i8;
        }

        /* JADX INFO: renamed from: a */
        public final int m32231a() {
            return this.f29433a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && this.f29433a == ((b) obj).f29433a;
        }

        public int hashCode() {
            return this.f29433a;
        }

        public String toString() {
            return "ConstraintsNotMet(reason=" + this.f29433a + ')';
        }
    }

    public /* synthetic */ AbstractC6705b(AbstractC6226h abstractC6226h) {
        this();
    }

    private AbstractC6705b() {
    }
}
