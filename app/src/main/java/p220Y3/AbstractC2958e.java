package p220Y3;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.media.session.AbstractC3307b;
import com.google.android.gms.common.api.GoogleApiActivity;
import java.util.Collections;
import p229Z3.AbstractC3100n;
import p229Z3.AbstractServiceConnectionC3096j;
import p229Z3.BinderC3072N;
import p229Z3.C3062D;
import p229Z3.C3084a;
import p229Z3.C3086b;
import p229Z3.C3091e;
import p229Z3.C3103q;
import p229Z3.C3111y;
import p229Z3.InterfaceC3099m;
import p239a4.AbstractC3239c;
import p239a4.AbstractC3261n;
import p239a4.C3241d;
import p386p4.AbstractC6895l;
import p386p4.C6896m;

/* JADX INFO: renamed from: Y3.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2958e {

    /* JADX INFO: renamed from: a */
    private final Context f12411a;

    /* JADX INFO: renamed from: b */
    private final String f12412b;

    /* JADX INFO: renamed from: c */
    private final C2954a f12413c;

    /* JADX INFO: renamed from: d */
    private final C2954a.d f12414d;

    /* JADX INFO: renamed from: e */
    private final C3086b f12415e;

    /* JADX INFO: renamed from: f */
    private final Looper f12416f;

    /* JADX INFO: renamed from: g */
    private final int f12417g;

    /* JADX INFO: renamed from: h */
    private final AbstractC2959f f12418h;

    /* JADX INFO: renamed from: i */
    private final InterfaceC3099m f12419i;

    /* JADX INFO: renamed from: j */
    protected final C3091e f12420j;

    /* JADX INFO: renamed from: Y3.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a {

        /* JADX INFO: renamed from: c */
        public static final a f12421c = new C8081a().m13730a();

        /* JADX INFO: renamed from: a */
        public final InterfaceC3099m f12422a;

        /* JADX INFO: renamed from: b */
        public final Looper f12423b;

        /* JADX INFO: renamed from: Y3.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static class C8081a {

            /* JADX INFO: renamed from: a */
            private InterfaceC3099m f12424a;

            /* JADX INFO: renamed from: b */
            private Looper f12425b;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: a */
            public a m13730a() {
                if (this.f12424a == null) {
                    this.f12424a = new C3084a();
                }
                if (this.f12425b == null) {
                    this.f12425b = Looper.getMainLooper();
                }
                return new a(this.f12424a, this.f12425b);
            }
        }

        private a(InterfaceC3099m interfaceC3099m, Account account, Looper looper) {
            this.f12422a = interfaceC3099m;
            this.f12423b = looper;
        }
    }

    private AbstractC2958e(Context context, Activity activity, C2954a c2954a, C2954a.d dVar, a aVar) {
        AbstractC3261n.m14644k(context, "Null context is not permitted.");
        AbstractC3261n.m14644k(c2954a, "Api must not be null.");
        AbstractC3261n.m14644k(aVar, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context context2 = (Context) AbstractC3261n.m14644k(context.getApplicationContext(), "The provided context did not have an application context.");
        this.f12411a = context2;
        String attributionTag = Build.VERSION.SDK_INT >= 30 ? context.getAttributionTag() : m13724d(context);
        this.f12412b = attributionTag;
        this.f12413c = c2954a;
        this.f12414d = dVar;
        this.f12416f = aVar.f12423b;
        C3086b c3086bM14095a = C3086b.m14095a(c2954a, dVar, attributionTag);
        this.f12415e = c3086bM14095a;
        this.f12418h = new C3062D(this);
        C3091e c3091eM14137t = C3091e.m14137t(context2);
        this.f12420j = c3091eM14137t;
        this.f12417g = c3091eM14137t.m14151k();
        this.f12419i = aVar.f12422a;
        if (activity != null && !(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
            C3103q.m14179u(activity, c3091eM14137t, c3086bM14095a);
        }
        c3091eM14137t.m14146D(this);
    }

    /* JADX INFO: renamed from: j */
    private final AbstractC6895l m13721j(int i8, AbstractC3100n abstractC3100n) {
        C6896m c6896m = new C6896m();
        this.f12420j.m14153z(this, i8, abstractC3100n, c6896m, this.f12419i);
        return c6896m.m32783a();
    }

    /* JADX INFO: renamed from: b */
    protected C3241d.a m13722b() {
        C3241d.a aVar = new C3241d.a();
        aVar.m14593d(null);
        aVar.m14592c(Collections.EMPTY_SET);
        aVar.m14594e(this.f12411a.getClass().getName());
        aVar.m14591b(this.f12411a.getPackageName());
        return aVar;
    }

    /* JADX INFO: renamed from: c */
    public AbstractC6895l m13723c(AbstractC3100n abstractC3100n) {
        return m13721j(2, abstractC3100n);
    }

    /* JADX INFO: renamed from: d */
    protected String m13724d(Context context) {
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final C3086b m13725e() {
        return this.f12415e;
    }

    /* JADX INFO: renamed from: f */
    protected String m13726f() {
        return this.f12412b;
    }

    /* JADX INFO: renamed from: g */
    public final int m13727g() {
        return this.f12417g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public final C2954a.f m13728h(Looper looper, C3111y c3111y) {
        C3241d c3241dM14590a = m13722b().m14590a();
        C2954a.f fVarMo13702a = ((C2954a.a) AbstractC3261n.m14643j(this.f12413c.m13700a())).mo13702a(this.f12411a, looper, c3241dM14590a, this.f12414d, c3111y, c3111y);
        String strM13726f = m13726f();
        if (strM13726f != null && (fVarMo13702a instanceof AbstractC3239c)) {
            ((AbstractC3239c) fVarMo13702a).m14554P(strM13726f);
        }
        if (strM13726f == null || !(fVarMo13702a instanceof AbstractServiceConnectionC3096j)) {
            return fVarMo13702a;
        }
        AbstractC3307b.m14783a(fVarMo13702a);
        throw null;
    }

    /* JADX INFO: renamed from: i */
    public final BinderC3072N m13729i(Context context, Handler handler) {
        return new BinderC3072N(context, handler, m13722b().m14590a());
    }

    public AbstractC2958e(Context context, C2954a c2954a, C2954a.d dVar, a aVar) {
        this(context, null, c2954a, dVar, aVar);
    }
}
