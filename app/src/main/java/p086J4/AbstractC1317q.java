package p086J4;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: J4.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1317q {

    /* JADX INFO: renamed from: J4.q$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class b implements InterfaceC1316p, Serializable {

        /* JADX INFO: renamed from: n */
        private final List f5187n;

        @Override // p086J4.InterfaceC1316p
        public boolean apply(Object obj) {
            for (int i8 = 0; i8 < this.f5187n.size(); i8++) {
                if (!((InterfaceC1316p) this.f5187n.get(i8)).apply(obj)) {
                    return false;
                }
            }
            return true;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f5187n.equals(((b) obj).f5187n);
            }
            return false;
        }

        public int hashCode() {
            return this.f5187n.hashCode() + 306654252;
        }

        public String toString() {
            return AbstractC1317q.m5677e("and", this.f5187n);
        }

        private b(List list) {
            this.f5187n = list;
        }
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC1316p m5674b() {
        return c.f5188n.m5679f();
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC1316p m5675c(InterfaceC1316p interfaceC1316p, InterfaceC1316p interfaceC1316p2) {
        return new b(m5676d((InterfaceC1316p) AbstractC1315o.m5662p(interfaceC1316p), (InterfaceC1316p) AbstractC1315o.m5662p(interfaceC1316p2)));
    }

    /* JADX INFO: renamed from: d */
    private static List m5676d(InterfaceC1316p interfaceC1316p, InterfaceC1316p interfaceC1316p2) {
        return Arrays.asList(interfaceC1316p, interfaceC1316p2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static String m5677e(String str, Iterable iterable) {
        StringBuilder sb = new StringBuilder("Predicates.");
        sb.append(str);
        sb.append('(');
        boolean z8 = true;
        for (Object obj : iterable) {
            if (!z8) {
                sb.append(',');
            }
            sb.append(obj);
            z8 = false;
        }
        sb.append(')');
        return sb.toString();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: J4.q$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static abstract class c implements InterfaceC1316p {

        /* JADX INFO: renamed from: n */
        public static final c f5188n = new a("ALWAYS_TRUE", 0);

        /* JADX INFO: renamed from: o */
        public static final c f5189o = new b("ALWAYS_FALSE", 1);

        /* JADX INFO: renamed from: p */
        public static final c f5190p = new C8030c("IS_NULL", 2);

        /* JADX INFO: renamed from: q */
        public static final c f5191q = new d("NOT_NULL", 3);

        /* JADX INFO: renamed from: r */
        private static final /* synthetic */ c[] f5192r = m5678b();

        /* JADX INFO: renamed from: J4.q$c$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        final enum a extends c {
            a(String str, int i8) {
                super(str, i8);
            }

            @Override // p086J4.InterfaceC1316p
            public boolean apply(Object obj) {
                return true;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.alwaysTrue()";
            }
        }

        /* JADX INFO: renamed from: J4.q$c$b */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        final enum b extends c {
            b(String str, int i8) {
                super(str, i8);
            }

            @Override // p086J4.InterfaceC1316p
            public boolean apply(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.alwaysFalse()";
            }
        }

        /* JADX INFO: renamed from: J4.q$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        final enum C8030c extends c {
            C8030c(String str, int i8) {
                super(str, i8);
            }

            @Override // p086J4.InterfaceC1316p
            public boolean apply(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.isNull()";
            }
        }

        /* JADX INFO: renamed from: J4.q$c$d */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        final enum d extends c {
            d(String str, int i8) {
                super(str, i8);
            }

            @Override // p086J4.InterfaceC1316p
            public boolean apply(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.notNull()";
            }
        }

        private c(String str, int i8) {
            super(str, i8);
        }

        /* JADX INFO: renamed from: b */
        private static /* synthetic */ c[] m5678b() {
            return new c[]{f5188n, f5189o, f5190p, f5191q};
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) f5192r.clone();
        }

        /* JADX INFO: renamed from: f */
        InterfaceC1316p m5679f() {
            return this;
        }
    }
}
