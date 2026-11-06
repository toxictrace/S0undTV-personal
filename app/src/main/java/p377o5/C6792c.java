package p377o5;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: o5.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6792c {

    /* JADX INFO: renamed from: a */
    private final String f29662a;

    /* JADX INFO: renamed from: b */
    private final Map f29663b;

    /* JADX INFO: renamed from: o5.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private final String f29664a;

        /* JADX INFO: renamed from: b */
        private Map f29665b = null;

        b(String str) {
            this.f29664a = str;
        }

        /* JADX INFO: renamed from: a */
        public C6792c m32486a() {
            return new C6792c(this.f29664a, this.f29665b == null ? Collections.EMPTY_MAP : Collections.unmodifiableMap(new HashMap(this.f29665b)));
        }

        /* JADX INFO: renamed from: b */
        public b m32487b(Annotation annotation) {
            if (this.f29665b == null) {
                this.f29665b = new HashMap();
            }
            this.f29665b.put(annotation.annotationType(), annotation);
            return this;
        }
    }

    /* JADX INFO: renamed from: a */
    public static b m32482a(String str) {
        return new b(str);
    }

    /* JADX INFO: renamed from: d */
    public static C6792c m32483d(String str) {
        return new C6792c(str, Collections.EMPTY_MAP);
    }

    /* JADX INFO: renamed from: b */
    public String m32484b() {
        return this.f29662a;
    }

    /* JADX INFO: renamed from: c */
    public Annotation m32485c(Class cls) {
        return (Annotation) this.f29663b.get(cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6792c)) {
            return false;
        }
        C6792c c6792c = (C6792c) obj;
        return this.f29662a.equals(c6792c.f29662a) && this.f29663b.equals(c6792c.f29663b);
    }

    public int hashCode() {
        return (this.f29662a.hashCode() * 31) + this.f29663b.hashCode();
    }

    public String toString() {
        return "FieldDescriptor{name=" + this.f29662a + ", properties=" + this.f29663b.values() + "}";
    }

    private C6792c(String str, Map map) {
        this.f29662a = str;
        this.f29663b = map;
    }
}
