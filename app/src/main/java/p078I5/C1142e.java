package p078I5;

import android.net.Uri;
import java.net.URL;
import java.util.Map;
import kotlin.coroutines.jvm.internal.AbstractC6562m;
import p051F5.C0517b;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2721i;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p398q7.AbstractC7048i;
import p398q7.InterfaceC7001O;

/* JADX INFO: renamed from: I5.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1142e implements InterfaceC1138a {

    /* JADX INFO: renamed from: c */
    public static final a f4545c = new a(null);

    /* JADX INFO: renamed from: a */
    private final C0517b f4546a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC2721i f4547b;

    /* JADX INFO: renamed from: I5.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: I5.e$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f4548n;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ Map f4550p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ InterfaceC6127p f4551q;

        /* JADX INFO: renamed from: r */
        final /* synthetic */ InterfaceC6127p f4552r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Map map, InterfaceC6127p interfaceC6127p, InterfaceC6127p interfaceC6127p2, InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
            this.f4550p = map;
            this.f4551q = interfaceC6127p;
            this.f4552r = interfaceC6127p2;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            return C1142e.this.new b(this.f4550p, this.f4551q, this.f4552r, interfaceC2717e);
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x00cb, code lost:
        
            if (r8.invoke(r1, r7) == r0) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x00e0, code lost:
        
            if (r1.invoke(r3, r7) == r0) goto L36;
         */
        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                Method dump skipped, instruction units count: 230
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p078I5.C1142e.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // p295f7.InterfaceC6127p
        public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
            return ((b) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }
    }

    public C1142e(C0517b c0517b, InterfaceC2721i interfaceC2721i) {
        AbstractC6232n.m31003e(c0517b, "appInfo");
        AbstractC6232n.m31003e(interfaceC2721i, "blockingDispatcher");
        this.f4546a = c0517b;
        this.f4547b = interfaceC2721i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public final URL m5102c() {
        return new URL(new Uri.Builder().scheme("https").authority("firebase-settings.crashlytics.com").appendPath("spi").appendPath("v2").appendPath("platforms").appendPath("android").appendPath("gmp").appendPath(this.f4546a.m2577b()).appendPath("settings").appendQueryParameter("build_version", this.f4546a.m2576a().m2570a()).appendQueryParameter("display_version", this.f4546a.m2576a().m2575f()).build().toString());
    }

    @Override // p078I5.InterfaceC1138a
    /* JADX INFO: renamed from: a */
    public Object mo5085a(Map map, InterfaceC6127p interfaceC6127p, InterfaceC6127p interfaceC6127p2, InterfaceC2717e interfaceC2717e) {
        Object objM33289g = AbstractC7048i.m33289g(this.f4547b, new b(map, interfaceC6127p, interfaceC6127p2, null), interfaceC2717e);
        return objM33289g == AbstractC2870b.m13422e() ? objM33289g : C2267A.f9604a;
    }
}
