package p286e8;

import java.util.ArrayList;
import java.util.List;
import p276d8.C5906U;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: e8.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6038n {

    /* JADX INFO: renamed from: a */
    private final C5906U f27119a;

    /* JADX INFO: renamed from: b */
    private final boolean f27120b;

    /* JADX INFO: renamed from: c */
    private final String f27121c;

    /* JADX INFO: renamed from: d */
    private final long f27122d;

    /* JADX INFO: renamed from: e */
    private final long f27123e;

    /* JADX INFO: renamed from: f */
    private final long f27124f;

    /* JADX INFO: renamed from: g */
    private final int f27125g;

    /* JADX INFO: renamed from: h */
    private final long f27126h;

    /* JADX INFO: renamed from: i */
    private final int f27127i;

    /* JADX INFO: renamed from: j */
    private final int f27128j;

    /* JADX INFO: renamed from: k */
    private final Long f27129k;

    /* JADX INFO: renamed from: l */
    private final Long f27130l;

    /* JADX INFO: renamed from: m */
    private final Long f27131m;

    /* JADX INFO: renamed from: n */
    private final Integer f27132n;

    /* JADX INFO: renamed from: o */
    private final Integer f27133o;

    /* JADX INFO: renamed from: p */
    private final Integer f27134p;

    /* JADX INFO: renamed from: q */
    private final List f27135q;

    public C6038n(C5906U c5906u, boolean z8, String str, long j8, long j9, long j10, int i8, long j11, int i9, int i10, Long l8, Long l9, Long l10, Integer num, Integer num2, Integer num3) {
        AbstractC6232n.m31003e(c5906u, "canonicalPath");
        AbstractC6232n.m31003e(str, "comment");
        this.f27119a = c5906u;
        this.f27120b = z8;
        this.f27121c = str;
        this.f27122d = j8;
        this.f27123e = j9;
        this.f27124f = j10;
        this.f27125g = i8;
        this.f27126h = j11;
        this.f27127i = i9;
        this.f27128j = i10;
        this.f27129k = l8;
        this.f27130l = l9;
        this.f27131m = l10;
        this.f27132n = num;
        this.f27133o = num2;
        this.f27134p = num3;
        this.f27135q = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public final C6038n m30477a(Integer num, Integer num2, Integer num3) {
        return new C6038n(this.f27119a, this.f27120b, this.f27121c, this.f27122d, this.f27123e, this.f27124f, this.f27125g, this.f27126h, this.f27127i, this.f27128j, this.f27129k, this.f27130l, this.f27131m, num, num2, num3);
    }

    /* JADX INFO: renamed from: b */
    public final C5906U m30478b() {
        return this.f27119a;
    }

    /* JADX INFO: renamed from: c */
    public final List m30479c() {
        return this.f27135q;
    }

    /* JADX INFO: renamed from: d */
    public final long m30480d() {
        return this.f27123e;
    }

    /* JADX INFO: renamed from: e */
    public final int m30481e() {
        return this.f27125g;
    }

    /* JADX INFO: renamed from: f */
    public final Long m30482f() {
        Long l8 = this.f27131m;
        if (l8 != null) {
            return Long.valueOf(AbstractC6042r.m30493f(l8.longValue()));
        }
        Integer num = this.f27134p;
        if (num != null) {
            return Long.valueOf(((long) num.intValue()) * 1000);
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final Long m30483g() {
        Long l8 = this.f27130l;
        if (l8 != null) {
            return Long.valueOf(AbstractC6042r.m30493f(l8.longValue()));
        }
        Integer num = this.f27133o;
        if (num != null) {
            return Long.valueOf(((long) num.intValue()) * 1000);
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final Long m30484h() {
        Long l8 = this.f27129k;
        if (l8 != null) {
            return Long.valueOf(AbstractC6042r.m30493f(l8.longValue()));
        }
        Integer num = this.f27132n;
        if (num != null) {
            return Long.valueOf(((long) num.intValue()) * 1000);
        }
        int i8 = this.f27128j;
        if (i8 != -1) {
            return AbstractC6042r.m30492e(this.f27127i, i8);
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final long m30485i() {
        return this.f27126h;
    }

    /* JADX INFO: renamed from: j */
    public final long m30486j() {
        return this.f27124f;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m30487k() {
        return this.f27120b;
    }

    public /* synthetic */ C6038n(C5906U c5906u, boolean z8, String str, long j8, long j9, long j10, int i8, long j11, int i9, int i10, Long l8, Long l9, Long l10, Integer num, Integer num2, Integer num3, int i11, AbstractC6226h abstractC6226h) {
        this(c5906u, (i11 & 2) != 0 ? false : z8, (i11 & 4) != 0 ? "" : str, (i11 & 8) != 0 ? -1L : j8, (i11 & 16) != 0 ? -1L : j9, (i11 & 32) != 0 ? -1L : j10, (i11 & 64) != 0 ? -1 : i8, (i11 & 128) == 0 ? j11 : -1L, (i11 & 256) != 0 ? -1 : i9, (i11 & 512) == 0 ? i10 : -1, (i11 & 1024) != 0 ? null : l8, (i11 & 2048) != 0 ? null : l9, (i11 & 4096) != 0 ? null : l10, (i11 & 8192) != 0 ? null : num, (i11 & 16384) != 0 ? null : num2, (i11 & 32768) != 0 ? null : num3);
    }
}
