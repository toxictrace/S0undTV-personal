package p057G2;

import android.content.Context;
import android.util.Pair;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipInputStream;
import p084J2.AbstractC1268g;
import p447w2.AbstractC7706q;
import p447w2.C7698i;
import p447w2.C7715z;

/* JADX INFO: renamed from: G2.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0700h {

    /* JADX INFO: renamed from: a */
    private final C0699g f2992a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC0698f f2993b;

    /* JADX INFO: renamed from: G2.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f2994a;

        static {
            int[] iArr = new int[EnumC0695c.values().length];
            f2994a = iArr;
            try {
                iArr[EnumC0695c.ZIP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2994a[EnumC0695c.GZIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public C0700h(C0699g c0699g, InterfaceC0698f interfaceC0698f) {
        this.f2992a = c0699g;
        this.f2993b = interfaceC0698f;
    }

    /* JADX INFO: renamed from: a */
    private C7698i m3158a(Context context, String str, String str2) {
        C0699g c0699g;
        Pair pairM3155a;
        C7715z c7715zM35403B;
        if (str2 == null || (c0699g = this.f2992a) == null || (pairM3155a = c0699g.m3155a(str)) == null) {
            return null;
        }
        EnumC0695c enumC0695c = (EnumC0695c) pairM3155a.first;
        InputStream inputStream = (InputStream) pairM3155a.second;
        int i8 = a.f2994a[enumC0695c.ordinal()];
        if (i8 == 1) {
            c7715zM35403B = AbstractC7706q.m35403B(context, new ZipInputStream(inputStream), str2);
        } else if (i8 != 2) {
            c7715zM35403B = AbstractC7706q.m35427p(inputStream, str2);
        } else {
            try {
                c7715zM35403B = AbstractC7706q.m35427p(new GZIPInputStream(inputStream), str2);
            } catch (IOException e9) {
                c7715zM35403B = new C7715z((Throwable) e9);
            }
        }
        if (c7715zM35403B.m35447b() != null) {
            return (C7698i) c7715zM35403B.m35447b();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private C7715z m3159b(Context context, String str, String str2) {
        C7715z c7715z;
        AbstractC1268g.m5459a("Fetching " + str);
        Closeable closeable = null;
        try {
            try {
                InterfaceC0696d interfaceC0696dMo3147a = this.f2993b.mo3147a(str);
                if (interfaceC0696dMo3147a.mo3143J0()) {
                    c7715z = m3161e(context, str, interfaceC0696dMo3147a.mo3146u0(), interfaceC0696dMo3147a.mo3144l0(), str2);
                    StringBuilder sb = new StringBuilder();
                    sb.append("Completed fetch from network. Success: ");
                    sb.append(c7715z.m35447b() != null);
                    AbstractC1268g.m5459a(sb.toString());
                } else {
                    c7715z = new C7715z((Throwable) new IllegalArgumentException(interfaceC0696dMo3147a.mo3145q0()));
                }
                try {
                    interfaceC0696dMo3147a.close();
                    return c7715z;
                } catch (IOException e9) {
                    AbstractC1268g.m5462d("LottieFetchResult close failed ", e9);
                    return c7715z;
                }
            } catch (Exception e10) {
                C7715z c7715z2 = new C7715z((Throwable) e10);
                if (0 != 0) {
                    try {
                        closeable.close();
                    } catch (IOException e11) {
                        AbstractC1268g.m5462d("LottieFetchResult close failed ", e11);
                    }
                }
                return c7715z2;
            }
        } catch (Throwable th) {
            if (0 == 0) {
                throw th;
            }
            try {
                closeable.close();
                throw th;
            } catch (IOException e12) {
                AbstractC1268g.m5462d("LottieFetchResult close failed ", e12);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private C7715z m3160d(String str, InputStream inputStream, String str2) {
        C0699g c0699g;
        return (str2 == null || (c0699g = this.f2992a) == null) ? AbstractC7706q.m35427p(new GZIPInputStream(inputStream), null) : AbstractC7706q.m35427p(new GZIPInputStream(new FileInputStream(c0699g.m3157g(str, inputStream, EnumC0695c.GZIP))), str);
    }

    /* JADX INFO: renamed from: e */
    private C7715z m3161e(Context context, String str, InputStream inputStream, String str2, String str3) {
        C7715z c7715zM3163g;
        EnumC0695c enumC0695c;
        C0699g c0699g;
        if (str2 == null) {
            str2 = "application/json";
        }
        if (str2.contains("application/zip") || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || str.split("\\?")[0].endsWith(".lottie")) {
            AbstractC1268g.m5459a("Handling zip response.");
            EnumC0695c enumC0695c2 = EnumC0695c.ZIP;
            c7715zM3163g = m3163g(context, str, inputStream, str3);
            enumC0695c = enumC0695c2;
        } else if (str2.contains("application/gzip") || str2.contains("application/x-gzip") || str.split("\\?")[0].endsWith(".tgs")) {
            AbstractC1268g.m5459a("Handling gzip response.");
            enumC0695c = EnumC0695c.GZIP;
            c7715zM3163g = m3160d(str, inputStream, str3);
        } else {
            AbstractC1268g.m5459a("Received json response.");
            enumC0695c = EnumC0695c.JSON;
            c7715zM3163g = m3162f(str, inputStream, str3);
        }
        if (str3 != null && c7715zM3163g.m35447b() != null && (c0699g = this.f2992a) != null) {
            c0699g.m3156f(str, enumC0695c);
        }
        return c7715zM3163g;
    }

    /* JADX INFO: renamed from: f */
    private C7715z m3162f(String str, InputStream inputStream, String str2) {
        C0699g c0699g;
        return (str2 == null || (c0699g = this.f2992a) == null) ? AbstractC7706q.m35427p(inputStream, null) : AbstractC7706q.m35427p(new FileInputStream(c0699g.m3157g(str, inputStream, EnumC0695c.JSON).getAbsolutePath()), str);
    }

    /* JADX INFO: renamed from: g */
    private C7715z m3163g(Context context, String str, InputStream inputStream, String str2) {
        C0699g c0699g;
        return (str2 == null || (c0699g = this.f2992a) == null) ? AbstractC7706q.m35403B(context, new ZipInputStream(inputStream), null) : AbstractC7706q.m35403B(context, new ZipInputStream(new FileInputStream(c0699g.m3157g(str, inputStream, EnumC0695c.ZIP))), str);
    }

    /* JADX INFO: renamed from: c */
    public C7715z m3164c(Context context, String str, String str2) {
        C7698i c7698iM3158a = m3158a(context, str, str2);
        if (c7698iM3158a != null) {
            return new C7715z(c7698iM3158a);
        }
        AbstractC1268g.m5459a("Animation for " + str + " not found in cache. Fetching from network.");
        return m3159b(context, str, str2);
    }
}
