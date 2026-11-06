package p411s2;

import android.text.TextUtils;
import androidx.work.impl.AbstractC4197a;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p320i2.AbstractC6311P;
import p320i2.AbstractC6340v;
import p320i2.EnumC6309N;
import p320i2.EnumC6328j;
import p329j2.C6417G;
import p329j2.C6428S;
import p402r2.C7101a;
import p402r2.C7115o;
import p402r2.C7123w;
import p402r2.InterfaceC7102b;
import p402r2.InterfaceC7124x;

/* JADX INFO: renamed from: s2.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7209e {

    /* JADX INFO: renamed from: a */
    private static final String f31367a = AbstractC6340v.m31331i("EnqueueRunnable");

    /* JADX INFO: renamed from: a */
    public static boolean m33979a(C6417G c6417g) {
        C6428S c6428sM31541h = c6417g.m31541h();
        WorkDatabase workDatabaseM31575q = c6428sM31541h.m31575q();
        workDatabaseM31575q.m10581i();
        try {
            AbstractC7210f.m33985a(workDatabaseM31575q, c6428sM31541h.m31570j(), c6417g);
            boolean zM33983e = m33983e(c6417g);
            workDatabaseM31575q.m10576Y();
            return zM33983e;
        } finally {
            workDatabaseM31575q.m10588q();
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m33980b(C6417G c6417g) {
        if (!c6417g.m31542i()) {
            if (m33979a(c6417g)) {
                m33984f(c6417g);
            }
        } else {
            throw new IllegalStateException("WorkContinuation has cycles (" + c6417g + ")");
        }
    }

    /* JADX INFO: renamed from: c */
    private static boolean m33981c(C6417G c6417g) {
        boolean zM33982d = m33982d(c6417g.m31541h(), c6417g.m31540g(), (String[]) C6417G.m31534m(c6417g).toArray(new String[0]), c6417g.m31538e(), c6417g.m31536c());
        c6417g.m31544l();
        return zM33982d;
    }

    /* JADX WARN: Code duplicated, block: B:84:0x0154  */
    /* JADX INFO: renamed from: d */
    private static boolean m33982d(C6428S c6428s, List list, String[] strArr, String str, EnumC6328j enumC6328j) {
        boolean z8;
        boolean z9;
        boolean z10;
        C6428S c6428s2;
        WorkDatabase workDatabase;
        boolean z11;
        String[] strArr2 = strArr;
        long jMo31230a = c6428s.m31570j().m22007a().mo31230a();
        WorkDatabase workDatabaseM31575q = c6428s.m31575q();
        boolean z12 = strArr2 != null && strArr2.length > 0;
        if (z12) {
            z8 = false;
            z9 = false;
            z10 = true;
            for (String str2 : strArr2) {
                C7123w c7123wMo33592s = workDatabaseM31575q.mo22088f0().mo33592s(str2);
                if (c7123wMo33592s == null) {
                    AbstractC6340v.m31329e().mo31334c(f31367a, "Prerequisite " + str2 + " doesn't exist; not enqueuing");
                    return false;
                }
                EnumC6309N enumC6309N = c7123wMo33592s.f31016b;
                z10 &= enumC6309N == EnumC6309N.SUCCEEDED;
                if (enumC6309N == EnumC6309N.FAILED) {
                    z9 = true;
                } else if (enumC6309N == EnumC6309N.CANCELLED) {
                    z8 = true;
                }
            }
        } else {
            z8 = false;
            z9 = false;
            z10 = true;
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        if (zIsEmpty || z12) {
            c6428s2 = c6428s;
            workDatabase = workDatabaseM31575q;
            z11 = false;
        } else {
            List<C7123w.b> listMo33578e = workDatabaseM31575q.mo22088f0().mo33578e(str);
            if (listMo33578e.isEmpty()) {
                c6428s2 = c6428s;
                workDatabase = workDatabaseM31575q;
            } else if (enumC6328j == EnumC6328j.APPEND || enumC6328j == EnumC6328j.APPEND_OR_REPLACE) {
                c6428s2 = c6428s;
                InterfaceC7102b interfaceC7102bMo22083a0 = workDatabaseM31575q.mo22083a0();
                List arrayList = new ArrayList();
                for (C7123w.b bVar : listMo33578e) {
                    if (!interfaceC7102bMo22083a0.mo33517d(bVar.f31039a)) {
                        EnumC6309N enumC6309N2 = bVar.f31040b;
                        boolean z13 = (enumC6309N2 == EnumC6309N.SUCCEEDED) & z10;
                        if (enumC6309N2 == EnumC6309N.FAILED) {
                            z9 = true;
                        } else if (enumC6309N2 == EnumC6309N.CANCELLED) {
                            z8 = true;
                        }
                        arrayList.add(bVar.f31039a);
                        z10 = z13;
                    }
                    workDatabaseM31575q = workDatabaseM31575q;
                }
                workDatabase = workDatabaseM31575q;
                if (enumC6328j == EnumC6328j.APPEND_OR_REPLACE && (z8 || z9)) {
                    InterfaceC7124x interfaceC7124xMo22088f0 = workDatabase.mo22088f0();
                    Iterator it = interfaceC7124xMo22088f0.mo33578e(str).iterator();
                    while (it.hasNext()) {
                        interfaceC7124xMo22088f0.mo33574a(((C7123w.b) it.next()).f31039a);
                    }
                    arrayList = Collections.EMPTY_LIST;
                    z8 = false;
                    z9 = false;
                }
                strArr2 = (String[]) arrayList.toArray(strArr2);
                z12 = strArr2.length > 0;
            } else {
                if (enumC6328j == EnumC6328j.KEEP) {
                    Iterator it2 = listMo33578e.iterator();
                    while (it2.hasNext()) {
                        EnumC6309N enumC6309N3 = ((C7123w.b) it2.next()).f31040b;
                        if (enumC6309N3 == EnumC6309N.ENQUEUED || enumC6309N3 == EnumC6309N.RUNNING) {
                            return false;
                        }
                    }
                }
                c6428s2 = c6428s;
                AbstractC7208d.m33972f(str, c6428s2);
                InterfaceC7124x interfaceC7124xMo22088f1 = workDatabaseM31575q.mo22088f0();
                Iterator it3 = listMo33578e.iterator();
                while (it3.hasNext()) {
                    interfaceC7124xMo22088f1.mo33574a(((C7123w.b) it3.next()).f31039a);
                }
                workDatabase = workDatabaseM31575q;
                z11 = true;
            }
            z11 = false;
        }
        Iterator it4 = list.iterator();
        while (it4.hasNext()) {
            AbstractC6311P abstractC6311P = (AbstractC6311P) it4.next();
            C7123w c7123wM31249d = abstractC6311P.m31249d();
            if (!z12 || z10) {
                c7123wM31249d.f31028n = jMo31230a;
            } else if (z9) {
                c7123wM31249d.f31016b = EnumC6309N.FAILED;
            } else if (z8) {
                c7123wM31249d.f31016b = EnumC6309N.CANCELLED;
            } else {
                c7123wM31249d.f31016b = EnumC6309N.BLOCKED;
            }
            if (c7123wM31249d.f31016b == EnumC6309N.ENQUEUED) {
                z11 = true;
            }
            workDatabase.mo22088f0().mo33583j(AbstractC7210f.m33988d(c6428s2.m31573o(), c7123wM31249d));
            if (z12) {
                int length = strArr2.length;
                int i8 = 0;
                while (i8 < length) {
                    workDatabase.mo22083a0().mo33514a(new C7101a(abstractC6311P.m31247b(), strArr2[i8]));
                    i8++;
                    it4 = it4;
                    strArr2 = strArr2;
                }
            }
            String[] strArr3 = strArr2;
            Iterator it5 = it4;
            workDatabase.mo22089g0().mo33496c(abstractC6311P.m31247b(), abstractC6311P.m31248c());
            if (!zIsEmpty) {
                workDatabase.mo22086d0().mo33544a(new C7115o(str, abstractC6311P.m31247b()));
            }
            it4 = it5;
            strArr2 = strArr3;
        }
        return z11;
    }

    /* JADX INFO: renamed from: e */
    private static boolean m33983e(C6417G c6417g) {
        List<C6417G> listM31539f = c6417g.m31539f();
        boolean zM33983e = false;
        if (listM31539f != null) {
            for (C6417G c6417g2 : listM31539f) {
                if (c6417g2.m31543k()) {
                    AbstractC6340v.m31329e().mo31339k(f31367a, "Already enqueued work ids (" + TextUtils.join(", ", c6417g2.m31537d()) + ")");
                } else {
                    zM33983e |= m33983e(c6417g2);
                }
            }
        }
        return m33981c(c6417g) | zM33983e;
    }

    /* JADX INFO: renamed from: f */
    public static void m33984f(C6417G c6417g) {
        C6428S c6428sM31541h = c6417g.m31541h();
        AbstractC4197a.m22103f(c6428sM31541h.m31570j(), c6428sM31541h.m31575q(), c6428sM31541h.m31573o());
    }
}
