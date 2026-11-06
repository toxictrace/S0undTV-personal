package p445w0;

import java.util.LinkedHashMap;
import java.util.Map;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: w0.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7657a {

    /* JADX INFO: renamed from: b */
    public static final a f32930b = new a(null);

    /* JADX INFO: renamed from: a */
    private final Map f32931a = new LinkedHashMap();

    /* JADX INFO: renamed from: w0.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: w0.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b extends AbstractC7657a {

        /* JADX INFO: renamed from: c */
        public static final b f32932c = new b();

        private b() {
        }

        @Override // p445w0.AbstractC7657a
        /* JADX INFO: renamed from: a */
        public Object mo35325a(c cVar) {
            AbstractC6232n.m31003e(cVar, "key");
            return null;
        }
    }

    /* JADX INFO: renamed from: w0.a$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface c {
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo35325a(c cVar);

    /* JADX INFO: renamed from: b */
    public final Map m35326b() {
        return this.f32931a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof AbstractC7657a) && AbstractC6232n.m30999a(this.f32931a, ((AbstractC7657a) obj).f32931a);
    }

    public int hashCode() {
        return this.f32931a.hashCode();
    }

    public String toString() {
        return "CreationExtras(extras=" + this.f32931a + ")";
    }
}
