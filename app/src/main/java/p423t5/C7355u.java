package p423t5;

import android.content.Context;
import android.os.Build;
import java.text.SimpleDateFormat;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import p160R6.C2267A;
import p268d0.AbstractC5858f;
import p268d0.AbstractC5860h;
import p268d0.C5855c;
import p295f7.InterfaceC6123l;
import p350l5.AbstractC6577c;
import p350l5.C6576b;
import p358m4.AbstractC6642P;

/* JADX INFO: renamed from: t5.u */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C7355u {

    /* JADX INFO: renamed from: b */
    private static final AbstractC5858f.a f31817b = AbstractC5860h.m29411f("fire-global");

    /* JADX INFO: renamed from: c */
    private static final AbstractC5858f.a f31818c = AbstractC5860h.m29411f("fire-count");

    /* JADX INFO: renamed from: d */
    private static final AbstractC5858f.a f31819d = AbstractC5860h.m29412g("last-used-date");

    /* JADX INFO: renamed from: a */
    private final C6576b f31820a;

    public C7355u(Context context, String str) {
        this.f31820a = new C6576b(context, "FirebaseHeartBeat" + str);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C2267A m34590a(long j8, C5855c c5855c) {
        c5855c.m29394i(f31817b, Long.valueOf(j8));
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C2267A m34591b(C7355u c7355u, String str, String str2, AbstractC5858f.a aVar, C5855c c5855c) {
        c7355u.getClass();
        AbstractC5858f.a aVar2 = f31819d;
        if (((String) AbstractC6577c.m32053a(c5855c, aVar2, "")).equals(str)) {
            AbstractC5858f.a aVarM34595h = c7355u.m34595h(c5855c, str);
            if (aVarM34595h == null || aVarM34595h.m29403a().equals(str2)) {
                return null;
            }
            c7355u.m34597l(c5855c, aVar, str);
            return null;
        }
        AbstractC5858f.a aVar3 = f31818c;
        long jLongValue = ((Long) AbstractC6577c.m32053a(c5855c, aVar3, 0L)).longValue();
        if (jLongValue + 1 == 30) {
            jLongValue = c7355u.m34593d(c5855c);
        }
        HashSet hashSet = new HashSet((Collection) AbstractC6577c.m32053a(c5855c, aVar, new HashSet()));
        hashSet.add(str);
        c5855c.m29394i(aVar, hashSet);
        c5855c.m29394i(aVar3, Long.valueOf(jLongValue + 1));
        c5855c.m29394i(aVar2, str);
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ C2267A m34592c(C7355u c7355u, C5855c c5855c) {
        c7355u.getClass();
        long j8 = 0;
        for (Map.Entry entry : c5855c.mo29388a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                AbstractC5858f.a aVar = (AbstractC5858f.a) entry.getKey();
                Set set = (Set) entry.getValue();
                String strM34594g = c7355u.m34594g(System.currentTimeMillis());
                if (set.contains(strM34594g)) {
                    c5855c.m29394i(aVar, AbstractC6642P.m32165a(new Object[]{strM34594g}));
                    j8++;
                } else {
                    c5855c.m29393h(aVar);
                }
            }
        }
        if (j8 == 0) {
            c5855c.m29393h(f31818c);
            return null;
        }
        c5855c.m29394i(f31818c, Long.valueOf(j8));
        return null;
    }

    /* JADX INFO: renamed from: d */
    private synchronized long m34593d(C5855c c5855c) {
        long j8;
        try {
            long jLongValue = ((Long) AbstractC6577c.m32053a(c5855c, f31818c, 0L)).longValue();
            String strM29403a = "";
            Set hashSet = new HashSet();
            String str = null;
            for (Map.Entry entry : c5855c.mo29388a().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    Set<String> set = (Set) entry.getValue();
                    for (String str2 : set) {
                        if (str == null || str.compareTo(str2) > 0) {
                            strM29403a = ((AbstractC5858f.a) entry.getKey()).m29403a();
                            hashSet = set;
                            str = str2;
                        }
                    }
                }
            }
            HashSet hashSet2 = new HashSet(hashSet);
            hashSet2.remove(str);
            c5855c.m29394i(AbstractC5860h.m29413h(strM29403a), hashSet2);
            j8 = jLongValue - 1;
            c5855c.m29394i(f31818c, Long.valueOf(j8));
        } catch (Throwable th) {
            throw th;
        }
        return j8;
    }

    /* JADX INFO: renamed from: g */
    private synchronized String m34594g(long j8) {
        if (Build.VERSION.SDK_INT >= 26) {
            return new Date(j8).toInstant().atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
        }
        return new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(j8));
    }

    /* JADX INFO: renamed from: h */
    private synchronized AbstractC5858f.a m34595h(C5855c c5855c, String str) {
        for (Map.Entry entry : c5855c.mo29388a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (str.equals((String) it.next())) {
                        return AbstractC5860h.m29413h(((AbstractC5858f.a) entry.getKey()).m29403a());
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    private synchronized void m34596i(C5855c c5855c, String str) {
        try {
            AbstractC5858f.a aVarM34595h = m34595h(c5855c, str);
            if (aVarM34595h == null) {
                return;
            }
            HashSet hashSet = new HashSet((Collection) AbstractC6577c.m32053a(c5855c, aVarM34595h, new HashSet()));
            hashSet.remove(str);
            if (hashSet.isEmpty()) {
                c5855c.m29393h(aVarM34595h);
            } else {
                c5855c.m29394i(aVarM34595h, hashSet);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: l */
    private synchronized void m34597l(C5855c c5855c, AbstractC5858f.a aVar, String str) {
        m34596i(c5855c, str);
        HashSet hashSet = new HashSet((Collection) AbstractC6577c.m32053a(c5855c, aVar, new HashSet()));
        hashSet.add(str);
        c5855c.m29394i(aVar, hashSet);
    }

    /* JADX INFO: renamed from: e */
    synchronized void m34598e() {
        this.f31820a.m32050e(new InterfaceC6123l() { // from class: t5.s
            @Override // p295f7.InterfaceC6123l
            /* JADX INFO: renamed from: a */
            public final Object mo103a(Object obj) {
                return C7355u.m34592c(this.f31815n, (C5855c) obj);
            }
        });
    }

    /* JADX INFO: renamed from: f */
    synchronized List m34599f() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            String strM34594g = m34594g(System.currentTimeMillis());
            for (Map.Entry entry : this.f31820a.m32051f().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    HashSet hashSet = new HashSet((Set) entry.getValue());
                    hashSet.remove(strM34594g);
                    if (!hashSet.isEmpty()) {
                        arrayList.add(AbstractC7356v.m34602a(((AbstractC5858f.a) entry.getKey()).m29403a(), new ArrayList(hashSet)));
                    }
                }
            }
            m34601k(System.currentTimeMillis());
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: j */
    synchronized void m34600j(long j8, final String str) {
        final String strM34594g = m34594g(j8);
        final AbstractC5858f.a aVarM29413h = AbstractC5860h.m29413h(str);
        this.f31820a.m32050e(new InterfaceC6123l() { // from class: t5.r
            @Override // p295f7.InterfaceC6123l
            /* JADX INFO: renamed from: a */
            public final Object mo103a(Object obj) {
                return C7355u.m34591b(this.f31811n, strM34594g, str, aVarM29413h, (C5855c) obj);
            }
        });
    }

    /* JADX INFO: renamed from: k */
    synchronized void m34601k(final long j8) {
        this.f31820a.m32050e(new InterfaceC6123l() { // from class: t5.t
            @Override // p295f7.InterfaceC6123l
            /* JADX INFO: renamed from: a */
            public final Object mo103a(Object obj) {
                return C7355u.m34590a(j8, (C5855c) obj);
            }
        });
    }
}
