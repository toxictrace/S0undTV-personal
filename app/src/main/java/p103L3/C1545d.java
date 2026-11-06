package p103L3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: L3.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1545d {

    /* JADX INFO: renamed from: c */
    private static final C1545d f6677c = new a().m7262a();

    /* JADX INFO: renamed from: a */
    private final String f6678a;

    /* JADX INFO: renamed from: b */
    private final List f6679b;

    /* JADX INFO: renamed from: L3.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private String f6680a = "";

        /* JADX INFO: renamed from: b */
        private List f6681b = new ArrayList();

        a() {
        }

        /* JADX INFO: renamed from: a */
        public C1545d m7262a() {
            return new C1545d(this.f6680a, Collections.unmodifiableList(this.f6681b));
        }

        /* JADX INFO: renamed from: b */
        public a m7263b(List list) {
            this.f6681b = list;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m7264c(String str) {
            this.f6680a = str;
            return this;
        }
    }

    C1545d(String str, List list) {
        this.f6678a = str;
        this.f6679b = list;
    }

    /* JADX INFO: renamed from: c */
    public static a m7259c() {
        return new a();
    }

    /* JADX INFO: renamed from: a */
    public List m7260a() {
        return this.f6679b;
    }

    /* JADX INFO: renamed from: b */
    public String m7261b() {
        return this.f6678a;
    }
}
