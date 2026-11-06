package p226Z0;

import p010B0.AbstractC0144e0;
import p010B0.AbstractC0172u;
import p010B0.C0115F;
import p463y0.C7849G;
import p463y0.C7879n;

/* JADX INFO: renamed from: Z0.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3017d {

    /* JADX INFO: renamed from: a */
    public final int f12602a;

    /* JADX INFO: renamed from: b */
    public final int f12603b;

    /* JADX INFO: renamed from: c */
    public final int f12604c;

    /* JADX INFO: renamed from: d */
    public final int f12605d;

    /* JADX INFO: renamed from: e */
    public final String f12606e;

    private C3017d(int i8, String str) {
        this(i8, str, -1, -1, -1);
    }

    /* JADX INFO: renamed from: a */
    private static String m13909a(int i8, int i9, boolean z8, int i10) {
        StringBuilder sb = new StringBuilder();
        sb.append("av01.");
        sb.append(i8);
        sb.append(".");
        sb.append(AbstractC0144e0.m332G("%02d", Integer.valueOf(i9)));
        sb.append(z8 ? "H" : "M");
        sb.append(".");
        sb.append(AbstractC0144e0.m332G("%02d", Integer.valueOf(i10)));
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    public static C3017d m13910b(byte[] bArr) throws C7849G {
        try {
            C0115F c0115f = new C0115F(bArr);
            c0115f.m124q();
            int iM115h = c0115f.m115h(7);
            if (iM115h != 1) {
                AbstractC0172u.m613h("Av1Config", "Unsupported av1C version: " + iM115h);
                return null;
            }
            int iM115h2 = c0115f.m115h(3);
            int iM115h3 = c0115f.m115h(5);
            boolean zM114g = c0115f.m114g();
            int i8 = c0115f.m114g() ? c0115f.m114g() ? 12 : 10 : 8;
            c0115f.m125r(13);
            String strM13909a = m13909a(iM115h2, iM115h3, zM114g, i8);
            if (c0115f.m109b() <= 0) {
                return new C3017d(i8, strM13909a);
            }
            c0115f.m124q();
            int iM115h4 = c0115f.m115h(4);
            if (iM115h4 != 1) {
                AbstractC0172u.m611f("Av1Config", "Unsupported obu_type: " + iM115h4);
                return new C3017d(i8, strM13909a);
            }
            if (c0115f.m114g()) {
                AbstractC0172u.m611f("Av1Config", "Unsupported obu_extension_flag");
                return new C3017d(i8, strM13909a);
            }
            boolean zM114g2 = c0115f.m114g();
            c0115f.m124q();
            if (zM114g2 && c0115f.m115h(8) > 127) {
                AbstractC0172u.m611f("Av1Config", "Excessive obu_size");
                return new C3017d(i8, strM13909a);
            }
            int iM115h5 = c0115f.m115h(3);
            c0115f.m124q();
            if (c0115f.m114g()) {
                AbstractC0172u.m611f("Av1Config", "Unsupported reduced_still_picture_header");
                return new C3017d(i8, strM13909a);
            }
            if (c0115f.m114g()) {
                AbstractC0172u.m611f("Av1Config", "Unsupported timing_info_present_flag");
                return new C3017d(i8, strM13909a);
            }
            if (c0115f.m114g()) {
                AbstractC0172u.m611f("Av1Config", "Unsupported initial_display_delay_present_flag");
                return new C3017d(i8, strM13909a);
            }
            int iM115h6 = c0115f.m115h(5);
            boolean z8 = false;
            for (int i9 = 0; i9 <= iM115h6; i9++) {
                c0115f.m125r(12);
                if (c0115f.m115h(5) > 7) {
                    c0115f.m124q();
                }
            }
            int iM115h7 = c0115f.m115h(4);
            int iM115h8 = c0115f.m115h(4);
            c0115f.m125r(iM115h7 + 1);
            c0115f.m125r(iM115h8 + 1);
            if (c0115f.m114g()) {
                c0115f.m125r(7);
            }
            c0115f.m125r(7);
            boolean zM114g3 = c0115f.m114g();
            if (zM114g3) {
                c0115f.m125r(2);
            }
            if ((c0115f.m114g() ? 2 : c0115f.m115h(1)) > 0 && !c0115f.m114g()) {
                c0115f.m125r(1);
            }
            if (zM114g3) {
                c0115f.m125r(3);
            }
            c0115f.m125r(3);
            boolean zM114g4 = c0115f.m114g();
            if (iM115h5 == 2 && zM114g4) {
                c0115f.m124q();
            }
            if (iM115h5 != 1 && c0115f.m114g()) {
                z8 = true;
            }
            if (!c0115f.m114g()) {
                return new C3017d(i8, strM13909a);
            }
            int iM115h9 = c0115f.m115h(8);
            int iM115h10 = c0115f.m115h(8);
            return new C3017d(i8, strM13909a, C7879n.m36987k(iM115h9), ((z8 || iM115h9 != 1 || iM115h10 != 13 || c0115f.m115h(8) != 0) ? c0115f.m115h(1) : 1) == 1 ? 1 : 2, C7879n.m36988l(iM115h10));
        } catch (RuntimeException e9) {
            throw C7849G.m36770a("Error parsing AV1 config", e9);
        }
    }

    private C3017d(int i8, String str, int i9, int i10, int i11) {
        this.f12602a = i8;
        this.f12606e = str;
        this.f12603b = i9;
        this.f12604c = i10;
        this.f12605d = i11;
    }
}
