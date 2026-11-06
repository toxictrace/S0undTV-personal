package p097K6;

import java.util.ArrayList;
import p034D6.C0358h;
import p115M6.AbstractC1641d;

/* JADX INFO: renamed from: K6.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C1479t {

    /* JADX INFO: renamed from: a */
    public ArrayList f6126a;

    /* JADX INFO: renamed from: b */
    public ArrayList f6127b;

    /* JADX INFO: renamed from: c */
    private int f6128c;

    /* JADX INFO: renamed from: d */
    private int f6129d;

    /* JADX INFO: renamed from: e */
    private int f6130e;

    /* JADX INFO: renamed from: f */
    private int f6131f;

    /* JADX INFO: renamed from: g */
    private C0358h f6132g;

    /* JADX INFO: renamed from: h */
    private boolean f6133h;

    /* JADX INFO: renamed from: i */
    private boolean f6134i;

    /* JADX INFO: renamed from: j */
    private boolean f6135j;

    /* JADX INFO: renamed from: k */
    private ArrayList f6136k;

    /* JADX INFO: renamed from: l */
    private int f6137l;

    /* JADX INFO: renamed from: m */
    private String f6138m;

    public C1479t(int i8) {
        this.f6126a = new ArrayList();
        this.f6127b = new ArrayList();
        this.f6133h = false;
        this.f6136k = new ArrayList();
        this.f6138m = "";
        this.f6137l = i8;
    }

    /* JADX INFO: renamed from: k */
    private AbstractC1641d.n m6838k(int i8) {
        if (i8 != 1) {
            int i9 = this.f6128c;
            if (i9 + i8 < 0) {
                return null;
            }
            int i10 = i9 + i8;
            this.f6128c = i10;
            return (AbstractC1641d.n) this.f6126a.get(i10);
        }
        int size = this.f6126a.size();
        int i11 = this.f6128c;
        if (size < i11 + 1 + i8) {
            return null;
        }
        int i12 = i11 + i8;
        this.f6128c = i12;
        return (AbstractC1641d.n) this.f6126a.get(i12);
    }

    /* JADX INFO: renamed from: l */
    private AbstractC1641d.n m6839l(int i8) {
        if (!m6858s()) {
            return null;
        }
        if (i8 == 1) {
            int size = this.f6127b.size();
            int i9 = this.f6129d;
            if (size >= i9 + 1 + i8) {
                int i10 = i9 + i8;
                this.f6129d = i10;
                return (AbstractC1641d.n) this.f6127b.get(i10);
            }
        } else {
            int i11 = this.f6129d;
            if (i11 + i8 >= 0) {
                int i12 = i11 + i8;
                this.f6129d = i12;
                return (AbstractC1641d.n) this.f6127b.get(i12);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: A */
    public void m6840A(ArrayList arrayList) {
        this.f6136k = arrayList;
    }

    /* JADX INFO: renamed from: B */
    public void m6841B(boolean z8) {
        this.f6135j = z8;
    }

    /* JADX INFO: renamed from: a */
    public AbstractC1641d.n m6842a() {
        return (AbstractC1641d.n) this.f6126a.get(this.f6128c);
    }

    /* JADX INFO: renamed from: b */
    public void m6843b(boolean z8) {
        this.f6133h = z8;
    }

    /* JADX INFO: renamed from: c */
    public boolean m6844c() {
        return this.f6133h;
    }

    /* JADX INFO: renamed from: d */
    public AbstractC1641d.n m6845d() {
        this.f6131f = 1;
        int i8 = this.f6130e;
        if (i8 == 0) {
            return m6838k(1);
        }
        if (i8 != 1) {
            return null;
        }
        return m6839l(1);
    }

    /* JADX INFO: renamed from: e */
    public AbstractC1641d.n m6846e() {
        this.f6131f = -1;
        int i8 = this.f6130e;
        if (i8 == 0) {
            return m6838k(-1);
        }
        if (i8 != 1) {
            return null;
        }
        return m6839l(-1);
    }

    /* JADX INFO: renamed from: f */
    public boolean m6847f() {
        return this.f6135j;
    }

    /* JADX INFO: renamed from: g */
    public void m6848g() {
        this.f6130e = 0;
        this.f6129d = 0;
        this.f6133h = false;
    }

    /* JADX INFO: renamed from: h */
    public int m6849h() {
        return this.f6131f;
    }

    /* JADX INFO: renamed from: i */
    public int m6850i() {
        return this.f6130e;
    }

    /* JADX INFO: renamed from: j */
    public int m6851j() {
        int i8 = this.f6130e;
        if (i8 == 0) {
            return this.f6128c;
        }
        if (i8 != 1) {
            return -1;
        }
        return this.f6129d;
    }

    /* JADX INFO: renamed from: m */
    public int m6852m() {
        return this.f6137l;
    }

    /* JADX INFO: renamed from: n */
    public String m6853n() {
        return this.f6138m;
    }

    /* JADX INFO: renamed from: o */
    public C0358h m6854o() {
        return this.f6132g;
    }

    /* JADX INFO: renamed from: p */
    public ArrayList m6855p() {
        return this.f6136k;
    }

    /* JADX INFO: renamed from: q */
    public void m6856q() {
        this.f6128c = 0;
    }

    /* JADX INFO: renamed from: r */
    public boolean m6857r() {
        return this.f6134i;
    }

    /* JADX INFO: renamed from: s */
    public boolean m6858s() {
        return this.f6127b.contains(AbstractC1641d.n.GAME_LANGUAGE);
    }

    /* JADX INFO: renamed from: t */
    public void m6859t() {
        ArrayList arrayList = this.f6127b;
        AbstractC1641d.n nVar = AbstractC1641d.n.GAME_LANGUAGE;
        if (arrayList.contains(nVar)) {
            this.f6127b.remove(nVar);
        }
    }

    /* JADX INFO: renamed from: u */
    public void m6860u() {
        ArrayList arrayList = this.f6136k;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        this.f6136k = null;
    }

    /* JADX INFO: renamed from: v */
    public void m6861v(int i8) {
        this.f6131f = i8;
    }

    /* JADX INFO: renamed from: w */
    public void m6862w(int i8) {
        this.f6130e = i8;
    }

    /* JADX INFO: renamed from: x */
    public void m6863x() {
        this.f6128c = 0;
        if (this.f6126a.contains(AbstractC1641d.n.LIVE_CHANNEL_HISTORY)) {
            this.f6128c++;
        }
        if (this.f6126a.contains(AbstractC1641d.n.GAME)) {
            this.f6128c++;
        }
    }

    /* JADX INFO: renamed from: y */
    public void m6864y(boolean z8) {
        this.f6134i = z8;
    }

    /* JADX INFO: renamed from: z */
    public void m6865z(C0358h c0358h) {
        this.f6132g = c0358h;
    }

    public C1479t(int i8, String str) {
        this.f6126a = new ArrayList();
        this.f6127b = new ArrayList();
        this.f6133h = false;
        this.f6136k = new ArrayList();
        this.f6138m = "";
        this.f6137l = i8;
        this.f6138m = str.replaceAll(" ", "+");
    }
}
