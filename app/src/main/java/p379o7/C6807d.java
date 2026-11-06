package p379o7;

import java.nio.charset.Charset;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: o7.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6807d {

    /* JADX INFO: renamed from: a */
    public static final C6807d f29673a = new C6807d();

    /* JADX INFO: renamed from: b */
    public static final Charset f29674b;

    /* JADX INFO: renamed from: c */
    public static final Charset f29675c;

    /* JADX INFO: renamed from: d */
    public static final Charset f29676d;

    /* JADX INFO: renamed from: e */
    public static final Charset f29677e;

    /* JADX INFO: renamed from: f */
    public static final Charset f29678f;

    /* JADX INFO: renamed from: g */
    public static final Charset f29679g;

    /* JADX INFO: renamed from: h */
    private static volatile Charset f29680h;

    /* JADX INFO: renamed from: i */
    private static volatile Charset f29681i;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        AbstractC6232n.m31002d(charsetForName, "forName(...)");
        f29674b = charsetForName;
        Charset charsetForName2 = Charset.forName("UTF-16");
        AbstractC6232n.m31002d(charsetForName2, "forName(...)");
        f29675c = charsetForName2;
        Charset charsetForName3 = Charset.forName("UTF-16BE");
        AbstractC6232n.m31002d(charsetForName3, "forName(...)");
        f29676d = charsetForName3;
        Charset charsetForName4 = Charset.forName("UTF-16LE");
        AbstractC6232n.m31002d(charsetForName4, "forName(...)");
        f29677e = charsetForName4;
        Charset charsetForName5 = Charset.forName("US-ASCII");
        AbstractC6232n.m31002d(charsetForName5, "forName(...)");
        f29678f = charsetForName5;
        Charset charsetForName6 = Charset.forName("ISO-8859-1");
        AbstractC6232n.m31002d(charsetForName6, "forName(...)");
        f29679g = charsetForName6;
    }

    private C6807d() {
    }

    /* JADX INFO: renamed from: a */
    public final Charset m32569a() {
        Charset charset = f29681i;
        if (charset != null) {
            return charset;
        }
        Charset charsetForName = Charset.forName("UTF-32BE");
        AbstractC6232n.m31002d(charsetForName, "forName(...)");
        f29681i = charsetForName;
        return charsetForName;
    }

    /* JADX INFO: renamed from: b */
    public final Charset m32570b() {
        Charset charset = f29680h;
        if (charset != null) {
            return charset;
        }
        Charset charsetForName = Charset.forName("UTF-32LE");
        AbstractC6232n.m31002d(charsetForName, "forName(...)");
        f29680h = charsetForName;
        return charsetForName;
    }
}
