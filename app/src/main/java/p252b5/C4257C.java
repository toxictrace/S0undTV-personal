package p252b5;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import p221Y4.C2972j;
import p283e5.AbstractC5992F;
import p332j5.InterfaceC6492j;
import p341k5.C6538e;
import p341k5.InterfaceC6537d;

/* JADX INFO: renamed from: b5.C */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4257C {

    /* JADX INFO: renamed from: g */
    private static final Map f19960g;

    /* JADX INFO: renamed from: h */
    static final String f19961h;

    /* JADX INFO: renamed from: a */
    private final Context f19962a;

    /* JADX INFO: renamed from: b */
    private final C4266L f19963b;

    /* JADX INFO: renamed from: c */
    private final C4282b f19964c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC6537d f19965d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC6492j f19966e;

    /* JADX INFO: renamed from: f */
    private final C2972j f19967f = C2972j.f12445a;

    static {
        HashMap map = new HashMap();
        f19960g = map;
        map.put("armeabi", 5);
        map.put("armeabi-v7a", 6);
        map.put("arm64-v8a", 9);
        map.put("x86", 0);
        map.put("x86_64", 1);
        f19961h = String.format(Locale.US, "Crashlytics Android SDK/%s", "20.0.0");
    }

    public C4257C(Context context, C4266L c4266l, C4282b c4282b, InterfaceC6537d interfaceC6537d, InterfaceC6492j interfaceC6492j) {
        this.f19962a = context;
        this.f19963b = c4266l;
        this.f19964c = c4282b;
        this.f19965d = interfaceC6537d;
        this.f19966e = interfaceC6492j;
    }

    /* JADX INFO: renamed from: A */
    private AbstractC5992F.e.d.a.c m22368A(AbstractC5992F.a aVar) {
        return this.f19967f.m13767a(aVar.mo30090e(), aVar.mo30089d(), aVar.mo30088c());
    }

    /* JADX INFO: renamed from: a */
    private AbstractC5992F.a m22369a(AbstractC5992F.a aVar) {
        List listUnmodifiableList;
        if (!this.f19966e.mo31805b().f28627b.f28636c || this.f19964c.f20018c.size() <= 0) {
            listUnmodifiableList = null;
        } else {
            ArrayList arrayList = new ArrayList();
            for (C4292g c4292g : this.f19964c.f20018c) {
                arrayList.add(AbstractC5992F.a.AbstractC8114a.m30096a().mo30103d(c4292g.m22499c()).mo30101b(c4292g.m22497a()).mo30102c(c4292g.m22498b()).mo30100a());
            }
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
        }
        return AbstractC5992F.a.m30086a().mo30106c(aVar.mo30088c()).mo30108e(aVar.mo30090e()).mo30110g(aVar.mo30092g()).mo30112i(aVar.mo30094i()).mo30107d(aVar.mo30089d()).mo30109f(aVar.mo30091f()).mo30111h(aVar.mo30093h()).mo30113j(aVar.mo30095j()).mo30105b(listUnmodifiableList).mo30104a();
    }

    /* JADX INFO: renamed from: b */
    private AbstractC5992F.b m22370b() {
        return AbstractC5992F.m30065b().mo30125l("20.0.0").mo30121h(this.f19964c.f20016a).mo30122i(this.f19963b.mo22434a().mo22443c()).mo30120g(this.f19963b.mo22434a().mo22445e()).mo30119f(this.f19963b.mo22434a().mo22444d()).mo30117d(this.f19964c.f20021f).mo30118e(this.f19964c.f20022g).mo30124k(4);
    }

    /* JADX INFO: renamed from: f */
    private static long m22371f(long j8) {
        if (j8 > 0) {
            return j8;
        }
        return 0L;
    }

    /* JADX INFO: renamed from: g */
    private static int m22372g() {
        Integer num;
        String str = Build.CPU_ABI;
        if (TextUtils.isEmpty(str) || (num = (Integer) f19960g.get(str.toLowerCase(Locale.US))) == null) {
            return 7;
        }
        return num.intValue();
    }

    /* JADX INFO: renamed from: h */
    private AbstractC5992F.e.d.a.b.AbstractC8118a m22373h() {
        return AbstractC5992F.e.d.a.b.AbstractC8118a.m30243a().mo30250b(0L).mo30252d(0L).mo30251c(this.f19964c.f20020e).mo30253e(this.f19964c.f20017b).mo30249a();
    }

    /* JADX INFO: renamed from: i */
    private List m22374i() {
        return Collections.singletonList(m22373h());
    }

    /* JADX INFO: renamed from: j */
    private AbstractC5992F.e.d.a m22375j(int i8, AbstractC5992F.a aVar) {
        return AbstractC5992F.e.d.a.m30220a().mo30231c(Boolean.valueOf(aVar.mo30088c() != 100)).mo30232d(m22368A(aVar)).mo30236h(i8).mo30234f(m22380o(aVar)).mo30229a();
    }

    /* JADX INFO: renamed from: k */
    private AbstractC5992F.e.d.a m22376k(int i8, C6538e c6538e, Thread thread, int i9, int i10, boolean z8) {
        Boolean boolValueOf;
        AbstractC5992F.e.d.a.c cVarM13770e = this.f19967f.m13770e(this.f19962a);
        if (cVarM13770e.mo30302b() > 0) {
            boolValueOf = Boolean.valueOf(cVarM13770e.mo30302b() != 100);
        } else {
            boolValueOf = null;
        }
        return AbstractC5992F.e.d.a.m30220a().mo30231c(boolValueOf).mo30232d(cVarM13770e).mo30230b(this.f19967f.m13769d(this.f19962a)).mo30236h(i8).mo30234f(m22381p(c6538e, thread, i9, i10, z8)).mo30229a();
    }

    /* JADX INFO: renamed from: l */
    private AbstractC5992F.e.d.c m22377l(int i8) {
        C4290f c4290fM22489a = C4290f.m22489a(this.f19962a);
        Float fM22492b = c4290fM22489a.m22492b();
        Double dValueOf = fM22492b != null ? Double.valueOf(fM22492b.doubleValue()) : null;
        int iM22493c = c4290fM22489a.m22493c();
        boolean zM22523n = AbstractC4295j.m22523n(this.f19962a);
        return AbstractC5992F.e.d.c.m30318a().mo30326b(dValueOf).mo30327c(iM22493c).mo30330f(zM22523n).mo30329e(i8).mo30331g(m22371f(AbstractC4295j.m22511b(this.f19962a) - AbstractC4295j.m22510a(this.f19962a))).mo30328d(AbstractC4295j.m22512c(Environment.getDataDirectory().getPath())).mo30325a();
    }

    /* JADX INFO: renamed from: m */
    private AbstractC5992F.e.d.a.b.c m22378m(C6538e c6538e, int i8, int i9) {
        return m22379n(c6538e, i8, i9, 0);
    }

    /* JADX INFO: renamed from: n */
    private AbstractC5992F.e.d.a.b.c m22379n(C6538e c6538e, int i8, int i9, int i10) {
        String str = c6538e.f28804b;
        String str2 = c6538e.f28803a;
        StackTraceElement[] stackTraceElementArr = c6538e.f28805c;
        int i11 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        C6538e c6538e2 = c6538e.f28806d;
        if (i10 >= i9) {
            C6538e c6538e3 = c6538e2;
            while (c6538e3 != null) {
                c6538e3 = c6538e3.f28806d;
                i11++;
            }
        }
        AbstractC5992F.e.d.a.b.c.AbstractC8121a abstractC8121aMo30270d = AbstractC5992F.e.d.a.b.c.m30261a().mo30272f(str).mo30271e(str2).mo30269c(m22383r(stackTraceElementArr, i8)).mo30270d(i11);
        if (c6538e2 != null && i11 == 0) {
            abstractC8121aMo30270d.mo30268b(m22379n(c6538e2, i8, i9, i10 + 1));
        }
        return abstractC8121aMo30270d.mo30267a();
    }

    /* JADX INFO: renamed from: o */
    private AbstractC5992F.e.d.a.b m22380o(AbstractC5992F.a aVar) {
        return AbstractC5992F.e.d.a.b.m30237a().mo30256b(aVar).mo30259e(m22388w()).mo30257c(m22374i()).mo30255a();
    }

    /* JADX INFO: renamed from: p */
    private AbstractC5992F.e.d.a.b m22381p(C6538e c6538e, Thread thread, int i8, int i9, boolean z8) {
        return AbstractC5992F.e.d.a.b.m30237a().mo30260f(m22391z(c6538e, thread, i8, z8)).mo30258d(m22378m(c6538e, i8, i9)).mo30259e(m22388w()).mo30257c(m22374i()).mo30255a();
    }

    /* JADX INFO: renamed from: q */
    private AbstractC5992F.e.d.a.b.AbstractC8124e.AbstractC8126b m22382q(StackTraceElement stackTraceElement, AbstractC5992F.e.d.a.b.AbstractC8124e.AbstractC8126b.AbstractC8127a abstractC8127a) {
        long lineNumber = 0;
        long jMax = stackTraceElement.isNativeMethod() ? Math.max(stackTraceElement.getLineNumber(), 0L) : 0L;
        String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
        String fileName = stackTraceElement.getFileName();
        if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
            lineNumber = stackTraceElement.getLineNumber();
        }
        return abstractC8127a.mo30299e(jMax).mo30300f(str).mo30296b(fileName).mo30298d(lineNumber).mo30295a();
    }

    /* JADX INFO: renamed from: r */
    private List m22383r(StackTraceElement[] stackTraceElementArr, int i8) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            arrayList.add(m22382q(stackTraceElement, AbstractC5992F.e.d.a.b.AbstractC8124e.AbstractC8126b.m30289a().mo30297c(i8)));
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: s */
    private AbstractC5992F.e.a m22384s() {
        return AbstractC5992F.e.a.m30163a().mo30175e(this.f19963b.m22436f()).mo30177g(this.f19964c.f20021f).mo30174d(this.f19964c.f20022g).mo30176f(this.f19963b.mo22434a().mo22443c()).mo30172b(this.f19964c.f20023h.m13748d()).mo30173c(this.f19964c.f20023h.m13749e()).mo30171a();
    }

    /* JADX INFO: renamed from: t */
    private AbstractC5992F.e m22385t(String str, long j8) {
        return AbstractC5992F.e.m30145a().mo30190m(j8).mo30187j(str).mo30185h(f19961h).mo30179b(m22384s()).mo30189l(m22387v()).mo30182e(m22386u()).mo30186i(3).mo30178a();
    }

    /* JADX INFO: renamed from: u */
    private AbstractC5992F.e.c m22386u() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        int iM22372g = m22372g();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        long jM22511b = AbstractC4295j.m22511b(this.f19962a);
        long blockCount = ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
        boolean zM22533x = AbstractC4295j.m22533x();
        int iM22521l = AbstractC4295j.m22521l();
        String str = Build.MANUFACTURER;
        return AbstractC5992F.e.c.m30192a().mo30203b(iM22372g).mo30207f(Build.MODEL).mo30204c(iAvailableProcessors).mo30209h(jM22511b).mo30205d(blockCount).mo30210i(zM22533x).mo30211j(iM22521l).mo30206e(str).mo30208g(Build.PRODUCT).mo30202a();
    }

    /* JADX INFO: renamed from: v */
    private AbstractC5992F.e.AbstractC8131e m22387v() {
        return AbstractC5992F.e.AbstractC8131e.m30356a().mo30364d(3).mo30365e(Build.VERSION.RELEASE).mo30362b(Build.VERSION.CODENAME).mo30363c(AbstractC4295j.m22534y()).mo30361a();
    }

    /* JADX INFO: renamed from: w */
    private AbstractC5992F.e.d.a.b.AbstractC8122d m22388w() {
        return AbstractC5992F.e.d.a.b.AbstractC8122d.m30273a().mo30280d("0").mo30279c("0").mo30278b(0L).mo30277a();
    }

    /* JADX INFO: renamed from: x */
    private AbstractC5992F.e.d.a.b.AbstractC8124e m22389x(Thread thread, StackTraceElement[] stackTraceElementArr) {
        return m22390y(thread, stackTraceElementArr, 0);
    }

    /* JADX INFO: renamed from: y */
    private AbstractC5992F.e.d.a.b.AbstractC8124e m22390y(Thread thread, StackTraceElement[] stackTraceElementArr, int i8) {
        return AbstractC5992F.e.d.a.b.AbstractC8124e.m30281a().mo30288d(thread.getName()).mo30287c(i8).mo30286b(m22383r(stackTraceElementArr, i8)).mo30285a();
    }

    /* JADX INFO: renamed from: z */
    private List m22391z(C6538e c6538e, Thread thread, int i8, boolean z8) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(m22390y(thread, c6538e.f28805c, i8));
        if (z8) {
            for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
                Thread key = entry.getKey();
                if (!key.equals(thread)) {
                    arrayList.add(m22389x(key, this.f19965d.mo31920a(entry.getValue())));
                }
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: c */
    public AbstractC5992F.e.d m22392c(AbstractC5992F.a aVar) {
        int i8 = this.f19962a.getResources().getConfiguration().orientation;
        return AbstractC5992F.e.d.m30212a().mo30317g("anr").mo30316f(aVar.mo30094i()).mo30312b(m22375j(i8, m22369a(aVar))).mo30313c(m22377l(i8)).mo30311a();
    }

    /* JADX INFO: renamed from: d */
    public AbstractC5992F.e.d m22393d(Throwable th, Thread thread, String str, long j8, int i8, int i9, boolean z8) {
        int i10 = this.f19962a.getResources().getConfiguration().orientation;
        return AbstractC5992F.e.d.m30212a().mo30317g(str).mo30316f(j8).mo30312b(m22376k(i10, C6538e.m31923a(th, this.f19965d), thread, i8, i9, z8)).mo30313c(m22377l(i10)).mo30311a();
    }

    /* JADX INFO: renamed from: e */
    public AbstractC5992F m22394e(String str, long j8) {
        return m22370b().mo30126m(m22385t(str, j8)).mo30114a();
    }
}
