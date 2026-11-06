package p078I5;

import android.os.Build;
import android.util.Log;
import java.util.Map;
import kotlin.coroutines.jvm.internal.AbstractC6551b;
import kotlin.coroutines.jvm.internal.AbstractC6553d;
import kotlin.coroutines.jvm.internal.AbstractC6562m;
import org.json.JSONException;
import org.json.JSONObject;
import p051F5.C0517b;
import p051F5.C0537u;
import p051F5.InterfaceC0513Y;
import p160R6.AbstractC2284p;
import p160R6.AbstractC2287s;
import p160R6.C2267A;
import p160R6.C2282n;
import p169S6.AbstractC2345G;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p379o7.C6815l;
import p389p7.AbstractC6924c;
import p389p7.C6922a;
import p389p7.EnumC6925d;
import p441v5.InterfaceC7497e;
import p479z7.AbstractC8018g;
import p479z7.InterfaceC8012a;

/* JADX INFO: renamed from: I5.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1141d implements InterfaceC1152o {

    /* JADX INFO: renamed from: g */
    private static final a f4526g = new a(null);

    /* JADX INFO: renamed from: h */
    private static final int f4527h;

    /* JADX INFO: renamed from: i */
    private static final C6815l f4528i;

    /* JADX INFO: renamed from: a */
    private final InterfaceC0513Y f4529a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC7497e f4530b;

    /* JADX INFO: renamed from: c */
    private final C0517b f4531c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC1138a f4532d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC1149l f4533e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC8012a f4534f;

    /* JADX INFO: renamed from: I5.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final int m5098a() {
            return C1141d.f4527h;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: I5.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        Object f4535n;

        /* JADX INFO: renamed from: o */
        Object f4536o;

        /* JADX INFO: renamed from: p */
        /* synthetic */ Object f4537p;

        /* JADX INFO: renamed from: r */
        int f4539r;

        b(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f4537p = obj;
            this.f4539r |= Integer.MIN_VALUE;
            return C1141d.this.mo5087b(this);
        }
    }

    /* JADX INFO: renamed from: I5.d$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class c extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f4540n;

        /* JADX INFO: renamed from: o */
        /* synthetic */ Object f4541o;

        c(InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            c cVar = C1141d.this.new c(interfaceC2717e);
            cVar.f4541o = obj;
            return cVar;
        }

        @Override // p295f7.InterfaceC6127p
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(JSONObject jSONObject, InterfaceC2717e interfaceC2717e) {
            return ((c) create(jSONObject, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }

        /* JADX WARN: Code duplicated, block: B:44:0x00c0  */
        /* JADX WARN: Code duplicated, block: B:45:0x00c5  */
        /* JADX WARN: Code duplicated, block: B:48:0x00f0 A[RETURN] */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) throws JSONException {
            Boolean bool;
            Double d9;
            Integer num;
            InterfaceC1149l interfaceC1149l;
            int iM5098a;
            C1145h c1145h;
            Integer num2;
            Double d10;
            Object obj2;
            Object objE = AbstractC2870b.m13422e();
            int i8 = this.f4540n;
            if (i8 == 0) {
                AbstractC2284p.m10703b(obj);
                JSONObject jSONObject = (JSONObject) this.f4541o;
                Log.d("FirebaseSessions", "Fetched settings: " + jSONObject);
                Integer num3 = 0;
                Integer num4 = null;
                Boolean bool2 = null;
                if (jSONObject.has("app_quality")) {
                    Object obj3 = jSONObject.get("app_quality");
                    AbstractC6232n.m31001c(obj3, "null cannot be cast to non-null type org.json.JSONObject");
                    JSONObject jSONObject2 = (JSONObject) obj3;
                    try {
                        Boolean bool3 = jSONObject2.has("sessions_enabled") ? (Boolean) jSONObject2.get("sessions_enabled") : null;
                        try {
                            d10 = jSONObject2.has("sampling_rate") ? (Double) jSONObject2.get("sampling_rate") : null;
                            try {
                                num2 = jSONObject2.has("session_timeout_seconds") ? (Integer) jSONObject2.get("session_timeout_seconds") : null;
                                try {
                                    num4 = jSONObject2.has("cache_duration") ? (Integer) jSONObject2.get("cache_duration") : null;
                                    C2267A c2267a = C2267A.f9604a;
                                    num = num2;
                                    d9 = d10;
                                    bool = bool3;
                                    num3 = num4;
                                } catch (JSONException e9) {
                                    e = e9;
                                    Integer num5 = num4;
                                    bool2 = bool3;
                                    obj2 = num5;
                                    AbstractC6551b.m32018b(Log.e("FirebaseSessions", "Error parsing the configs remotely fetched: ", e));
                                    num = num2;
                                    d9 = d10;
                                    bool = bool2;
                                    num3 = obj2;
                                }
                            } catch (JSONException e10) {
                                e = e10;
                                num2 = null;
                                bool2 = bool3;
                                obj2 = null;
                            }
                        } catch (JSONException e11) {
                            e = e11;
                            num2 = null;
                            d10 = null;
                            bool2 = bool3;
                            obj2 = d10;
                            AbstractC6551b.m32018b(Log.e("FirebaseSessions", "Error parsing the configs remotely fetched: ", e));
                            num = num2;
                            d9 = d10;
                            bool = bool2;
                            num3 = obj2;
                            interfaceC1149l = C1141d.this.f4533e;
                            if (num3 != 0) {
                                iM5098a = num3.intValue();
                            } else {
                                iM5098a = C1141d.f4526g.m5098a();
                            }
                            c1145h = new C1145h(bool, d9, num, AbstractC6551b.m32018b(iM5098a), AbstractC6551b.m32019c(C1141d.this.f4529a.mo2569a().m2564a()));
                            this.f4540n = 1;
                            if (interfaceC1149l.mo5129b(c1145h, this) == objE) {
                                return objE;
                            }
                            return C2267A.f9604a;
                        }
                    } catch (JSONException e12) {
                        e = e12;
                        num2 = null;
                        d10 = null;
                    }
                } else {
                    bool = null;
                    d9 = null;
                    num = null;
                }
                interfaceC1149l = C1141d.this.f4533e;
                if (num3 != 0) {
                    iM5098a = num3.intValue();
                } else {
                    iM5098a = C1141d.f4526g.m5098a();
                }
                c1145h = new C1145h(bool, d9, num, AbstractC6551b.m32018b(iM5098a), AbstractC6551b.m32019c(C1141d.this.f4529a.mo2569a().m2564a()));
                this.f4540n = 1;
                if (interfaceC1149l.mo5129b(c1145h, this) == objE) {
                    return objE;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC2284p.m10703b(obj);
            }
            return C2267A.f9604a;
        }
    }

    /* JADX INFO: renamed from: I5.d$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class d extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f4543n;

        /* JADX INFO: renamed from: o */
        /* synthetic */ Object f4544o;

        d(InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            d dVar = new d(interfaceC2717e);
            dVar.f4544o = obj;
            return dVar;
        }

        @Override // p295f7.InterfaceC6127p
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(String str, InterfaceC2717e interfaceC2717e) {
            return ((d) create(str, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            AbstractC2870b.m13422e();
            if (this.f4543n != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC2284p.m10703b(obj);
            Log.e("FirebaseSessions", "Error failed to fetch the remote configs: " + ((String) this.f4544o));
            return C2267A.f9604a;
        }
    }

    static {
        C6922a.a aVar = C6922a.f29952o;
        f4527h = (int) C6922a.m32884u(AbstractC6924c.m32907o(24, EnumC6925d.HOURS));
        f4528i = new C6815l("/");
    }

    public C1141d(InterfaceC0513Y interfaceC0513Y, InterfaceC7497e interfaceC7497e, C0517b c0517b, InterfaceC1138a interfaceC1138a, InterfaceC1149l interfaceC1149l) {
        AbstractC6232n.m31003e(interfaceC0513Y, "timeProvider");
        AbstractC6232n.m31003e(interfaceC7497e, "firebaseInstallationsApi");
        AbstractC6232n.m31003e(c0517b, "appInfo");
        AbstractC6232n.m31003e(interfaceC1138a, "configsFetcher");
        AbstractC6232n.m31003e(interfaceC1149l, "settingsCache");
        this.f4529a = interfaceC0513Y;
        this.f4530b = interfaceC7497e;
        this.f4531c = c0517b;
        this.f4532d = interfaceC1138a;
        this.f4533e = interfaceC1149l;
        this.f4534f = AbstractC8018g.m37586b(false, 1, null);
    }

    /* JADX INFO: renamed from: i */
    private final String m5097i(String str) {
        return f4528i.m32593c(str, "");
    }

    @Override // p078I5.InterfaceC1152o
    /* JADX INFO: renamed from: a */
    public Boolean mo5086a() {
        return this.f4533e.mo5132e();
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00bd A[Catch: all -> 0x0052, TRY_LEAVE, TryCatch #0 {all -> 0x0052, blocks: (B:21:0x004e, B:44:0x00af, B:46:0x00bd, B:49:0x00c8, B:36:0x008a, B:38:0x0092, B:41:0x009d), top: B:58:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00c8 A[Catch: all -> 0x0052, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0052, blocks: (B:21:0x004e, B:44:0x00af, B:46:0x00bd, B:49:0x00c8, B:36:0x008a, B:38:0x0092, B:41:0x009d), top: B:58:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:52:0x014b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Instruction removed from duplicated block: B:49:0x00c8, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [z7.a] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [z7.a] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [z7.a] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    @Override // p078I5.InterfaceC1152o
    /* JADX INFO: renamed from: b */
    public Object mo5087b(InterfaceC2717e interfaceC2717e) throws Throwable {
        b bVar;
        InterfaceC8012a r8;
        InterfaceC8012a interfaceC8012a;
        C1141d c1141d;
        String strM2607b;
        Map mapK;
        InterfaceC1138a interfaceC1138a;
        c cVar;
        d dVar;
        if (interfaceC2717e instanceof b) {
            bVar = (b) interfaceC2717e;
            int i8 = bVar.f4539r;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                bVar.f4539r = i8 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC2717e);
            }
        } else {
            bVar = new b(interfaceC2717e);
        }
        Object objM2608a = bVar.f4537p;
        Object objE = AbstractC2870b.m13422e();
        int r9 = bVar.f4539r;
        try {
            if (r9 == 0) {
                AbstractC2284p.m10703b(objM2608a);
                if (!this.f4534f.mo11334k() && !this.f4533e.mo5131d()) {
                    return C2267A.f9604a;
                }
                InterfaceC8012a interfaceC8012a2 = this.f4534f;
                bVar.f4535n = this;
                bVar.f4536o = interfaceC8012a2;
                bVar.f4539r = 1;
                if (interfaceC8012a2.mo11336n(null, bVar) != objE) {
                    interfaceC8012a = interfaceC8012a2;
                    c1141d = this;
                }
                return objE;
            }
            if (r9 != 1) {
                if (r9 != 2) {
                    if (r9 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r8 = (InterfaceC8012a) bVar.f4535n;
                    try {
                        AbstractC2284p.m10703b(objM2608a);
                        r8 = r8;
                        C2267A c2267a = C2267A.f9604a;
                        r8.mo11335m(null);
                        return C2267A.f9604a;
                    } catch (Throwable th) {
                        th = th;
                        r8.mo11335m(null);
                        throw th;
                    }
                }
                interfaceC8012a = (InterfaceC8012a) bVar.f4536o;
                c1141d = (C1141d) bVar.f4535n;
                AbstractC2284p.m10703b(objM2608a);
                strM2607b = ((C0537u) objM2608a).m2607b();
                if (AbstractC6232n.m30999a(strM2607b, "")) {
                    Log.w("FirebaseSessions", "Error getting Firebase Installation ID. Skipping this Session Event.");
                    C2267A c2267a2 = C2267A.f9604a;
                    interfaceC8012a.mo11335m(null);
                    return c2267a2;
                }
                C2282n c2282nM10704a = AbstractC2287s.m10704a("X-Crashlytics-Installation-ID", strM2607b);
                C2282n c2282nM10704a2 = AbstractC2287s.m10704a("X-Crashlytics-Device-Model", c1141d.m5097i(Build.MANUFACTURER + Build.MODEL));
                String str = Build.VERSION.INCREMENTAL;
                AbstractC6232n.m31002d(str, "INCREMENTAL");
                C2282n c2282nM10704a3 = AbstractC2287s.m10704a("X-Crashlytics-OS-Build-Version", c1141d.m5097i(str));
                String str2 = Build.VERSION.RELEASE;
                AbstractC6232n.m31002d(str2, "RELEASE");
                mapK = AbstractC2345G.m10926k(c2282nM10704a, c2282nM10704a2, c2282nM10704a3, AbstractC2287s.m10704a("X-Crashlytics-OS-Display-Version", c1141d.m5097i(str2)), AbstractC2287s.m10704a("X-Crashlytics-API-Client-Version", c1141d.f4531c.m2581f()));
                Log.d("FirebaseSessions", "Fetching settings from server.");
                interfaceC1138a = c1141d.f4532d;
                cVar = c1141d.new c(null);
                dVar = new d(null);
                bVar.f4535n = interfaceC8012a;
                bVar.f4536o = null;
                bVar.f4539r = 3;
                if (interfaceC1138a.mo5085a(mapK, cVar, dVar, bVar) != objE) {
                    r8 = interfaceC8012a;
                    C2267A c2267a3 = C2267A.f9604a;
                    r8.mo11335m(null);
                    return C2267A.f9604a;
                }
                return objE;
            }
            interfaceC8012a = (InterfaceC8012a) bVar.f4536o;
            c1141d = (C1141d) bVar.f4535n;
            AbstractC2284p.m10703b(objM2608a);
            if (!c1141d.f4533e.mo5131d()) {
                Log.d("FirebaseSessions", "Remote settings cache not expired. Using cached values.");
                C2267A c2267a4 = C2267A.f9604a;
                interfaceC8012a.mo11335m(null);
                return c2267a4;
            }
            C0537u.a aVar = C0537u.f2341c;
            InterfaceC7497e interfaceC7497e = c1141d.f4530b;
            bVar.f4535n = c1141d;
            bVar.f4536o = interfaceC8012a;
            bVar.f4539r = 2;
            objM2608a = aVar.m2608a(interfaceC7497e, bVar);
            if (objM2608a != objE) {
                strM2607b = ((C0537u) objM2608a).m2607b();
                if (AbstractC6232n.m30999a(strM2607b, "")) {
                    Log.w("FirebaseSessions", "Error getting Firebase Installation ID. Skipping this Session Event.");
                    C2267A c2267a5 = C2267A.f9604a;
                    interfaceC8012a.mo11335m(null);
                    return c2267a5;
                }
                C2282n c2282nM10704a4 = AbstractC2287s.m10704a("X-Crashlytics-Installation-ID", strM2607b);
                C2282n c2282nM10704a5 = AbstractC2287s.m10704a("X-Crashlytics-Device-Model", c1141d.m5097i(Build.MANUFACTURER + Build.MODEL));
                String str3 = Build.VERSION.INCREMENTAL;
                AbstractC6232n.m31002d(str3, "INCREMENTAL");
                C2282n c2282nM10704a6 = AbstractC2287s.m10704a("X-Crashlytics-OS-Build-Version", c1141d.m5097i(str3));
                String str4 = Build.VERSION.RELEASE;
                AbstractC6232n.m31002d(str4, "RELEASE");
                mapK = AbstractC2345G.m10926k(c2282nM10704a4, c2282nM10704a5, c2282nM10704a6, AbstractC2287s.m10704a("X-Crashlytics-OS-Display-Version", c1141d.m5097i(str4)), AbstractC2287s.m10704a("X-Crashlytics-API-Client-Version", c1141d.f4531c.m2581f()));
                Log.d("FirebaseSessions", "Fetching settings from server.");
                interfaceC1138a = c1141d.f4532d;
                cVar = c1141d.new c(null);
                dVar = new d(null);
                bVar.f4535n = interfaceC8012a;
                bVar.f4536o = null;
                bVar.f4539r = 3;
                if (interfaceC1138a.mo5085a(mapK, cVar, dVar, bVar) != objE) {
                    r8 = interfaceC8012a;
                    C2267A c2267a6 = C2267A.f9604a;
                    r8.mo11335m(null);
                    return C2267A.f9604a;
                }
            }
            return objE;
        } catch (Throwable th2) {
            th = th2;
            r8 = r9;
        }
    }

    @Override // p078I5.InterfaceC1152o
    /* JADX INFO: renamed from: c */
    public C6922a mo5088c() {
        Integer numMo5130c = this.f4533e.mo5130c();
        if (numMo5130c == null) {
            return null;
        }
        C6922a.a aVar = C6922a.f29952o;
        return C6922a.m32874i(AbstractC6924c.m32907o(numMo5130c.intValue(), EnumC6925d.SECONDS));
    }

    @Override // p078I5.InterfaceC1152o
    /* JADX INFO: renamed from: d */
    public Double mo5089d() {
        return this.f4533e.mo5128a();
    }
}
