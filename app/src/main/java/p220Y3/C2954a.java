package p220Y3;

import android.content.Context;
import android.os.Looper;
import java.util.Set;
import p211X3.C2837d;
import p229Z3.InterfaceC3090d;
import p229Z3.InterfaceC3097k;
import p239a4.AbstractC3239c;
import p239a4.AbstractC3261n;
import p239a4.C3241d;
import p239a4.InterfaceC3251i;

/* JADX INFO: renamed from: Y3.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2954a {

    /* JADX INFO: renamed from: a */
    private final a f12407a;

    /* JADX INFO: renamed from: b */
    private final g f12408b;

    /* JADX INFO: renamed from: c */
    private final String f12409c;

    /* JADX INFO: renamed from: Y3.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class a extends e {
        /* JADX INFO: renamed from: a */
        public f mo13702a(Context context, Looper looper, C3241d c3241d, Object obj, AbstractC2959f.a aVar, AbstractC2959f.b bVar) {
            return mo13703b(context, looper, c3241d, obj, aVar, bVar);
        }

        /* JADX INFO: renamed from: b */
        public f mo13703b(Context context, Looper looper, C3241d c3241d, Object obj, InterfaceC3090d interfaceC3090d, InterfaceC3097k interfaceC3097k) {
            throw new UnsupportedOperationException("buildClient must be implemented");
        }
    }

    /* JADX INFO: renamed from: Y3.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
    }

    /* JADX INFO: renamed from: Y3.a$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class c {
    }

    /* JADX INFO: renamed from: Y3.a$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface d {
    }

    /* JADX INFO: renamed from: Y3.a$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class e {
    }

    /* JADX INFO: renamed from: Y3.a$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface f extends b {
        /* JADX INFO: renamed from: a */
        Set mo13704a();

        /* JADX INFO: renamed from: b */
        void m13705b(String str);

        /* JADX INFO: renamed from: c */
        void m13706c(AbstractC3239c.c cVar);

        /* JADX INFO: renamed from: d */
        void m13707d(InterfaceC3251i interfaceC3251i, Set set);

        /* JADX INFO: renamed from: e */
        void m13708e(AbstractC3239c.e eVar);

        /* JADX INFO: renamed from: f */
        boolean m13709f();

        /* JADX INFO: renamed from: g */
        String m13710g();

        /* JADX INFO: renamed from: h */
        void m13711h();

        /* JADX INFO: renamed from: i */
        boolean m13712i();

        /* JADX INFO: renamed from: k */
        boolean m13713k();

        /* JADX INFO: renamed from: l */
        int mo13714l();

        /* JADX INFO: renamed from: m */
        C2837d[] m13715m();

        /* JADX INFO: renamed from: n */
        String m13716n();

        /* JADX INFO: renamed from: o */
        boolean mo13717o();
    }

    /* JADX INFO: renamed from: Y3.a$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class g extends c {
    }

    public C2954a(String str, a aVar, g gVar) {
        AbstractC3261n.m14644k(aVar, "Cannot construct an Api with a null ClientBuilder");
        AbstractC3261n.m14644k(gVar, "Cannot construct an Api with a null ClientKey");
        this.f12409c = str;
        this.f12407a = aVar;
        this.f12408b = gVar;
    }

    /* JADX INFO: renamed from: a */
    public final a m13700a() {
        return this.f12407a;
    }

    /* JADX INFO: renamed from: b */
    public final String m13701b() {
        return this.f12409c;
    }
}
