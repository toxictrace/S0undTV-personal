package p332j5;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;
import p221Y4.C2969g;
import p252b5.AbstractC4295j;
import p252b5.C4261G;
import p252b5.C4266L;
import p252b5.C4287d0;
import p252b5.EnumC4262H;
import p252b5.InterfaceC4260F;
import p262c5.C4355i;
import p303g5.C6205b;
import p313h5.C6276g;
import p386p4.AbstractC6895l;
import p386p4.AbstractC6898o;
import p386p4.C6896m;
import p386p4.InterfaceC6894k;

/* JADX INFO: renamed from: j5.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6489g implements InterfaceC6492j {

    /* JADX INFO: renamed from: a */
    private final Context f28644a;

    /* JADX INFO: renamed from: b */
    private final C6493k f28645b;

    /* JADX INFO: renamed from: c */
    private final C6490h f28646c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC4260F f28647d;

    /* JADX INFO: renamed from: e */
    private final C6483a f28648e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC6494l f28649f;

    /* JADX INFO: renamed from: g */
    private final C4261G f28650g;

    /* JADX INFO: renamed from: h */
    private final AtomicReference f28651h;

    /* JADX INFO: renamed from: i */
    private final AtomicReference f28652i;

    /* JADX INFO: renamed from: j5.g$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements InterfaceC6894k {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4355i f28653a;

        a(C4355i c4355i) {
            this.f28653a = c4355i;
        }

        @Override // p386p4.InterfaceC6894k
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public AbstractC6895l mo735a(Void r8) throws Throwable {
            JSONObject jSONObject = (JSONObject) this.f28653a.f20255d.m22776d().submit(new Callable() { // from class: j5.f
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C6489g.a aVar = this.f28643a;
                    return C6489g.this.f28649f.mo31785a(C6489g.this.f28645b, true);
                }
            }).get();
            if (jSONObject != null) {
                C6486d c6486dM31812b = C6489g.this.f28646c.m31812b(jSONObject);
                C6489g.this.f28648e.m31778c(c6486dM31812b.f28628c, jSONObject);
                C6489g.this.m31802q(jSONObject, "Loaded settings: ");
                C6489g c6489g = C6489g.this;
                c6489g.m31803r(c6489g.f28645b.f28661f);
                C6489g.this.f28651h.set(c6486dM31812b);
                ((C6896m) C6489g.this.f28652i.get()).m32786d(c6486dM31812b);
            }
            return AbstractC6898o.m32791e(null);
        }
    }

    C6489g(Context context, C6493k c6493k, InterfaceC4260F interfaceC4260F, C6490h c6490h, C6483a c6483a, InterfaceC6494l interfaceC6494l, C4261G c4261g) {
        AtomicReference atomicReference = new AtomicReference();
        this.f28651h = atomicReference;
        this.f28652i = new AtomicReference(new C6896m());
        this.f28644a = context;
        this.f28645b = c6493k;
        this.f28647d = interfaceC4260F;
        this.f28646c = c6490h;
        this.f28648e = c6483a;
        this.f28649f = interfaceC6494l;
        this.f28650g = c4261g;
        atomicReference.set(C6484b.m31779b(interfaceC4260F));
    }

    /* JADX INFO: renamed from: l */
    public static C6489g m31799l(Context context, String str, C4266L c4266l, C6205b c6205b, String str2, String str3, C6276g c6276g, C4261G c4261g) {
        String strM22437g = c4266l.m22437g();
        C4287d0 c4287d0 = new C4287d0();
        return new C6489g(context, new C6493k(str, c4266l.m22438h(), c4266l.m22439i(), c4266l.m22440j(), c4266l, AbstractC4295j.m22517h(AbstractC4295j.m22522m(context), str, str3, str2), str3, str2, EnumC4262H.m22413f(strM22437g).m22414i()), c4287d0, new C6490h(c4287d0), new C6483a(c6276g), new C6485c(String.format(Locale.US, "https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/%s/settings", str), c6205b), c4261g);
    }

    /* JADX INFO: renamed from: m */
    private C6486d m31800m(EnumC6487e enumC6487e) throws Throwable {
        C6486d c6486d = null;
        try {
            if (!EnumC6487e.SKIP_CACHE_LOOKUP.equals(enumC6487e)) {
                JSONObject jSONObjectM31777b = this.f28648e.m31777b();
                if (jSONObjectM31777b != null) {
                    C6486d c6486dM31812b = this.f28646c.m31812b(jSONObjectM31777b);
                    if (c6486dM31812b == null) {
                        C2969g.m13753f().m13757e("Failed to parse cached settings data.", null);
                        return null;
                    }
                    m31802q(jSONObjectM31777b, "Loaded cached settings: ");
                    long jMo22402a = this.f28647d.mo22402a();
                    if (!EnumC6487e.IGNORE_CACHE_EXPIRATION.equals(enumC6487e) && c6486dM31812b.m31789a(jMo22402a)) {
                        C2969g.m13753f().m13760i("Cached settings have expired.");
                        return null;
                    }
                    try {
                        C2969g.m13753f().m13760i("Returning cached settings.");
                        return c6486dM31812b;
                    } catch (Exception e9) {
                        e = e9;
                        c6486d = c6486dM31812b;
                        C2969g.m13753f().m13757e("Failed to get cached settings", e);
                        return c6486d;
                    }
                }
                C2969g.m13753f().m13754b("No cached settings data found.");
            }
            return null;
        } catch (Exception e10) {
            e = e10;
        }
    }

    /* JADX INFO: renamed from: n */
    private String m31801n() {
        return AbstractC4295j.m22526q(this.f28644a).getString("existing_instance_identifier", "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public void m31802q(JSONObject jSONObject, String str) {
        C2969g.m13753f().m13754b(str + jSONObject.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public boolean m31803r(String str) {
        SharedPreferences.Editor editorEdit = AbstractC4295j.m22526q(this.f28644a).edit();
        editorEdit.putString("existing_instance_identifier", str);
        editorEdit.apply();
        return true;
    }

    @Override // p332j5.InterfaceC6492j
    /* JADX INFO: renamed from: a */
    public AbstractC6895l mo31804a() {
        return ((C6896m) this.f28652i.get()).m32783a();
    }

    @Override // p332j5.InterfaceC6492j
    /* JADX INFO: renamed from: b */
    public C6486d mo31805b() {
        return (C6486d) this.f28651h.get();
    }

    /* JADX INFO: renamed from: k */
    boolean m31806k() {
        return !m31801n().equals(this.f28645b.f28661f);
    }

    /* JADX INFO: renamed from: o */
    public AbstractC6895l m31807o(C4355i c4355i) {
        return m31808p(EnumC6487e.USE_CACHE, c4355i);
    }

    /* JADX INFO: renamed from: p */
    public AbstractC6895l m31808p(EnumC6487e enumC6487e, C4355i c4355i) throws Throwable {
        C6486d c6486dM31800m;
        if (!m31806k() && (c6486dM31800m = m31800m(enumC6487e)) != null) {
            this.f28651h.set(c6486dM31800m);
            ((C6896m) this.f28652i.get()).m32786d(c6486dM31800m);
            return AbstractC6898o.m32791e(null);
        }
        C6486d c6486dM31800m2 = m31800m(EnumC6487e.IGNORE_CACHE_EXPIRATION);
        if (c6486dM31800m2 != null) {
            this.f28651h.set(c6486dM31800m2);
            ((C6896m) this.f28652i.get()).m32786d(c6486dM31800m2);
        }
        return this.f28650g.m22411i().mo32771n(c4355i.f20252a, new a(c4355i));
    }
}
