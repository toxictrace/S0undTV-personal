package p447w2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.support.v4.media.session.AbstractC3307b;
import android.util.Base64;
import com.airbnb.lottie.C4416q;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import p021C2.C0252c;
import p021C2.C0256g;
import p066H2.AbstractC0924w;
import p075I2.AbstractC1111c;
import p084J2.AbstractC1268g;
import p084J2.AbstractC1287z;
import p276d8.AbstractC5900N;
import p276d8.InterfaceC5921e0;
import p276d8.InterfaceC5924g;

/* JADX INFO: renamed from: w2.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7706q {

    /* JADX INFO: renamed from: a */
    private static final Map f33076a = new HashMap();

    /* JADX INFO: renamed from: b */
    private static final Set f33077b = new HashSet();

    /* JADX INFO: renamed from: c */
    private static final byte[] f33078c = {80, 75, 3, 4};

    /* JADX INFO: renamed from: d */
    private static final byte[] f33079d = {31, -117, 8};

    /* JADX INFO: renamed from: A */
    public static C4416q m35402A(final Context context, final String str, final String str2) {
        return m35419h(str2, new Callable() { // from class: w2.j
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return AbstractC7706q.m35413b(context, str, str2);
            }
        }, null);
    }

    /* JADX INFO: renamed from: B */
    public static C7715z m35403B(Context context, ZipInputStream zipInputStream, String str) {
        return m35404C(context, zipInputStream, str, true);
    }

    /* JADX INFO: renamed from: C */
    public static C7715z m35404C(Context context, ZipInputStream zipInputStream, String str, boolean z8) {
        try {
            return m35405D(context, zipInputStream, str);
        } finally {
            if (z8) {
                AbstractC1287z.m5536c(zipInputStream);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:72:0x014b A[Catch: IOException -> 0x02b0, TryCatch #4 {IOException -> 0x02b0, blocks: (B:7:0x0019, B:9:0x001f, B:12:0x0028, B:14:0x0034, B:75:0x017b, B:15:0x0039, B:17:0x0045, B:18:0x004a, B:20:0x0056, B:21:0x006f, B:24:0x0079, B:26:0x0081, B:28:0x0089, B:31:0x0093, B:33:0x009b, B:36:0x00a4, B:37:0x00a9, B:39:0x00bb, B:41:0x00dc, B:70:0x0141, B:72:0x014b, B:73:0x0168, B:69:0x0120, B:74:0x016c, B:5:0x000f, B:42:0x00e5, B:53:0x0106, B:68:0x011f, B:67:0x011c, B:64:0x0117, B:43:0x00ea, B:52:0x0103, B:63:0x0116, B:62:0x0113), top: B:131:0x000f, inners: #2 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:72:0x014b, please report this as an issue */
    /* JADX INFO: renamed from: D */
    private static C7715z m35405D(Context context, ZipInputStream zipInputStream, String str) {
        C7698i c7698iM1091a;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        if (str == null) {
            c7698iM1091a = null;
        } else {
            try {
                c7698iM1091a = C0256g.m1090b().m1091a(str);
            } catch (IOException e9) {
                return new C7715z((Throwable) e9);
            }
        }
        if (c7698iM1091a != null) {
            return new C7715z(c7698iM1091a);
        }
        ZipEntry nextEntry = zipInputStream.getNextEntry();
        C7698i c7698i = null;
        while (nextEntry != null) {
            String name = nextEntry.getName();
            if (name.contains("__MACOSX")) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().contains(".json")) {
                c7698i = (C7698i) m35431t(AbstractC1111c.m4954X(AbstractC5900N.m29563c(AbstractC5900N.m29572l(zipInputStream))), null, false).m35447b();
            } else if (name.contains(".png") || name.contains(".webp") || name.contains(".jpg") || name.contains(".jpeg")) {
                String[] strArrSplit = name.split("/");
                map.put(strArrSplit[strArrSplit.length - 1], BitmapFactory.decodeStream(zipInputStream));
            } else if (name.contains(".ttf") || name.contains(".otf")) {
                String[] strArrSplit2 = name.split("/");
                String str2 = strArrSplit2[strArrSplit2.length - 1];
                String str3 = str2.split("\\.")[0];
                if (context == null) {
                    return new C7715z((Throwable) new IllegalStateException("Unable to extract font " + str3 + " please pass a non-null Context parameter"));
                }
                File file = new File(context.getCacheDir(), str2);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                        try {
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int i8 = zipInputStream.read(bArr);
                                if (i8 == -1) {
                                    break;
                                }
                                fileOutputStream2.write(bArr, 0, i8);
                            }
                            fileOutputStream2.flush();
                            fileOutputStream2.close();
                            fileOutputStream.close();
                            Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                            if (!file.delete()) {
                                AbstractC1268g.m5461c("Failed to delete temp font file " + file.getAbsolutePath() + ".");
                            }
                            map2.put(str3, typefaceCreateFromFile);
                        } catch (Throwable th) {
                            try {
                                fileOutputStream2.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                        throw th3;
                    }
                } catch (Throwable th5) {
                    AbstractC1268g.m5462d("Unable to save font " + str3 + " to the temporary file: " + str2 + ". ", th5);
                    Typeface typefaceCreateFromFile2 = Typeface.createFromFile(file);
                    if (!file.delete()) {
                        AbstractC1268g.m5461c("Failed to delete temp font file " + file.getAbsolutePath() + ".");
                    }
                    map2.put(str3, typefaceCreateFromFile2);
                    nextEntry = zipInputStream.getNextEntry();
                }
            } else {
                zipInputStream.closeEntry();
            }
            nextEntry = zipInputStream.getNextEntry();
        }
        if (c7698i == null) {
            return new C7715z((Throwable) new IllegalArgumentException("Unable to parse composition"));
        }
        for (Map.Entry entry : map.entrySet()) {
            C7711v c7711vM35420i = m35420i(c7698i, (String) entry.getKey());
            if (c7711vM35420i != null) {
                c7711vM35420i.m35445g(AbstractC1287z.m5546m((Bitmap) entry.getValue(), c7711vM35420i.m35444f(), c7711vM35420i.m35442d()));
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            boolean z8 = false;
            for (C0252c c0252c : c7698i.m35386g().values()) {
                if (c0252c.m1071a().equals(entry2.getKey())) {
                    c0252c.m1075e((Typeface) entry2.getValue());
                    z8 = true;
                }
            }
            if (!z8) {
                AbstractC1268g.m5461c("Parsed font for " + ((String) entry2.getKey()) + " however it was not found in the animation.");
            }
        }
        if (map.isEmpty()) {
            Iterator it = c7698i.m35389j().entrySet().iterator();
            while (it.hasNext()) {
                C7711v c7711v = (C7711v) ((Map.Entry) it.next()).getValue();
                if (c7711v == null) {
                    return null;
                }
                String strM35441c = c7711v.m35441c();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = true;
                options.inDensity = 160;
                if (strM35441c.startsWith("data:") && strM35441c.indexOf("base64,") > 0) {
                    try {
                        byte[] bArrDecode = Base64.decode(strM35441c.substring(strM35441c.indexOf(44) + 1), 0);
                        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                        if (bitmapDecodeByteArray != null) {
                            c7711v.m35445g(AbstractC1287z.m5546m(bitmapDecodeByteArray, c7711v.m35444f(), c7711v.m35442d()));
                        }
                    } catch (IllegalArgumentException e10) {
                        AbstractC1268g.m5462d("data URL did not have correct base64 format.", e10);
                        return null;
                    }
                }
            }
        }
        if (str != null) {
            C0256g.m1090b().m1092c(str, c7698i);
        }
        return new C7715z(c7698i);
    }

    /* JADX INFO: renamed from: E */
    private static Boolean m35406E(InterfaceC5924g interfaceC5924g) {
        return m35409H(interfaceC5924g, f33079d);
    }

    /* JADX INFO: renamed from: F */
    private static boolean m35407F(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    /* JADX INFO: renamed from: G */
    private static Boolean m35408G(InterfaceC5924g interfaceC5924g) {
        return m35409H(interfaceC5924g, f33078c);
    }

    /* JADX INFO: renamed from: H */
    private static Boolean m35409H(InterfaceC5924g interfaceC5924g, byte[] bArr) {
        try {
            InterfaceC5924g interfaceC5924gPeek = interfaceC5924g.peek();
            for (byte b9 : bArr) {
                if (interfaceC5924gPeek.readByte() != b9) {
                    return Boolean.FALSE;
                }
            }
            interfaceC5924gPeek.close();
            return Boolean.TRUE;
        } catch (Exception e9) {
            AbstractC1268g.m5460b("Failed to check zip file header", e9);
            return Boolean.FALSE;
        } catch (NoSuchMethodError unused) {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: I */
    private static void m35410I(boolean z8) {
        ArrayList arrayList = new ArrayList(f33077b);
        if (arrayList.size() <= 0) {
            return;
        }
        AbstractC3307b.m14783a(arrayList.get(0));
        throw null;
    }

    /* JADX INFO: renamed from: J */
    private static String m35411J(Context context, int i8) {
        StringBuilder sb = new StringBuilder();
        sb.append("rawRes");
        sb.append(m35407F(context) ? "_night_" : "_day_");
        sb.append(i8);
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m35412a(String str, AtomicBoolean atomicBoolean, Throwable th) {
        Map map = f33076a;
        map.remove(str);
        atomicBoolean.set(true);
        if (map.size() == 0) {
            m35410I(true);
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C7715z m35413b(Context context, String str, String str2) {
        C7715z c7715zM3164c = AbstractC7694e.m35379j(context).m3164c(context, str, str2);
        if (str2 != null && c7715zM3164c.m35447b() != null) {
            C0256g.m1090b().m1092c(str2, (C7698i) c7715zM3164c.m35447b());
        }
        return c7715zM3164c;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ C7715z m35414c(WeakReference weakReference, Context context, int i8, String str) {
        Context context2 = (Context) weakReference.get();
        if (context2 != null) {
            context = context2;
        }
        return m35436y(context, i8, str);
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m35418g(String str, AtomicBoolean atomicBoolean, C7698i c7698i) {
        Map map = f33076a;
        map.remove(str);
        atomicBoolean.set(true);
        if (map.size() == 0) {
            m35410I(true);
        }
    }

    /* JADX INFO: renamed from: h */
    private static C4416q m35419h(final String str, Callable callable, Runnable runnable) {
        C7698i c7698iM1091a = str == null ? null : C0256g.m1090b().m1091a(str);
        C4416q c4416q = c7698iM1091a != null ? new C4416q(c7698iM1091a) : null;
        if (str != null) {
            Map map = f33076a;
            if (map.containsKey(str)) {
                c4416q = (C4416q) map.get(str);
            }
        }
        if (c4416q != null) {
            if (runnable != null) {
                runnable.run();
            }
            return c4416q;
        }
        C4416q c4416q2 = new C4416q(callable);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            c4416q2.m23151d(new InterfaceC7712w() { // from class: w2.n
                @Override // p447w2.InterfaceC7712w
                public final void onResult(Object obj) {
                    AbstractC7706q.m35418g(str, atomicBoolean, (C7698i) obj);
                }
            });
            c4416q2.m23150c(new InterfaceC7712w() { // from class: w2.o
                @Override // p447w2.InterfaceC7712w
                public final void onResult(Object obj) {
                    AbstractC7706q.m35412a(str, atomicBoolean, (Throwable) obj);
                }
            });
            if (!atomicBoolean.get()) {
                Map map2 = f33076a;
                map2.put(str, c4416q2);
                if (map2.size() == 1) {
                    m35410I(false);
                }
            }
        }
        return c4416q2;
    }

    /* JADX INFO: renamed from: i */
    private static C7711v m35420i(C7698i c7698i, String str) {
        for (C7711v c7711v : c7698i.m35389j().values()) {
            if (c7711v.m35441c().equals(str)) {
                return c7711v;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static C4416q m35421j(Context context, String str) {
        return m35422k(context, str, "asset_" + str);
    }

    /* JADX INFO: renamed from: k */
    public static C4416q m35422k(Context context, final String str, final String str2) {
        final Context applicationContext = context.getApplicationContext();
        return m35419h(str2, new Callable() { // from class: w2.m
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return AbstractC7706q.m35424m(applicationContext, str, str2);
            }
        }, null);
    }

    /* JADX INFO: renamed from: l */
    public static C7715z m35423l(Context context, String str) {
        return m35424m(context, str, "asset_" + str);
    }

    /* JADX INFO: renamed from: m */
    public static C7715z m35424m(Context context, String str, String str2) {
        C7698i c7698iM1091a = str2 == null ? null : C0256g.m1090b().m1091a(str2);
        if (c7698iM1091a != null) {
            return new C7715z(c7698iM1091a);
        }
        try {
            return m35425n(context, context.getAssets().open(str), str2);
        } catch (IOException e9) {
            return new C7715z((Throwable) e9);
        }
    }

    /* JADX INFO: renamed from: n */
    public static C7715z m35425n(Context context, InputStream inputStream, String str) {
        C7698i c7698iM1091a = str == null ? null : C0256g.m1090b().m1091a(str);
        if (c7698iM1091a != null) {
            return new C7715z(c7698iM1091a);
        }
        try {
            InterfaceC5924g interfaceC5924gM29563c = AbstractC5900N.m29563c(AbstractC5900N.m29572l(inputStream));
            if (m35408G(interfaceC5924gM29563c).booleanValue()) {
                return m35403B(context, new ZipInputStream(interfaceC5924gM29563c.mo29649c1()), str);
            }
            return m35406E(interfaceC5924gM29563c).booleanValue() ? m35427p(new GZIPInputStream(interfaceC5924gM29563c.mo29649c1()), str) : m35429r(AbstractC1111c.m4954X(interfaceC5924gM29563c), str);
        } catch (IOException e9) {
            return new C7715z((Throwable) e9);
        }
    }

    /* JADX INFO: renamed from: o */
    public static C4416q m35426o(final InputStream inputStream, final String str) {
        return m35419h(str, new Callable() { // from class: w2.k
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return AbstractC7706q.m35427p(inputStream, str);
            }
        }, new Runnable() { // from class: w2.l
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC1287z.m5536c(inputStream);
            }
        });
    }

    /* JADX INFO: renamed from: p */
    public static C7715z m35427p(InputStream inputStream, String str) {
        return m35428q(inputStream, str, true);
    }

    /* JADX INFO: renamed from: q */
    public static C7715z m35428q(InputStream inputStream, String str, boolean z8) {
        return m35432u(AbstractC5900N.m29572l(inputStream), str, z8);
    }

    /* JADX INFO: renamed from: r */
    public static C7715z m35429r(AbstractC1111c abstractC1111c, String str) {
        return m35430s(abstractC1111c, str, true);
    }

    /* JADX INFO: renamed from: s */
    public static C7715z m35430s(AbstractC1111c abstractC1111c, String str, boolean z8) {
        return m35431t(abstractC1111c, str, z8);
    }

    /* JADX INFO: renamed from: t */
    private static C7715z m35431t(AbstractC1111c abstractC1111c, String str, boolean z8) {
        try {
            C7698i c7698iM1091a = str == null ? null : C0256g.m1090b().m1091a(str);
            if (c7698iM1091a != null) {
                return new C7715z(c7698iM1091a);
            }
            C7698i c7698iM4039a = AbstractC0924w.m4039a(abstractC1111c);
            if (str != null) {
                C0256g.m1090b().m1092c(str, c7698iM4039a);
            }
            return new C7715z(c7698iM4039a);
        } catch (Exception e9) {
            return new C7715z((Throwable) e9);
        } finally {
            if (z8) {
                AbstractC1287z.m5536c(abstractC1111c);
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public static C7715z m35432u(InterfaceC5921e0 interfaceC5921e0, String str, boolean z8) {
        return m35431t(AbstractC1111c.m4954X(AbstractC5900N.m29563c(interfaceC5921e0)), str, z8);
    }

    /* JADX INFO: renamed from: v */
    public static C4416q m35433v(Context context, int i8) {
        return m35434w(context, i8, m35411J(context, i8));
    }

    /* JADX INFO: renamed from: w */
    public static C4416q m35434w(Context context, final int i8, final String str) {
        final WeakReference weakReference = new WeakReference(context);
        final Context applicationContext = context.getApplicationContext();
        return m35419h(str, new Callable() { // from class: w2.p
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return AbstractC7706q.m35414c(weakReference, applicationContext, i8, str);
            }
        }, null);
    }

    /* JADX INFO: renamed from: x */
    public static C7715z m35435x(Context context, int i8) {
        return m35436y(context, i8, m35411J(context, i8));
    }

    /* JADX INFO: renamed from: y */
    public static C7715z m35436y(Context context, int i8, String str) {
        C7698i c7698iM1091a = str == null ? null : C0256g.m1090b().m1091a(str);
        if (c7698iM1091a != null) {
            return new C7715z(c7698iM1091a);
        }
        try {
            InterfaceC5924g interfaceC5924gM29563c = AbstractC5900N.m29563c(AbstractC5900N.m29572l(context.getResources().openRawResource(i8)));
            if (m35408G(interfaceC5924gM29563c).booleanValue()) {
                return m35403B(context, new ZipInputStream(interfaceC5924gM29563c.mo29649c1()), str);
            }
            if (!m35406E(interfaceC5924gM29563c).booleanValue()) {
                return m35429r(AbstractC1111c.m4954X(interfaceC5924gM29563c), str);
            }
            try {
                return m35427p(new GZIPInputStream(interfaceC5924gM29563c.mo29649c1()), str);
            } catch (IOException e9) {
                return new C7715z((Throwable) e9);
            }
        } catch (Resources.NotFoundException e10) {
            return new C7715z((Throwable) e10);
        }
    }

    /* JADX INFO: renamed from: z */
    public static C4416q m35437z(Context context, String str) {
        return m35402A(context, str, "url_" + str);
    }
}
