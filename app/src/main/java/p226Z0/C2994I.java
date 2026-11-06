package p226Z0;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p010B0.AbstractC0144e0;
import p086J4.InterfaceC1316p;
import p095K4.AbstractC1435h0;
import p364n1.C6692e;
import p364n1.C6699l;
import p463y0.C7847E;

/* JADX INFO: renamed from: Z0.I */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2994I {

    /* JADX INFO: renamed from: c */
    private static final Pattern f12491c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* JADX INFO: renamed from: a */
    public int f12492a = -1;

    /* JADX INFO: renamed from: b */
    public int f12493b = -1;

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m13838b(C6699l c6699l) {
        return c6699l.f29417b.equals("com.apple.iTunes") && c6699l.f29418c.equals("iTunSMPB");
    }

    /* JADX INFO: renamed from: d */
    private boolean m13839d(String str) {
        Matcher matcher = f12491c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            int i8 = Integer.parseInt((String) AbstractC0144e0.m396i(matcher.group(1)), 16);
            int i9 = Integer.parseInt((String) AbstractC0144e0.m396i(matcher.group(2)), 16);
            if (i8 <= 0 && i9 <= 0) {
                return false;
            }
            this.f12492a = i8;
            this.f12493b = i9;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m13840c() {
        return (this.f12492a == -1 || this.f12493b == -1) ? false : true;
    }

    /* JADX INFO: renamed from: e */
    public boolean m13841e(C7847E c7847e) {
        AbstractC1435h0 it = c7847e.m36747i(C6692e.class, new InterfaceC1316p() { // from class: Z0.G
            @Override // p086J4.InterfaceC1316p
            public final boolean apply(Object obj) {
                return ((C6692e) obj).f29403c.equals("iTunSMPB");
            }
        }).iterator();
        while (it.hasNext()) {
            if (m13839d(((C6692e) it.next()).f29404d)) {
                return true;
            }
        }
        AbstractC1435h0 it2 = c7847e.m36747i(C6699l.class, new InterfaceC1316p() { // from class: Z0.H
            @Override // p086J4.InterfaceC1316p
            public final boolean apply(Object obj) {
                return C2994I.m13838b((C6699l) obj);
            }
        }).iterator();
        while (it2.hasNext()) {
            if (m13839d(((C6699l) it2.next()).f29419d)) {
                return true;
            }
        }
        return false;
    }
}
