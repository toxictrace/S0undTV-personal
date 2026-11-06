package p204W5;

import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.charset.UnsupportedCharsetException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: W5.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2704h {

    /* JADX INFO: renamed from: c */
    private static final List f11383c = new ArrayList();

    /* JADX INFO: renamed from: a */
    private final CharsetEncoder[] f11384a;

    /* JADX INFO: renamed from: b */
    private final int f11385b;

    static {
        String[] strArr = {"IBM437", "ISO-8859-2", "ISO-8859-3", "ISO-8859-4", "ISO-8859-5", "ISO-8859-6", "ISO-8859-7", "ISO-8859-8", "ISO-8859-9", "ISO-8859-10", "ISO-8859-11", "ISO-8859-13", "ISO-8859-14", "ISO-8859-15", "ISO-8859-16", "windows-1250", "windows-1251", "windows-1252", "windows-1256", "Shift_JIS"};
        for (int i8 = 0; i8 < 20; i8++) {
            String str = strArr[i8];
            if (EnumC2700d.m12720i(str) != null) {
                try {
                    f11383c.add(Charset.forName(str).newEncoder());
                } catch (UnsupportedCharsetException unused) {
                }
            }
        }
    }

    public C2704h(String str, Charset charset, int i8) {
        boolean z8;
        ArrayList arrayList = new ArrayList();
        arrayList.add(StandardCharsets.ISO_8859_1.newEncoder());
        int i9 = 0;
        boolean z9 = charset != null && charset.name().startsWith("UTF");
        for (int i10 = 0; i10 < str.length(); i10++) {
            int size = arrayList.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    z8 = false;
                    break;
                }
                Object obj = arrayList.get(i11);
                i11++;
                CharsetEncoder charsetEncoder = (CharsetEncoder) obj;
                char cCharAt = str.charAt(i10);
                if (cCharAt == i8 || charsetEncoder.canEncode(cCharAt)) {
                    z8 = true;
                    break;
                }
            }
            if (!z8) {
                for (CharsetEncoder charsetEncoder2 : f11383c) {
                    if (charsetEncoder2.canEncode(str.charAt(i10))) {
                        arrayList.add(charsetEncoder2);
                        z8 = true;
                        break;
                    }
                }
            }
            if (!z8) {
                z9 = true;
            }
        }
        if (arrayList.size() != 1 || z9) {
            this.f11384a = new CharsetEncoder[arrayList.size() + 2];
            int size2 = arrayList.size();
            int i12 = 0;
            int i13 = 0;
            while (i13 < size2) {
                Object obj2 = arrayList.get(i13);
                i13++;
                this.f11384a[i12] = (CharsetEncoder) obj2;
                i12++;
            }
            this.f11384a[i12] = StandardCharsets.UTF_8.newEncoder();
            this.f11384a[i12 + 1] = StandardCharsets.UTF_16BE.newEncoder();
        } else {
            this.f11384a = new CharsetEncoder[]{(CharsetEncoder) arrayList.get(0)};
        }
        if (charset != null) {
            while (true) {
                CharsetEncoder[] charsetEncoderArr = this.f11384a;
                if (i9 >= charsetEncoderArr.length) {
                    break;
                } else if (charsetEncoderArr[i9] == null || !charset.name().equals(this.f11384a[i9].charset().name())) {
                    i9++;
                }
            }
            i9 = -1;
        } else {
            i9 = -1;
        }
        this.f11385b = i9;
    }

    /* JADX INFO: renamed from: a */
    public boolean m12744a(char c9, int i8) {
        return this.f11384a[i8].canEncode("" + c9);
    }

    /* JADX INFO: renamed from: b */
    public byte[] m12745b(char c9, int i8) {
        return ("" + c9).getBytes(this.f11384a[i8].charset());
    }

    /* JADX INFO: renamed from: c */
    public byte[] m12746c(String str, int i8) {
        return str.getBytes(this.f11384a[i8].charset());
    }

    /* JADX INFO: renamed from: d */
    public Charset m12747d(int i8) {
        return this.f11384a[i8].charset();
    }

    /* JADX INFO: renamed from: e */
    public int m12748e(int i8) {
        return EnumC2700d.m12719f(this.f11384a[i8].charset()).m12723m();
    }

    /* JADX INFO: renamed from: f */
    public int m12749f() {
        return this.f11385b;
    }

    /* JADX INFO: renamed from: g */
    public int m12750g() {
        return this.f11384a.length;
    }
}
