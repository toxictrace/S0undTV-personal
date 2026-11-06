package p355m1;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.joda.time.DateTimeConstants;
import p010B0.AbstractC0172u;
import p086J4.AbstractC1315o;
import p463y0.AbstractC7846D;
import p463y0.C7845C;
import p463y0.C7847E;
import p463y0.C7889x;

/* JADX INFO: renamed from: m1.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6605b implements C7847E.a {

    /* JADX INFO: renamed from: a */
    public final int f29284a;

    /* JADX INFO: renamed from: b */
    public final String f29285b;

    /* JADX INFO: renamed from: c */
    public final String f29286c;

    /* JADX INFO: renamed from: d */
    public final String f29287d;

    /* JADX INFO: renamed from: e */
    public final boolean f29288e;

    /* JADX INFO: renamed from: f */
    public final int f29289f;

    public C6605b(int i8, String str, String str2, String str3, boolean z8, int i9) {
        AbstractC1315o.m5650d(i9 == -1 || i9 > 0);
        this.f29284a = i8;
        this.f29285b = str;
        this.f29286c = str2;
        this.f29287d = str3;
        this.f29288e = z8;
        this.f29289f = i9;
    }

    /* JADX INFO: renamed from: d */
    public static C6605b m32121d(Map map) {
        boolean z8;
        int i8;
        String str;
        String str2;
        boolean zEquals;
        int i9;
        List list = (List) map.get("icy-br");
        boolean z9 = true;
        int i10 = -1;
        if (list != null) {
            String str3 = (String) list.get(0);
            try {
                i9 = Integer.parseInt(str3) * DateTimeConstants.MILLIS_PER_SECOND;
                if (i9 > 0) {
                    z8 = true;
                } else {
                    try {
                        AbstractC0172u.m613h("IcyHeaders", "Invalid bitrate: " + str3);
                        z8 = false;
                        i9 = -1;
                    } catch (NumberFormatException unused) {
                        AbstractC0172u.m613h("IcyHeaders", "Invalid bitrate header: " + str3);
                        z8 = false;
                    }
                }
            } catch (NumberFormatException unused2) {
                i9 = -1;
            }
            i8 = i9;
        } else {
            z8 = false;
            i8 = -1;
        }
        List list2 = (List) map.get("icy-genre");
        String str4 = null;
        if (list2 != null) {
            str4 = (String) list2.get(0);
            z8 = true;
        }
        List list3 = (List) map.get("icy-name");
        if (list3 != null) {
            str = (String) list3.get(0);
            z8 = true;
        } else {
            str = str4;
        }
        List list4 = (List) map.get("icy-url");
        if (list4 != null) {
            str2 = (String) list4.get(0);
            z8 = true;
        } else {
            str2 = str4;
        }
        List list5 = (List) map.get("icy-pub");
        if (list5 != null) {
            zEquals = ((String) list5.get(0)).equals("1");
            z8 = true;
        } else {
            zEquals = false;
        }
        List list6 = (List) map.get("icy-metaint");
        if (list6 != null) {
            String str5 = (String) list6.get(0);
            try {
                int i11 = Integer.parseInt(str5);
                if (i11 > 0) {
                    i10 = i11;
                } else {
                    try {
                        AbstractC0172u.m613h("IcyHeaders", "Invalid metadata interval: " + str5);
                        z9 = z8;
                    } catch (NumberFormatException unused3) {
                        i10 = i11;
                        AbstractC0172u.m613h("IcyHeaders", "Invalid metadata interval: " + str5);
                    }
                }
                z8 = z9;
            } catch (NumberFormatException unused4) {
            }
        }
        return z8 ? new C6605b(i8, str4, str, str2, zEquals, i10) : null;
    }

    @Override // p463y0.C7847E.a
    /* JADX INFO: renamed from: a */
    public /* synthetic */ C7889x mo863a() {
        return AbstractC7846D.m36737b(this);
    }

    @Override // p463y0.C7847E.a
    /* JADX INFO: renamed from: b */
    public void mo864b(C7845C.b bVar) {
        String str = this.f29286c;
        if (str != null) {
            bVar.m36728q0(str);
        }
        String str2 = this.f29285b;
        if (str2 != null) {
            bVar.m36718g0(str2);
        }
    }

    @Override // p463y0.C7847E.a
    /* JADX INFO: renamed from: c */
    public /* synthetic */ byte[] mo865c() {
        return AbstractC7846D.m36736a(this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C6605b.class == obj.getClass()) {
            C6605b c6605b = (C6605b) obj;
            if (this.f29284a == c6605b.f29284a && Objects.equals(this.f29285b, c6605b.f29285b) && Objects.equals(this.f29286c, c6605b.f29286c) && Objects.equals(this.f29287d, c6605b.f29287d) && this.f29288e == c6605b.f29288e && this.f29289f == c6605b.f29289f) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i8 = (527 + this.f29284a) * 31;
        String str = this.f29285b;
        int iHashCode = (i8 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f29286c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f29287d;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f29288e ? 1 : 0)) * 31) + this.f29289f;
    }

    public String toString() {
        return "IcyHeaders: name=\"" + this.f29286c + "\", genre=\"" + this.f29285b + "\", bitrate=" + this.f29284a + ", metadataInterval=" + this.f29289f;
    }
}
