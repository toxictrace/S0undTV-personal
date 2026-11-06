package p106L6;

import android.content.Context;
import android.os.SystemClock;
import com.bumptech.glide.C4450n;
import com.bumptech.glide.ComponentCallbacks2C4420d;
import com.google.gson.C5654f;
import com.google.gson.C5675j;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.joda.time.DateTime;
import p025C6.AbstractC0270a;
import p025C6.AbstractC0271b;
import p034D6.C0358h;
import p061G6.C0737e;
import p102L2.AbstractC1541a;
import p115M6.AbstractC1640c;
import p115M6.AbstractC1641d;
import p115M6.AbstractC1642e;
import p115M6.AbstractC1653p;
import p115M6.InterfaceC1613C;
import p174T2.AbstractC2441l;
import p330j3.C6471h;
import p357m3.C6626b;
import p433u6.AbstractC7435b;
import p433u6.AbstractC7441h;
import p433u6.InterfaceC7455v;
import p478z6.C8010h;

/* JADX INFO: renamed from: L6.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C1580o {

    /* JADX INFO: renamed from: b */
    private WeakReference f6806b;

    /* JADX INFO: renamed from: f */
    private b f6810f;

    /* JADX INFO: renamed from: g */
    private C0358h f6811g;

    /* JADX INFO: renamed from: h */
    private int f6812h;

    /* JADX INFO: renamed from: j */
    private boolean f6814j;

    /* JADX INFO: renamed from: m */
    private long f6817m;

    /* JADX INFO: renamed from: n */
    private long f6818n;

    /* JADX INFO: renamed from: a */
    private int f6805a = 0;

    /* JADX INFO: renamed from: c */
    private int f6807c = 0;

    /* JADX INFO: renamed from: d */
    private int f6808d = 0;

    /* JADX INFO: renamed from: e */
    private final int f6809e = 0;

    /* JADX INFO: renamed from: i */
    private boolean f6813i = false;

    /* JADX INFO: renamed from: k */
    private List f6815k = new ArrayList();

    /* JADX INFO: renamed from: l */
    private int f6816l = 0;

    /* JADX INFO: renamed from: L6.o$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f6819a;

        static {
            int[] iArr = new int[AbstractC1641d.n.values().length];
            f6819a = iArr;
            try {
                iArr[AbstractC1641d.n.LANGUAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6819a[AbstractC1641d.n.FOLLOWED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6819a[AbstractC1641d.n.GAME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6819a[AbstractC1641d.n.GAME_LANGUAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6819a[AbstractC1641d.n.TOP_STREAMS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6819a[AbstractC1641d.n.LIVE_CHANNEL_HISTORY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: renamed from: L6.o$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo7410a(C0358h c0358h, int i8, C0358h[] c0358hArr, boolean z8);
    }

    public C1580o(Context context, b bVar) {
        this.f6806b = new WeakReference(context);
        this.f6810f = bVar;
    }

    /* JADX INFO: renamed from: A */
    private void m7377A() {
        int i8 = this.f6816l;
        if (i8 > 10) {
            this.f6810f.mo7410a(null, 0, new C0358h[2], this.f6814j);
            return;
        }
        this.f6805a = i8 * 100;
        if (this.f6814j) {
            C8010h.m37559g("current stream not in the row, retrying with offset " + this.f6805a);
        }
        this.f6816l++;
        m7409o(this.f6811g, this.f6812h, this.f6814j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public void m7378B(final ArrayList arrayList) {
        String str;
        if (this.f6814j) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f6818n > 0) {
                str = " (request " + (this.f6818n - this.f6817m) + "ms, parsing " + (jElapsedRealtime - this.f6818n) + "ms)";
            } else {
                str = "";
            }
            C8010h.m37559g(this.f6811g.m1529i() + " row loaded in " + (jElapsedRealtime - this.f6817m) + "ms" + str + ", " + arrayList.size() + " streams, offset " + this.f6805a);
        }
        m7395p(arrayList);
        if (this.f6814j) {
            AbstractC1541a.m7235a(new AbstractC1541a.c() { // from class: L6.d
                @Override // p102L2.AbstractC1541a.c
                /* JADX INFO: renamed from: a */
                public final void mo96a() {
                    this.f6791a.m7405z(arrayList);
                }
            });
        }
    }

    /* JADX INFO: renamed from: C */
    private ArrayList m7379C(AbstractC1641d.n nVar, C5654f c5654f) {
        ArrayList arrayListM1160b = AbstractC0271b.m1160b(null, nVar, c5654f);
        if (this.f6814j) {
            AbstractC7435b.m35040b(arrayListM1160b);
            return arrayListM1160b;
        }
        m7405z(arrayListM1160b);
        return arrayListM1160b;
    }

    /* JADX INFO: renamed from: F */
    private void m7380F(List list) {
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C0358h c0358h = (C0358h) it.next();
                for (C0358h c0358h2 : this.f6815k) {
                    if (c0358h.m1561y() == c0358h2.m1561y() && c0358h2.m1559x() == null) {
                        C0737e.m3472p((Context) this.f6806b.get(), c0358h2, false, null);
                        ((C4450n) ComponentCallbacks2C4420d.m23174z((Context) this.f6806b.get()).mo7843u(c0358h2.m1523f()).mo7794h(AbstractC2441l.f10268d)).mo7785a(new C6471h().mo7797i0(new C6626b(AbstractC1640c.f7059I))).m23324J0();
                        ((C4450n) ComponentCallbacks2C4420d.m23174z((Context) this.f6806b.get()).mo7843u(c0358h2.m1517c()).mo7794h(AbstractC2441l.f10267c)).mo7785a(new C6471h().mo7797i0(new C6626b(Integer.valueOf(DateTime.now().getDayOfYear())))).m23324J0();
                    }
                }
            }
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m7381a(final C1580o c1580o, Exception exc, C5675j c5675j) {
        final C5654f c5654fM28318C;
        c1580o.getClass();
        c1580o.f6818n = SystemClock.elapsedRealtime();
        if (exc != null) {
            try {
                exc.printStackTrace();
                AbstractC1642e.m7753b(exc);
            } catch (Exception e9) {
                e9.printStackTrace();
                AbstractC1642e.m7753b(e9);
                return;
            }
        }
        if (c5675j == null || (c5654fM28318C = c5675j.m28318C("data")) == null || c5654fM28318C.size() <= 0) {
            return;
        }
        AbstractC1541a.m7235a(new AbstractC1541a.c() { // from class: L6.b
            @Override // p102L2.AbstractC1541a.c
            /* JADX INFO: renamed from: a */
            public final void mo96a() {
                C1580o.m7391k(this.f6787a, c5654fM28318C);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m7382b(final C1580o c1580o, Exception exc, C5675j c5675j) {
        c1580o.getClass();
        c1580o.f6818n = SystemClock.elapsedRealtime();
        if (exc != null) {
            try {
                exc.printStackTrace();
                AbstractC1642e.m7753b(exc);
            } catch (Exception e9) {
                e9.printStackTrace();
                AbstractC1642e.m7753b(e9);
                return;
            }
        }
        if (c5675j != null) {
            final C5654f c5654fM28318C = c5675j.m28318C("data");
            AbstractC1541a.m7235a(new AbstractC1541a.c() { // from class: L6.m
                @Override // p102L2.AbstractC1541a.c
                /* JADX INFO: renamed from: a */
                public final void mo96a() {
                    C1580o.m7388h(this.f6801a, c5654fM28318C);
                }
            });
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m7383c(C1580o c1580o, C5654f c5654f) {
        c1580o.getClass();
        ArrayList arrayListM7379C = c1580o.m7379C(AbstractC1641d.n.FOLLOWED, c5654f);
        Collections.sort(arrayListM7379C, new Comparator() { // from class: L6.e
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C1580o.m7387g((C0358h) obj, (C0358h) obj2);
            }
        });
        AbstractC1653p.m7853i(arrayListM7379C);
        c1580o.m7378B(arrayListM7379C);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m7384d(C1580o c1580o, C0358h c0358h, int i8) {
        c1580o.getClass();
        if (c0358h == null || c0358h.m1529i() == null || c0358h.m1529i() == AbstractC1641d.n.SEARCH_STREAM) {
            return;
        }
        c1580o.f6811g = c0358h;
        c1580o.f6812h = i8;
        c1580o.f6817m = SystemClock.elapsedRealtime();
        c1580o.f6818n = 0L;
        switch (a.f6819a[c0358h.m1529i().ordinal()]) {
            case 1:
                c1580o.m7402w();
                break;
            case 2:
                c1580o.m7399t();
                break;
            case 3:
                c1580o.m7401v();
                break;
            case 4:
                c1580o.m7400u();
                break;
            case 5:
                c1580o.m7404y();
                break;
            case 6:
                c1580o.m7403x();
                break;
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m7385e(final C1580o c1580o, Exception exc, C5675j c5675j) {
        final C5654f c5654fM28318C;
        c1580o.getClass();
        c1580o.f6818n = SystemClock.elapsedRealtime();
        if (exc != null) {
            try {
                exc.printStackTrace();
                AbstractC1642e.m7753b(exc);
            } catch (Exception e9) {
                e9.printStackTrace();
                AbstractC1642e.m7753b(exc);
                return;
            }
        }
        if (c5675j != null && (c5654fM28318C = c5675j.m28318C("data")) != null) {
            AbstractC1541a.m7235a(new AbstractC1541a.c() { // from class: L6.l
                @Override // p102L2.AbstractC1541a.c
                /* JADX INFO: renamed from: a */
                public final void mo96a() {
                    C1580o.m7390j(this.f6799a, c5654fM28318C);
                }
            });
        }
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ int m7387g(C0358h c0358h, C0358h c0358h2) {
        return c0358h2.m1505S() - c0358h.m1505S();
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m7388h(C1580o c1580o, C5654f c5654f) {
        c1580o.getClass();
        c1580o.m7378B(c1580o.m7379C(AbstractC1641d.n.GAME, c5654f));
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m7389i(final C1580o c1580o, Exception exc, C5675j c5675j) {
        final C5654f c5654fM28318C;
        c1580o.getClass();
        c1580o.f6818n = SystemClock.elapsedRealtime();
        if (exc != null) {
            try {
                exc.printStackTrace();
                AbstractC1642e.m7753b(exc);
            } catch (Exception e9) {
                e9.printStackTrace();
                AbstractC1642e.m7753b(e9);
                return;
            }
        }
        if (c5675j != null && (c5654fM28318C = c5675j.m28318C("data")) != null) {
            AbstractC1541a.m7235a(new AbstractC1541a.c() { // from class: L6.n
                @Override // p102L2.AbstractC1541a.c
                /* JADX INFO: renamed from: a */
                public final void mo96a() {
                    C1580o.m7394n(this.f6803a, c5654fM28318C);
                }
            });
        }
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m7390j(C1580o c1580o, C5654f c5654f) {
        c1580o.getClass();
        c1580o.m7378B(c1580o.m7379C(AbstractC1641d.n.GAME_LANGUAGE, c5654f));
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m7391k(C1580o c1580o, C5654f c5654f) {
        c1580o.getClass();
        c1580o.m7378B(c1580o.m7379C(AbstractC1641d.n.TOP_STREAMS, c5654f));
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m7393m(final C1580o c1580o, Exception exc, C5675j c5675j) {
        final C5654f c5654fM28318C;
        c1580o.getClass();
        c1580o.f6818n = SystemClock.elapsedRealtime();
        if (exc != null) {
            try {
                exc.printStackTrace();
                AbstractC1642e.m7753b(exc);
            } catch (Exception e9) {
                e9.printStackTrace();
                AbstractC1642e.m7753b(e9);
                return;
            }
        }
        if (c5675j == null || (c5654fM28318C = c5675j.m28318C("data")) == null || c5654fM28318C.size() <= 0) {
            return;
        }
        AbstractC1541a.m7235a(new AbstractC1541a.c() { // from class: L6.c
            @Override // p102L2.AbstractC1541a.c
            /* JADX INFO: renamed from: a */
            public final void mo96a() {
                C1580o.m7383c(this.f6789a, c5654fM28318C);
            }
        });
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m7394n(C1580o c1580o, C5654f c5654f) {
        c1580o.getClass();
        c1580o.m7378B(c1580o.m7379C(AbstractC1641d.n.LANGUAGE, c5654f));
    }

    /* JADX INFO: renamed from: p */
    private void m7395p(ArrayList arrayList) {
        if (this.f6813i) {
            this.f6813i = false;
            m7408G(arrayList);
            return;
        }
        int size = arrayList.size();
        int i8 = 0;
        boolean z8 = false;
        int i9 = 0;
        while (i9 < size) {
            Object obj = arrayList.get(i9);
            i9++;
            if (((C0358h) obj).m1561y() == this.f6811g.m1561y()) {
                try {
                    C0358h[] c0358hArr = new C0358h[2];
                    int i10 = this.f6812h + i8;
                    if (i10 < 0 && this.f6805a == 0) {
                        c0358hArr[0] = null;
                        if (arrayList.size() >= 2) {
                            c0358hArr[1] = (C0358h) arrayList.get(i8 + 1);
                        } else {
                            c0358hArr[1] = null;
                        }
                        this.f6810f.mo7410a(null, this.f6812h, c0358hArr, this.f6814j);
                        return;
                    }
                    if (arrayList.size() <= i10 && arrayList.size() < 100) {
                        c0358hArr[1] = null;
                        if (arrayList.size() >= 2) {
                            c0358hArr[0] = (C0358h) arrayList.get(i8 - 1);
                        } else {
                            c0358hArr[0] = null;
                        }
                        this.f6810f.mo7410a(null, this.f6812h, c0358hArr, this.f6814j);
                        return;
                    }
                    if (this.f6805a > 0 && arrayList.size() < 100 && this.f6812h == -1) {
                        this.f6805a--;
                    }
                    if (this.f6805a == 0 && i8 > 50 && arrayList.size() == 100) {
                        this.f6805a += this.f6812h;
                    } else if (this.f6805a > 0 && arrayList.size() == 100) {
                        this.f6805a += this.f6812h;
                    }
                    if (this.f6805a < 0) {
                        this.f6805a = 0;
                    }
                    C0358h c0358h = (C0358h) arrayList.get(i10);
                    if (c0358h != null) {
                        C0358h c0358hM7398s = m7398s(c0358h);
                        if (c0358hM7398s != null && c0358hM7398s.m1559x() != null) {
                            c0358h.m1513a(c0358hM7398s);
                        }
                        int i11 = i10 - 1;
                        if (i11 >= 0 && i11 < arrayList.size()) {
                            c0358hArr[0] = (C0358h) arrayList.get(i11);
                        }
                        int i12 = i10 + 1;
                        if (i12 >= 0 && i12 < arrayList.size()) {
                            c0358hArr[1] = (C0358h) arrayList.get(i12);
                        }
                        if (this.f6814j) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("found ");
                            sb.append(c0358h.m1531j());
                            sb.append(" at ");
                            sb.append(i10);
                            sb.append(", qualities ");
                            sb.append(c0358h.m1559x() != null ? "cached" : "not cached");
                            C8010h.m37559g(sb.toString());
                        }
                        this.f6810f.mo7410a(c0358h, this.f6812h, c0358hArr, this.f6814j);
                        try {
                            this.f6816l = 0;
                            z8 = true;
                            break;
                        } catch (Exception e9) {
                            e = e9;
                            z8 = true;
                            e.printStackTrace();
                            AbstractC1642e.m7753b(e);
                            i8++;
                        }
                    } else {
                        continue;
                    }
                } catch (Exception e10) {
                    e = e10;
                }
            }
            i8++;
        }
        if (z8) {
            m7397r(i8, arrayList);
        } else {
            m7377A();
        }
    }

    /* JADX INFO: renamed from: q */
    private void m7396q(C0358h c0358h) {
        Iterator it = this.f6815k.iterator();
        while (it.hasNext()) {
            if (((C0358h) it.next()).m1561y() == c0358h.m1561y()) {
                return;
            }
        }
        this.f6815k.add(c0358h);
    }

    /* JADX INFO: renamed from: r */
    private void m7397r(int i8, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        try {
            m7396q(this.f6811g);
            for (int i9 = 1; i9 <= 4; i9++) {
                int i10 = i8 + i9;
                if (i10 < arrayList.size()) {
                    C0358h c0358h = (C0358h) arrayList.get(i10);
                    m7396q(c0358h);
                    arrayList2.add(c0358h);
                }
            }
            for (int i11 = -1; i11 >= -4; i11--) {
                int i12 = i8 + i11;
                if (i12 >= 0) {
                    C0358h c0358h2 = (C0358h) arrayList.get(i12);
                    m7396q(c0358h2);
                    arrayList2.add(c0358h2);
                }
            }
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
        m7380F(arrayList2);
    }

    /* JADX INFO: renamed from: s */
    private C0358h m7398s(C0358h c0358h) {
        C0358h c0358h2 = null;
        for (C0358h c0358h3 : this.f6815k) {
            if (c0358h3.m1561y() == c0358h.m1561y()) {
                c0358h2 = c0358h3;
            }
        }
        return c0358h2;
    }

    /* JADX INFO: renamed from: t */
    private void m7399t() {
        try {
            AbstractC0270a.m1146n((Context) this.f6806b.get(), new InterfaceC1613C() { // from class: L6.k
                @Override // p115M6.InterfaceC1613C
                /* JADX INFO: renamed from: a */
                public final void mo87a(Exception exc, Object obj) {
                    C1580o.m7393m(this.f6798a, exc, (C5675j) obj);
                }
            });
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: u */
    private void m7400u() {
        try {
            AbstractC0270a.m1149q((Context) this.f6806b.get(), this.f6811g.m1553u(), "", new InterfaceC1613C() { // from class: L6.h
                @Override // p115M6.InterfaceC1613C
                /* JADX INFO: renamed from: a */
                public final void mo87a(Exception exc, Object obj) {
                    C1580o.m7385e(this.f6795a, exc, (C5675j) obj);
                }
            });
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: v */
    private void m7401v() {
        try {
            AbstractC0270a.m1151s((Context) this.f6806b.get(), this.f6811g.m1553u(), "", new InterfaceC1613C() { // from class: L6.j
                @Override // p115M6.InterfaceC1613C
                /* JADX INFO: renamed from: a */
                public final void mo87a(Exception exc, Object obj) {
                    C1580o.m7382b(this.f6797a, exc, (C5675j) obj);
                }
            });
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: w */
    private void m7402w() {
        try {
            AbstractC0270a.m1152t((Context) this.f6806b.get(), "", new InterfaceC1613C() { // from class: L6.i
                @Override // p115M6.InterfaceC1613C
                /* JADX INFO: renamed from: a */
                public final void mo87a(Exception exc, Object obj) {
                    C1580o.m7389i(this.f6796a, exc, (C5675j) obj);
                }
            });
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: x */
    private void m7403x() {
        try {
            AbstractC7441h.f32370a.m35090k((Context) this.f6806b.get(), new InterfaceC7455v() { // from class: L6.f
                @Override // p433u6.InterfaceC7455v
                /* JADX INFO: renamed from: a */
                public final void mo7376a(ArrayList arrayList) {
                    this.f6793a.m7378B(arrayList);
                }
            });
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: y */
    private void m7404y() {
        try {
            AbstractC0270a.m1157y((Context) this.f6806b.get(), "", new InterfaceC1613C() { // from class: L6.g
                @Override // p115M6.InterfaceC1613C
                /* JADX INFO: renamed from: a */
                public final void mo87a(Exception exc, Object obj) {
                    C1580o.m7381a(this.f6794a, exc, (C5675j) obj);
                }
            });
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public void m7405z(List list) {
        Context context = (Context) this.f6806b.get();
        if (context != null) {
            AbstractC7435b.m35041c(context, list);
        }
    }

    /* JADX INFO: renamed from: D */
    public void m7406D(boolean z8) {
        this.f6813i = z8;
    }

    /* JADX INFO: renamed from: E */
    public void m7407E(int i8) {
        if (i8 <= 50) {
            this.f6805a = 0;
        } else {
            this.f6805a = i8 - 50;
        }
    }

    /* JADX INFO: renamed from: G */
    public void m7408G(ArrayList arrayList) {
        int size = arrayList.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size) {
            Object obj = arrayList.get(i9);
            i9++;
            if (((C0358h) obj).m1561y() == this.f6811g.m1561y()) {
                m7397r(i8, arrayList);
            }
            i8++;
        }
    }

    /* JADX INFO: renamed from: o */
    public void m7409o(final C0358h c0358h, final int i8, boolean z8) {
        this.f6814j = z8;
        AbstractC1541a.m7235a(new AbstractC1541a.c() { // from class: L6.a
            @Override // p102L2.AbstractC1541a.c
            /* JADX INFO: renamed from: a */
            public final void mo96a() {
                C1580o.m7384d(this.f6784a, c0358h, i8);
            }
        });
    }
}
