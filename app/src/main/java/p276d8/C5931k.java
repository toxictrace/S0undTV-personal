package p276d8;

import java.util.ArrayList;
import java.util.Map;
import p169S6.AbstractC2345G;
import p169S6.AbstractC2370p;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: d8.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C5931k {

    /* JADX INFO: renamed from: a */
    private final boolean f26460a;

    /* JADX INFO: renamed from: b */
    private final boolean f26461b;

    /* JADX INFO: renamed from: c */
    private final C5906U f26462c;

    /* JADX INFO: renamed from: d */
    private final Long f26463d;

    /* JADX INFO: renamed from: e */
    private final Long f26464e;

    /* JADX INFO: renamed from: f */
    private final Long f26465f;

    /* JADX INFO: renamed from: g */
    private final Long f26466g;

    /* JADX INFO: renamed from: h */
    private final Map f26467h;

    public C5931k(boolean z8, boolean z9, C5906U c5906u, Long l8, Long l9, Long l10, Long l11, Map map) {
        AbstractC6232n.m31003e(map, "extras");
        this.f26460a = z8;
        this.f26461b = z9;
        this.f26462c = c5906u;
        this.f26463d = l8;
        this.f26464e = l9;
        this.f26465f = l10;
        this.f26466g = l11;
        this.f26467h = AbstractC2345G.m10934s(map);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C5931k m29831b(C5931k c5931k, boolean z8, boolean z9, C5906U c5906u, Long l8, Long l9, Long l10, Long l11, Map map, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            z8 = c5931k.f26460a;
        }
        if ((i8 & 2) != 0) {
            z9 = c5931k.f26461b;
        }
        if ((i8 & 4) != 0) {
            c5906u = c5931k.f26462c;
        }
        if ((i8 & 8) != 0) {
            l8 = c5931k.f26463d;
        }
        if ((i8 & 16) != 0) {
            l9 = c5931k.f26464e;
        }
        if ((i8 & 32) != 0) {
            l10 = c5931k.f26465f;
        }
        if ((i8 & 64) != 0) {
            l11 = c5931k.f26466g;
        }
        if ((i8 & 128) != 0) {
            map = c5931k.f26467h;
        }
        Long l12 = l11;
        Map map2 = map;
        Long l13 = l9;
        Long l14 = l10;
        return c5931k.m29832a(z8, z9, c5906u, l8, l13, l14, l12, map2);
    }

    /* JADX INFO: renamed from: a */
    public final C5931k m29832a(boolean z8, boolean z9, C5906U c5906u, Long l8, Long l9, Long l10, Long l11, Map map) {
        AbstractC6232n.m31003e(map, "extras");
        return new C5931k(z8, z9, c5906u, l8, l9, l10, l11, map);
    }

    /* JADX INFO: renamed from: c */
    public final Long m29833c() {
        return this.f26463d;
    }

    /* JADX INFO: renamed from: d */
    public final C5906U m29834d() {
        return this.f26462c;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m29835e() {
        return this.f26461b;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        if (this.f26460a) {
            arrayList.add("isRegularFile");
        }
        if (this.f26461b) {
            arrayList.add("isDirectory");
        }
        if (this.f26463d != null) {
            arrayList.add("byteCount=" + this.f26463d.longValue());
        }
        if (this.f26464e != null) {
            arrayList.add("createdAt=" + this.f26464e.longValue());
        }
        if (this.f26465f != null) {
            arrayList.add("lastModifiedAt=" + this.f26465f.longValue());
        }
        if (this.f26466g != null) {
            arrayList.add("lastAccessedAt=" + this.f26466g.longValue());
        }
        if (!this.f26467h.isEmpty()) {
            arrayList.add("extras=" + this.f26467h);
        }
        return AbstractC2370p.m11073U(arrayList, ", ", "FileMetadata(", ")", 0, null, null, 56, null);
    }

    public /* synthetic */ C5931k(boolean z8, boolean z9, C5906U c5906u, Long l8, Long l9, Long l10, Long l11, Map map, int i8, AbstractC6226h abstractC6226h) {
        this((i8 & 1) != 0 ? false : z8, (i8 & 2) != 0 ? false : z9, (i8 & 4) != 0 ? null : c5906u, (i8 & 8) != 0 ? null : l8, (i8 & 16) != 0 ? null : l9, (i8 & 32) != 0 ? null : l10, (i8 & 64) != 0 ? null : l11, (i8 & 128) != 0 ? AbstractC2345G.m10924i() : map);
    }
}
