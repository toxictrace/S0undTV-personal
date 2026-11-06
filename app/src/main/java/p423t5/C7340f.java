package p423t5;

import android.content.Context;
import android.util.Base64OutputStream;
import java.io.ByteArrayOutputStream;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;
import p006A5.InterfaceC0031i;
import p099L.AbstractC1513u;
import p149Q4.C2178f;
import p185U4.InterfaceC2546a;
import p194V4.C2610F;
import p194V4.C2614c;
import p194V4.C2629r;
import p194V4.C2635x;
import p194V4.InterfaceC2616e;
import p194V4.InterfaceC2619h;
import p386p4.AbstractC6895l;
import p386p4.AbstractC6898o;
import p432u5.InterfaceC7433b;

/* JADX INFO: renamed from: t5.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7340f implements InterfaceC7343i, InterfaceC7344j {

    /* JADX INFO: renamed from: a */
    private final InterfaceC7433b f31806a;

    /* JADX INFO: renamed from: b */
    private final Context f31807b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC7433b f31808c;

    /* JADX INFO: renamed from: d */
    private final Set f31809d;

    /* JADX INFO: renamed from: e */
    private final Executor f31810e;

    private C7340f(final Context context, final String str, Set set, InterfaceC7433b interfaceC7433b, Executor executor) {
        this(new C2635x(new InterfaceC7433b() { // from class: t5.c
            @Override // p432u5.InterfaceC7433b
            public final Object get() {
                return C7340f.m34576c(context, str);
            }
        }), set, executor, interfaceC7433b, context);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ String m34575b(C7340f c7340f) {
        String string;
        synchronized (c7340f) {
            try {
                C7355u c7355u = (C7355u) c7340f.f31806a.get();
                List listM34599f = c7355u.m34599f();
                c7355u.m34598e();
                JSONArray jSONArray = new JSONArray();
                for (int i8 = 0; i8 < listM34599f.size(); i8++) {
                    AbstractC7356v abstractC7356v = (AbstractC7356v) listM34599f.get(i8);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("agent", abstractC7356v.mo34574c());
                    jSONObject.put("dates", new JSONArray((Collection) abstractC7356v.mo34573b()));
                    jSONArray.put(jSONObject);
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("heartbeats", jSONArray);
                jSONObject2.put("version", "2");
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 11);
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                    try {
                        gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                        gZIPOutputStream.close();
                        base64OutputStream.close();
                        string = byteArrayOutputStream.toString("UTF-8");
                    } catch (Throwable th) {
                        try {
                            gZIPOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        base64OutputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
        return string;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ C7355u m34576c(Context context, String str) {
        return new C7355u(context, str);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ C7340f m34577d(C2610F c2610f, InterfaceC2616e interfaceC2616e) {
        return new C7340f((Context) interfaceC2616e.mo12314a(Context.class), ((C2178f) interfaceC2616e.mo12314a(C2178f.class)).m10310o(), interfaceC2616e.mo12320g(InterfaceC7341g.class), interfaceC2616e.mo12317d(InterfaceC0031i.class), (Executor) interfaceC2616e.mo12321h(c2610f));
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ Void m34578e(C7340f c7340f) {
        synchronized (c7340f) {
            ((C7355u) c7340f.f31806a.get()).m34600j(System.currentTimeMillis(), ((InterfaceC0031i) c7340f.f31808c.get()).mo78a());
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static C2614c m34579f() {
        final C2610F c2610fM12312a = C2610F.m12312a(InterfaceC2546a.class, Executor.class);
        return C2614c.m12328f(C7340f.class, InterfaceC7343i.class, InterfaceC7344j.class).m12345b(C2629r.m12396j(Context.class)).m12345b(C2629r.m12396j(C2178f.class)).m12345b(C2629r.m12399m(InterfaceC7341g.class)).m12345b(C2629r.m12398l(InterfaceC0031i.class)).m12345b(C2629r.m12395i(c2610fM12312a)).m12348e(new InterfaceC2619h() { // from class: t5.b
            @Override // p194V4.InterfaceC2619h
            /* JADX INFO: renamed from: a */
            public final Object mo74a(InterfaceC2616e interfaceC2616e) {
                return C7340f.m34577d(c2610fM12312a, interfaceC2616e);
            }
        }).m12346c();
    }

    @Override // p423t5.InterfaceC7343i
    /* JADX INFO: renamed from: a */
    public AbstractC6895l mo34580a() {
        return !AbstractC1513u.m7002a(this.f31807b) ? AbstractC6898o.m32791e("") : AbstractC6898o.m32789c(this.f31810e, new Callable() { // from class: t5.d
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C7340f.m34575b(this.f31804a);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public AbstractC6895l m34581g() {
        if (this.f31809d.size() <= 0) {
            return AbstractC6898o.m32791e(null);
        }
        return !AbstractC1513u.m7002a(this.f31807b) ? AbstractC6898o.m32791e(null) : AbstractC6898o.m32789c(this.f31810e, new Callable() { // from class: t5.e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C7340f.m34578e(this.f31805a);
            }
        });
    }

    C7340f(InterfaceC7433b interfaceC7433b, Set set, Executor executor, InterfaceC7433b interfaceC7433b2, Context context) {
        this.f31806a = interfaceC7433b;
        this.f31809d = set;
        this.f31810e = executor;
        this.f31808c = interfaceC7433b2;
        this.f31807b = context;
    }
}
