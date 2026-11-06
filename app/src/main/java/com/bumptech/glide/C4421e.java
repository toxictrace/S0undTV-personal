package com.bumptech.glide;

import android.content.Context;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p174T2.C2442m;
import p183U2.C2532e;
import p183U2.C2536i;
import p183U2.C2537j;
import p183U2.InterfaceC2529b;
import p183U2.InterfaceC2531d;
import p192V2.C2599f;
import p192V2.C2600g;
import p192V2.C2602i;
import p192V2.InterfaceC2594a;
import p192V2.InterfaceC2601h;
import p201W2.ExecutorServiceC2680a;
import p301g3.C6184e;
import p301g3.C6194o;
import p301g3.InterfaceC6182c;
import p311h3.AbstractC6257a;
import p330j3.C6471h;
import p408s.C7161a;

/* JADX INFO: renamed from: com.bumptech.glide.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4421e {

    /* JADX INFO: renamed from: c */
    private C2442m f20559c;

    /* JADX INFO: renamed from: d */
    private InterfaceC2531d f20560d;

    /* JADX INFO: renamed from: e */
    private InterfaceC2529b f20561e;

    /* JADX INFO: renamed from: f */
    private InterfaceC2601h f20562f;

    /* JADX INFO: renamed from: g */
    private ExecutorServiceC2680a f20563g;

    /* JADX INFO: renamed from: h */
    private ExecutorServiceC2680a f20564h;

    /* JADX INFO: renamed from: i */
    private InterfaceC2594a.a f20565i;

    /* JADX INFO: renamed from: j */
    private C2602i f20566j;

    /* JADX INFO: renamed from: k */
    private InterfaceC6182c f20567k;

    /* JADX INFO: renamed from: n */
    private C6194o.b f20570n;

    /* JADX INFO: renamed from: o */
    private ExecutorServiceC2680a f20571o;

    /* JADX INFO: renamed from: p */
    private boolean f20572p;

    /* JADX INFO: renamed from: q */
    private List f20573q;

    /* JADX INFO: renamed from: a */
    private final Map f20557a = new C7161a();

    /* JADX INFO: renamed from: b */
    private final C4423g.a f20558b = new C4423g.a();

    /* JADX INFO: renamed from: l */
    private int f20568l = 4;

    /* JADX INFO: renamed from: m */
    private ComponentCallbacks2C4420d.b f20569m = new a();

    /* JADX INFO: renamed from: com.bumptech.glide.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements ComponentCallbacks2C4420d.b {
        a() {
        }

        @Override // com.bumptech.glide.ComponentCallbacks2C4420d.b
        public C6471h build() {
            return new C6471h();
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.e$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b implements C4423g.b {
    }

    /* JADX INFO: renamed from: com.bumptech.glide.e$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class c implements C4423g.b {
    }

    /* JADX INFO: renamed from: com.bumptech.glide.e$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class d implements C4423g.b {
    }

    /* JADX INFO: renamed from: com.bumptech.glide.e$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class e implements C4423g.b {
    }

    /* JADX INFO: renamed from: com.bumptech.glide.e$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class f implements C4423g.b {
    }

    /* JADX INFO: renamed from: com.bumptech.glide.e$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class g implements C4423g.b {
    }

    /* JADX INFO: renamed from: com.bumptech.glide.e$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class h implements C4423g.b {
    }

    /* JADX INFO: renamed from: com.bumptech.glide.e$i */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class i implements C4423g.b {
    }

    /* JADX INFO: renamed from: a */
    ComponentCallbacks2C4420d m23189a(Context context, List list, AbstractC6257a abstractC6257a) {
        if (this.f20563g == null) {
            this.f20563g = ExecutorServiceC2680a.m12650O();
        }
        if (this.f20564h == null) {
            this.f20564h = ExecutorServiceC2680a.m12657v();
        }
        if (this.f20571o == null) {
            this.f20571o = ExecutorServiceC2680a.m12655m();
        }
        if (this.f20566j == null) {
            this.f20566j = new C2602i.a(context).m12290a();
        }
        if (this.f20567k == null) {
            this.f20567k = new C6184e();
        }
        if (this.f20560d == null) {
            int iM12288b = this.f20566j.m12288b();
            if (iM12288b > 0) {
                this.f20560d = new C2537j(iM12288b);
            } else {
                this.f20560d = new C2532e();
            }
        }
        if (this.f20561e == null) {
            this.f20561e = new C2536i(this.f20566j.m12287a());
        }
        if (this.f20562f == null) {
            this.f20562f = new C2600g(this.f20566j.m12289d());
        }
        if (this.f20565i == null) {
            this.f20565i = new C2599f(context);
        }
        if (this.f20559c == null) {
            this.f20559c = new C2442m(this.f20562f, this.f20565i, this.f20564h, this.f20563g, ExecutorServiceC2680a.m12651V(), this.f20571o, this.f20572p);
        }
        List list2 = this.f20573q;
        if (list2 == null) {
            this.f20573q = Collections.EMPTY_LIST;
        } else {
            this.f20573q = Collections.unmodifiableList(list2);
        }
        return new ComponentCallbacks2C4420d(context, this.f20559c, this.f20562f, this.f20560d, this.f20561e, new C6194o(this.f20570n), this.f20567k, this.f20568l, this.f20569m, this.f20557a, this.f20573q, list, abstractC6257a, this.f20558b.m23203b());
    }

    /* JADX INFO: renamed from: b */
    void m23190b(C6194o.b bVar) {
        this.f20570n = bVar;
    }
}
