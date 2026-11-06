package p469y6;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p155R1.AbstractC2228g;
import p155R1.AbstractC2230i;
import p155R1.AbstractC2246y;
import p200W1.AbstractC2666b;
import p200W1.AbstractC2674j;
import p227Z1.InterfaceC3041b;
import p227Z1.InterfaceC3044e;
import p295f7.InterfaceC6123l;

/* JADX INFO: renamed from: y6.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7943t implements InterfaceC7934k {

    /* JADX INFO: renamed from: a */
    private final AbstractC2246y f35212a;

    /* JADX INFO: renamed from: b */
    private final AbstractC2230i f35213b = new a();

    /* JADX INFO: renamed from: c */
    private final AbstractC2228g f35214c = new b();

    /* JADX INFO: renamed from: d */
    private final AbstractC2228g f35215d = new c();

    /* JADX INFO: renamed from: y6.t$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC2230i {
        a() {
        }

        @Override // p155R1.AbstractC2230i
        /* JADX INFO: renamed from: b */
        protected String mo10515b() {
            return "INSERT OR ABORT INTO `vod_info` (`id`,`broadcast_id`,`position`,`last_access`,`published_date`,`video_thumbnail`,`logo_image`,`vod_legth`,`channel_name`,`category_name`,`title`,`channel_id`,`channel_name_english`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p155R1.AbstractC2230i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo10514a(InterfaceC3044e interfaceC3044e, C7933j c7933j) {
            interfaceC3044e.mo11342g(1, c7933j.m37235g());
            interfaceC3044e.mo11342g(2, c7933j.m37229a());
            interfaceC3044e.mo11342g(3, c7933j.m37239k());
            if (c7933j.m37237i() == null) {
                interfaceC3044e.mo11343h(4);
            } else {
                interfaceC3044e.mo11341W(4, c7933j.m37237i());
            }
            if (c7933j.m37240l() == null) {
                interfaceC3044e.mo11343h(5);
            } else {
                interfaceC3044e.mo11341W(5, c7933j.m37240l());
            }
            if (c7933j.m37242n() == null) {
                interfaceC3044e.mo11343h(6);
            } else {
                interfaceC3044e.mo11341W(6, c7933j.m37242n());
            }
            if (c7933j.m37238j() == null) {
                interfaceC3044e.mo11343h(7);
            } else {
                interfaceC3044e.mo11341W(7, c7933j.m37238j());
            }
            interfaceC3044e.mo11342g(8, c7933j.m37243o());
            if (c7933j.m37232d() == null) {
                interfaceC3044e.mo11343h(9);
            } else {
                interfaceC3044e.mo11341W(9, c7933j.m37232d());
            }
            if (c7933j.m37230b() == null) {
                interfaceC3044e.mo11343h(10);
            } else {
                interfaceC3044e.mo11341W(10, c7933j.m37230b());
            }
            if (c7933j.m37241m() == null) {
                interfaceC3044e.mo11343h(11);
            } else {
                interfaceC3044e.mo11341W(11, c7933j.m37241m());
            }
            interfaceC3044e.mo11342g(12, c7933j.m37231c());
            if (c7933j.m37233e() == null) {
                interfaceC3044e.mo11343h(13);
            } else {
                interfaceC3044e.mo11341W(13, c7933j.m37233e());
            }
        }
    }

    /* JADX INFO: renamed from: y6.t$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends AbstractC2228g {
        b() {
        }

        @Override // p155R1.AbstractC2228g
        /* JADX INFO: renamed from: b */
        protected String mo10509b() {
            return "DELETE FROM `vod_info` WHERE `id` = ?";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p155R1.AbstractC2228g
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo10508a(InterfaceC3044e interfaceC3044e, C7933j c7933j) {
            interfaceC3044e.mo11342g(1, c7933j.m37235g());
        }
    }

    /* JADX INFO: renamed from: y6.t$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c extends AbstractC2228g {
        c() {
        }

        @Override // p155R1.AbstractC2228g
        /* JADX INFO: renamed from: b */
        protected String mo10509b() {
            return "UPDATE OR ABORT `vod_info` SET `id` = ?,`broadcast_id` = ?,`position` = ?,`last_access` = ?,`published_date` = ?,`video_thumbnail` = ?,`logo_image` = ?,`vod_legth` = ?,`channel_name` = ?,`category_name` = ?,`title` = ?,`channel_id` = ?,`channel_name_english` = ? WHERE `id` = ?";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p155R1.AbstractC2228g
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo10508a(InterfaceC3044e interfaceC3044e, C7933j c7933j) {
            interfaceC3044e.mo11342g(1, c7933j.m37235g());
            interfaceC3044e.mo11342g(2, c7933j.m37229a());
            interfaceC3044e.mo11342g(3, c7933j.m37239k());
            if (c7933j.m37237i() == null) {
                interfaceC3044e.mo11343h(4);
            } else {
                interfaceC3044e.mo11341W(4, c7933j.m37237i());
            }
            if (c7933j.m37240l() == null) {
                interfaceC3044e.mo11343h(5);
            } else {
                interfaceC3044e.mo11341W(5, c7933j.m37240l());
            }
            if (c7933j.m37242n() == null) {
                interfaceC3044e.mo11343h(6);
            } else {
                interfaceC3044e.mo11341W(6, c7933j.m37242n());
            }
            if (c7933j.m37238j() == null) {
                interfaceC3044e.mo11343h(7);
            } else {
                interfaceC3044e.mo11341W(7, c7933j.m37238j());
            }
            interfaceC3044e.mo11342g(8, c7933j.m37243o());
            if (c7933j.m37232d() == null) {
                interfaceC3044e.mo11343h(9);
            } else {
                interfaceC3044e.mo11341W(9, c7933j.m37232d());
            }
            if (c7933j.m37230b() == null) {
                interfaceC3044e.mo11343h(10);
            } else {
                interfaceC3044e.mo11341W(10, c7933j.m37230b());
            }
            if (c7933j.m37241m() == null) {
                interfaceC3044e.mo11343h(11);
            } else {
                interfaceC3044e.mo11341W(11, c7933j.m37241m());
            }
            interfaceC3044e.mo11342g(12, c7933j.m37231c());
            if (c7933j.m37233e() == null) {
                interfaceC3044e.mo11343h(13);
            } else {
                interfaceC3044e.mo11341W(13, c7933j.m37233e());
            }
            interfaceC3044e.mo11342g(14, c7933j.m37235g());
        }
    }

    public C7943t(AbstractC2246y abstractC2246y) {
        this.f35212a = abstractC2246y;
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ Object m37262h(InterfaceC3041b interfaceC3041b) {
        InterfaceC3044e interfaceC3044eMo11331b1 = interfaceC3041b.mo11331b1("UPDATE vod_info SET last_access = NULL WHERE last_access IS NOT NULL");
        try {
            interfaceC3044eMo11331b1.mo11340U0();
            return null;
        } finally {
            interfaceC3044eMo11331b1.close();
        }
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ Object m37263i(C7943t c7943t, C7933j c7933j, InterfaceC3041b interfaceC3041b) throws Exception {
        c7943t.f35215d.m10510c(interfaceC3041b, c7933j);
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ List m37264j(InterfaceC3041b interfaceC3041b) {
        InterfaceC3044e interfaceC3044eMo11331b1 = interfaceC3041b.mo11331b1("Select * FROM vod_info WHERE last_access IS NOT NULL and channel_name_english IS NOT NULL");
        try {
            int iM12615c = AbstractC2674j.m12615c(interfaceC3044eMo11331b1, "id");
            int iM12615c2 = AbstractC2674j.m12615c(interfaceC3044eMo11331b1, "broadcast_id");
            int iM12615c3 = AbstractC2674j.m12615c(interfaceC3044eMo11331b1, "position");
            int iM12615c4 = AbstractC2674j.m12615c(interfaceC3044eMo11331b1, "last_access");
            int iM12615c5 = AbstractC2674j.m12615c(interfaceC3044eMo11331b1, "published_date");
            int iM12615c6 = AbstractC2674j.m12615c(interfaceC3044eMo11331b1, "video_thumbnail");
            int iM12615c7 = AbstractC2674j.m12615c(interfaceC3044eMo11331b1, "logo_image");
            int iM12615c8 = AbstractC2674j.m12615c(interfaceC3044eMo11331b1, "vod_legth");
            int iM12615c9 = AbstractC2674j.m12615c(interfaceC3044eMo11331b1, "channel_name");
            int iM12615c10 = AbstractC2674j.m12615c(interfaceC3044eMo11331b1, "category_name");
            int iM12615c11 = AbstractC2674j.m12615c(interfaceC3044eMo11331b1, "title");
            int iM12615c12 = AbstractC2674j.m12615c(interfaceC3044eMo11331b1, "channel_id");
            int iM12615c13 = AbstractC2674j.m12615c(interfaceC3044eMo11331b1, "channel_name_english");
            ArrayList arrayList = new ArrayList();
            while (interfaceC3044eMo11331b1.mo11340U0()) {
                C7933j c7933j = new C7933j();
                int i8 = iM12615c13;
                ArrayList arrayList2 = arrayList;
                c7933j.m37250v((int) interfaceC3044eMo11331b1.getLong(iM12615c));
                c7933j.m37245q(interfaceC3044eMo11331b1.getLong(iM12615c2));
                c7933j.m37253y((int) interfaceC3044eMo11331b1.getLong(iM12615c3));
                c7933j.m37251w(interfaceC3044eMo11331b1.isNull(iM12615c4) ? null : interfaceC3044eMo11331b1.mo11345x0(iM12615c4));
                c7933j.m37254z(interfaceC3044eMo11331b1.isNull(iM12615c5) ? null : interfaceC3044eMo11331b1.mo11345x0(iM12615c5));
                c7933j.m37227B(interfaceC3044eMo11331b1.isNull(iM12615c6) ? null : interfaceC3044eMo11331b1.mo11345x0(iM12615c6));
                c7933j.m37252x(interfaceC3044eMo11331b1.isNull(iM12615c7) ? null : interfaceC3044eMo11331b1.mo11345x0(iM12615c7));
                c7933j.m37228C((int) interfaceC3044eMo11331b1.getLong(iM12615c8));
                c7933j.m37248t(interfaceC3044eMo11331b1.isNull(iM12615c9) ? null : interfaceC3044eMo11331b1.mo11345x0(iM12615c9));
                c7933j.m37246r(interfaceC3044eMo11331b1.isNull(iM12615c10) ? null : interfaceC3044eMo11331b1.mo11345x0(iM12615c10));
                c7933j.m37226A(interfaceC3044eMo11331b1.isNull(iM12615c11) ? null : interfaceC3044eMo11331b1.mo11345x0(iM12615c11));
                c7933j.m37247s((int) interfaceC3044eMo11331b1.getLong(iM12615c12));
                c7933j.m37249u(interfaceC3044eMo11331b1.isNull(i8) ? null : interfaceC3044eMo11331b1.mo11345x0(i8));
                arrayList2.add(c7933j);
                iM12615c13 = i8;
                arrayList = arrayList2;
            }
            return arrayList;
        } finally {
            interfaceC3044eMo11331b1.close();
        }
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ List m37265k(InterfaceC3041b interfaceC3041b) {
        InterfaceC3044e interfaceC3044eMo11331b1 = interfaceC3041b.mo11331b1("Select * FROM vod_info");
        try {
            int iM12615c = AbstractC2674j.m12615c(interfaceC3044eMo11331b1, "id");
            int iM12615c2 = AbstractC2674j.m12615c(interfaceC3044eMo11331b1, "broadcast_id");
            int iM12615c3 = AbstractC2674j.m12615c(interfaceC3044eMo11331b1, "position");
            int iM12615c4 = AbstractC2674j.m12615c(interfaceC3044eMo11331b1, "last_access");
            int iM12615c5 = AbstractC2674j.m12615c(interfaceC3044eMo11331b1, "published_date");
            int iM12615c6 = AbstractC2674j.m12615c(interfaceC3044eMo11331b1, "video_thumbnail");
            int iM12615c7 = AbstractC2674j.m12615c(interfaceC3044eMo11331b1, "logo_image");
            int iM12615c8 = AbstractC2674j.m12615c(interfaceC3044eMo11331b1, "vod_legth");
            int iM12615c9 = AbstractC2674j.m12615c(interfaceC3044eMo11331b1, "channel_name");
            int iM12615c10 = AbstractC2674j.m12615c(interfaceC3044eMo11331b1, "category_name");
            int iM12615c11 = AbstractC2674j.m12615c(interfaceC3044eMo11331b1, "title");
            int iM12615c12 = AbstractC2674j.m12615c(interfaceC3044eMo11331b1, "channel_id");
            int iM12615c13 = AbstractC2674j.m12615c(interfaceC3044eMo11331b1, "channel_name_english");
            ArrayList arrayList = new ArrayList();
            while (interfaceC3044eMo11331b1.mo11340U0()) {
                C7933j c7933j = new C7933j();
                int i8 = iM12615c13;
                ArrayList arrayList2 = arrayList;
                c7933j.m37250v((int) interfaceC3044eMo11331b1.getLong(iM12615c));
                c7933j.m37245q(interfaceC3044eMo11331b1.getLong(iM12615c2));
                c7933j.m37253y((int) interfaceC3044eMo11331b1.getLong(iM12615c3));
                c7933j.m37251w(interfaceC3044eMo11331b1.isNull(iM12615c4) ? null : interfaceC3044eMo11331b1.mo11345x0(iM12615c4));
                c7933j.m37254z(interfaceC3044eMo11331b1.isNull(iM12615c5) ? null : interfaceC3044eMo11331b1.mo11345x0(iM12615c5));
                c7933j.m37227B(interfaceC3044eMo11331b1.isNull(iM12615c6) ? null : interfaceC3044eMo11331b1.mo11345x0(iM12615c6));
                c7933j.m37252x(interfaceC3044eMo11331b1.isNull(iM12615c7) ? null : interfaceC3044eMo11331b1.mo11345x0(iM12615c7));
                c7933j.m37228C((int) interfaceC3044eMo11331b1.getLong(iM12615c8));
                c7933j.m37248t(interfaceC3044eMo11331b1.isNull(iM12615c9) ? null : interfaceC3044eMo11331b1.mo11345x0(iM12615c9));
                c7933j.m37246r(interfaceC3044eMo11331b1.isNull(iM12615c10) ? null : interfaceC3044eMo11331b1.mo11345x0(iM12615c10));
                c7933j.m37226A(interfaceC3044eMo11331b1.isNull(iM12615c11) ? null : interfaceC3044eMo11331b1.mo11345x0(iM12615c11));
                c7933j.m37247s((int) interfaceC3044eMo11331b1.getLong(iM12615c12));
                c7933j.m37249u(interfaceC3044eMo11331b1.isNull(i8) ? null : interfaceC3044eMo11331b1.mo11345x0(i8));
                arrayList2.add(c7933j);
                iM12615c13 = i8;
                arrayList = arrayList2;
            }
            return arrayList;
        } finally {
            interfaceC3044eMo11331b1.close();
        }
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ C7933j m37266l(long j8, InterfaceC3041b interfaceC3041b) {
        InterfaceC3044e interfaceC3044eMo11331b1 = interfaceC3041b.mo11331b1("SELECT * FROM vod_info WHERE broadcast_id = ?");
        try {
            interfaceC3044eMo11331b1.mo11342g(1, j8);
            int iM12615c = AbstractC2674j.m12615c(interfaceC3044eMo11331b1, "id");
            int iM12615c2 = AbstractC2674j.m12615c(interfaceC3044eMo11331b1, "broadcast_id");
            int iM12615c3 = AbstractC2674j.m12615c(interfaceC3044eMo11331b1, "position");
            int iM12615c4 = AbstractC2674j.m12615c(interfaceC3044eMo11331b1, "last_access");
            int iM12615c5 = AbstractC2674j.m12615c(interfaceC3044eMo11331b1, "published_date");
            int iM12615c6 = AbstractC2674j.m12615c(interfaceC3044eMo11331b1, "video_thumbnail");
            int iM12615c7 = AbstractC2674j.m12615c(interfaceC3044eMo11331b1, "logo_image");
            int iM12615c8 = AbstractC2674j.m12615c(interfaceC3044eMo11331b1, "vod_legth");
            int iM12615c9 = AbstractC2674j.m12615c(interfaceC3044eMo11331b1, "channel_name");
            int iM12615c10 = AbstractC2674j.m12615c(interfaceC3044eMo11331b1, "category_name");
            int iM12615c11 = AbstractC2674j.m12615c(interfaceC3044eMo11331b1, "title");
            int iM12615c12 = AbstractC2674j.m12615c(interfaceC3044eMo11331b1, "channel_id");
            int iM12615c13 = AbstractC2674j.m12615c(interfaceC3044eMo11331b1, "channel_name_english");
            C7933j c7933j = null;
            String strMo11345x0 = null;
            if (interfaceC3044eMo11331b1.mo11340U0()) {
                C7933j c7933j2 = new C7933j();
                c7933j2.m37250v((int) interfaceC3044eMo11331b1.getLong(iM12615c));
                c7933j2.m37245q(interfaceC3044eMo11331b1.getLong(iM12615c2));
                c7933j2.m37253y((int) interfaceC3044eMo11331b1.getLong(iM12615c3));
                c7933j2.m37251w(interfaceC3044eMo11331b1.isNull(iM12615c4) ? null : interfaceC3044eMo11331b1.mo11345x0(iM12615c4));
                c7933j2.m37254z(interfaceC3044eMo11331b1.isNull(iM12615c5) ? null : interfaceC3044eMo11331b1.mo11345x0(iM12615c5));
                c7933j2.m37227B(interfaceC3044eMo11331b1.isNull(iM12615c6) ? null : interfaceC3044eMo11331b1.mo11345x0(iM12615c6));
                c7933j2.m37252x(interfaceC3044eMo11331b1.isNull(iM12615c7) ? null : interfaceC3044eMo11331b1.mo11345x0(iM12615c7));
                c7933j2.m37228C((int) interfaceC3044eMo11331b1.getLong(iM12615c8));
                c7933j2.m37248t(interfaceC3044eMo11331b1.isNull(iM12615c9) ? null : interfaceC3044eMo11331b1.mo11345x0(iM12615c9));
                c7933j2.m37246r(interfaceC3044eMo11331b1.isNull(iM12615c10) ? null : interfaceC3044eMo11331b1.mo11345x0(iM12615c10));
                c7933j2.m37226A(interfaceC3044eMo11331b1.isNull(iM12615c11) ? null : interfaceC3044eMo11331b1.mo11345x0(iM12615c11));
                c7933j2.m37247s((int) interfaceC3044eMo11331b1.getLong(iM12615c12));
                if (!interfaceC3044eMo11331b1.isNull(iM12615c13)) {
                    strMo11345x0 = interfaceC3044eMo11331b1.mo11345x0(iM12615c13);
                }
                c7933j2.m37249u(strMo11345x0);
                c7933j = c7933j2;
            }
            return c7933j;
        } finally {
            interfaceC3044eMo11331b1.close();
        }
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ Object m37267m(C7943t c7943t, List list, InterfaceC3041b interfaceC3041b) throws Exception {
        c7943t.f35215d.m10511d(interfaceC3041b, list);
        return null;
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ Object m37268n(C7943t c7943t, C7933j c7933j, InterfaceC3041b interfaceC3041b) throws Exception {
        c7943t.f35213b.m10516c(interfaceC3041b, c7933j);
        return null;
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ Object m37269o(C7943t c7943t, C7933j c7933j, InterfaceC3041b interfaceC3041b) throws Exception {
        c7943t.f35214c.m10510c(interfaceC3041b, c7933j);
        return null;
    }

    /* JADX INFO: renamed from: p */
    public static List m37270p() {
        return Collections.EMPTY_LIST;
    }

    @Override // p469y6.InterfaceC7934k
    /* JADX INFO: renamed from: a */
    public void mo37255a(final List list) {
        AbstractC2666b.m12586d(this.f35212a, false, true, new InterfaceC6123l() { // from class: y6.s
            @Override // p295f7.InterfaceC6123l
            /* JADX INFO: renamed from: a */
            public final Object mo103a(Object obj) {
                return C7943t.m37267m(this.f35210n, list, (InterfaceC3041b) obj);
            }
        });
    }

    @Override // p469y6.InterfaceC7934k
    /* JADX INFO: renamed from: b */
    public C7933j mo37256b(final long j8) {
        return (C7933j) AbstractC2666b.m12586d(this.f35212a, true, false, new InterfaceC6123l() { // from class: y6.n
            @Override // p295f7.InterfaceC6123l
            /* JADX INFO: renamed from: a */
            public final Object mo103a(Object obj) {
                return C7943t.m37266l(j8, (InterfaceC3041b) obj);
            }
        });
    }

    @Override // p469y6.InterfaceC7934k
    /* JADX INFO: renamed from: c */
    public void mo37257c(final C7933j c7933j) {
        AbstractC2666b.m12586d(this.f35212a, false, true, new InterfaceC6123l() { // from class: y6.l
            @Override // p295f7.InterfaceC6123l
            /* JADX INFO: renamed from: a */
            public final Object mo103a(Object obj) {
                return C7943t.m37263i(this.f35203n, c7933j, (InterfaceC3041b) obj);
            }
        });
    }

    @Override // p469y6.InterfaceC7934k
    /* JADX INFO: renamed from: d */
    public void mo37258d() {
        AbstractC2666b.m12586d(this.f35212a, false, true, new InterfaceC6123l() { // from class: y6.r
            @Override // p295f7.InterfaceC6123l
            /* JADX INFO: renamed from: a */
            public final Object mo103a(Object obj) {
                return C7943t.m37262h((InterfaceC3041b) obj);
            }
        });
    }

    @Override // p469y6.InterfaceC7934k
    /* JADX INFO: renamed from: e */
    public void mo37259e(final C7933j c7933j) {
        AbstractC2666b.m12586d(this.f35212a, false, true, new InterfaceC6123l() { // from class: y6.p
            @Override // p295f7.InterfaceC6123l
            /* JADX INFO: renamed from: a */
            public final Object mo103a(Object obj) {
                return C7943t.m37269o(this.f35208n, c7933j, (InterfaceC3041b) obj);
            }
        });
    }

    @Override // p469y6.InterfaceC7934k
    /* JADX INFO: renamed from: f */
    public void mo37260f(final C7933j c7933j) {
        AbstractC2666b.m12586d(this.f35212a, false, true, new InterfaceC6123l() { // from class: y6.m
            @Override // p295f7.InterfaceC6123l
            /* JADX INFO: renamed from: a */
            public final Object mo103a(Object obj) {
                return C7943t.m37268n(this.f35205n, c7933j, (InterfaceC3041b) obj);
            }
        });
    }

    @Override // p469y6.InterfaceC7934k
    /* JADX INFO: renamed from: g */
    public List mo37261g() {
        return (List) AbstractC2666b.m12586d(this.f35212a, true, false, new InterfaceC6123l() { // from class: y6.q
            @Override // p295f7.InterfaceC6123l
            /* JADX INFO: renamed from: a */
            public final Object mo103a(Object obj) {
                return C7943t.m37264j((InterfaceC3041b) obj);
            }
        });
    }

    @Override // p469y6.InterfaceC7934k
    public List getAll() {
        return (List) AbstractC2666b.m12586d(this.f35212a, true, false, new InterfaceC6123l() { // from class: y6.o
            @Override // p295f7.InterfaceC6123l
            /* JADX INFO: renamed from: a */
            public final Object mo103a(Object obj) {
                return C7943t.m37265k((InterfaceC3041b) obj);
            }
        });
    }
}
