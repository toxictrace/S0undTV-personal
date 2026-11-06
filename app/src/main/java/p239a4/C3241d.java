package p239a4;

import android.accounts.Account;
import android.support.v4.media.session.AbstractC3307b;
import android.view.View;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p367n4.C6727a;
import p408s.C7162b;

/* JADX INFO: renamed from: a4.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3241d {

    /* JADX INFO: renamed from: a */
    private final Account f13143a;

    /* JADX INFO: renamed from: b */
    private final Set f13144b;

    /* JADX INFO: renamed from: c */
    private final Set f13145c;

    /* JADX INFO: renamed from: d */
    private final Map f13146d;

    /* JADX INFO: renamed from: e */
    private final int f13147e;

    /* JADX INFO: renamed from: f */
    private final View f13148f;

    /* JADX INFO: renamed from: g */
    private final String f13149g;

    /* JADX INFO: renamed from: h */
    private final String f13150h;

    /* JADX INFO: renamed from: i */
    private final C6727a f13151i;

    /* JADX INFO: renamed from: j */
    private Integer f13152j;

    /* JADX INFO: renamed from: a4.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private Account f13153a;

        /* JADX INFO: renamed from: b */
        private C7162b f13154b;

        /* JADX INFO: renamed from: c */
        private String f13155c;

        /* JADX INFO: renamed from: d */
        private String f13156d;

        /* JADX INFO: renamed from: e */
        private final C6727a f13157e = C6727a.f29509j;

        /* JADX INFO: renamed from: a */
        public C3241d m14590a() {
            return new C3241d(this.f13153a, this.f13154b, null, 0, null, this.f13155c, this.f13156d, this.f13157e, false);
        }

        /* JADX INFO: renamed from: b */
        public a m14591b(String str) {
            this.f13155c = str;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public final a m14592c(Collection collection) {
            if (this.f13154b == null) {
                this.f13154b = new C7162b();
            }
            this.f13154b.addAll(collection);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public final a m14593d(Account account) {
            this.f13153a = account;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public final a m14594e(String str) {
            this.f13156d = str;
            return this;
        }
    }

    public C3241d(Account account, Set set, Map map, int i8, View view, String str, String str2, C6727a c6727a, boolean z8) {
        this.f13143a = account;
        Set setUnmodifiableSet = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.f13144b = setUnmodifiableSet;
        map = map == null ? Collections.EMPTY_MAP : map;
        this.f13146d = map;
        this.f13148f = view;
        this.f13147e = i8;
        this.f13149g = str;
        this.f13150h = str2;
        this.f13151i = c6727a == null ? C6727a.f29509j : c6727a;
        HashSet hashSet = new HashSet(setUnmodifiableSet);
        Iterator it = map.values().iterator();
        if (it.hasNext()) {
            AbstractC3307b.m14783a(it.next());
            throw null;
        }
        this.f13145c = Collections.unmodifiableSet(hashSet);
    }

    /* JADX INFO: renamed from: a */
    public Account m14581a() {
        return this.f13143a;
    }

    /* JADX INFO: renamed from: b */
    public Account m14582b() {
        Account account = this.f13143a;
        return account != null ? account : new Account("<<default account>>", "com.google");
    }

    /* JADX INFO: renamed from: c */
    public Set m14583c() {
        return this.f13145c;
    }

    /* JADX INFO: renamed from: d */
    public String m14584d() {
        return this.f13149g;
    }

    /* JADX INFO: renamed from: e */
    public Set m14585e() {
        return this.f13144b;
    }

    /* JADX INFO: renamed from: f */
    public final C6727a m14586f() {
        return this.f13151i;
    }

    /* JADX INFO: renamed from: g */
    public final Integer m14587g() {
        return this.f13152j;
    }

    /* JADX INFO: renamed from: h */
    public final String m14588h() {
        return this.f13150h;
    }

    /* JADX INFO: renamed from: i */
    public final void m14589i(Integer num) {
        this.f13152j = num;
    }
}
