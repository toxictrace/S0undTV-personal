package p469y6;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p155R1.AbstractC2230i;
import p155R1.AbstractC2246y;
import p200W1.AbstractC2666b;
import p200W1.AbstractC2674j;
import p227Z1.InterfaceC3041b;
import p227Z1.InterfaceC3044e;
import p295f7.InterfaceC6123l;

/* JADX INFO: renamed from: y6.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7930g implements InterfaceC7924a {

    /* JADX INFO: renamed from: a */
    private final AbstractC2246y f35181a;

    /* JADX INFO: renamed from: b */
    private final AbstractC2230i f35182b = new a();

    /* JADX INFO: renamed from: y6.g$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC2230i {
        a() {
        }

        @Override // p155R1.AbstractC2230i
        /* JADX INFO: renamed from: b */
        protected String mo10515b() {
            return "INSERT OR ABORT INTO `favorite_info` (`id`,`channel_id`,`favorite_type`) VALUES (nullif(?, 0),?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p155R1.AbstractC2230i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo10514a(InterfaceC3044e interfaceC3044e, C7931h c7931h) {
            interfaceC3044e.mo11342g(1, c7931h.m37221c());
            if (c7931h.m37219a() == null) {
                interfaceC3044e.mo11343h(2);
            } else {
                interfaceC3044e.mo11341W(2, c7931h.m37219a());
            }
            if (c7931h.m37220b() == null) {
                interfaceC3044e.mo11343h(3);
            } else {
                interfaceC3044e.mo11341W(3, c7931h.m37220b());
            }
        }
    }

    public C7930g(AbstractC2246y abstractC2246y) {
        this.f35181a = abstractC2246y;
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ Object m37212f(String str, InterfaceC3041b interfaceC3041b) {
        InterfaceC3044e interfaceC3044eMo11331b1 = interfaceC3041b.mo11331b1("DELETE FROM favorite_info WHERE favorite_type = ?");
        try {
            if (str == null) {
                interfaceC3044eMo11331b1.mo11343h(1);
            } else {
                interfaceC3044eMo11331b1.mo11341W(1, str);
            }
            interfaceC3044eMo11331b1.mo11340U0();
            interfaceC3044eMo11331b1.close();
            return null;
        } catch (Throwable th) {
            interfaceC3044eMo11331b1.close();
            throw th;
        }
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ List m37213g(String str, String str2, InterfaceC3041b interfaceC3041b) {
        InterfaceC3044e interfaceC3044eMo11331b1 = interfaceC3041b.mo11331b1("SELECT * FROM favorite_info WHERE channel_id = ? AND favorite_type = ?");
        try {
            if (str == null) {
                interfaceC3044eMo11331b1.mo11343h(1);
            } else {
                interfaceC3044eMo11331b1.mo11341W(1, str);
            }
            if (str2 == null) {
                interfaceC3044eMo11331b1.mo11343h(2);
            } else {
                interfaceC3044eMo11331b1.mo11341W(2, str2);
            }
            int iM12615c = AbstractC2674j.m12615c(interfaceC3044eMo11331b1, "id");
            int iM12615c2 = AbstractC2674j.m12615c(interfaceC3044eMo11331b1, "channel_id");
            int iM12615c3 = AbstractC2674j.m12615c(interfaceC3044eMo11331b1, "favorite_type");
            ArrayList arrayList = new ArrayList();
            while (interfaceC3044eMo11331b1.mo11340U0()) {
                C7931h c7931h = new C7931h();
                c7931h.m37224f((int) interfaceC3044eMo11331b1.getLong(iM12615c));
                String strMo11345x0 = null;
                c7931h.m37222d(interfaceC3044eMo11331b1.isNull(iM12615c2) ? null : interfaceC3044eMo11331b1.mo11345x0(iM12615c2));
                if (!interfaceC3044eMo11331b1.isNull(iM12615c3)) {
                    strMo11345x0 = interfaceC3044eMo11331b1.mo11345x0(iM12615c3);
                }
                c7931h.m37223e(strMo11345x0);
                arrayList.add(c7931h);
            }
            interfaceC3044eMo11331b1.close();
            return arrayList;
        } catch (Throwable th) {
            interfaceC3044eMo11331b1.close();
            throw th;
        }
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ Object m37214h(C7930g c7930g, C7931h c7931h, InterfaceC3041b interfaceC3041b) throws Exception {
        c7930g.f35182b.m10516c(interfaceC3041b, c7931h);
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ Object m37215i(String str, String str2, InterfaceC3041b interfaceC3041b) {
        InterfaceC3044e interfaceC3044eMo11331b1 = interfaceC3041b.mo11331b1("DELETE FROM favorite_info WHERE channel_id = ? AND favorite_type = ?");
        try {
            if (str == null) {
                interfaceC3044eMo11331b1.mo11343h(1);
            } else {
                interfaceC3044eMo11331b1.mo11341W(1, str);
            }
            if (str2 == null) {
                interfaceC3044eMo11331b1.mo11343h(2);
            } else {
                interfaceC3044eMo11331b1.mo11341W(2, str2);
            }
            interfaceC3044eMo11331b1.mo11340U0();
            interfaceC3044eMo11331b1.close();
            return null;
        } catch (Throwable th) {
            interfaceC3044eMo11331b1.close();
            throw th;
        }
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ List m37216j(String str, InterfaceC3041b interfaceC3041b) {
        InterfaceC3044e interfaceC3044eMo11331b1 = interfaceC3041b.mo11331b1("SELECT channel_id FROM favorite_info WHERE favorite_type = ?");
        try {
            if (str == null) {
                interfaceC3044eMo11331b1.mo11343h(1);
            } else {
                interfaceC3044eMo11331b1.mo11341W(1, str);
            }
            ArrayList arrayList = new ArrayList();
            while (interfaceC3044eMo11331b1.mo11340U0()) {
                arrayList.add(interfaceC3044eMo11331b1.isNull(0) ? null : interfaceC3044eMo11331b1.mo11345x0(0));
            }
            interfaceC3044eMo11331b1.close();
            return arrayList;
        } catch (Throwable th) {
            interfaceC3044eMo11331b1.close();
            throw th;
        }
    }

    /* JADX INFO: renamed from: k */
    public static List m37217k() {
        return Collections.EMPTY_LIST;
    }

    @Override // p469y6.InterfaceC7924a
    /* JADX INFO: renamed from: a */
    public void mo37207a(final String str, final String str2) {
        AbstractC2666b.m12586d(this.f35181a, false, true, new InterfaceC6123l() { // from class: y6.d
            @Override // p295f7.InterfaceC6123l
            /* JADX INFO: renamed from: a */
            public final Object mo103a(Object obj) {
                return C7930g.m37215i(str, str2, (InterfaceC3041b) obj);
            }
        });
    }

    @Override // p469y6.InterfaceC7924a
    /* JADX INFO: renamed from: b */
    public List mo37208b(final String str, final String str2) {
        return (List) AbstractC2666b.m12586d(this.f35181a, true, false, new InterfaceC6123l() { // from class: y6.e
            @Override // p295f7.InterfaceC6123l
            /* JADX INFO: renamed from: a */
            public final Object mo103a(Object obj) {
                return C7930g.m37213g(str, str2, (InterfaceC3041b) obj);
            }
        });
    }

    @Override // p469y6.InterfaceC7924a
    /* JADX INFO: renamed from: c */
    public void mo37209c(final C7931h c7931h) {
        AbstractC2666b.m12586d(this.f35181a, false, true, new InterfaceC6123l() { // from class: y6.c
            @Override // p295f7.InterfaceC6123l
            /* JADX INFO: renamed from: a */
            public final Object mo103a(Object obj) {
                return C7930g.m37214h(this.f35174n, c7931h, (InterfaceC3041b) obj);
            }
        });
    }

    @Override // p469y6.InterfaceC7924a
    /* JADX INFO: renamed from: d */
    public List mo37210d(final String str) {
        return (List) AbstractC2666b.m12586d(this.f35181a, true, false, new InterfaceC6123l() { // from class: y6.b
            @Override // p295f7.InterfaceC6123l
            /* JADX INFO: renamed from: a */
            public final Object mo103a(Object obj) {
                return C7930g.m37216j(str, (InterfaceC3041b) obj);
            }
        });
    }

    @Override // p469y6.InterfaceC7924a
    /* JADX INFO: renamed from: e */
    public void mo37211e(final String str) {
        AbstractC2666b.m12586d(this.f35181a, false, true, new InterfaceC6123l() { // from class: y6.f
            @Override // p295f7.InterfaceC6123l
            /* JADX INFO: renamed from: a */
            public final Object mo103a(Object obj) {
                return C7930g.m37212f(str, (InterfaceC3041b) obj);
            }
        });
    }
}
