package p109M0;

import android.content.Context;
import android.graphics.Point;
import java.io.IOException;
import java.nio.ByteBuffer;
import p010B0.AbstractC0144e0;
import p028D0.AbstractC0283c;
import p046F0.AbstractC0461k;
import p046F0.C0459i;
import p055G0.AbstractC0619T;
import p086J4.AbstractC1315o;
import p463y0.AbstractC7848F;
import p463y0.C7849G;
import p463y0.C7889x;

/* JADX INFO: renamed from: M0.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1594a extends AbstractC0461k implements InterfaceC1595b {

    /* JADX INFO: renamed from: r */
    private final Context f6880r;

    /* JADX INFO: renamed from: s */
    private final int f6881s;

    /* JADX INFO: renamed from: M0.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC1598e {
        a() {
        }

        @Override // p046F0.AbstractC0460j
        /* JADX INFO: renamed from: v */
        public void mo2139v() {
            C1594a.this.m2157u(this);
        }
    }

    /* JADX INFO: renamed from: M0.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b implements InterfaceC1595b.a {

        /* JADX INFO: renamed from: a */
        private final Context f6883a;

        /* JADX INFO: renamed from: b */
        private int f6884b = -1;

        public b(Context context) {
            this.f6883a = (Context) AbstractC1315o.m5662p(context);
        }

        @Override // p109M0.InterfaceC1595b.a
        /* JADX INFO: renamed from: a */
        public int mo7473a(C7889x c7889x) {
            String str = c7889x.f34893q;
            if (str == null || !AbstractC7848F.m36765q(str)) {
                return AbstractC0619T.m2822a(0);
            }
            return AbstractC0144e0.m341K0(c7889x.f34893q) ? AbstractC0619T.m2822a(4) : AbstractC0619T.m2822a(1);
        }

        @Override // p109M0.InterfaceC1595b.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public C1594a mo7474b() {
            return new C1594a(this.f6883a, this.f6884b, null);
        }
    }

    /* synthetic */ C1594a(Context context, int i8, a aVar) {
        this(context, i8);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p046F0.AbstractC0461k
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public C1596c mo2152l(Throwable th) {
        return new C1596c("Unexpected decode error", th);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p046F0.AbstractC0461k
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public C1596c mo2153m(C0459i c0459i, AbstractC1598e abstractC1598e, boolean z8) {
        ByteBuffer byteBuffer = (ByteBuffer) AbstractC1315o.m5662p(c0459i.f1841q);
        AbstractC1315o.m5667u(byteBuffer.hasArray());
        AbstractC1315o.m5650d(byteBuffer.arrayOffset() == 0);
        try {
            int iMax = this.f6881s;
            if (iMax == -1) {
                Context context = this.f6880r;
                if (context != null) {
                    Point pointM366X = AbstractC0144e0.m366X(context);
                    int i8 = pointM366X.x;
                    int i9 = pointM366X.y;
                    C7889x c7889x = c0459i.f1839o;
                    if (c7889x != null) {
                        int i10 = c7889x.f34873S;
                        if (i10 != -1) {
                            i8 *= i10;
                        }
                        int i11 = c7889x.f34874T;
                        if (i11 != -1) {
                            i9 *= i11;
                        }
                    }
                    iMax = (Math.max(i8, i9) * 2) - 1;
                } else {
                    iMax = 4096;
                }
            }
            abstractC1598e.f6885r = AbstractC0283c.m1228a(byteBuffer.array(), byteBuffer.remaining(), null, iMax);
            abstractC1598e.f1849o = c0459i.f1843s;
            return null;
        } catch (C7849G e9) {
            return new C1596c("Could not decode image data with BitmapFactory.", e9);
        } catch (IOException e10) {
            return new C1596c(e10);
        }
    }

    @Override // p046F0.AbstractC0461k, p046F0.InterfaceC0457g
    /* JADX INFO: renamed from: c */
    public /* bridge */ /* synthetic */ AbstractC1598e mo2129c() {
        return (AbstractC1598e) super.mo2129c();
    }

    @Override // p046F0.AbstractC0461k
    /* JADX INFO: renamed from: j */
    protected C0459i mo2150j() {
        return new C0459i(1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p046F0.AbstractC0461k
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public AbstractC1598e mo2151k() {
        return new a();
    }

    private C1594a(Context context, int i8) {
        super(new C0459i[1], new AbstractC1598e[1]);
        this.f6880r = context;
        this.f6881s = i8;
    }
}
