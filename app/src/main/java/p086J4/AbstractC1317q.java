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
    enum c implements InterfaceC1316p {
        ALWAYS_TRUE {
            @Override
            public boolean apply(Object obj) {
                return true;
            }

            @Override
            public String toString() {
                return "Predicates.alwaysTrue()";
            }
        },
        ALWAYS_FALSE {
            @Override
            public boolean apply(Object obj) {
                return false;
            }

            @Override
            public String toString() {
                return "Predicates.alwaysFalse()";
            }
        },
        IS_NULL {
            @Override
            public boolean apply(Object obj) {
                return obj == null;
            }

            @Override
            public String toString() {
                return "Predicates.isNull()";
            }
        },
        NOT_NULL {
            @Override
            public boolean apply(Object obj) {
                return obj != null;
            }

            @Override
            public String toString() {
                return "Predicates.notNull()";
            }
        };

        public static final c f5188n = ALWAYS_TRUE;
        public static final c f5189o = ALWAYS_FALSE;
        public static final c f5190p = IS_NULL;
        public static final c f5191q = NOT_NULL;

        InterfaceC1316p m5679f() {
            return this;
        }
    }
}
