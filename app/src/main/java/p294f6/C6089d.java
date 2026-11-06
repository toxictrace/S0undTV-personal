package p294f6;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import p141P5.EnumC1974a;
import p141P5.EnumC1980g;

/* JADX INFO: renamed from: f6.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6089d extends AbstractC6104s {

    /* JADX INFO: renamed from: f6.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private enum b {
        UNCODABLE,
        ONE_DIGIT,
        TWO_DIGITS,
        FNC_1
    }

    /* JADX INFO: renamed from: f6.d$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class c {

        /* JADX INFO: renamed from: a */
        private int[][] f27231a;

        /* JADX INFO: renamed from: b */
        private b[][] f27232b;

        /* JADX INFO: renamed from: f6.d$c$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        private enum a {
            A,
            B,
            C,
            NONE
        }

        /* JADX INFO: renamed from: f6.d$c$b */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        private enum b {
            A,
            B,
            C,
            SHIFT,
            NONE
        }

        private c() {
        }

        /* JADX INFO: renamed from: b */
        private static void m30655b(Collection collection, int i8, int[] iArr, int[] iArr2, int i9) {
            collection.add(C6088c.f27225a[i8]);
            if (i9 != 0) {
                iArr2[0] = iArr2[0] + 1;
            }
            iArr[0] = iArr[0] + (i8 * iArr2[0]);
        }

        /* JADX INFO: renamed from: c */
        private boolean m30656c(CharSequence charSequence, a aVar, int i8) {
            int i9;
            char cCharAt = charSequence.charAt(i8);
            int iOrdinal = aVar.ordinal();
            if (iOrdinal == 0) {
                return cCharAt == 241 || cCharAt == 242 || cCharAt == 243 || cCharAt == 244 || " !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_\u0000\u0001\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001fÿ".indexOf(cCharAt) >= 0;
            }
            if (iOrdinal == 1) {
                return cCharAt == 241 || cCharAt == 242 || cCharAt == 243 || cCharAt == 244 || " !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u007fÿ".indexOf(cCharAt) >= 0;
            }
            if (iOrdinal != 2) {
                return false;
            }
            return cCharAt == 241 || ((i9 = i8 + 1) < charSequence.length() && m30659f(cCharAt) && m30659f(charSequence.charAt(i9)));
        }

        /* JADX INFO: renamed from: d */
        private int m30657d(CharSequence charSequence, a aVar, int i8) {
            int iM30657d;
            int iM30657d2;
            int i9 = this.f27231a[aVar.ordinal()][i8];
            if (i9 > 0) {
                return i9;
            }
            b bVar = b.NONE;
            int i10 = i8 + 1;
            boolean z8 = i10 >= charSequence.length();
            a[] aVarArr = {a.A, a.B};
            int i11 = Integer.MAX_VALUE;
            for (int i12 = 0; i12 <= 1; i12++) {
                if (m30656c(charSequence, aVarArr[i12], i8)) {
                    b bVarValueOf = b.NONE;
                    a aVar2 = aVarArr[i12];
                    if (aVar != aVar2) {
                        bVarValueOf = b.valueOf(aVar2.toString());
                        iM30657d2 = 2;
                    } else {
                        iM30657d2 = 1;
                    }
                    if (!z8) {
                        iM30657d2 += m30657d(charSequence, aVarArr[i12], i10);
                    }
                    if (iM30657d2 < i11) {
                        bVar = bVarValueOf;
                        i11 = iM30657d2;
                    }
                    if (aVar == aVarArr[(i12 + 1) % 2]) {
                        b bVar2 = b.SHIFT;
                        int iM30657d3 = !z8 ? m30657d(charSequence, aVar, i10) + 2 : 2;
                        if (iM30657d3 < i11) {
                            bVar = bVar2;
                            i11 = iM30657d3;
                        }
                    }
                }
            }
            a aVar3 = a.C;
            if (m30656c(charSequence, aVar3, i8)) {
                b bVar3 = b.NONE;
                if (aVar != aVar3) {
                    bVar3 = b.C;
                    iM30657d = 2;
                } else {
                    iM30657d = 1;
                }
                int i13 = (charSequence.charAt(i8) != 241 ? 2 : 1) + i8;
                if (i13 < charSequence.length()) {
                    iM30657d += m30657d(charSequence, aVar3, i13);
                }
                if (iM30657d < i11) {
                    bVar = bVar3;
                    i11 = iM30657d;
                }
            }
            if (i11 != Integer.MAX_VALUE) {
                this.f27231a[aVar.ordinal()][i8] = i11;
                this.f27232b[aVar.ordinal()][i8] = bVar;
                return i11;
            }
            throw new IllegalArgumentException("Bad character in input: ASCII value=" + ((int) charSequence.charAt(i8)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public boolean[] m30658e(String str) {
            this.f27231a = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 4, str.length());
            this.f27232b = (b[][]) Array.newInstance((Class<?>) b.class, 4, str.length());
            a aVar = a.NONE;
            m30657d(str, aVar, 0);
            ArrayList arrayList = new ArrayList();
            int[] iArr = {0};
            int[] iArr2 = {1};
            int length = str.length();
            int i8 = 0;
            while (i8 < length) {
                b bVar = this.f27232b[aVar.ordinal()][i8];
                int iOrdinal = bVar.ordinal();
                int iCharAt = 101;
                if (iOrdinal == 0) {
                    aVar = a.A;
                    m30655b(arrayList, i8 == 0 ? 103 : 101, iArr, iArr2, i8);
                } else if (iOrdinal == 1) {
                    aVar = a.B;
                    m30655b(arrayList, i8 == 0 ? 104 : 100, iArr, iArr2, i8);
                } else if (iOrdinal == 2) {
                    aVar = a.C;
                    m30655b(arrayList, i8 == 0 ? 105 : 99, iArr, iArr2, i8);
                } else if (iOrdinal == 3) {
                    m30655b(arrayList, 98, iArr, iArr2, i8);
                }
                if (aVar != a.C) {
                    switch (str.charAt(i8)) {
                        case 241:
                            iCharAt = 102;
                            break;
                        case 242:
                            iCharAt = 97;
                            break;
                        case 243:
                            iCharAt = 96;
                            break;
                        case 244:
                            if ((aVar != a.A || bVar == b.SHIFT) && (aVar != a.B || bVar != b.SHIFT)) {
                                iCharAt = 100;
                            }
                            break;
                        default:
                            iCharAt = str.charAt(i8) - ' ';
                            break;
                    }
                    if (((aVar == a.A && bVar != b.SHIFT) || (aVar == a.B && bVar == b.SHIFT)) && iCharAt < 0) {
                        iCharAt += 96;
                    }
                    m30655b(arrayList, iCharAt, iArr, iArr2, i8);
                } else if (str.charAt(i8) == 241) {
                    m30655b(arrayList, 102, iArr, iArr2, i8);
                } else {
                    m30655b(arrayList, Integer.parseInt(str.substring(i8, i8 + 2)), iArr, iArr2, i8);
                    int i9 = i8 + 1;
                    if (i9 < length) {
                        i8 = i9;
                    }
                }
                i8++;
            }
            this.f27231a = null;
            this.f27232b = null;
            return C6089d.m30651m(arrayList, iArr[0]);
        }

        /* JADX INFO: renamed from: f */
        private static boolean m30659f(char c9) {
            return c9 >= '0' && c9 <= '9';
        }
    }

    /* JADX INFO: renamed from: i */
    private static int m30647i(String str, Map map) {
        if (map != null) {
            EnumC1980g enumC1980g = EnumC1980g.FORCE_CODE_SET;
            if (map.containsKey(enumC1980g)) {
                String string = map.get(enumC1980g).toString();
                string.getClass();
                switch (string) {
                    case "A":
                        break;
                    case "B":
                        break;
                    case "C":
                        break;
                    default:
                        throw new IllegalArgumentException("Unsupported code set hint: " + string);
                }
            }
        }
        int length = str.length();
        for (int i8 = 0; i8 < length; i8++) {
            char cCharAt = str.charAt(i8);
            switch (cCharAt) {
                case 241:
                case 242:
                case 243:
                case 244:
                    break;
                default:
                    if (cCharAt > 127) {
                        throw new IllegalArgumentException("Bad character in input: ASCII value=" + ((int) cCharAt));
                    }
                    break;
            }
            /*  JADX ERROR: Method code generation error
                java.lang.NullPointerException: Switch insn not found in header
                	at java.base/java.util.Objects.requireNonNull(Objects.java:259)
                	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
                	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:195)
                	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                */
            /*
                Method dump skipped, instruction units count: 292
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p294f6.C6089d.m30647i(java.lang.String, java.util.Map):int");
        }

        /* JADX INFO: renamed from: j */
        private static int m30648j(CharSequence charSequence, int i8, int i9) {
            b bVarM30650l;
            b bVarM30650l2;
            char cCharAt;
            b bVarM30650l3 = m30650l(charSequence, i8);
            b bVar = b.ONE_DIGIT;
            if (bVarM30650l3 == bVar) {
                return i9 == 101 ? 101 : 100;
            }
            b bVar2 = b.UNCODABLE;
            if (bVarM30650l3 == bVar2) {
                return (i8 >= charSequence.length() || ((cCharAt = charSequence.charAt(i8)) >= ' ' && (i9 != 101 || (cCharAt >= '`' && (cCharAt < 241 || cCharAt > 244))))) ? 100 : 101;
            }
            if (i9 == 101 && bVarM30650l3 == b.FNC_1) {
                return 101;
            }
            if (i9 == 99) {
                return 99;
            }
            if (i9 != 100) {
                if (bVarM30650l3 == b.FNC_1) {
                    bVarM30650l3 = m30650l(charSequence, i8 + 1);
                }
                return bVarM30650l3 == b.TWO_DIGITS ? 99 : 100;
            }
            b bVar3 = b.FNC_1;
            if (bVarM30650l3 == bVar3 || (bVarM30650l = m30650l(charSequence, i8 + 2)) == bVar2 || bVarM30650l == bVar) {
                return 100;
            }
            if (bVarM30650l == bVar3) {
                return m30650l(charSequence, i8 + 3) == b.TWO_DIGITS ? 99 : 100;
            }
            int i10 = i8 + 4;
            while (true) {
                bVarM30650l2 = m30650l(charSequence, i10);
                if (bVarM30650l2 != b.TWO_DIGITS) {
                    break;
                }
                i10 += 2;
            }
            return bVarM30650l2 == b.ONE_DIGIT ? 100 : 99;
        }

        /* JADX INFO: renamed from: k */
        private static boolean[] m30649k(String str, int i8) {
            int length = str.length();
            ArrayList arrayList = new ArrayList();
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            int i12 = 1;
            while (i9 < length) {
                int iM30648j = i8 == -1 ? m30648j(str, i9, i11) : i8;
                int iCharAt = 100;
                if (iM30648j == i11) {
                    switch (str.charAt(i9)) {
                        case 241:
                            iCharAt = 102;
                            break;
                        case 242:
                            iCharAt = 97;
                            break;
                        case 243:
                            iCharAt = 96;
                            break;
                        case 244:
                            if (i11 == 101) {
                                iCharAt = 101;
                            }
                            break;
                        default:
                            if (i11 == 100) {
                                iCharAt = str.charAt(i9) - ' ';
                            } else if (i11 == 101) {
                                char cCharAt = str.charAt(i9);
                                iCharAt = cCharAt - ' ';
                                if (iCharAt < 0) {
                                    iCharAt = cCharAt + '@';
                                }
                            } else {
                                int i13 = i9 + 1;
                                if (i13 == length) {
                                    throw new IllegalArgumentException("Bad number of characters for digit only encoding.");
                                }
                                iCharAt = Integer.parseInt(str.substring(i9, i9 + 2));
                                i9 = i13;
                            }
                            break;
                    }
                    i9++;
                } else {
                    if (i11 == 0) {
                        iCharAt = iM30648j != 100 ? iM30648j != 101 ? 105 : 103 : 104;
                    } else {
                        iCharAt = iM30648j;
                    }
                    i11 = iM30648j;
                }
                arrayList.add(C6088c.f27225a[iCharAt]);
                i10 += iCharAt * i12;
                if (i9 != 0) {
                    i12++;
                }
            }
            return m30651m(arrayList, i10);
        }

        /* JADX INFO: renamed from: l */
        private static b m30650l(CharSequence charSequence, int i8) {
            int length = charSequence.length();
            if (i8 >= length) {
                return b.UNCODABLE;
            }
            char cCharAt = charSequence.charAt(i8);
            if (cCharAt == 241) {
                return b.FNC_1;
            }
            if (cCharAt < '0' || cCharAt > '9') {
                return b.UNCODABLE;
            }
            int i9 = i8 + 1;
            if (i9 >= length) {
                return b.ONE_DIGIT;
            }
            char cCharAt2 = charSequence.charAt(i9);
            return (cCharAt2 < '0' || cCharAt2 > '9') ? b.ONE_DIGIT : b.TWO_DIGITS;
        }

        /* JADX INFO: renamed from: m */
        static boolean[] m30651m(Collection collection, int i8) {
            int i9 = i8 % 103;
            if (i9 < 0) {
                throw new IllegalArgumentException("Unable to compute a valid input checksum");
            }
            int[][] iArr = C6088c.f27225a;
            collection.add(iArr[i9]);
            collection.add(iArr[106]);
            Iterator it = collection.iterator();
            int iM30692b = 0;
            int i10 = 0;
            while (it.hasNext()) {
                for (int i11 : (int[]) it.next()) {
                    i10 += i11;
                }
            }
            boolean[] zArr = new boolean[i10];
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                iM30692b += AbstractC6104s.m30692b(zArr, iM30692b, (int[]) it2.next(), true);
            }
            return zArr;
        }

        @Override // p294f6.AbstractC6104s
        /* JADX INFO: renamed from: d */
        public boolean[] mo30636d(String str) {
            return mo30652e(str, null);
        }

        @Override // p294f6.AbstractC6104s
        /* JADX INFO: renamed from: e */
        public boolean[] mo30652e(String str, Map map) {
            int iM30647i = m30647i(str, map);
            if (map != null) {
                EnumC1980g enumC1980g = EnumC1980g.CODE128_COMPACT;
                if (map.containsKey(enumC1980g) && Boolean.parseBoolean(map.get(enumC1980g).toString())) {
                    return new c().m30658e(str);
                }
            }
            return m30649k(str, iM30647i);
        }

        @Override // p294f6.AbstractC6104s
        /* JADX INFO: renamed from: g */
        protected Collection mo30637g() {
            return Collections.singleton(EnumC1974a.CODE_128);
        }
    }
