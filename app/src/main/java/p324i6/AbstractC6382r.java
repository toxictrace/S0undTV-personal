package p324i6;

import java.util.HashMap;
import java.util.Map;
import p141P5.C1986m;

/* JADX INFO: renamed from: i6.r */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC6382r {

    /* JADX INFO: renamed from: a */
    private static final Map f28256a;

    /* JADX INFO: renamed from: b */
    private static final Map f28257b;

    /* JADX INFO: renamed from: c */
    private static final Map f28258c;

    /* JADX INFO: renamed from: d */
    private static final Map f28259d;

    /* JADX INFO: renamed from: i6.r$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        final boolean f28260a;

        /* JADX INFO: renamed from: b */
        final int f28261b;

        private a(boolean z8, int i8) {
            this.f28260a = z8;
            this.f28261b = i8;
        }

        /* JADX INFO: renamed from: a */
        static a m31434a(int i8) {
            return new a(false, i8);
        }

        /* JADX INFO: renamed from: b */
        static a m31435b(int i8) {
            return new a(true, i8);
        }
    }

    static {
        HashMap map = new HashMap();
        f28256a = map;
        map.put("00", a.m31434a(18));
        map.put("01", a.m31434a(14));
        map.put("02", a.m31434a(14));
        map.put("10", a.m31435b(20));
        map.put("11", a.m31434a(6));
        map.put("12", a.m31434a(6));
        map.put("13", a.m31434a(6));
        map.put("15", a.m31434a(6));
        map.put("16", a.m31434a(6));
        map.put("17", a.m31434a(6));
        map.put("20", a.m31434a(2));
        map.put("21", a.m31435b(20));
        map.put("22", a.m31435b(29));
        map.put("30", a.m31435b(8));
        map.put("37", a.m31435b(8));
        for (int i8 = 90; i8 <= 99; i8++) {
            f28256a.put(String.valueOf(i8), a.m31435b(30));
        }
        HashMap map2 = new HashMap();
        f28257b = map2;
        map2.put("235", a.m31435b(28));
        map2.put("240", a.m31435b(30));
        map2.put("241", a.m31435b(30));
        map2.put("242", a.m31435b(6));
        map2.put("243", a.m31435b(20));
        map2.put("250", a.m31435b(30));
        map2.put("251", a.m31435b(30));
        map2.put("253", a.m31435b(30));
        map2.put("254", a.m31435b(20));
        map2.put("255", a.m31435b(25));
        map2.put("400", a.m31435b(30));
        map2.put("401", a.m31435b(30));
        map2.put("402", a.m31434a(17));
        map2.put("403", a.m31435b(30));
        map2.put("410", a.m31434a(13));
        map2.put("411", a.m31434a(13));
        map2.put("412", a.m31434a(13));
        map2.put("413", a.m31434a(13));
        map2.put("414", a.m31434a(13));
        map2.put("415", a.m31434a(13));
        map2.put("416", a.m31434a(13));
        map2.put("417", a.m31434a(13));
        map2.put("420", a.m31435b(20));
        map2.put("421", a.m31435b(15));
        map2.put("422", a.m31434a(3));
        map2.put("423", a.m31435b(15));
        map2.put("424", a.m31434a(3));
        map2.put("425", a.m31435b(15));
        map2.put("426", a.m31434a(3));
        map2.put("427", a.m31435b(3));
        map2.put("710", a.m31435b(20));
        map2.put("711", a.m31435b(20));
        map2.put("712", a.m31435b(20));
        map2.put("713", a.m31435b(20));
        map2.put("714", a.m31435b(20));
        map2.put("715", a.m31435b(20));
        f28258c = new HashMap();
        for (int i9 = 310; i9 <= 316; i9++) {
            f28258c.put(String.valueOf(i9), a.m31434a(6));
        }
        for (int i10 = 320; i10 <= 337; i10++) {
            f28258c.put(String.valueOf(i10), a.m31434a(6));
        }
        for (int i11 = 340; i11 <= 357; i11++) {
            f28258c.put(String.valueOf(i11), a.m31434a(6));
        }
        for (int i12 = 360; i12 <= 369; i12++) {
            f28258c.put(String.valueOf(i12), a.m31434a(6));
        }
        Map map3 = f28258c;
        map3.put("390", a.m31435b(15));
        map3.put("391", a.m31435b(18));
        map3.put("392", a.m31435b(15));
        map3.put("393", a.m31435b(18));
        map3.put("394", a.m31434a(4));
        map3.put("395", a.m31434a(6));
        map3.put("703", a.m31435b(30));
        map3.put("723", a.m31435b(30));
        HashMap map4 = new HashMap();
        f28259d = map4;
        map4.put("4300", a.m31435b(35));
        map4.put("4301", a.m31435b(35));
        map4.put("4302", a.m31435b(70));
        map4.put("4303", a.m31435b(70));
        map4.put("4304", a.m31435b(70));
        map4.put("4305", a.m31435b(70));
        map4.put("4306", a.m31435b(70));
        map4.put("4307", a.m31434a(2));
        map4.put("4308", a.m31435b(30));
        map4.put("4309", a.m31434a(20));
        map4.put("4310", a.m31435b(35));
        map4.put("4311", a.m31435b(35));
        map4.put("4312", a.m31435b(70));
        map4.put("4313", a.m31435b(70));
        map4.put("4314", a.m31435b(70));
        map4.put("4315", a.m31435b(70));
        map4.put("4316", a.m31435b(70));
        map4.put("4317", a.m31434a(2));
        map4.put("4318", a.m31435b(20));
        map4.put("4319", a.m31435b(30));
        map4.put("4320", a.m31435b(35));
        map4.put("4321", a.m31434a(1));
        map4.put("4322", a.m31434a(1));
        map4.put("4323", a.m31434a(1));
        map4.put("4324", a.m31434a(10));
        map4.put("4325", a.m31434a(10));
        map4.put("4326", a.m31434a(6));
        map4.put("7001", a.m31434a(13));
        map4.put("7002", a.m31435b(30));
        map4.put("7003", a.m31434a(10));
        map4.put("7004", a.m31435b(4));
        map4.put("7005", a.m31435b(12));
        map4.put("7006", a.m31434a(6));
        map4.put("7007", a.m31435b(12));
        map4.put("7008", a.m31435b(3));
        map4.put("7009", a.m31435b(10));
        map4.put("7010", a.m31435b(2));
        map4.put("7011", a.m31435b(10));
        map4.put("7020", a.m31435b(20));
        map4.put("7021", a.m31435b(20));
        map4.put("7022", a.m31435b(20));
        map4.put("7023", a.m31435b(30));
        map4.put("7040", a.m31434a(4));
        map4.put("7240", a.m31435b(20));
        map4.put("8001", a.m31434a(14));
        map4.put("8002", a.m31435b(20));
        map4.put("8003", a.m31435b(30));
        map4.put("8004", a.m31435b(30));
        map4.put("8005", a.m31434a(6));
        map4.put("8006", a.m31434a(18));
        map4.put("8007", a.m31435b(34));
        map4.put("8008", a.m31435b(12));
        map4.put("8009", a.m31435b(50));
        map4.put("8010", a.m31435b(30));
        map4.put("8011", a.m31435b(12));
        map4.put("8012", a.m31435b(20));
        map4.put("8013", a.m31435b(25));
        map4.put("8017", a.m31434a(18));
        map4.put("8018", a.m31434a(18));
        map4.put("8019", a.m31435b(10));
        map4.put("8020", a.m31435b(25));
        map4.put("8026", a.m31434a(18));
        map4.put("8100", a.m31434a(6));
        map4.put("8101", a.m31434a(10));
        map4.put("8102", a.m31434a(2));
        map4.put("8110", a.m31435b(70));
        map4.put("8111", a.m31434a(4));
        map4.put("8112", a.m31435b(70));
        map4.put("8200", a.m31435b(70));
    }

    /* JADX INFO: renamed from: a */
    static String m31431a(String str) throws C1986m {
        if (str.isEmpty()) {
            return null;
        }
        if (str.length() < 2) {
            throw C1986m.m9436a();
        }
        a aVar = (a) f28256a.get(str.substring(0, 2));
        if (aVar != null) {
            return aVar.f28260a ? m31433c(2, aVar.f28261b, str) : m31432b(2, aVar.f28261b, str);
        }
        if (str.length() < 3) {
            throw C1986m.m9436a();
        }
        String strSubstring = str.substring(0, 3);
        a aVar2 = (a) f28257b.get(strSubstring);
        if (aVar2 != null) {
            return aVar2.f28260a ? m31433c(3, aVar2.f28261b, str) : m31432b(3, aVar2.f28261b, str);
        }
        if (str.length() < 4) {
            throw C1986m.m9436a();
        }
        a aVar3 = (a) f28258c.get(strSubstring);
        if (aVar3 != null) {
            return aVar3.f28260a ? m31433c(4, aVar3.f28261b, str) : m31432b(4, aVar3.f28261b, str);
        }
        a aVar4 = (a) f28259d.get(str.substring(0, 4));
        if (aVar4 != null) {
            return aVar4.f28260a ? m31433c(4, aVar4.f28261b, str) : m31432b(4, aVar4.f28261b, str);
        }
        throw C1986m.m9436a();
    }

    /* JADX INFO: renamed from: b */
    private static String m31432b(int i8, int i9, String str) throws C1986m {
        if (str.length() < i8) {
            throw C1986m.m9436a();
        }
        String strSubstring = str.substring(0, i8);
        int i10 = i9 + i8;
        if (str.length() < i10) {
            throw C1986m.m9436a();
        }
        String strSubstring2 = str.substring(i8, i10);
        String str2 = '(' + strSubstring + ')' + strSubstring2;
        String strM31431a = m31431a(str.substring(i10));
        if (strM31431a == null) {
            return str2;
        }
        return str2 + strM31431a;
    }

    /* JADX INFO: renamed from: c */
    private static String m31433c(int i8, int i9, String str) throws C1986m {
        String strSubstring = str.substring(0, i8);
        int iMin = Math.min(str.length(), i9 + i8);
        String strSubstring2 = str.substring(i8, iMin);
        String str2 = '(' + strSubstring + ')' + strSubstring2;
        String strM31431a = m31431a(str.substring(iMin));
        if (strM31431a == null) {
            return str2;
        }
        return str2 + strM31431a;
    }
}
