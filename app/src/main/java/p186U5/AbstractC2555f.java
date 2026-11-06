package p186U5;

import android.content.Intent;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import p141P5.EnumC1974a;

/* JADX INFO: renamed from: U5.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2555f {

    /* JADX INFO: renamed from: a */
    private static final Pattern f10855a = Pattern.compile(",");

    /* JADX INFO: renamed from: b */
    static final Set f10856b;

    /* JADX INFO: renamed from: c */
    static final Set f10857c;

    /* JADX INFO: renamed from: d */
    private static final Set f10858d;

    /* JADX INFO: renamed from: e */
    static final Set f10859e;

    /* JADX INFO: renamed from: f */
    static final Set f10860f;

    /* JADX INFO: renamed from: g */
    static final Set f10861g;

    /* JADX INFO: renamed from: h */
    static final Set f10862h;

    /* JADX INFO: renamed from: i */
    private static final Map f10863i;

    static {
        EnumSet enumSetOf = EnumSet.of(EnumC1974a.QR_CODE);
        f10859e = enumSetOf;
        EnumSet enumSetOf2 = EnumSet.of(EnumC1974a.DATA_MATRIX);
        f10860f = enumSetOf2;
        EnumSet enumSetOf3 = EnumSet.of(EnumC1974a.AZTEC);
        f10861g = enumSetOf3;
        EnumSet enumSetOf4 = EnumSet.of(EnumC1974a.PDF_417);
        f10862h = enumSetOf4;
        EnumSet enumSetOf5 = EnumSet.of(EnumC1974a.UPC_A, EnumC1974a.UPC_E, EnumC1974a.EAN_13, EnumC1974a.EAN_8, EnumC1974a.RSS_14, EnumC1974a.RSS_EXPANDED);
        f10856b = enumSetOf5;
        EnumSet enumSetOf6 = EnumSet.of(EnumC1974a.CODE_39, EnumC1974a.CODE_93, EnumC1974a.CODE_128, EnumC1974a.ITF, EnumC1974a.CODABAR);
        f10857c = enumSetOf6;
        EnumSet enumSetCopyOf = EnumSet.copyOf((Collection) enumSetOf5);
        f10858d = enumSetCopyOf;
        enumSetCopyOf.addAll(enumSetOf6);
        HashMap map = new HashMap();
        f10863i = map;
        map.put("ONE_D_MODE", enumSetCopyOf);
        map.put("PRODUCT_MODE", enumSetOf5);
        map.put("QR_CODE_MODE", enumSetOf);
        map.put("DATA_MATRIX_MODE", enumSetOf2);
        map.put("AZTEC_MODE", enumSetOf3);
        map.put("PDF417_MODE", enumSetOf4);
    }

    /* JADX INFO: renamed from: a */
    public static Set m12142a(Intent intent) {
        String stringExtra = intent.getStringExtra("SCAN_FORMATS");
        return m12143b(stringExtra != null ? Arrays.asList(f10855a.split(stringExtra)) : null, intent.getStringExtra("SCAN_MODE"));
    }

    /* JADX INFO: renamed from: b */
    private static Set m12143b(Iterable iterable, String str) {
        if (iterable != null) {
            EnumSet enumSetNoneOf = EnumSet.noneOf(EnumC1974a.class);
            try {
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    enumSetNoneOf.add(EnumC1974a.valueOf((String) it.next()));
                }
                return enumSetNoneOf;
            } catch (IllegalArgumentException unused) {
            }
        }
        if (str != null) {
            return (Set) f10863i.get(str);
        }
        return null;
    }
}
