package p108M;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import p054G.AbstractC0595u;
import p126O.InterfaceC1763a;
import p290f2.AbstractC6061a;
import p408s.C7171k;
import p408s.C7176p;

/* JADX INFO: renamed from: M.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1591i {

    /* JADX INFO: renamed from: a */
    static final C7171k f6846a = new C7171k(16);

    /* JADX INFO: renamed from: b */
    private static final ExecutorService f6847b = AbstractC1593k.m7465a("fonts-androidx", 10, 10000);

    /* JADX INFO: renamed from: c */
    static final Object f6848c = new Object();

    /* JADX INFO: renamed from: d */
    static final C7176p f6849d = new C7176p();

    /* JADX INFO: renamed from: M.i$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Callable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f6850a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Context f6851b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C1588f f6852c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ int f6853d;

        a(String str, Context context, C1588f c1588f, int i8) {
            this.f6850a = str;
            this.f6851b = context;
            this.f6852c = c1588f;
            this.f6853d = i8;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            return AbstractC1591i.m7440c(this.f6850a, this.f6851b, AbstractC1590h.m7437a(new Object[]{this.f6852c}), this.f6853d);
        }
    }

    /* JADX INFO: renamed from: M.i$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements InterfaceC1763a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C1583a f6854a;

        b(C1583a c1583a) {
            this.f6854a = c1583a;
        }

        @Override // p126O.InterfaceC1763a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            if (eVar == null) {
                eVar = new e(-3);
            }
            this.f6854a.m7416b(eVar);
        }
    }

    /* JADX INFO: renamed from: M.i$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c implements Callable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f6855a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Context f6856b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ List f6857c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ int f6858d;

        c(String str, Context context, List list, int i8) {
            this.f6855a = str;
            this.f6856b = context;
            this.f6857c = list;
            this.f6858d = i8;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            try {
                return AbstractC1591i.m7440c(this.f6855a, this.f6856b, this.f6857c, this.f6858d);
            } catch (Throwable unused) {
                return new e(-3);
            }
        }
    }

    /* JADX INFO: renamed from: M.i$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class d implements InterfaceC1763a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f6859a;

        d(String str) {
            this.f6859a = str;
        }

        @Override // p126O.InterfaceC1763a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            synchronized (AbstractC1591i.f6848c) {
                try {
                    C7176p c7176p = AbstractC1591i.f6849d;
                    ArrayList arrayList = (ArrayList) c7176p.get(this.f6859a);
                    if (arrayList == null) {
                        return;
                    }
                    c7176p.remove(this.f6859a);
                    for (int i8 = 0; i8 < arrayList.size(); i8++) {
                        ((InterfaceC1763a) arrayList.get(i8)).accept(eVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m7438a(List list, int i8) {
        StringBuilder sb = new StringBuilder();
        for (int i9 = 0; i9 < list.size(); i9++) {
            sb.append(((C1588f) list.get(i9)).m7430d());
            sb.append("-");
            sb.append(i8);
            if (i9 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    private static int m7439b(AbstractC1592j.a aVar) {
        int i8 = 1;
        if (aVar.m7455e() != 0) {
            return aVar.m7455e() != 1 ? -3 : -2;
        }
        AbstractC1592j.b[] bVarArrM7453c = aVar.m7453c();
        if (bVarArrM7453c != null && bVarArrM7453c.length != 0) {
            i8 = 0;
            for (AbstractC1592j.b bVar : bVarArrM7453c) {
                int iM7457a = bVar.m7457a();
                if (iM7457a != 0) {
                    if (iM7457a < 0) {
                        return -3;
                    }
                    return iM7457a;
                }
            }
        }
        return i8;
    }

    /* JADX INFO: renamed from: c */
    static e m7440c(String str, Context context, List list, int i8) {
        AbstractC6061a.m30567c("getFontSync");
        try {
            C7171k c7171k = f6846a;
            Typeface typeface = (Typeface) c7171k.m33843d(str);
            if (typeface != null) {
                e eVar = new e(typeface);
                AbstractC6061a.m30570f();
                return eVar;
            }
            try {
                AbstractC1592j.a aVarM7423e = AbstractC1587e.m7423e(context, list, null);
                int iM7439b = m7439b(aVarM7423e);
                if (iM7439b != 0) {
                    e eVar2 = new e(iM7439b);
                    AbstractC6061a.m30570f();
                    return eVar2;
                }
                Typeface typefaceM2763b = (!aVarM7423e.m7456f() || Build.VERSION.SDK_INT < 29) ? AbstractC0595u.m2763b(context, null, aVarM7423e.m7453c(), i8) : AbstractC0595u.m2764c(context, null, aVarM7423e.m7454d(), i8);
                if (typefaceM2763b == null) {
                    e eVar3 = new e(-3);
                    AbstractC6061a.m30570f();
                    return eVar3;
                }
                c7171k.m33845f(str, typefaceM2763b);
                e eVar4 = new e(typefaceM2763b);
                AbstractC6061a.m30570f();
                return eVar4;
            } catch (PackageManager.NameNotFoundException unused) {
                e eVar5 = new e(-1);
                AbstractC6061a.m30570f();
                return eVar5;
            }
        } catch (Throwable th) {
            AbstractC6061a.m30570f();
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    static Typeface m7441d(Context context, List list, int i8, Executor executor, C1583a c1583a) {
        String strM7438a = m7438a(list, i8);
        Typeface typeface = (Typeface) f6846a.m33843d(strM7438a);
        if (typeface != null) {
            c1583a.m7416b(new e(typeface));
            return typeface;
        }
        b bVar = new b(c1583a);
        synchronized (f6848c) {
            try {
                C7176p c7176p = f6849d;
                ArrayList arrayList = (ArrayList) c7176p.get(strM7438a);
                if (arrayList != null) {
                    arrayList.add(bVar);
                    return null;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(bVar);
                c7176p.put(strM7438a, arrayList2);
                c cVar = new c(strM7438a, context, list, i8);
                if (executor == null) {
                    executor = f6847b;
                }
                AbstractC1593k.m7467c(executor, cVar, new d(strM7438a));
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    static Typeface m7442e(Context context, C1588f c1588f, C1583a c1583a, int i8, int i9) {
        String strM7438a = m7438a(AbstractC1590h.m7437a(new Object[]{c1588f}), i8);
        Typeface typeface = (Typeface) f6846a.m33843d(strM7438a);
        if (typeface != null) {
            c1583a.m7416b(new e(typeface));
            return typeface;
        }
        if (i9 == -1) {
            e eVarM7440c = m7440c(strM7438a, context, AbstractC1590h.m7437a(new Object[]{c1588f}), i8);
            c1583a.m7416b(eVarM7440c);
            return eVarM7440c.f6860a;
        }
        try {
            e eVar = (e) AbstractC1593k.m7468d(f6847b, new a(strM7438a, context, c1588f, i8), i9);
            c1583a.m7416b(eVar);
            return eVar.f6860a;
        } catch (InterruptedException unused) {
            c1583a.m7416b(new e(-3));
            return null;
        }
    }

    /* JADX INFO: renamed from: M.i$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class e {

        /* JADX INFO: renamed from: a */
        final Typeface f6860a;

        /* JADX INFO: renamed from: b */
        final int f6861b;

        e(int i8) {
            this.f6860a = null;
            this.f6861b = i8;
        }

        /* JADX INFO: renamed from: a */
        boolean m7447a() {
            return this.f6861b == 0;
        }

        e(Typeface typeface) {
            this.f6860a = typeface;
            this.f6861b = 0;
        }
    }
}
