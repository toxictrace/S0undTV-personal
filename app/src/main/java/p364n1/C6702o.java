package p364n1;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.joda.time.DateTimeConstants;
import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;
import p095K4.AbstractC1451w;
import p131O4.AbstractC1798h;
import p463y0.C7845C;

/* JADX INFO: renamed from: n1.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6702o extends AbstractC6697j {

    /* JADX INFO: renamed from: b */
    public final String f29427b;

    /* JADX INFO: renamed from: c */
    public final String f29428c;

    /* JADX INFO: renamed from: d */
    public final AbstractC1451w f29429d;

    public C6702o(String str, String str2, List list) {
        super(str);
        AbstractC1315o.m5650d(!list.isEmpty());
        this.f29427b = str2;
        AbstractC1451w abstractC1451wM6729x = AbstractC1451w.m6729x(list);
        this.f29429d = abstractC1451wM6729x;
        this.f29428c = (String) abstractC1451wM6729x.get(0);
    }

    /* JADX INFO: renamed from: d */
    private static List m32229d(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
                return arrayList;
            }
            if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                return arrayList;
            }
            if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // p364n1.AbstractC6697j, p463y0.C7847E.a
    /* JADX INFO: renamed from: b */
    public void mo864b(C7845C.b bVar) {
        String str = this.f29415a;
        str.getClass();
        byte b9 = -1;
        switch (str.hashCode()) {
            case 82815:
                if (str.equals("TAL")) {
                    b9 = 0;
                }
                break;
            case 82878:
                if (str.equals("TCM")) {
                    b9 = 1;
                }
                break;
            case 82897:
                if (str.equals("TDA")) {
                    b9 = 2;
                }
                break;
            case 83253:
                if (str.equals("TP1")) {
                    b9 = 3;
                }
                break;
            case 83254:
                if (str.equals("TP2")) {
                    b9 = 4;
                }
                break;
            case 83255:
                if (str.equals("TP3")) {
                    b9 = 5;
                }
                break;
            case 83341:
                if (str.equals("TRK")) {
                    b9 = 6;
                }
                break;
            case 83378:
                if (str.equals("TT2")) {
                    b9 = 7;
                }
                break;
            case 83536:
                if (str.equals("TXT")) {
                    b9 = 8;
                }
                break;
            case 83552:
                if (str.equals("TYE")) {
                    b9 = 9;
                }
                break;
            case 2567331:
                if (str.equals("TALB")) {
                    b9 = 10;
                }
                break;
            case 2569357:
                if (str.equals("TCOM")) {
                    b9 = 11;
                }
                break;
            case 2569358:
                if (str.equals("TCON")) {
                    b9 = 12;
                }
                break;
            case 2569891:
                if (str.equals("TDAT")) {
                    b9 = 13;
                }
                break;
            case 2570401:
                if (str.equals("TDRC")) {
                    b9 = 14;
                }
                break;
            case 2570410:
                if (str.equals("TDRL")) {
                    b9 = 15;
                }
                break;
            case 2571565:
                if (str.equals("TEXT")) {
                    b9 = 16;
                }
                break;
            case 2575251:
                if (str.equals("TIT2")) {
                    b9 = 17;
                }
                break;
            case 2581512:
                if (str.equals("TPE1")) {
                    b9 = 18;
                }
                break;
            case 2581513:
                if (str.equals("TPE2")) {
                    b9 = 19;
                }
                break;
            case 2581514:
                if (str.equals("TPE3")) {
                    b9 = 20;
                }
                break;
            case 2581856:
                if (str.equals("TPOS")) {
                    b9 = 21;
                }
                break;
            case 2583398:
                if (str.equals("TRCK")) {
                    b9 = 22;
                }
                break;
            case 2584864:
                if (str.equals("TSST")) {
                    b9 = 23;
                }
                break;
            case 2590194:
                if (str.equals("TYER")) {
                    b9 = 24;
                }
                break;
        }
        try {
            switch (b9) {
                case 0:
                case DateTimeConstants.OCTOBER /* 10 */:
                    bVar.m36704S((CharSequence) this.f29429d.get(0));
                    break;
                case 1:
                case DateTimeConstants.NOVEMBER /* 11 */:
                    bVar.m36709X((CharSequence) this.f29429d.get(0));
                    break;
                case 2:
                case 13:
                    String str2 = (String) this.f29429d.get(0);
                    bVar.m36723l0(Integer.valueOf(Integer.parseInt(str2.substring(2, 4)))).m36722k0(Integer.valueOf(Integer.parseInt(str2.substring(0, 2))));
                    break;
                case 3:
                case 18:
                    bVar.m36705T((CharSequence) this.f29429d.get(0));
                    break;
                case 4:
                case 19:
                    bVar.m36703R((CharSequence) this.f29429d.get(0));
                    break;
                case 5:
                case 20:
                    bVar.m36710Y((CharSequence) this.f29429d.get(0));
                    break;
                case 6:
                case 22:
                    String[] strArrM428s1 = AbstractC0144e0.m428s1((String) this.f29429d.get(0), "/");
                    bVar.m36734w0(Integer.valueOf(Integer.parseInt(strArrM428s1[0]))).m36733v0(strArrM428s1.length > 1 ? Integer.valueOf(Integer.parseInt(strArrM428s1[1])) : null);
                    break;
                case 7:
                case 17:
                    bVar.m36731t0((CharSequence) this.f29429d.get(0));
                    break;
                case 8:
                case 16:
                    bVar.m36735x0((CharSequence) this.f29429d.get(0));
                    break;
                case DateTimeConstants.SEPTEMBER /* 9 */:
                case DateTimeConstants.HOURS_PER_DAY /* 24 */:
                    bVar.m36724m0(Integer.valueOf(Integer.parseInt((String) this.f29429d.get(0))));
                    break;
                case DateTimeConstants.DECEMBER /* 12 */:
                    Integer numM8574q = AbstractC1798h.m8574q((String) this.f29429d.get(0));
                    if (numM8574q != null) {
                        String strM32228a = AbstractC6698k.m32228a(numM8574q.intValue());
                        if (strM32228a != null) {
                            bVar.m36718g0(strM32228a);
                        }
                    } else {
                        bVar.m36718g0((CharSequence) this.f29429d.get(0));
                    }
                    break;
                case 14:
                    List listM32229d = m32229d((String) this.f29429d.get(0));
                    int size = listM32229d.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                bVar.m36722k0((Integer) listM32229d.get(2));
                            }
                        }
                        bVar.m36723l0((Integer) listM32229d.get(1));
                    }
                    bVar.m36724m0((Integer) listM32229d.get(0));
                    break;
                case 15:
                    List listM32229d2 = m32229d((String) this.f29429d.get(0));
                    int size2 = listM32229d2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                bVar.m36725n0((Integer) listM32229d2.get(2));
                            }
                        }
                        bVar.m36726o0((Integer) listM32229d2.get(1));
                    }
                    bVar.m36727p0((Integer) listM32229d2.get(0));
                    break;
                case 21:
                    String[] strArrM428s2 = AbstractC0144e0.m428s1((String) this.f29429d.get(0), "/");
                    bVar.m36712a0(Integer.valueOf(Integer.parseInt(strArrM428s2[0]))).m36732u0(strArrM428s2.length > 1 ? Integer.valueOf(Integer.parseInt(strArrM428s2[1])) : null);
                    break;
                case 23:
                    bVar.m36713b0((CharSequence) this.f29429d.get(0));
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C6702o.class == obj.getClass()) {
            C6702o c6702o = (C6702o) obj;
            if (Objects.equals(this.f29415a, c6702o.f29415a) && Objects.equals(this.f29427b, c6702o.f29427b) && this.f29429d.equals(c6702o.f29429d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (527 + this.f29415a.hashCode()) * 31;
        String str = this.f29427b;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f29429d.hashCode();
    }

    @Override // p364n1.AbstractC6697j
    public String toString() {
        return this.f29415a + ": description=" + this.f29427b + ": values=" + this.f29429d;
    }
}
