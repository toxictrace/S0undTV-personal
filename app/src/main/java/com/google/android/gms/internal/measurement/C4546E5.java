package com.google.android.gms.internal.measurement;

import android.support.v4.media.session.AbstractC3307b;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.joda.time.DateTimeConstants;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.E5 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4546E5 implements InterfaceC4618M5 {

    /* JADX INFO: renamed from: l */
    private static final int[] f20935l = new int[0];

    /* JADX INFO: renamed from: m */
    private static final Unsafe f20936m = AbstractC4773e6.m24525v();

    /* JADX INFO: renamed from: a */
    private final int[] f20937a;

    /* JADX INFO: renamed from: b */
    private final Object[] f20938b;

    /* JADX INFO: renamed from: c */
    private final int f20939c;

    /* JADX INFO: renamed from: d */
    private final int f20940d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC4519B5 f20941e;

    /* JADX INFO: renamed from: f */
    private final boolean f20942f = false;

    /* JADX INFO: renamed from: g */
    private final int[] f20943g;

    /* JADX INFO: renamed from: h */
    private final int f20944h;

    /* JADX INFO: renamed from: i */
    private final int f20945i;

    /* JADX INFO: renamed from: j */
    private final AbstractC4712X5 f20946j;

    /* JADX INFO: renamed from: k */
    private final AbstractC4653Q4 f20947k;

    private C4546E5(int[] iArr, Object[] objArr, int i8, int i9, InterfaceC4519B5 interfaceC4519B5, boolean z8, int[] iArr2, int i10, int i11, C4564G5 c4564g5, C4844m5 c4844m5, AbstractC4712X5 abstractC4712X5, AbstractC4653Q4 abstractC4653Q4, C4934w5 c4934w5) {
        this.f20937a = iArr;
        this.f20938b = objArr;
        this.f20939c = i8;
        this.f20940d = i9;
        this.f20943g = iArr2;
        this.f20944h = i10;
        this.f20945i = i11;
        this.f20946j = abstractC4712X5;
        this.f20947k = abstractC4653Q4;
        this.f20941e = interfaceC4519B5;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x026e  */
    /* JADX WARN: Code duplicated, block: B:128:0x0274  */
    /* JADX WARN: Code duplicated, block: B:131:0x028c  */
    /* JADX WARN: Code duplicated, block: B:132:0x028f  */
    /* JADX WARN: Code duplicated, block: B:171:0x0350  */
    /* JADX WARN: Code duplicated, block: B:187:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:190:0x03b0  */
    /* JADX INFO: renamed from: B */
    static C4546E5 m23600B(Class cls, InterfaceC4952y5 interfaceC4952y5, C4564G5 c4564g5, C4844m5 c4844m5, AbstractC4712X5 abstractC4712X5, AbstractC4653Q4 abstractC4653Q4, C4934w5 c4934w5) {
        int i8;
        int iCharAt;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int[] iArr;
        int i14;
        int i15;
        char cCharAt;
        int i16;
        char cCharAt2;
        int i17;
        char cCharAt3;
        int i18;
        char cCharAt4;
        int i19;
        char cCharAt5;
        int i20;
        char cCharAt6;
        int i21;
        char cCharAt7;
        int i22;
        char cCharAt8;
        int i23;
        int i24;
        int i25;
        int iObjectFieldOffset;
        char c9;
        int iObjectFieldOffset2;
        int i26;
        int i27;
        int i28;
        Field fieldM23601C;
        char cCharAt9;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        Object obj;
        Field fieldM23601C2;
        int i34;
        Object obj2;
        Field fieldM23601C3;
        int i35;
        char cCharAt10;
        int i36;
        char cCharAt11;
        int i37;
        char cCharAt12;
        int i38;
        char cCharAt13;
        if (!(interfaceC4952y5 instanceof C4609L5)) {
            AbstractC3307b.m14783a(interfaceC4952y5);
            throw null;
        }
        C4609L5 c4609l5 = (C4609L5) interfaceC4952y5;
        String strM23783d = c4609l5.m23783d();
        int length = strM23783d.length();
        char c10 = 55296;
        if (strM23783d.charAt(0) >= 55296) {
            int i39 = 1;
            while (true) {
                i8 = i39 + 1;
                if (strM23783d.charAt(i39) < 55296) {
                    break;
                }
                i39 = i8;
            }
        } else {
            i8 = 1;
        }
        int i40 = i8 + 1;
        int iCharAt2 = strM23783d.charAt(i8);
        if (iCharAt2 >= 55296) {
            int i41 = iCharAt2 & 8191;
            int i42 = 13;
            while (true) {
                i38 = i40 + 1;
                cCharAt13 = strM23783d.charAt(i40);
                if (cCharAt13 < 55296) {
                    break;
                }
                i41 |= (cCharAt13 & 8191) << i42;
                i42 += 13;
                i40 = i38;
            }
            iCharAt2 = i41 | (cCharAt13 << i42);
            i40 = i38;
        }
        if (iCharAt2 == 0) {
            i10 = 0;
            i13 = 0;
            iCharAt = 0;
            i9 = 0;
            i11 = 0;
            i12 = 0;
            iArr = f20935l;
            i14 = 0;
        } else {
            int i43 = i40 + 1;
            int iCharAt3 = strM23783d.charAt(i40);
            if (iCharAt3 >= 55296) {
                int i44 = iCharAt3 & 8191;
                int i45 = 13;
                while (true) {
                    i22 = i43 + 1;
                    cCharAt8 = strM23783d.charAt(i43);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt8 & 8191) << i45;
                    i45 += 13;
                    i43 = i22;
                }
                iCharAt3 = i44 | (cCharAt8 << i45);
                i43 = i22;
            }
            int i46 = i43 + 1;
            int iCharAt4 = strM23783d.charAt(i43);
            if (iCharAt4 >= 55296) {
                int i47 = iCharAt4 & 8191;
                int i48 = 13;
                while (true) {
                    i21 = i46 + 1;
                    cCharAt7 = strM23783d.charAt(i46);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt7 & 8191) << i48;
                    i48 += 13;
                    i46 = i21;
                }
                iCharAt4 = i47 | (cCharAt7 << i48);
                i46 = i21;
            }
            int i49 = i46 + 1;
            int iCharAt5 = strM23783d.charAt(i46);
            if (iCharAt5 >= 55296) {
                int i50 = iCharAt5 & 8191;
                int i51 = 13;
                while (true) {
                    i20 = i49 + 1;
                    cCharAt6 = strM23783d.charAt(i49);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt6 & 8191) << i51;
                    i51 += 13;
                    i49 = i20;
                }
                iCharAt5 = i50 | (cCharAt6 << i51);
                i49 = i20;
            }
            int i52 = i49 + 1;
            int iCharAt6 = strM23783d.charAt(i49);
            if (iCharAt6 >= 55296) {
                int i53 = iCharAt6 & 8191;
                int i54 = 13;
                while (true) {
                    i19 = i52 + 1;
                    cCharAt5 = strM23783d.charAt(i52);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt5 & 8191) << i54;
                    i54 += 13;
                    i52 = i19;
                }
                iCharAt6 = i53 | (cCharAt5 << i54);
                i52 = i19;
            }
            int i55 = i52 + 1;
            iCharAt = strM23783d.charAt(i52);
            if (iCharAt >= 55296) {
                int i56 = iCharAt & 8191;
                int i57 = 13;
                while (true) {
                    i18 = i55 + 1;
                    cCharAt4 = strM23783d.charAt(i55);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt4 & 8191) << i57;
                    i57 += 13;
                    i55 = i18;
                }
                iCharAt = i56 | (cCharAt4 << i57);
                i55 = i18;
            }
            int i58 = i55 + 1;
            int iCharAt7 = strM23783d.charAt(i55);
            if (iCharAt7 >= 55296) {
                int i59 = iCharAt7 & 8191;
                int i60 = 13;
                while (true) {
                    i17 = i58 + 1;
                    cCharAt3 = strM23783d.charAt(i58);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i59 |= (cCharAt3 & 8191) << i60;
                    i60 += 13;
                    i58 = i17;
                }
                iCharAt7 = i59 | (cCharAt3 << i60);
                i58 = i17;
            }
            int i61 = i58 + 1;
            int iCharAt8 = strM23783d.charAt(i58);
            if (iCharAt8 >= 55296) {
                int i62 = iCharAt8 & 8191;
                int i63 = 13;
                while (true) {
                    i16 = i61 + 1;
                    cCharAt2 = strM23783d.charAt(i61);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i62 |= (cCharAt2 & 8191) << i63;
                    i63 += 13;
                    i61 = i16;
                }
                iCharAt8 = i62 | (cCharAt2 << i63);
                i61 = i16;
            }
            int i64 = i61 + 1;
            int iCharAt9 = strM23783d.charAt(i61);
            if (iCharAt9 >= 55296) {
                int i65 = iCharAt9 & 8191;
                int i66 = 13;
                while (true) {
                    i15 = i64 + 1;
                    cCharAt = strM23783d.charAt(i64);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i65 |= (cCharAt & 8191) << i66;
                    i66 += 13;
                    i64 = i15;
                }
                iCharAt9 = i65 | (cCharAt << i66);
                i64 = i15;
            }
            int i67 = iCharAt3 + iCharAt3 + iCharAt4;
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i68 = iCharAt7;
            i9 = iCharAt5;
            i10 = i68;
            i11 = iCharAt6;
            i12 = iCharAt9;
            i13 = i67;
            iArr = iArr2;
            i14 = iCharAt3;
            i40 = i64;
        }
        Unsafe unsafe = f20936m;
        Object[] objArrM23784e = c4609l5.m23784e();
        Class<?> cls2 = c4609l5.mo23782c().getClass();
        int i69 = i12 + i10;
        int i70 = iCharAt + iCharAt;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[i70];
        int i71 = i12;
        int i72 = i69;
        int i73 = 0;
        int i74 = 0;
        while (i40 < length) {
            int i75 = i40 + 1;
            int iCharAt10 = strM23783d.charAt(i40);
            if (iCharAt10 >= c10) {
                int i76 = iCharAt10 & 8191;
                int i77 = i75;
                int i78 = 13;
                while (true) {
                    i37 = i77 + 1;
                    cCharAt12 = strM23783d.charAt(i77);
                    if (cCharAt12 < c10) {
                        break;
                    }
                    i76 |= (cCharAt12 & 8191) << i78;
                    i78 += 13;
                    i77 = i37;
                }
                iCharAt10 = i76 | (cCharAt12 << i78);
                i23 = i37;
            } else {
                i23 = i75;
            }
            int i79 = i23 + 1;
            int iCharAt11 = strM23783d.charAt(i23);
            if (iCharAt11 >= c10) {
                int i80 = iCharAt11 & 8191;
                int i81 = i79;
                int i82 = 13;
                while (true) {
                    i36 = i81 + 1;
                    cCharAt11 = strM23783d.charAt(i81);
                    if (cCharAt11 < c10) {
                        break;
                    }
                    i80 |= (cCharAt11 & 8191) << i82;
                    i82 += 13;
                    i81 = i36;
                }
                iCharAt11 = i80 | (cCharAt11 << i82);
                i24 = i36;
            } else {
                i24 = i79;
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr[i73] = i74;
                i73++;
            }
            int i83 = iCharAt11 & 255;
            C4609L5 c4609l6 = c4609l5;
            int i84 = iCharAt11 & 2048;
            if (i83 >= 51) {
                int i85 = i24 + 1;
                int iCharAt12 = strM23783d.charAt(i24);
                char c11 = 55296;
                if (iCharAt12 >= 55296) {
                    int i86 = iCharAt12 & 8191;
                    int i87 = i85;
                    int i88 = 13;
                    while (true) {
                        i35 = i87 + 1;
                        cCharAt10 = strM23783d.charAt(i87);
                        if (cCharAt10 < c11) {
                            break;
                        }
                        i86 |= (cCharAt10 & 8191) << i88;
                        i88 += 13;
                        i87 = i35;
                        c11 = 55296;
                    }
                    iCharAt12 = i86 | (cCharAt10 << i88);
                    i30 = i35;
                } else {
                    i30 = i85;
                }
                int i89 = i30;
                int i90 = i83 - 51;
                if (i90 == 9 || i90 == 17) {
                    i31 = i13 + 1;
                    int i91 = i74 / 3;
                    objArr[i91 + i91 + 1] = objArrM23784e[i13];
                } else {
                    if (i90 != 12) {
                        i32 = i84;
                    } else if (c4609l6.mo23781b() == 1 || i84 != 0) {
                        i31 = i13 + 1;
                        int i92 = i74 / 3;
                        objArr[i92 + i92 + 1] = objArrM23784e[i13];
                    } else {
                        i32 = 0;
                    }
                    i33 = iCharAt12 + iCharAt12;
                    obj = objArrM23784e[i33];
                    int i93 = i32;
                    if (obj instanceof Field) {
                        fieldM23601C2 = (Field) obj;
                    } else {
                        fieldM23601C2 = m23601C(cls2, (String) obj);
                        objArrM23784e[i33] = fieldM23601C2;
                    }
                    int i94 = i14;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM23601C2);
                    i34 = i33 + 1;
                    obj2 = objArrM23784e[i34];
                    i25 = i94;
                    if (obj2 instanceof Field) {
                        fieldM23601C3 = (Field) obj2;
                    } else {
                        fieldM23601C3 = m23601C(cls2, (String) obj2);
                        objArrM23784e[i34] = fieldM23601C3;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM23601C3);
                    strM23783d = strM23783d;
                    i27 = i93;
                    i24 = i89;
                    i26 = 0;
                    c9 = 55296;
                }
                i13 = i31;
                i32 = i84;
                i33 = iCharAt12 + iCharAt12;
                obj = objArrM23784e[i33];
                int i95 = i32;
                if (obj instanceof Field) {
                    fieldM23601C2 = (Field) obj;
                } else {
                    fieldM23601C2 = m23601C(cls2, (String) obj);
                    objArrM23784e[i33] = fieldM23601C2;
                }
                int i96 = i14;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM23601C2);
                i34 = i33 + 1;
                obj2 = objArrM23784e[i34];
                i25 = i96;
                if (obj2 instanceof Field) {
                    fieldM23601C3 = (Field) obj2;
                } else {
                    fieldM23601C3 = m23601C(cls2, (String) obj2);
                    objArrM23784e[i34] = fieldM23601C3;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM23601C3);
                strM23783d = strM23783d;
                i27 = i95;
                i24 = i89;
                i26 = 0;
                c9 = 55296;
            } else {
                i25 = i14;
                int i97 = i13 + 1;
                Field fieldM23601C4 = m23601C(cls2, (String) objArrM23784e[i13]);
                if (i83 == 9 || i83 == 17) {
                    int i98 = i74 / 3;
                    objArr[i98 + i98 + 1] = fieldM23601C4.getType();
                } else {
                    if (i83 != 27) {
                        if (i83 == 49) {
                            i13 += 2;
                            i29 = 1;
                        } else if (i83 == 12 || i83 == 30 || i83 == 44) {
                            if (c4609l6.mo23781b() == 1 || i84 != 0) {
                                i13 += 2;
                                int i99 = i74 / 3;
                                objArr[i99 + i99 + 1] = objArrM23784e[i97];
                            } else {
                                i13 = i97;
                                i84 = 0;
                            }
                        } else if (i83 == 50) {
                            int i100 = i13 + 2;
                            int i101 = i71 + 1;
                            iArr[i71] = i74;
                            int i102 = i74 / 3;
                            int i103 = i102 + i102;
                            objArr[i103] = objArrM23784e[i97];
                            if (i84 != 0) {
                                objArr[i103 + 1] = objArrM23784e[i100];
                                i13 += 3;
                                i71 = i101;
                            } else {
                                i13 = i100;
                                i71 = i101;
                                i84 = 0;
                            }
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM23601C4);
                        if ((iCharAt11 & 4096) != 0 || i83 > 17) {
                            c9 = 55296;
                            iObjectFieldOffset2 = 1048575;
                            i26 = 0;
                        } else {
                            int i104 = i24 + 1;
                            int iCharAt13 = strM23783d.charAt(i24);
                            if (iCharAt13 >= 55296) {
                                int i105 = iCharAt13 & 8191;
                                int i106 = 13;
                                while (true) {
                                    i28 = i104 + 1;
                                    cCharAt9 = strM23783d.charAt(i104);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i105 |= (cCharAt9 & 8191) << i106;
                                    i106 += 13;
                                    i104 = i28;
                                }
                                iCharAt13 = i105 | (cCharAt9 << i106);
                            } else {
                                i28 = i104;
                            }
                            int i107 = i25 + i25 + (iCharAt13 / 32);
                            Object obj3 = objArrM23784e[i107];
                            if (obj3 instanceof Field) {
                                fieldM23601C = (Field) obj3;
                            } else {
                                fieldM23601C = m23601C(cls2, (String) obj3);
                                objArrM23784e[i107] = fieldM23601C;
                            }
                            int i108 = iCharAt13;
                            int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM23601C);
                            i26 = i108 % 32;
                            i24 = i28;
                            c9 = 55296;
                            iObjectFieldOffset2 = iObjectFieldOffset3;
                        }
                        if (i83 >= 18 && i83 <= 49) {
                            iArr[i72] = iObjectFieldOffset;
                            i72++;
                        }
                        i27 = i84;
                    } else {
                        i29 = 1;
                        i13 += 2;
                    }
                    int i109 = i74 / 3;
                    objArr[i109 + i109 + i29] = objArrM23784e[i97];
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM23601C4);
                    if ((iCharAt11 & 4096) != 0) {
                        c9 = 55296;
                        iObjectFieldOffset2 = 1048575;
                        i26 = 0;
                    } else {
                        c9 = 55296;
                        iObjectFieldOffset2 = 1048575;
                        i26 = 0;
                    }
                    if (i83 >= 18) {
                        iArr[i72] = iObjectFieldOffset;
                        i72++;
                    }
                    i27 = i84;
                }
                i13 = i97;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM23601C4);
                if ((iCharAt11 & 4096) != 0) {
                    c9 = 55296;
                    iObjectFieldOffset2 = 1048575;
                    i26 = 0;
                } else {
                    c9 = 55296;
                    iObjectFieldOffset2 = 1048575;
                    i26 = 0;
                }
                if (i83 >= 18) {
                    iArr[i72] = iObjectFieldOffset;
                    i72++;
                }
                i27 = i84;
            }
            int i110 = i74 + 1;
            iArr3[i74] = iCharAt10;
            int i111 = i74 + 2;
            iArr3[i110] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i27 != 0 ? Integer.MIN_VALUE : 0) | (i83 << 20) | iObjectFieldOffset;
            i74 += 3;
            iArr3[i111] = (i26 << 20) | iObjectFieldOffset2;
            i40 = i24;
            strM23783d = strM23783d;
            c10 = c9;
            c4609l5 = c4609l6;
            length = length;
            i14 = i25;
        }
        return new C4546E5(iArr3, objArr, i9, i11, c4609l5.mo23782c(), false, iArr, i12, i69, c4564g5, c4844m5, abstractC4712X5, abstractC4653Q4, c4934w5);
    }

    /* JADX INFO: renamed from: C */
    private static Field m23601C(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e9) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 11 + name.length() + 29 + String.valueOf(string).length());
            sb.append("Field ");
            sb.append(str);
            sb.append(" for ");
            sb.append(name);
            sb.append(" not found. Known fields are ");
            sb.append(string);
            throw new RuntimeException(sb.toString(), e9);
        }
    }

    /* JADX INFO: renamed from: D */
    private final void m23602D(Object obj, Object obj2, int i8) {
        if (m23624s(obj2, i8)) {
            int iM23612N = m23612N(i8) & 1048575;
            Unsafe unsafe = f20936m;
            long j8 = iM23612N;
            Object object = unsafe.getObject(obj2, j8);
            if (object == null) {
                int i9 = this.f20937a[i8];
                String string = obj2.toString();
                StringBuilder sb = new StringBuilder(String.valueOf(i9).length() + 38 + string.length());
                sb.append("Source subfield ");
                sb.append(i9);
                sb.append(" is present but null: ");
                sb.append(string);
                throw new IllegalStateException(sb.toString());
            }
            InterfaceC4618M5 interfaceC4618M5M23604F = m23604F(i8);
            if (!m23624s(obj, i8)) {
                if (m23615j(object)) {
                    Object objMo23633a = interfaceC4618M5M23604F.mo23633a();
                    interfaceC4618M5M23604F.mo23635c(objMo23633a, object);
                    unsafe.putObject(obj, j8, objMo23633a);
                } else {
                    unsafe.putObject(obj, j8, object);
                }
                m23625t(obj, i8);
                return;
            }
            Object object2 = unsafe.getObject(obj, j8);
            if (!m23615j(object2)) {
                Object objMo23633a2 = interfaceC4618M5M23604F.mo23633a();
                interfaceC4618M5M23604F.mo23635c(objMo23633a2, object2);
                unsafe.putObject(obj, j8, objMo23633a2);
                object2 = objMo23633a2;
            }
            interfaceC4618M5M23604F.mo23635c(object2, object);
        }
    }

    /* JADX INFO: renamed from: E */
    private final void m23603E(Object obj, Object obj2, int i8) {
        int[] iArr = this.f20937a;
        int i9 = iArr[i8];
        if (m23626u(obj2, i9, i8)) {
            int iM23612N = m23612N(i8) & 1048575;
            Unsafe unsafe = f20936m;
            long j8 = iM23612N;
            Object object = unsafe.getObject(obj2, j8);
            if (object == null) {
                int i10 = iArr[i8];
                String string = obj2.toString();
                StringBuilder sb = new StringBuilder(String.valueOf(i10).length() + 38 + string.length());
                sb.append("Source subfield ");
                sb.append(i10);
                sb.append(" is present but null: ");
                sb.append(string);
                throw new IllegalStateException(sb.toString());
            }
            InterfaceC4618M5 interfaceC4618M5M23604F = m23604F(i8);
            if (!m23626u(obj, i9, i8)) {
                if (m23615j(object)) {
                    Object objMo23633a = interfaceC4618M5M23604F.mo23633a();
                    interfaceC4618M5M23604F.mo23635c(objMo23633a, object);
                    unsafe.putObject(obj, j8, objMo23633a);
                } else {
                    unsafe.putObject(obj, j8, object);
                }
                m23627v(obj, i9, i8);
                return;
            }
            Object object2 = unsafe.getObject(obj, j8);
            if (!m23615j(object2)) {
                Object objMo23633a2 = interfaceC4618M5M23604F.mo23633a();
                interfaceC4618M5M23604F.mo23635c(objMo23633a2, object2);
                unsafe.putObject(obj, j8, objMo23633a2);
                object2 = objMo23633a2;
            }
            interfaceC4618M5M23604F.mo23635c(object2, object);
        }
    }

    /* JADX INFO: renamed from: F */
    private final InterfaceC4618M5 m23604F(int i8) {
        Object[] objArr = this.f20938b;
        int i9 = i8 / 3;
        int i10 = i9 + i9;
        InterfaceC4618M5 interfaceC4618M5 = (InterfaceC4618M5) objArr[i10];
        if (interfaceC4618M5 != null) {
            return interfaceC4618M5;
        }
        InterfaceC4618M5 interfaceC4618M5M23728b = C4591J5.m23727a().m23728b((Class) objArr[i10 + 1]);
        objArr[i10] = interfaceC4618M5M23728b;
        return interfaceC4618M5M23728b;
    }

    /* JADX INFO: renamed from: G */
    private final Object m23605G(int i8) {
        int i9 = i8 / 3;
        return this.f20938b[i9 + i9];
    }

    /* JADX INFO: renamed from: H */
    private final InterfaceC4772e5 m23606H(int i8) {
        int i9 = i8 / 3;
        return (InterfaceC4772e5) this.f20938b[i9 + i9 + 1];
    }

    /* JADX INFO: renamed from: I */
    private final Object m23607I(Object obj, int i8) {
        InterfaceC4618M5 interfaceC4618M5M23604F = m23604F(i8);
        int iM23612N = m23612N(i8) & 1048575;
        if (!m23624s(obj, i8)) {
            return interfaceC4618M5M23604F.mo23633a();
        }
        Object object = f20936m.getObject(obj, iM23612N);
        if (m23615j(object)) {
            return object;
        }
        Object objMo23633a = interfaceC4618M5M23604F.mo23633a();
        if (object != null) {
            interfaceC4618M5M23604F.mo23635c(objMo23633a, object);
        }
        return objMo23633a;
    }

    /* JADX INFO: renamed from: J */
    private final void m23608J(Object obj, int i8, Object obj2) {
        f20936m.putObject(obj, m23612N(i8) & 1048575, obj2);
        m23625t(obj, i8);
    }

    /* JADX INFO: renamed from: K */
    private final Object m23609K(Object obj, int i8, int i9) {
        InterfaceC4618M5 interfaceC4618M5M23604F = m23604F(i9);
        if (!m23626u(obj, i8, i9)) {
            return interfaceC4618M5M23604F.mo23633a();
        }
        Object object = f20936m.getObject(obj, m23612N(i9) & 1048575);
        if (m23615j(object)) {
            return object;
        }
        Object objMo23633a = interfaceC4618M5M23604F.mo23633a();
        if (object != null) {
            interfaceC4618M5M23604F.mo23635c(objMo23633a, object);
        }
        return objMo23633a;
    }

    /* JADX INFO: renamed from: L */
    private final void m23610L(Object obj, int i8, int i9, Object obj2) {
        f20936m.putObject(obj, m23612N(i9) & 1048575, obj2);
        m23627v(obj, i8, i9);
    }

    /* JADX INFO: renamed from: M */
    private static boolean m23611M(Object obj, int i8, InterfaceC4618M5 interfaceC4618M5) {
        return interfaceC4618M5.mo23637e(AbstractC4773e6.m24522s(obj, i8 & 1048575));
    }

    /* JADX INFO: renamed from: N */
    private final int m23612N(int i8) {
        return this.f20937a[i8 + 1];
    }

    /* JADX INFO: renamed from: O */
    private final int m23613O(int i8) {
        return this.f20937a[i8 + 2];
    }

    /* JADX INFO: renamed from: P */
    private static int m23614P(int i8) {
        return (i8 >>> 20) & 255;
    }

    /* JADX INFO: renamed from: j */
    private static boolean m23615j(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC4745b5) {
            return ((AbstractC4745b5) obj).m24405j();
        }
        return true;
    }

    /* JADX INFO: renamed from: k */
    private static void m23616k(Object obj) {
        if (!m23615j(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    /* JADX INFO: renamed from: l */
    private static double m23617l(Object obj, long j8) {
        return ((Double) AbstractC4773e6.m24522s(obj, j8)).doubleValue();
    }

    /* JADX INFO: renamed from: m */
    private static float m23618m(Object obj, long j8) {
        return ((Float) AbstractC4773e6.m24522s(obj, j8)).floatValue();
    }

    /* JADX INFO: renamed from: n */
    private static int m23619n(Object obj, long j8) {
        return ((Integer) AbstractC4773e6.m24522s(obj, j8)).intValue();
    }

    /* JADX INFO: renamed from: o */
    private static long m23620o(Object obj, long j8) {
        return ((Long) AbstractC4773e6.m24522s(obj, j8)).longValue();
    }

    /* JADX INFO: renamed from: p */
    private static boolean m23621p(Object obj, long j8) {
        return ((Boolean) AbstractC4773e6.m24522s(obj, j8)).booleanValue();
    }

    /* JADX INFO: renamed from: q */
    private final boolean m23622q(Object obj, Object obj2, int i8) {
        return m23624s(obj, i8) == m23624s(obj2, i8);
    }

    /* JADX INFO: renamed from: r */
    private final boolean m23623r(Object obj, int i8, int i9, int i10, int i11) {
        if (i9 == 1048575) {
            return m23624s(obj, i8);
        }
        return (i10 & i11) != 0;
    }

    /* JADX INFO: renamed from: s */
    private final boolean m23624s(Object obj, int i8) {
        int iM23613O = m23613O(i8);
        long j8 = iM23613O & 1048575;
        if (j8 != 1048575) {
            return (AbstractC4773e6.m24512i(obj, j8) & (1 << (iM23613O >>> 20))) != 0;
        }
        int iM23612N = m23612N(i8);
        long j9 = iM23612N & 1048575;
        switch (m23614P(iM23612N)) {
            case 0:
                return Double.doubleToRawLongBits(AbstractC4773e6.m24520q(obj, j9)) != 0;
            case 1:
                return Float.floatToRawIntBits(AbstractC4773e6.m24518o(obj, j9)) != 0;
            case 2:
                return AbstractC4773e6.m24514k(obj, j9) != 0;
            case 3:
                return AbstractC4773e6.m24514k(obj, j9) != 0;
            case 4:
                return AbstractC4773e6.m24512i(obj, j9) != 0;
            case 5:
                return AbstractC4773e6.m24514k(obj, j9) != 0;
            case 6:
                return AbstractC4773e6.m24512i(obj, j9) != 0;
            case 7:
                return AbstractC4773e6.m24516m(obj, j9);
            case 8:
                Object objM24522s = AbstractC4773e6.m24522s(obj, j9);
                if (objM24522s instanceof String) {
                    return !((String) objM24522s).isEmpty();
                }
                if (objM24522s instanceof AbstractC4563G4) {
                    return !AbstractC4563G4.f20962o.equals(objM24522s);
                }
                throw new IllegalArgumentException();
            case DateTimeConstants.SEPTEMBER /* 9 */:
                return AbstractC4773e6.m24522s(obj, j9) != null;
            case DateTimeConstants.OCTOBER /* 10 */:
                return !AbstractC4563G4.f20962o.equals(AbstractC4773e6.m24522s(obj, j9));
            case DateTimeConstants.NOVEMBER /* 11 */:
                return AbstractC4773e6.m24512i(obj, j9) != 0;
            case DateTimeConstants.DECEMBER /* 12 */:
                return AbstractC4773e6.m24512i(obj, j9) != 0;
            case 13:
                return AbstractC4773e6.m24512i(obj, j9) != 0;
            case 14:
                return AbstractC4773e6.m24514k(obj, j9) != 0;
            case 15:
                return AbstractC4773e6.m24512i(obj, j9) != 0;
            case 16:
                return AbstractC4773e6.m24514k(obj, j9) != 0;
            case 17:
                return AbstractC4773e6.m24522s(obj, j9) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: renamed from: t */
    private final void m23625t(Object obj, int i8) {
        int iM23613O = m23613O(i8);
        long j8 = 1048575 & iM23613O;
        if (j8 == 1048575) {
            return;
        }
        AbstractC4773e6.m24513j(obj, j8, (1 << (iM23613O >>> 20)) | AbstractC4773e6.m24512i(obj, j8));
    }

    /* JADX INFO: renamed from: u */
    private final boolean m23626u(Object obj, int i8, int i9) {
        return AbstractC4773e6.m24512i(obj, (long) (m23613O(i9) & 1048575)) == i8;
    }

    /* JADX INFO: renamed from: v */
    private final void m23627v(Object obj, int i8, int i9) {
        AbstractC4773e6.m24513j(obj, m23613O(i9) & 1048575, i8);
    }

    /* JADX INFO: renamed from: w */
    private final int m23628w(int i8, int i9) {
        int[] iArr = this.f20937a;
        int length = (iArr.length / 3) - 1;
        while (i9 <= length) {
            int i10 = (length + i9) >>> 1;
            int i11 = i10 * 3;
            int i12 = iArr[i11];
            if (i8 == i12) {
                return i11;
            }
            if (i8 < i12) {
                length = i10 - 1;
            } else {
                i9 = i10 + 1;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: x */
    private static final int m23629x(byte[] bArr, int i8, int i9, EnumC4809i6 enumC4809i6, Class cls, C4924v4 c4924v4) {
        EnumC4809i6 enumC4809i7 = EnumC4809i6.f21390p;
        switch (enumC4809i6.ordinal()) {
            case 0:
                int i10 = i8 + 8;
                c4924v4.f21675c = Double.valueOf(Double.longBitsToDouble(AbstractC4933w4.m25052e(bArr, i8)));
                return i10;
            case 1:
                int i11 = i8 + 4;
                c4924v4.f21675c = Float.valueOf(Float.intBitsToFloat(AbstractC4933w4.m25051d(bArr, i8)));
                return i11;
            case 2:
            case 3:
                int iM25050c = AbstractC4933w4.m25050c(bArr, i8, c4924v4);
                c4924v4.f21675c = Long.valueOf(c4924v4.f21674b);
                return iM25050c;
            case 4:
            case DateTimeConstants.DECEMBER /* 12 */:
            case 13:
                int iM25048a = AbstractC4933w4.m25048a(bArr, i8, c4924v4);
                c4924v4.f21675c = Integer.valueOf(c4924v4.f21673a);
                return iM25048a;
            case 5:
            case 15:
                int i12 = i8 + 8;
                c4924v4.f21675c = Long.valueOf(AbstractC4933w4.m25052e(bArr, i8));
                return i12;
            case 6:
            case 14:
                int i13 = i8 + 4;
                c4924v4.f21675c = Integer.valueOf(AbstractC4933w4.m25051d(bArr, i8));
                return i13;
            case 7:
                int iM25050c2 = AbstractC4933w4.m25050c(bArr, i8, c4924v4);
                c4924v4.f21675c = Boolean.valueOf(c4924v4.f21674b != 0);
                return iM25050c2;
            case 8:
                return AbstractC4933w4.m25053f(bArr, i8, c4924v4);
            case DateTimeConstants.SEPTEMBER /* 9 */:
            default:
                throw new RuntimeException("unsupported field type.");
            case DateTimeConstants.OCTOBER /* 10 */:
                return AbstractC4933w4.m25055h(C4591J5.m23727a().m23728b(cls), bArr, i8, i9, c4924v4);
            case DateTimeConstants.NOVEMBER /* 11 */:
                return AbstractC4933w4.m25054g(bArr, i8, c4924v4);
            case 16:
                int iM25048a2 = AbstractC4933w4.m25048a(bArr, i8, c4924v4);
                c4924v4.f21675c = Integer.valueOf(AbstractC4581I4.m23690a(c4924v4.f21673a));
                return iM25048a2;
            case 17:
                int iM25050c3 = AbstractC4933w4.m25050c(bArr, i8, c4924v4);
                c4924v4.f21675c = Long.valueOf(AbstractC4581I4.m23691b(c4924v4.f21674b));
                return iM25050c3;
        }
    }

    /* JADX INFO: renamed from: y */
    private static final void m23630y(int i8, Object obj, InterfaceC4827k6 interfaceC4827k6) {
        if (obj instanceof String) {
            interfaceC4827k6.mo23840u(i8, (String) obj);
        } else {
            interfaceC4827k6.mo23820a(i8, (AbstractC4563G4) obj);
        }
    }

    /* JADX INFO: renamed from: z */
    static C4720Y5 m23631z(Object obj) {
        AbstractC4745b5 abstractC4745b5 = (AbstractC4745b5) obj;
        C4720Y5 c4720y5 = abstractC4745b5.zzc;
        if (c4720y5 != C4720Y5.m24181a()) {
            return c4720y5;
        }
        C4720Y5 c4720y5M24182b = C4720Y5.m24182b();
        abstractC4745b5.zzc = c4720y5M24182b;
        return c4720y5M24182b;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 39661. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: A */
    final int m23632A(java.lang.Object r36, byte[] r37, int r38, int r39, int r40, com.google.android.gms.internal.measurement.C4924v4 r41) {
        /*
            Method dump skipped, instruction units count: 3966
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C4546E5.m23632A(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.measurement.v4):int");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4618M5
    /* JADX INFO: renamed from: a */
    public final Object mo23633a() {
        return ((AbstractC4745b5) this.f20941e).m24407l();
    }

    /* JADX WARN: Code duplicated, block: B:143:0x038e  */
    /* JADX WARN: Code duplicated, block: B:84:0x01df  */
    @Override // com.google.android.gms.internal.measurement.InterfaceC4618M5
    /* JADX INFO: renamed from: b */
    public final int mo23634b(Object obj) {
        int i8;
        int iM23771E;
        int iM23771E2;
        int iM23772a;
        int iM23771E3;
        int iM23771E4;
        int iM23771E5;
        int iMo23557e;
        int iM23771E6;
        int iM23886E;
        int iM23906t;
        int size;
        int iM23907u;
        int iM23771E7;
        int iM23771E8;
        int iM23771E9;
        int iM23772a2;
        int iM23884C;
        int iM23771E10;
        int iM23771E11;
        int iM23776g;
        int iM23771E12;
        int iM23771E13;
        int iM23771E14;
        int iMo23557e2;
        int iM23771E15;
        C4546E5 c4546e5 = this;
        Unsafe unsafe = f20936m;
        int i9 = 0;
        int i10 = 0;
        int iM23771E16 = 0;
        int i11 = 1048575;
        while (true) {
            int[] iArr = c4546e5.f20937a;
            if (i9 >= iArr.length) {
                int iM24189h = iM23771E16 + ((AbstractC4745b5) obj).zzc.m24189h();
                if (!c4546e5.f20942f) {
                    return iM24189h;
                }
                AbstractC3307b.m14783a(obj);
                throw null;
            }
            int iM23612N = c4546e5.m23612N(i9);
            int iM23614P = m23614P(iM23612N);
            int i12 = iArr[i9];
            int i13 = iArr[i9 + 2];
            int i14 = i13 & 1048575;
            if (iM23614P <= 17) {
                if (i14 != i11) {
                    i10 = i14 == 1048575 ? 0 : unsafe.getInt(obj, i14);
                    i11 = i14;
                }
                i8 = 1 << (i13 >>> 20);
            } else {
                i8 = 0;
            }
            int i15 = iM23612N & 1048575;
            if (iM23614P >= EnumC4695V4.f21216X.m24045a()) {
                EnumC4695V4.f21229k0.m24045a();
            }
            long j8 = i15;
            switch (iM23614P) {
                case 0:
                    if (c4546e5.m23623r(obj, i9, i11, i10, i8)) {
                        iM23771E16 += AbstractC4608L4.m23771E(i12 << 3) + 8;
                    }
                    break;
                case 1:
                    if (c4546e5.m23623r(obj, i9, i11, i10, i8)) {
                        iM23771E = AbstractC4608L4.m23771E(i12 << 3);
                        iM23771E4 = iM23771E + 4;
                        iM23771E16 += iM23771E4;
                    }
                    c4546e5 = this;
                    break;
                case 2:
                    if (c4546e5.m23623r(obj, i9, i11, i10, i8)) {
                        long j9 = unsafe.getLong(obj, j8);
                        iM23771E2 = AbstractC4608L4.m23771E(i12 << 3);
                        iM23772a = AbstractC4608L4.m23772a(j9);
                        iM23771E4 = iM23771E2 + iM23772a;
                        iM23771E16 += iM23771E4;
                    }
                    c4546e5 = this;
                    break;
                case 3:
                    if (c4546e5.m23623r(obj, i9, i11, i10, i8)) {
                        long j10 = unsafe.getLong(obj, j8);
                        iM23771E2 = AbstractC4608L4.m23771E(i12 << 3);
                        iM23772a = AbstractC4608L4.m23772a(j10);
                        iM23771E4 = iM23771E2 + iM23772a;
                        iM23771E16 += iM23771E4;
                    }
                    c4546e5 = this;
                    break;
                case 4:
                    if (c4546e5.m23623r(obj, i9, i11, i10, i8)) {
                        long j11 = unsafe.getInt(obj, j8);
                        iM23771E2 = AbstractC4608L4.m23771E(i12 << 3);
                        iM23772a = AbstractC4608L4.m23772a(j11);
                        iM23771E4 = iM23771E2 + iM23772a;
                        iM23771E16 += iM23771E4;
                    }
                    c4546e5 = this;
                    break;
                case 5:
                    if (c4546e5.m23623r(obj, i9, i11, i10, i8)) {
                        iM23771E3 = AbstractC4608L4.m23771E(i12 << 3);
                        iM23771E4 = iM23771E3 + 8;
                        iM23771E16 += iM23771E4;
                    }
                    c4546e5 = this;
                    break;
                case 6:
                    if (c4546e5.m23623r(obj, i9, i11, i10, i8)) {
                        iM23771E = AbstractC4608L4.m23771E(i12 << 3);
                        iM23771E4 = iM23771E + 4;
                        iM23771E16 += iM23771E4;
                    }
                    c4546e5 = this;
                    break;
                case 7:
                    if (c4546e5.m23623r(obj, i9, i11, i10, i8)) {
                        iM23771E4 = AbstractC4608L4.m23771E(i12 << 3) + 1;
                        iM23771E16 += iM23771E4;
                    }
                    c4546e5 = this;
                    break;
                case 8:
                    if (c4546e5.m23623r(obj, i9, i11, i10, i8)) {
                        int i16 = i12 << 3;
                        Object object = unsafe.getObject(obj, j8);
                        if (object instanceof AbstractC4563G4) {
                            iM23771E5 = AbstractC4608L4.m23771E(i16);
                            iMo23557e = ((AbstractC4563G4) object).mo23557e();
                            iM23771E6 = AbstractC4608L4.m23771E(iMo23557e);
                            iM23771E4 = iM23771E5 + iM23771E6 + iMo23557e;
                            iM23771E16 += iM23771E4;
                        } else {
                            iM23771E2 = AbstractC4608L4.m23771E(i16);
                            iM23772a = AbstractC4608L4.m23773b((String) object);
                            iM23771E4 = iM23771E2 + iM23772a;
                            iM23771E16 += iM23771E4;
                        }
                    }
                    c4546e5 = this;
                    break;
                case DateTimeConstants.SEPTEMBER /* 9 */:
                    if (c4546e5.m23623r(obj, i9, i11, i10, i8)) {
                        iM23886E = AbstractC4636O5.m23886E(i12, unsafe.getObject(obj, j8), c4546e5.m23604F(i9));
                        iM23771E16 += iM23886E;
                    }
                    break;
                case DateTimeConstants.OCTOBER /* 10 */:
                    if (c4546e5.m23623r(obj, i9, i11, i10, i8)) {
                        AbstractC4563G4 abstractC4563G4 = (AbstractC4563G4) unsafe.getObject(obj, j8);
                        iM23771E5 = AbstractC4608L4.m23771E(i12 << 3);
                        iMo23557e = abstractC4563G4.mo23557e();
                        iM23771E6 = AbstractC4608L4.m23771E(iMo23557e);
                        iM23771E4 = iM23771E5 + iM23771E6 + iMo23557e;
                        iM23771E16 += iM23771E4;
                    }
                    c4546e5 = this;
                    break;
                case DateTimeConstants.NOVEMBER /* 11 */:
                    if (c4546e5.m23623r(obj, i9, i11, i10, i8)) {
                        int i17 = unsafe.getInt(obj, j8);
                        iM23771E2 = AbstractC4608L4.m23771E(i12 << 3);
                        iM23772a = AbstractC4608L4.m23771E(i17);
                        iM23771E4 = iM23771E2 + iM23772a;
                        iM23771E16 += iM23771E4;
                    }
                    c4546e5 = this;
                    break;
                case DateTimeConstants.DECEMBER /* 12 */:
                    if (c4546e5.m23623r(obj, i9, i11, i10, i8)) {
                        long j12 = unsafe.getInt(obj, j8);
                        iM23771E2 = AbstractC4608L4.m23771E(i12 << 3);
                        iM23772a = AbstractC4608L4.m23772a(j12);
                        iM23771E4 = iM23771E2 + iM23772a;
                        iM23771E16 += iM23771E4;
                    }
                    c4546e5 = this;
                    break;
                case 13:
                    if (c4546e5.m23623r(obj, i9, i11, i10, i8)) {
                        iM23771E = AbstractC4608L4.m23771E(i12 << 3);
                        iM23771E4 = iM23771E + 4;
                        iM23771E16 += iM23771E4;
                    }
                    c4546e5 = this;
                    break;
                case 14:
                    if (c4546e5.m23623r(obj, i9, i11, i10, i8)) {
                        iM23771E3 = AbstractC4608L4.m23771E(i12 << 3);
                        iM23771E4 = iM23771E3 + 8;
                        iM23771E16 += iM23771E4;
                    }
                    c4546e5 = this;
                    break;
                case 15:
                    if (c4546e5.m23623r(obj, i9, i11, i10, i8)) {
                        int i18 = unsafe.getInt(obj, j8);
                        iM23771E2 = AbstractC4608L4.m23771E(i12 << 3);
                        iM23772a = AbstractC4608L4.m23771E((i18 >> 31) ^ (i18 + i18));
                        iM23771E4 = iM23771E2 + iM23772a;
                        iM23771E16 += iM23771E4;
                    }
                    c4546e5 = this;
                    break;
                case 16:
                    if (c4546e5.m23623r(obj, i9, i11, i10, i8)) {
                        long j13 = unsafe.getLong(obj, j8);
                        iM23771E2 = AbstractC4608L4.m23771E(i12 << 3);
                        iM23772a = AbstractC4608L4.m23772a((j13 >> 63) ^ (j13 + j13));
                        iM23771E4 = iM23771E2 + iM23772a;
                        iM23771E16 += iM23771E4;
                    }
                    c4546e5 = this;
                    break;
                case 17:
                    if (c4546e5.m23623r(obj, i9, i11, i10, i8)) {
                        iM23886E = AbstractC4608L4.m23776g(i12, (InterfaceC4519B5) unsafe.getObject(obj, j8), c4546e5.m23604F(i9));
                        iM23771E16 += iM23886E;
                    }
                    break;
                case 18:
                    iM23886E = AbstractC4636O5.m23885D(i12, (List) unsafe.getObject(obj, j8), false);
                    iM23771E16 += iM23886E;
                    break;
                case 19:
                    iM23886E = AbstractC4636O5.m23883B(i12, (List) unsafe.getObject(obj, j8), false);
                    iM23771E16 += iM23886E;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj, j8);
                    int i19 = AbstractC4636O5.f21120b;
                    if (list.size() == 0) {
                        iM23906t = 0;
                    } else {
                        iM23906t = AbstractC4636O5.m23906t(list) + (list.size() * AbstractC4608L4.m23771E(i12 << 3));
                    }
                    iM23771E16 += iM23906t;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, j8);
                    int i20 = AbstractC4636O5.f21120b;
                    size = list2.size();
                    if (size == 0) {
                        iM23886E = 0;
                    } else {
                        iM23907u = AbstractC4636O5.m23907u(list2);
                        iM23771E7 = AbstractC4608L4.m23771E(i12 << 3);
                        iM23772a2 = size * iM23771E7;
                        iM23886E = iM23907u + iM23772a2;
                    }
                    iM23771E16 += iM23886E;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, j8);
                    int i21 = AbstractC4636O5.f21120b;
                    size = list3.size();
                    if (size == 0) {
                        iM23886E = 0;
                    } else {
                        iM23907u = AbstractC4636O5.m23910x(list3);
                        iM23771E7 = AbstractC4608L4.m23771E(i12 << 3);
                        iM23772a2 = size * iM23771E7;
                        iM23886E = iM23907u + iM23772a2;
                    }
                    iM23771E16 += iM23886E;
                    break;
                case 23:
                    iM23886E = AbstractC4636O5.m23885D(i12, (List) unsafe.getObject(obj, j8), false);
                    iM23771E16 += iM23886E;
                    break;
                case DateTimeConstants.HOURS_PER_DAY /* 24 */:
                    iM23886E = AbstractC4636O5.m23883B(i12, (List) unsafe.getObject(obj, j8), false);
                    iM23771E16 += iM23886E;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj, j8);
                    int i22 = AbstractC4636O5.f21120b;
                    int size2 = list4.size();
                    if (size2 == 0) {
                        iM23886E = 0;
                    } else {
                        iM23886E = size2 * (AbstractC4608L4.m23771E(i12 << 3) + 1);
                    }
                    iM23771E16 += iM23886E;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(obj, j8);
                    int i23 = AbstractC4636O5.f21120b;
                    int size3 = list5.size();
                    if (size3 == 0) {
                        iM23906t = 0;
                    } else {
                        iM23906t = AbstractC4608L4.m23771E(i12 << 3) * size3;
                        for (int i24 = 0; i24 < size3; i24++) {
                            Object obj2 = list5.get(i24);
                            if (obj2 instanceof AbstractC4563G4) {
                                int iMo23557e3 = ((AbstractC4563G4) obj2).mo23557e();
                                iM23906t += AbstractC4608L4.m23771E(iMo23557e3) + iMo23557e3;
                            } else {
                                iM23906t += AbstractC4608L4.m23773b((String) obj2);
                            }
                        }
                    }
                    iM23771E16 += iM23906t;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(obj, j8);
                    InterfaceC4618M5 interfaceC4618M5M23604F = c4546e5.m23604F(i9);
                    int i25 = AbstractC4636O5.f21120b;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        iM23771E8 = 0;
                    } else {
                        iM23771E8 = AbstractC4608L4.m23771E(i12 << 3) * size4;
                        for (int i26 = 0; i26 < size4; i26++) {
                            iM23771E8 += AbstractC4608L4.m23775d((InterfaceC4519B5) list6.get(i26), interfaceC4618M5M23604F);
                        }
                    }
                    iM23771E16 += iM23771E8;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(obj, j8);
                    int i27 = AbstractC4636O5.f21120b;
                    int size5 = list7.size();
                    if (size5 == 0) {
                        iM23771E9 = 0;
                    } else {
                        iM23771E9 = size5 * AbstractC4608L4.m23771E(i12 << 3);
                        for (int i28 = 0; i28 < list7.size(); i28++) {
                            int iMo23557e4 = ((AbstractC4563G4) list7.get(i28)).mo23557e();
                            iM23771E9 += AbstractC4608L4.m23771E(iMo23557e4) + iMo23557e4;
                        }
                    }
                    iM23771E16 += iM23771E9;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(obj, j8);
                    int i29 = AbstractC4636O5.f21120b;
                    size = list8.size();
                    if (size == 0) {
                        iM23886E = 0;
                    } else {
                        iM23907u = AbstractC4636O5.m23911y(list8);
                        iM23771E7 = AbstractC4608L4.m23771E(i12 << 3);
                        iM23772a2 = size * iM23771E7;
                        iM23886E = iM23907u + iM23772a2;
                    }
                    iM23771E16 += iM23886E;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(obj, j8);
                    int i30 = AbstractC4636O5.f21120b;
                    size = list9.size();
                    if (size == 0) {
                        iM23886E = 0;
                    } else {
                        iM23907u = AbstractC4636O5.m23909w(list9);
                        iM23771E7 = AbstractC4608L4.m23771E(i12 << 3);
                        iM23772a2 = size * iM23771E7;
                        iM23886E = iM23907u + iM23772a2;
                    }
                    iM23771E16 += iM23886E;
                    break;
                case 31:
                    iM23886E = AbstractC4636O5.m23883B(i12, (List) unsafe.getObject(obj, j8), false);
                    iM23771E16 += iM23886E;
                    break;
                case 32:
                    iM23886E = AbstractC4636O5.m23885D(i12, (List) unsafe.getObject(obj, j8), false);
                    iM23771E16 += iM23886E;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(obj, j8);
                    int i31 = AbstractC4636O5.f21120b;
                    size = list10.size();
                    if (size == 0) {
                        iM23886E = 0;
                    } else {
                        iM23907u = AbstractC4636O5.m23912z(list10);
                        iM23771E7 = AbstractC4608L4.m23771E(i12 << 3);
                        iM23772a2 = size * iM23771E7;
                        iM23886E = iM23907u + iM23772a2;
                    }
                    iM23771E16 += iM23886E;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(obj, j8);
                    int i32 = AbstractC4636O5.f21120b;
                    size = list11.size();
                    if (size == 0) {
                        iM23886E = 0;
                    } else {
                        iM23907u = AbstractC4636O5.m23908v(list11);
                        iM23771E7 = AbstractC4608L4.m23771E(i12 << 3);
                        iM23772a2 = size * iM23771E7;
                        iM23886E = iM23907u + iM23772a2;
                    }
                    iM23771E16 += iM23886E;
                    break;
                case 35:
                    iM23884C = AbstractC4636O5.m23884C((List) unsafe.getObject(obj, j8));
                    if (iM23884C > 0) {
                        iM23771E10 = AbstractC4608L4.m23771E(i12 << 3);
                        iM23771E11 = AbstractC4608L4.m23771E(iM23884C);
                        iM23771E9 = iM23771E10 + iM23771E11 + iM23884C;
                        iM23771E16 += iM23771E9;
                    }
                    break;
                case 36:
                    iM23884C = AbstractC4636O5.m23882A((List) unsafe.getObject(obj, j8));
                    if (iM23884C > 0) {
                        iM23771E10 = AbstractC4608L4.m23771E(i12 << 3);
                        iM23771E11 = AbstractC4608L4.m23771E(iM23884C);
                        iM23771E9 = iM23771E10 + iM23771E11 + iM23884C;
                        iM23771E16 += iM23771E9;
                    }
                    break;
                case 37:
                    iM23884C = AbstractC4636O5.m23906t((List) unsafe.getObject(obj, j8));
                    if (iM23884C > 0) {
                        iM23771E10 = AbstractC4608L4.m23771E(i12 << 3);
                        iM23771E11 = AbstractC4608L4.m23771E(iM23884C);
                        iM23771E9 = iM23771E10 + iM23771E11 + iM23884C;
                        iM23771E16 += iM23771E9;
                    }
                    break;
                case 38:
                    iM23884C = AbstractC4636O5.m23907u((List) unsafe.getObject(obj, j8));
                    if (iM23884C > 0) {
                        iM23771E10 = AbstractC4608L4.m23771E(i12 << 3);
                        iM23771E11 = AbstractC4608L4.m23771E(iM23884C);
                        iM23771E9 = iM23771E10 + iM23771E11 + iM23884C;
                        iM23771E16 += iM23771E9;
                    }
                    break;
                case 39:
                    iM23884C = AbstractC4636O5.m23910x((List) unsafe.getObject(obj, j8));
                    if (iM23884C > 0) {
                        iM23771E10 = AbstractC4608L4.m23771E(i12 << 3);
                        iM23771E11 = AbstractC4608L4.m23771E(iM23884C);
                        iM23771E9 = iM23771E10 + iM23771E11 + iM23884C;
                        iM23771E16 += iM23771E9;
                    }
                    break;
                case 40:
                    iM23884C = AbstractC4636O5.m23884C((List) unsafe.getObject(obj, j8));
                    if (iM23884C > 0) {
                        iM23771E10 = AbstractC4608L4.m23771E(i12 << 3);
                        iM23771E11 = AbstractC4608L4.m23771E(iM23884C);
                        iM23771E9 = iM23771E10 + iM23771E11 + iM23884C;
                        iM23771E16 += iM23771E9;
                    }
                    break;
                case 41:
                    iM23884C = AbstractC4636O5.m23882A((List) unsafe.getObject(obj, j8));
                    if (iM23884C > 0) {
                        iM23771E10 = AbstractC4608L4.m23771E(i12 << 3);
                        iM23771E11 = AbstractC4608L4.m23771E(iM23884C);
                        iM23771E9 = iM23771E10 + iM23771E11 + iM23884C;
                        iM23771E16 += iM23771E9;
                    }
                    break;
                case 42:
                    List list12 = (List) unsafe.getObject(obj, j8);
                    int i33 = AbstractC4636O5.f21120b;
                    iM23884C = list12.size();
                    if (iM23884C > 0) {
                        iM23771E10 = AbstractC4608L4.m23771E(i12 << 3);
                        iM23771E11 = AbstractC4608L4.m23771E(iM23884C);
                        iM23771E9 = iM23771E10 + iM23771E11 + iM23884C;
                        iM23771E16 += iM23771E9;
                    }
                    break;
                case 43:
                    iM23884C = AbstractC4636O5.m23911y((List) unsafe.getObject(obj, j8));
                    if (iM23884C > 0) {
                        iM23771E10 = AbstractC4608L4.m23771E(i12 << 3);
                        iM23771E11 = AbstractC4608L4.m23771E(iM23884C);
                        iM23771E9 = iM23771E10 + iM23771E11 + iM23884C;
                        iM23771E16 += iM23771E9;
                    }
                    break;
                case 44:
                    iM23884C = AbstractC4636O5.m23909w((List) unsafe.getObject(obj, j8));
                    if (iM23884C > 0) {
                        iM23771E10 = AbstractC4608L4.m23771E(i12 << 3);
                        iM23771E11 = AbstractC4608L4.m23771E(iM23884C);
                        iM23771E9 = iM23771E10 + iM23771E11 + iM23884C;
                        iM23771E16 += iM23771E9;
                    }
                    break;
                case 45:
                    iM23884C = AbstractC4636O5.m23882A((List) unsafe.getObject(obj, j8));
                    if (iM23884C > 0) {
                        iM23771E10 = AbstractC4608L4.m23771E(i12 << 3);
                        iM23771E11 = AbstractC4608L4.m23771E(iM23884C);
                        iM23771E9 = iM23771E10 + iM23771E11 + iM23884C;
                        iM23771E16 += iM23771E9;
                    }
                    break;
                case 46:
                    iM23884C = AbstractC4636O5.m23884C((List) unsafe.getObject(obj, j8));
                    if (iM23884C > 0) {
                        iM23771E10 = AbstractC4608L4.m23771E(i12 << 3);
                        iM23771E11 = AbstractC4608L4.m23771E(iM23884C);
                        iM23771E9 = iM23771E10 + iM23771E11 + iM23884C;
                        iM23771E16 += iM23771E9;
                    }
                    break;
                case 47:
                    iM23884C = AbstractC4636O5.m23912z((List) unsafe.getObject(obj, j8));
                    if (iM23884C > 0) {
                        iM23771E10 = AbstractC4608L4.m23771E(i12 << 3);
                        iM23771E11 = AbstractC4608L4.m23771E(iM23884C);
                        iM23771E9 = iM23771E10 + iM23771E11 + iM23884C;
                        iM23771E16 += iM23771E9;
                    }
                    break;
                case 48:
                    iM23884C = AbstractC4636O5.m23908v((List) unsafe.getObject(obj, j8));
                    if (iM23884C > 0) {
                        iM23771E10 = AbstractC4608L4.m23771E(i12 << 3);
                        iM23771E11 = AbstractC4608L4.m23771E(iM23884C);
                        iM23771E9 = iM23771E10 + iM23771E11 + iM23884C;
                        iM23771E16 += iM23771E9;
                    }
                    break;
                case 49:
                    List list13 = (List) unsafe.getObject(obj, j8);
                    InterfaceC4618M5 interfaceC4618M5M23604F2 = c4546e5.m23604F(i9);
                    int i34 = AbstractC4636O5.f21120b;
                    int size6 = list13.size();
                    if (size6 == 0) {
                        iM23776g = 0;
                    } else {
                        iM23776g = 0;
                        for (int i35 = 0; i35 < size6; i35++) {
                            iM23776g += AbstractC4608L4.m23776g(i12, (InterfaceC4519B5) list13.get(i35), interfaceC4618M5M23604F2);
                        }
                    }
                    iM23771E16 += iM23776g;
                    break;
                case 50:
                    C4925v5 c4925v5 = (C4925v5) unsafe.getObject(obj, j8);
                    C4916u5 c4916u5 = (C4916u5) c4546e5.m23605G(i9);
                    if (c4925v5.isEmpty()) {
                        iM23906t = 0;
                    } else {
                        iM23906t = 0;
                        for (Map.Entry entry : c4925v5.entrySet()) {
                            iM23906t += c4916u5.m24980d(i12, entry.getKey(), entry.getValue());
                        }
                    }
                    iM23771E16 += iM23906t;
                    break;
                case 51:
                    if (c4546e5.m23626u(obj, i12, i9)) {
                        iM23771E12 = AbstractC4608L4.m23771E(i12 << 3);
                        iM23886E = iM23771E12 + 8;
                        iM23771E16 += iM23886E;
                    }
                    break;
                case 52:
                    if (c4546e5.m23626u(obj, i12, i9)) {
                        iM23771E13 = AbstractC4608L4.m23771E(i12 << 3);
                        iM23886E = iM23771E13 + 4;
                        iM23771E16 += iM23886E;
                    }
                    break;
                case 53:
                    if (c4546e5.m23626u(obj, i12, i9)) {
                        long jM23620o = m23620o(obj, j8);
                        iM23907u = AbstractC4608L4.m23771E(i12 << 3);
                        iM23772a2 = AbstractC4608L4.m23772a(jM23620o);
                        iM23886E = iM23907u + iM23772a2;
                        iM23771E16 += iM23886E;
                    }
                    break;
                case 54:
                    if (c4546e5.m23626u(obj, i12, i9)) {
                        long jM23620o2 = m23620o(obj, j8);
                        iM23907u = AbstractC4608L4.m23771E(i12 << 3);
                        iM23772a2 = AbstractC4608L4.m23772a(jM23620o2);
                        iM23886E = iM23907u + iM23772a2;
                        iM23771E16 += iM23886E;
                    }
                    break;
                case 55:
                    if (c4546e5.m23626u(obj, i12, i9)) {
                        long jM23619n = m23619n(obj, j8);
                        iM23907u = AbstractC4608L4.m23771E(i12 << 3);
                        iM23772a2 = AbstractC4608L4.m23772a(jM23619n);
                        iM23886E = iM23907u + iM23772a2;
                        iM23771E16 += iM23886E;
                    }
                    break;
                case 56:
                    if (c4546e5.m23626u(obj, i12, i9)) {
                        iM23771E12 = AbstractC4608L4.m23771E(i12 << 3);
                        iM23886E = iM23771E12 + 8;
                        iM23771E16 += iM23886E;
                    }
                    break;
                case 57:
                    if (c4546e5.m23626u(obj, i12, i9)) {
                        iM23771E13 = AbstractC4608L4.m23771E(i12 << 3);
                        iM23886E = iM23771E13 + 4;
                        iM23771E16 += iM23886E;
                    }
                    break;
                case 58:
                    if (c4546e5.m23626u(obj, i12, i9)) {
                        iM23886E = AbstractC4608L4.m23771E(i12 << 3) + 1;
                        iM23771E16 += iM23886E;
                    }
                    break;
                case 59:
                    if (c4546e5.m23626u(obj, i12, i9)) {
                        int i36 = i12 << 3;
                        Object object2 = unsafe.getObject(obj, j8);
                        if (object2 instanceof AbstractC4563G4) {
                            iM23771E14 = AbstractC4608L4.m23771E(i36);
                            iMo23557e2 = ((AbstractC4563G4) object2).mo23557e();
                            iM23771E15 = AbstractC4608L4.m23771E(iMo23557e2);
                            iM23886E = iM23771E14 + iM23771E15 + iMo23557e2;
                            iM23771E16 += iM23886E;
                        } else {
                            iM23907u = AbstractC4608L4.m23771E(i36);
                            iM23772a2 = AbstractC4608L4.m23773b((String) object2);
                            iM23886E = iM23907u + iM23772a2;
                            iM23771E16 += iM23886E;
                        }
                    }
                    break;
                case 60:
                    if (c4546e5.m23626u(obj, i12, i9)) {
                        iM23886E = AbstractC4636O5.m23886E(i12, unsafe.getObject(obj, j8), c4546e5.m23604F(i9));
                        iM23771E16 += iM23886E;
                    }
                    break;
                case 61:
                    if (c4546e5.m23626u(obj, i12, i9)) {
                        AbstractC4563G4 abstractC4563G5 = (AbstractC4563G4) unsafe.getObject(obj, j8);
                        iM23771E14 = AbstractC4608L4.m23771E(i12 << 3);
                        iMo23557e2 = abstractC4563G5.mo23557e();
                        iM23771E15 = AbstractC4608L4.m23771E(iMo23557e2);
                        iM23886E = iM23771E14 + iM23771E15 + iMo23557e2;
                        iM23771E16 += iM23886E;
                    }
                    break;
                case 62:
                    if (c4546e5.m23626u(obj, i12, i9)) {
                        int iM23619n = m23619n(obj, j8);
                        iM23907u = AbstractC4608L4.m23771E(i12 << 3);
                        iM23772a2 = AbstractC4608L4.m23771E(iM23619n);
                        iM23886E = iM23907u + iM23772a2;
                        iM23771E16 += iM23886E;
                    }
                    break;
                case 63:
                    if (c4546e5.m23626u(obj, i12, i9)) {
                        long jM23619n2 = m23619n(obj, j8);
                        iM23907u = AbstractC4608L4.m23771E(i12 << 3);
                        iM23772a2 = AbstractC4608L4.m23772a(jM23619n2);
                        iM23886E = iM23907u + iM23772a2;
                        iM23771E16 += iM23886E;
                    }
                    break;
                case 64:
                    if (c4546e5.m23626u(obj, i12, i9)) {
                        iM23771E13 = AbstractC4608L4.m23771E(i12 << 3);
                        iM23886E = iM23771E13 + 4;
                        iM23771E16 += iM23886E;
                    }
                    break;
                case 65:
                    if (c4546e5.m23626u(obj, i12, i9)) {
                        iM23771E12 = AbstractC4608L4.m23771E(i12 << 3);
                        iM23886E = iM23771E12 + 8;
                        iM23771E16 += iM23886E;
                    }
                    break;
                case 66:
                    if (c4546e5.m23626u(obj, i12, i9)) {
                        int iM23619n2 = m23619n(obj, j8);
                        iM23907u = AbstractC4608L4.m23771E(i12 << 3);
                        iM23772a2 = AbstractC4608L4.m23771E((iM23619n2 >> 31) ^ (iM23619n2 + iM23619n2));
                        iM23886E = iM23907u + iM23772a2;
                        iM23771E16 += iM23886E;
                    }
                    break;
                case 67:
                    if (c4546e5.m23626u(obj, i12, i9)) {
                        long jM23620o3 = m23620o(obj, j8);
                        iM23907u = AbstractC4608L4.m23771E(i12 << 3);
                        iM23772a2 = AbstractC4608L4.m23772a((jM23620o3 >> 63) ^ (jM23620o3 + jM23620o3));
                        iM23886E = iM23907u + iM23772a2;
                        iM23771E16 += iM23886E;
                    }
                    break;
                case 68:
                    if (c4546e5.m23626u(obj, i12, i9)) {
                        iM23886E = AbstractC4608L4.m23776g(i12, (InterfaceC4519B5) unsafe.getObject(obj, j8), c4546e5.m23604F(i9));
                        iM23771E16 += iM23886E;
                    }
                    break;
            }
            i9 += 3;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4618M5
    /* JADX INFO: renamed from: c */
    public final void mo23635c(Object obj, Object obj2) {
        m23616k(obj);
        obj2.getClass();
        int i8 = 0;
        while (true) {
            int[] iArr = this.f20937a;
            if (i8 >= iArr.length) {
                AbstractC4636O5.m23890d(this.f20946j, obj, obj2);
                if (this.f20942f) {
                    AbstractC4636O5.m23889c(this.f20947k, obj, obj2);
                    return;
                }
                return;
            }
            int iM23612N = m23612N(i8);
            int i9 = 1048575 & iM23612N;
            int iM23614P = m23614P(iM23612N);
            int i10 = iArr[i8];
            long j8 = i9;
            switch (iM23614P) {
                case 0:
                    if (m23624s(obj2, i8)) {
                        AbstractC4773e6.m24521r(obj, j8, AbstractC4773e6.m24520q(obj2, j8));
                        m23625t(obj, i8);
                    }
                    break;
                case 1:
                    if (m23624s(obj2, i8)) {
                        AbstractC4773e6.m24519p(obj, j8, AbstractC4773e6.m24518o(obj2, j8));
                        m23625t(obj, i8);
                    }
                    break;
                case 2:
                    if (m23624s(obj2, i8)) {
                        AbstractC4773e6.m24515l(obj, j8, AbstractC4773e6.m24514k(obj2, j8));
                        m23625t(obj, i8);
                    }
                    break;
                case 3:
                    if (m23624s(obj2, i8)) {
                        AbstractC4773e6.m24515l(obj, j8, AbstractC4773e6.m24514k(obj2, j8));
                        m23625t(obj, i8);
                    }
                    break;
                case 4:
                    if (m23624s(obj2, i8)) {
                        AbstractC4773e6.m24513j(obj, j8, AbstractC4773e6.m24512i(obj2, j8));
                        m23625t(obj, i8);
                    }
                    break;
                case 5:
                    if (m23624s(obj2, i8)) {
                        AbstractC4773e6.m24515l(obj, j8, AbstractC4773e6.m24514k(obj2, j8));
                        m23625t(obj, i8);
                    }
                    break;
                case 6:
                    if (m23624s(obj2, i8)) {
                        AbstractC4773e6.m24513j(obj, j8, AbstractC4773e6.m24512i(obj2, j8));
                        m23625t(obj, i8);
                    }
                    break;
                case 7:
                    if (m23624s(obj2, i8)) {
                        AbstractC4773e6.m24517n(obj, j8, AbstractC4773e6.m24516m(obj2, j8));
                        m23625t(obj, i8);
                    }
                    break;
                case 8:
                    if (m23624s(obj2, i8)) {
                        AbstractC4773e6.m24523t(obj, j8, AbstractC4773e6.m24522s(obj2, j8));
                        m23625t(obj, i8);
                    }
                    break;
                case DateTimeConstants.SEPTEMBER /* 9 */:
                    m23602D(obj, obj2, i8);
                    break;
                case DateTimeConstants.OCTOBER /* 10 */:
                    if (m23624s(obj2, i8)) {
                        AbstractC4773e6.m24523t(obj, j8, AbstractC4773e6.m24522s(obj2, j8));
                        m23625t(obj, i8);
                    }
                    break;
                case DateTimeConstants.NOVEMBER /* 11 */:
                    if (m23624s(obj2, i8)) {
                        AbstractC4773e6.m24513j(obj, j8, AbstractC4773e6.m24512i(obj2, j8));
                        m23625t(obj, i8);
                    }
                    break;
                case DateTimeConstants.DECEMBER /* 12 */:
                    if (m23624s(obj2, i8)) {
                        AbstractC4773e6.m24513j(obj, j8, AbstractC4773e6.m24512i(obj2, j8));
                        m23625t(obj, i8);
                    }
                    break;
                case 13:
                    if (m23624s(obj2, i8)) {
                        AbstractC4773e6.m24513j(obj, j8, AbstractC4773e6.m24512i(obj2, j8));
                        m23625t(obj, i8);
                    }
                    break;
                case 14:
                    if (m23624s(obj2, i8)) {
                        AbstractC4773e6.m24515l(obj, j8, AbstractC4773e6.m24514k(obj2, j8));
                        m23625t(obj, i8);
                    }
                    break;
                case 15:
                    if (m23624s(obj2, i8)) {
                        AbstractC4773e6.m24513j(obj, j8, AbstractC4773e6.m24512i(obj2, j8));
                        m23625t(obj, i8);
                    }
                    break;
                case 16:
                    if (m23624s(obj2, i8)) {
                        AbstractC4773e6.m24515l(obj, j8, AbstractC4773e6.m24514k(obj2, j8));
                        m23625t(obj, i8);
                    }
                    break;
                case 17:
                    m23602D(obj, obj2, i8);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case DateTimeConstants.HOURS_PER_DAY /* 24 */:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    InterfaceC4799h5 interfaceC4799h5Mo23754s = (InterfaceC4799h5) AbstractC4773e6.m24522s(obj, j8);
                    InterfaceC4799h5 interfaceC4799h5 = (InterfaceC4799h5) AbstractC4773e6.m24522s(obj2, j8);
                    int size = interfaceC4799h5Mo23754s.size();
                    int size2 = interfaceC4799h5.size();
                    if (size > 0 && size2 > 0) {
                        if (!interfaceC4799h5Mo23754s.mo24625a()) {
                            interfaceC4799h5Mo23754s = interfaceC4799h5Mo23754s.mo23754s(size2 + size);
                        }
                        interfaceC4799h5Mo23754s.addAll(interfaceC4799h5);
                    }
                    if (size > 0) {
                        interfaceC4799h5 = interfaceC4799h5Mo23754s;
                    }
                    AbstractC4773e6.m24523t(obj, j8, interfaceC4799h5);
                    break;
                case 50:
                    int i11 = AbstractC4636O5.f21120b;
                    AbstractC4773e6.m24523t(obj, j8, C4934w5.m25065a(AbstractC4773e6.m24522s(obj, j8), AbstractC4773e6.m24522s(obj2, j8)));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (m23626u(obj2, i10, i8)) {
                        AbstractC4773e6.m24523t(obj, j8, AbstractC4773e6.m24522s(obj2, j8));
                        m23627v(obj, i10, i8);
                    }
                    break;
                case 60:
                    m23603E(obj, obj2, i8);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (m23626u(obj2, i10, i8)) {
                        AbstractC4773e6.m24523t(obj, j8, AbstractC4773e6.m24522s(obj2, j8));
                        m23627v(obj, i10, i8);
                    }
                    break;
                case 68:
                    m23603E(obj, obj2, i8);
                    break;
            }
            i8 += 3;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4618M5
    /* JADX INFO: renamed from: d */
    public final int mo23636d(Object obj) {
        int i8;
        long jDoubleToLongBits;
        int iFloatToIntBits;
        int i9;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int[] iArr = this.f20937a;
            if (i10 >= iArr.length) {
                int iHashCode = (i11 * 53) + ((AbstractC4745b5) obj).zzc.hashCode();
                if (!this.f20942f) {
                    return iHashCode;
                }
                AbstractC3307b.m14783a(obj);
                throw null;
            }
            int iM23612N = m23612N(i10);
            int i12 = 1048575 & iM23612N;
            int iM23614P = m23614P(iM23612N);
            int i13 = iArr[i10];
            long j8 = i12;
            int iHashCode2 = 37;
            switch (iM23614P) {
                case 0:
                    i8 = i11 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(AbstractC4773e6.m24520q(obj, j8));
                    byte[] bArr = AbstractC4808i5.f21381b;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i11 = i8 + iFloatToIntBits;
                    break;
                case 1:
                    i8 = i11 * 53;
                    iFloatToIntBits = Float.floatToIntBits(AbstractC4773e6.m24518o(obj, j8));
                    i11 = i8 + iFloatToIntBits;
                    break;
                case 2:
                    i8 = i11 * 53;
                    jDoubleToLongBits = AbstractC4773e6.m24514k(obj, j8);
                    byte[] bArr2 = AbstractC4808i5.f21381b;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i11 = i8 + iFloatToIntBits;
                    break;
                case 3:
                    i8 = i11 * 53;
                    jDoubleToLongBits = AbstractC4773e6.m24514k(obj, j8);
                    byte[] bArr3 = AbstractC4808i5.f21381b;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i11 = i8 + iFloatToIntBits;
                    break;
                case 4:
                    i8 = i11 * 53;
                    iFloatToIntBits = AbstractC4773e6.m24512i(obj, j8);
                    i11 = i8 + iFloatToIntBits;
                    break;
                case 5:
                    i8 = i11 * 53;
                    jDoubleToLongBits = AbstractC4773e6.m24514k(obj, j8);
                    byte[] bArr4 = AbstractC4808i5.f21381b;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i11 = i8 + iFloatToIntBits;
                    break;
                case 6:
                    i8 = i11 * 53;
                    iFloatToIntBits = AbstractC4773e6.m24512i(obj, j8);
                    i11 = i8 + iFloatToIntBits;
                    break;
                case 7:
                    i8 = i11 * 53;
                    iFloatToIntBits = AbstractC4808i5.m24643b(AbstractC4773e6.m24516m(obj, j8));
                    i11 = i8 + iFloatToIntBits;
                    break;
                case 8:
                    i8 = i11 * 53;
                    iFloatToIntBits = ((String) AbstractC4773e6.m24522s(obj, j8)).hashCode();
                    i11 = i8 + iFloatToIntBits;
                    break;
                case DateTimeConstants.SEPTEMBER /* 9 */:
                    i9 = i11 * 53;
                    Object objM24522s = AbstractC4773e6.m24522s(obj, j8);
                    if (objM24522s != null) {
                        iHashCode2 = objM24522s.hashCode();
                    }
                    i11 = i9 + iHashCode2;
                    break;
                case DateTimeConstants.OCTOBER /* 10 */:
                    i8 = i11 * 53;
                    iFloatToIntBits = AbstractC4773e6.m24522s(obj, j8).hashCode();
                    i11 = i8 + iFloatToIntBits;
                    break;
                case DateTimeConstants.NOVEMBER /* 11 */:
                    i8 = i11 * 53;
                    iFloatToIntBits = AbstractC4773e6.m24512i(obj, j8);
                    i11 = i8 + iFloatToIntBits;
                    break;
                case DateTimeConstants.DECEMBER /* 12 */:
                    i8 = i11 * 53;
                    iFloatToIntBits = AbstractC4773e6.m24512i(obj, j8);
                    i11 = i8 + iFloatToIntBits;
                    break;
                case 13:
                    i8 = i11 * 53;
                    iFloatToIntBits = AbstractC4773e6.m24512i(obj, j8);
                    i11 = i8 + iFloatToIntBits;
                    break;
                case 14:
                    i8 = i11 * 53;
                    jDoubleToLongBits = AbstractC4773e6.m24514k(obj, j8);
                    byte[] bArr5 = AbstractC4808i5.f21381b;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i11 = i8 + iFloatToIntBits;
                    break;
                case 15:
                    i8 = i11 * 53;
                    iFloatToIntBits = AbstractC4773e6.m24512i(obj, j8);
                    i11 = i8 + iFloatToIntBits;
                    break;
                case 16:
                    i8 = i11 * 53;
                    jDoubleToLongBits = AbstractC4773e6.m24514k(obj, j8);
                    byte[] bArr6 = AbstractC4808i5.f21381b;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i11 = i8 + iFloatToIntBits;
                    break;
                case 17:
                    i9 = i11 * 53;
                    Object objM24522s2 = AbstractC4773e6.m24522s(obj, j8);
                    if (objM24522s2 != null) {
                        iHashCode2 = objM24522s2.hashCode();
                    }
                    i11 = i9 + iHashCode2;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case DateTimeConstants.HOURS_PER_DAY /* 24 */:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i8 = i11 * 53;
                    iFloatToIntBits = AbstractC4773e6.m24522s(obj, j8).hashCode();
                    i11 = i8 + iFloatToIntBits;
                    break;
                case 50:
                    i8 = i11 * 53;
                    iFloatToIntBits = AbstractC4773e6.m24522s(obj, j8).hashCode();
                    i11 = i8 + iFloatToIntBits;
                    break;
                case 51:
                    if (m23626u(obj, i13, i10)) {
                        i8 = i11 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(m23617l(obj, j8));
                        byte[] bArr7 = AbstractC4808i5.f21381b;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i11 = i8 + iFloatToIntBits;
                    }
                    break;
                case 52:
                    if (m23626u(obj, i13, i10)) {
                        i8 = i11 * 53;
                        iFloatToIntBits = Float.floatToIntBits(m23618m(obj, j8));
                        i11 = i8 + iFloatToIntBits;
                    }
                    break;
                case 53:
                    if (m23626u(obj, i13, i10)) {
                        i8 = i11 * 53;
                        jDoubleToLongBits = m23620o(obj, j8);
                        byte[] bArr8 = AbstractC4808i5.f21381b;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i11 = i8 + iFloatToIntBits;
                    }
                    break;
                case 54:
                    if (m23626u(obj, i13, i10)) {
                        i8 = i11 * 53;
                        jDoubleToLongBits = m23620o(obj, j8);
                        byte[] bArr9 = AbstractC4808i5.f21381b;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i11 = i8 + iFloatToIntBits;
                    }
                    break;
                case 55:
                    if (m23626u(obj, i13, i10)) {
                        i8 = i11 * 53;
                        iFloatToIntBits = m23619n(obj, j8);
                        i11 = i8 + iFloatToIntBits;
                    }
                    break;
                case 56:
                    if (m23626u(obj, i13, i10)) {
                        i8 = i11 * 53;
                        jDoubleToLongBits = m23620o(obj, j8);
                        byte[] bArr10 = AbstractC4808i5.f21381b;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i11 = i8 + iFloatToIntBits;
                    }
                    break;
                case 57:
                    if (m23626u(obj, i13, i10)) {
                        i8 = i11 * 53;
                        iFloatToIntBits = m23619n(obj, j8);
                        i11 = i8 + iFloatToIntBits;
                    }
                    break;
                case 58:
                    if (m23626u(obj, i13, i10)) {
                        i8 = i11 * 53;
                        iFloatToIntBits = AbstractC4808i5.m24643b(m23621p(obj, j8));
                        i11 = i8 + iFloatToIntBits;
                    }
                    break;
                case 59:
                    if (m23626u(obj, i13, i10)) {
                        i8 = i11 * 53;
                        iFloatToIntBits = ((String) AbstractC4773e6.m24522s(obj, j8)).hashCode();
                        i11 = i8 + iFloatToIntBits;
                    }
                    break;
                case 60:
                    if (m23626u(obj, i13, i10)) {
                        i8 = i11 * 53;
                        iFloatToIntBits = AbstractC4773e6.m24522s(obj, j8).hashCode();
                        i11 = i8 + iFloatToIntBits;
                    }
                    break;
                case 61:
                    if (m23626u(obj, i13, i10)) {
                        i8 = i11 * 53;
                        iFloatToIntBits = AbstractC4773e6.m24522s(obj, j8).hashCode();
                        i11 = i8 + iFloatToIntBits;
                    }
                    break;
                case 62:
                    if (m23626u(obj, i13, i10)) {
                        i8 = i11 * 53;
                        iFloatToIntBits = m23619n(obj, j8);
                        i11 = i8 + iFloatToIntBits;
                    }
                    break;
                case 63:
                    if (m23626u(obj, i13, i10)) {
                        i8 = i11 * 53;
                        iFloatToIntBits = m23619n(obj, j8);
                        i11 = i8 + iFloatToIntBits;
                    }
                    break;
                case 64:
                    if (m23626u(obj, i13, i10)) {
                        i8 = i11 * 53;
                        iFloatToIntBits = m23619n(obj, j8);
                        i11 = i8 + iFloatToIntBits;
                    }
                    break;
                case 65:
                    if (m23626u(obj, i13, i10)) {
                        i8 = i11 * 53;
                        jDoubleToLongBits = m23620o(obj, j8);
                        byte[] bArr11 = AbstractC4808i5.f21381b;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i11 = i8 + iFloatToIntBits;
                    }
                    break;
                case 66:
                    if (m23626u(obj, i13, i10)) {
                        i8 = i11 * 53;
                        iFloatToIntBits = m23619n(obj, j8);
                        i11 = i8 + iFloatToIntBits;
                    }
                    break;
                case 67:
                    if (m23626u(obj, i13, i10)) {
                        i8 = i11 * 53;
                        jDoubleToLongBits = m23620o(obj, j8);
                        byte[] bArr12 = AbstractC4808i5.f21381b;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i11 = i8 + iFloatToIntBits;
                    }
                    break;
                case 68:
                    if (m23626u(obj, i13, i10)) {
                        i8 = i11 * 53;
                        iFloatToIntBits = AbstractC4773e6.m24522s(obj, j8).hashCode();
                        i11 = i8 + iFloatToIntBits;
                    }
                    break;
            }
            i10 += 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e8 A[LOOP:2: B:54:0x00d7->B:59:0x00e8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:75:0x00e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x00fd A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.InterfaceC4618M5
    /* JADX INFO: renamed from: e */
    public final boolean mo23637e(Object obj) {
        int i8;
        int i9;
        int i10;
        List list;
        InterfaceC4618M5 interfaceC4618M5M23604F;
        int i11;
        int i12 = 0;
        int i13 = 0;
        int i14 = 1048575;
        while (true) {
            InterfaceC4618M5 interfaceC4618M5M23728b = null;
            if (i13 >= this.f20944h) {
                if (!this.f20942f) {
                    return true;
                }
                AbstractC3307b.m14783a(obj);
                throw null;
            }
            int[] iArr = this.f20943g;
            int[] iArr2 = this.f20937a;
            int i15 = iArr[i13];
            int i16 = iArr2[i15];
            int iM23612N = m23612N(i15);
            int i17 = iArr2[i15 + 2];
            int i18 = i17 & 1048575;
            int i19 = 1 << (i17 >>> 20);
            if (i18 != i14) {
                if (i18 != 1048575) {
                    i12 = f20936m.getInt(obj, i18);
                }
                i8 = i12;
                i14 = i18;
            } else {
                i8 = i12;
            }
            if ((268435456 & iM23612N) != 0) {
                i9 = i15;
                i10 = i14;
                if (!m23623r(obj, i9, i10, i8, i19)) {
                    return false;
                }
            } else {
                i9 = i15;
                i10 = i14;
            }
            int iM23614P = m23614P(iM23612N);
            if (iM23614P == 9 || iM23614P == 17) {
                if (m23623r(obj, i9, i10, i8, i19) && !m23611M(obj, iM23612N, m23604F(i9))) {
                    return false;
                }
            } else if (iM23614P == 27) {
                list = (List) AbstractC4773e6.m24522s(obj, iM23612N & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    interfaceC4618M5M23604F = m23604F(i9);
                    for (i11 = 0; i11 < list.size(); i11++) {
                        if (!interfaceC4618M5M23604F.mo23637e(list.get(i11))) {
                            return false;
                        }
                    }
                }
            } else if (iM23614P == 60 || iM23614P == 68) {
                if (m23626u(obj, i16, i9) && !m23611M(obj, iM23612N, m23604F(i9))) {
                    return false;
                }
            } else if (iM23614P == 49) {
                list = (List) AbstractC4773e6.m24522s(obj, iM23612N & 1048575);
                if (list.isEmpty()) {
                    interfaceC4618M5M23604F = m23604F(i9);
                    while (i11 < list.size()) {
                        if (!interfaceC4618M5M23604F.mo23637e(list.get(i11))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iM23614P != 50) {
                continue;
            } else {
                C4925v5 c4925v5 = (C4925v5) AbstractC4773e6.m24522s(obj, iM23612N & 1048575);
                if (!c4925v5.isEmpty() && ((C4916u5) m23605G(i9)).m24981e().f21579c.m24646b() == EnumC4818j6.MESSAGE) {
                    for (Object obj2 : c4925v5.values()) {
                        if (interfaceC4618M5M23728b == null) {
                            interfaceC4618M5M23728b = C4591J5.m23727a().m23728b(obj2.getClass());
                        }
                        if (!interfaceC4618M5M23728b.mo23637e(obj2)) {
                            return false;
                        }
                    }
                }
            }
            i13++;
            i14 = i10;
            i12 = i8;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0075  */
    /* JADX WARN: Code duplicated, block: B:41:0x0082 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.InterfaceC4618M5
    /* JADX INFO: renamed from: f */
    public final void mo23638f(Object obj) {
        if (m23615j(obj)) {
            if (obj instanceof AbstractC4745b5) {
                AbstractC4745b5 abstractC4745b5 = (AbstractC4745b5) obj;
                abstractC4745b5.m24412s(Integer.MAX_VALUE);
                abstractC4745b5.zza = 0;
                abstractC4745b5.m24406k();
            }
            int[] iArr = this.f20937a;
            for (int i8 = 0; i8 < iArr.length; i8 += 3) {
                int iM23612N = m23612N(i8);
                int i9 = 1048575 & iM23612N;
                int iM23614P = m23614P(iM23612N);
                long j8 = i9;
                if (iM23614P != 9) {
                    if (iM23614P != 60 && iM23614P != 68) {
                        switch (iM23614P) {
                            case 17:
                                if (m23624s(obj, i8)) {
                                    m23604F(i8).mo23638f(f20936m.getObject(obj, j8));
                                }
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case DateTimeConstants.HOURS_PER_DAY /* 24 */:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                ((InterfaceC4799h5) AbstractC4773e6.m24522s(obj, j8)).mo24626c();
                                break;
                            case 50:
                                Unsafe unsafe = f20936m;
                                Object object = unsafe.getObject(obj, j8);
                                if (object != null) {
                                    ((C4925v5) object).m25032d();
                                    unsafe.putObject(obj, j8, object);
                                }
                                break;
                        }
                    } else if (m23626u(obj, iArr[i8], i8)) {
                        m23604F(i8).mo23638f(f20936m.getObject(obj, j8));
                    }
                } else if (m23624s(obj, i8)) {
                    m23604F(i8).mo23638f(f20936m.getObject(obj, j8));
                }
            }
            this.f20946j.mo24073b(obj);
            if (this.f20942f) {
                this.f20947k.mo23950a(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4618M5
    /* JADX INFO: renamed from: g */
    public final void mo23639g(Object obj, byte[] bArr, int i8, int i9, C4924v4 c4924v4) {
        m23632A(obj, bArr, i8, i9, 0, c4924v4);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4618M5
    /* JADX INFO: renamed from: h */
    public final void mo23640h(Object obj, InterfaceC4827k6 interfaceC4827k6) {
        int i8;
        C4546E5 c4546e5 = this;
        if (c4546e5.f20942f) {
            AbstractC3307b.m14783a(obj);
            throw null;
        }
        int[] iArr = c4546e5.f20937a;
        Unsafe unsafe = f20936m;
        int i9 = 1048575;
        int i10 = 1048575;
        int i11 = 0;
        int i12 = 0;
        while (i11 < iArr.length) {
            int iM23612N = c4546e5.m23612N(i11);
            int iM23614P = m23614P(iM23612N);
            int i13 = iArr[i11];
            if (iM23614P <= 17) {
                int i14 = iArr[i11 + 2];
                int i15 = i14 & i9;
                if (i15 != i10) {
                    i12 = i15 == i9 ? 0 : unsafe.getInt(obj, i15);
                    i10 = i15;
                }
                i8 = 1 << (i14 >>> 20);
            } else {
                i8 = 0;
            }
            long j8 = iM23612N & i9;
            switch (iM23614P) {
                case 0:
                    if (c4546e5.m23623r(obj, i11, i10, i12, i8)) {
                        interfaceC4827k6.mo23841v(i13, AbstractC4773e6.m24520q(obj, j8));
                        continue;
                    }
                    i11 += 3;
                    i9 = 1048575;
                    c4546e5 = this;
                    break;
                case 1:
                    if (c4546e5.m23623r(obj, i11, i10, i12, i8)) {
                        interfaceC4827k6.mo23819K(i13, AbstractC4773e6.m24518o(obj, j8));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    i9 = 1048575;
                    c4546e5 = this;
                    break;
                case 2:
                    if (c4546e5.m23623r(obj, i11, i10, i12, i8)) {
                        interfaceC4827k6.mo23828i(i13, unsafe.getLong(obj, j8));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    i9 = 1048575;
                    c4546e5 = this;
                    break;
                case 3:
                    if (c4546e5.m23623r(obj, i11, i10, i12, i8)) {
                        interfaceC4827k6.mo23831l(i13, unsafe.getLong(obj, j8));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    i9 = 1048575;
                    c4546e5 = this;
                    break;
                case 4:
                    if (c4546e5.m23623r(obj, i11, i10, i12, i8)) {
                        interfaceC4827k6.mo23835p(i13, unsafe.getInt(obj, j8));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    i9 = 1048575;
                    c4546e5 = this;
                    break;
                case 5:
                    if (c4546e5.m23623r(obj, i11, i10, i12, i8)) {
                        interfaceC4827k6.mo23821b(i13, unsafe.getLong(obj, j8));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    i9 = 1048575;
                    c4546e5 = this;
                    break;
                case 6:
                    if (c4546e5.m23623r(obj, i11, i10, i12, i8)) {
                        interfaceC4827k6.mo23825f(i13, unsafe.getInt(obj, j8));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    i9 = 1048575;
                    c4546e5 = this;
                    break;
                case 7:
                    if (c4546e5.m23623r(obj, i11, i10, i12, i8)) {
                        interfaceC4827k6.mo23815G(i13, AbstractC4773e6.m24516m(obj, j8));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    i9 = 1048575;
                    c4546e5 = this;
                    break;
                case 8:
                    if (c4546e5.m23623r(obj, i11, i10, i12, i8)) {
                        m23630y(i13, unsafe.getObject(obj, j8), interfaceC4827k6);
                    } else {
                        continue;
                    }
                    i11 += 3;
                    i9 = 1048575;
                    c4546e5 = this;
                    break;
                case DateTimeConstants.SEPTEMBER /* 9 */:
                    if (c4546e5.m23623r(obj, i11, i10, i12, i8)) {
                        interfaceC4827k6.mo23827h(i13, unsafe.getObject(obj, j8), c4546e5.m23604F(i11));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    i9 = 1048575;
                    c4546e5 = this;
                    break;
                case DateTimeConstants.OCTOBER /* 10 */:
                    if (c4546e5.m23623r(obj, i11, i10, i12, i8)) {
                        interfaceC4827k6.mo23820a(i13, (AbstractC4563G4) unsafe.getObject(obj, j8));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    i9 = 1048575;
                    c4546e5 = this;
                    break;
                case DateTimeConstants.NOVEMBER /* 11 */:
                    if (c4546e5.m23623r(obj, i11, i10, i12, i8)) {
                        interfaceC4827k6.mo23844y(i13, unsafe.getInt(obj, j8));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    i9 = 1048575;
                    c4546e5 = this;
                    break;
                case DateTimeConstants.DECEMBER /* 12 */:
                    if (c4546e5.m23623r(obj, i11, i10, i12, i8)) {
                        interfaceC4827k6.mo23810B(i13, unsafe.getInt(obj, j8));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    i9 = 1048575;
                    c4546e5 = this;
                    break;
                case 13:
                    if (c4546e5.m23623r(obj, i11, i10, i12, i8)) {
                        interfaceC4827k6.mo23823d(i13, unsafe.getInt(obj, j8));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    i9 = 1048575;
                    c4546e5 = this;
                    break;
                case 14:
                    if (c4546e5.m23623r(obj, i11, i10, i12, i8)) {
                        interfaceC4827k6.mo23816H(i13, unsafe.getLong(obj, j8));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    i9 = 1048575;
                    c4546e5 = this;
                    break;
                case 15:
                    if (c4546e5.m23623r(obj, i11, i10, i12, i8)) {
                        interfaceC4827k6.mo23811C(i13, unsafe.getInt(obj, j8));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    i9 = 1048575;
                    c4546e5 = this;
                    break;
                case 16:
                    if (c4546e5.m23623r(obj, i11, i10, i12, i8)) {
                        interfaceC4827k6.mo23832m(i13, unsafe.getLong(obj, j8));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    i9 = 1048575;
                    c4546e5 = this;
                    break;
                case 17:
                    if (c4546e5.m23623r(obj, i11, i10, i12, i8)) {
                        interfaceC4827k6.mo23814F(i13, unsafe.getObject(obj, j8), c4546e5.m23604F(i11));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    i9 = 1048575;
                    c4546e5 = this;
                    break;
                case 18:
                    AbstractC4636O5.m23892f(iArr[i11], (List) unsafe.getObject(obj, j8), interfaceC4827k6, false);
                    continue;
                    i11 += 3;
                    i9 = 1048575;
                    c4546e5 = this;
                    break;
                case 19:
                    AbstractC4636O5.m23893g(iArr[i11], (List) unsafe.getObject(obj, j8), interfaceC4827k6, false);
                    continue;
                    i11 += 3;
                    i9 = 1048575;
                    c4546e5 = this;
                    break;
                case 20:
                    AbstractC4636O5.m23894h(iArr[i11], (List) unsafe.getObject(obj, j8), interfaceC4827k6, false);
                    continue;
                    i11 += 3;
                    i9 = 1048575;
                    c4546e5 = this;
                    break;
                case 21:
                    AbstractC4636O5.m23895i(iArr[i11], (List) unsafe.getObject(obj, j8), interfaceC4827k6, false);
                    continue;
                    i11 += 3;
                    i9 = 1048575;
                    c4546e5 = this;
                    break;
                case 22:
                    AbstractC4636O5.m23899m(iArr[i11], (List) unsafe.getObject(obj, j8), interfaceC4827k6, false);
                    continue;
                    i11 += 3;
                    i9 = 1048575;
                    c4546e5 = this;
                    break;
                case 23:
                    AbstractC4636O5.m23897k(iArr[i11], (List) unsafe.getObject(obj, j8), interfaceC4827k6, false);
                    continue;
                    i11 += 3;
                    i9 = 1048575;
                    c4546e5 = this;
                    break;
                case DateTimeConstants.HOURS_PER_DAY /* 24 */:
                    AbstractC4636O5.m23902p(iArr[i11], (List) unsafe.getObject(obj, j8), interfaceC4827k6, false);
                    continue;
                    i11 += 3;
                    i9 = 1048575;
                    c4546e5 = this;
                    break;
                case 25:
                    AbstractC4636O5.m23905s(iArr[i11], (List) unsafe.getObject(obj, j8), interfaceC4827k6, false);
                    continue;
                    i11 += 3;
                    i9 = 1048575;
                    c4546e5 = this;
                    break;
                case 26:
                    int i16 = iArr[i11];
                    List list = (List) unsafe.getObject(obj, j8);
                    int i17 = AbstractC4636O5.f21120b;
                    if (list != null && !list.isEmpty()) {
                        interfaceC4827k6.mo23845z(i16, list);
                    }
                    break;
                case 27:
                    int i18 = iArr[i11];
                    List list2 = (List) unsafe.getObject(obj, j8);
                    InterfaceC4618M5 interfaceC4618M5M23604F = c4546e5.m23604F(i11);
                    int i19 = AbstractC4636O5.f21120b;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i20 = 0; i20 < list2.size(); i20++) {
                            ((C4617M4) interfaceC4827k6).mo23827h(i18, list2.get(i20), interfaceC4618M5M23604F);
                        }
                    }
                    break;
                case 28:
                    int i21 = iArr[i11];
                    List list3 = (List) unsafe.getObject(obj, j8);
                    int i22 = AbstractC4636O5.f21120b;
                    if (list3 != null && !list3.isEmpty()) {
                        interfaceC4827k6.mo23839t(i21, list3);
                    }
                    break;
                case 29:
                    AbstractC4636O5.m23900n(iArr[i11], (List) unsafe.getObject(obj, j8), interfaceC4827k6, false);
                    continue;
                    i11 += 3;
                    i9 = 1048575;
                    c4546e5 = this;
                    break;
                case 30:
                    AbstractC4636O5.m23904r(iArr[i11], (List) unsafe.getObject(obj, j8), interfaceC4827k6, false);
                    continue;
                    i11 += 3;
                    i9 = 1048575;
                    c4546e5 = this;
                    break;
                case 31:
                    AbstractC4636O5.m23903q(iArr[i11], (List) unsafe.getObject(obj, j8), interfaceC4827k6, false);
                    continue;
                    i11 += 3;
                    i9 = 1048575;
                    c4546e5 = this;
                    break;
                case 32:
                    AbstractC4636O5.m23898l(iArr[i11], (List) unsafe.getObject(obj, j8), interfaceC4827k6, false);
                    continue;
                    i11 += 3;
                    i9 = 1048575;
                    c4546e5 = this;
                    break;
                case 33:
                    AbstractC4636O5.m23901o(iArr[i11], (List) unsafe.getObject(obj, j8), interfaceC4827k6, false);
                    continue;
                    i11 += 3;
                    i9 = 1048575;
                    c4546e5 = this;
                    break;
                case 34:
                    AbstractC4636O5.m23896j(iArr[i11], (List) unsafe.getObject(obj, j8), interfaceC4827k6, false);
                    continue;
                    i11 += 3;
                    i9 = 1048575;
                    c4546e5 = this;
                    break;
                case 35:
                    AbstractC4636O5.m23892f(iArr[i11], (List) unsafe.getObject(obj, j8), interfaceC4827k6, true);
                    break;
                case 36:
                    AbstractC4636O5.m23893g(iArr[i11], (List) unsafe.getObject(obj, j8), interfaceC4827k6, true);
                    break;
                case 37:
                    AbstractC4636O5.m23894h(iArr[i11], (List) unsafe.getObject(obj, j8), interfaceC4827k6, true);
                    break;
                case 38:
                    AbstractC4636O5.m23895i(iArr[i11], (List) unsafe.getObject(obj, j8), interfaceC4827k6, true);
                    break;
                case 39:
                    AbstractC4636O5.m23899m(iArr[i11], (List) unsafe.getObject(obj, j8), interfaceC4827k6, true);
                    break;
                case 40:
                    AbstractC4636O5.m23897k(iArr[i11], (List) unsafe.getObject(obj, j8), interfaceC4827k6, true);
                    break;
                case 41:
                    AbstractC4636O5.m23902p(iArr[i11], (List) unsafe.getObject(obj, j8), interfaceC4827k6, true);
                    break;
                case 42:
                    AbstractC4636O5.m23905s(iArr[i11], (List) unsafe.getObject(obj, j8), interfaceC4827k6, true);
                    break;
                case 43:
                    AbstractC4636O5.m23900n(iArr[i11], (List) unsafe.getObject(obj, j8), interfaceC4827k6, true);
                    break;
                case 44:
                    AbstractC4636O5.m23904r(iArr[i11], (List) unsafe.getObject(obj, j8), interfaceC4827k6, true);
                    break;
                case 45:
                    AbstractC4636O5.m23903q(iArr[i11], (List) unsafe.getObject(obj, j8), interfaceC4827k6, true);
                    break;
                case 46:
                    AbstractC4636O5.m23898l(iArr[i11], (List) unsafe.getObject(obj, j8), interfaceC4827k6, true);
                    break;
                case 47:
                    AbstractC4636O5.m23901o(iArr[i11], (List) unsafe.getObject(obj, j8), interfaceC4827k6, true);
                    break;
                case 48:
                    AbstractC4636O5.m23896j(iArr[i11], (List) unsafe.getObject(obj, j8), interfaceC4827k6, true);
                    break;
                case 49:
                    int i23 = iArr[i11];
                    List list4 = (List) unsafe.getObject(obj, j8);
                    InterfaceC4618M5 interfaceC4618M5M23604F2 = c4546e5.m23604F(i11);
                    int i24 = AbstractC4636O5.f21120b;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i25 = 0; i25 < list4.size(); i25++) {
                            ((C4617M4) interfaceC4827k6).mo23814F(i23, list4.get(i25), interfaceC4618M5M23604F2);
                        }
                    }
                    break;
                case 50:
                    Object object = unsafe.getObject(obj, j8);
                    if (object != null) {
                        interfaceC4827k6.mo23826g(i13, ((C4916u5) c4546e5.m23605G(i11)).m24981e(), (C4925v5) object);
                    }
                    break;
                case 51:
                    if (c4546e5.m23626u(obj, i13, i11)) {
                        interfaceC4827k6.mo23841v(i13, m23617l(obj, j8));
                    }
                    break;
                case 52:
                    if (c4546e5.m23626u(obj, i13, i11)) {
                        interfaceC4827k6.mo23819K(i13, m23618m(obj, j8));
                    }
                    break;
                case 53:
                    if (c4546e5.m23626u(obj, i13, i11)) {
                        interfaceC4827k6.mo23828i(i13, m23620o(obj, j8));
                    }
                    break;
                case 54:
                    if (c4546e5.m23626u(obj, i13, i11)) {
                        interfaceC4827k6.mo23831l(i13, m23620o(obj, j8));
                    }
                    break;
                case 55:
                    if (c4546e5.m23626u(obj, i13, i11)) {
                        interfaceC4827k6.mo23835p(i13, m23619n(obj, j8));
                    }
                    break;
                case 56:
                    if (c4546e5.m23626u(obj, i13, i11)) {
                        interfaceC4827k6.mo23821b(i13, m23620o(obj, j8));
                    }
                    break;
                case 57:
                    if (c4546e5.m23626u(obj, i13, i11)) {
                        interfaceC4827k6.mo23825f(i13, m23619n(obj, j8));
                    }
                    break;
                case 58:
                    if (c4546e5.m23626u(obj, i13, i11)) {
                        interfaceC4827k6.mo23815G(i13, m23621p(obj, j8));
                    }
                    break;
                case 59:
                    if (c4546e5.m23626u(obj, i13, i11)) {
                        m23630y(i13, unsafe.getObject(obj, j8), interfaceC4827k6);
                    }
                    break;
                case 60:
                    if (c4546e5.m23626u(obj, i13, i11)) {
                        interfaceC4827k6.mo23827h(i13, unsafe.getObject(obj, j8), c4546e5.m23604F(i11));
                    }
                    break;
                case 61:
                    if (c4546e5.m23626u(obj, i13, i11)) {
                        interfaceC4827k6.mo23820a(i13, (AbstractC4563G4) unsafe.getObject(obj, j8));
                    }
                    break;
                case 62:
                    if (c4546e5.m23626u(obj, i13, i11)) {
                        interfaceC4827k6.mo23844y(i13, m23619n(obj, j8));
                    }
                    break;
                case 63:
                    if (c4546e5.m23626u(obj, i13, i11)) {
                        interfaceC4827k6.mo23810B(i13, m23619n(obj, j8));
                    }
                    break;
                case 64:
                    if (c4546e5.m23626u(obj, i13, i11)) {
                        interfaceC4827k6.mo23823d(i13, m23619n(obj, j8));
                    }
                    break;
                case 65:
                    if (c4546e5.m23626u(obj, i13, i11)) {
                        interfaceC4827k6.mo23816H(i13, m23620o(obj, j8));
                    }
                    break;
                case 66:
                    if (c4546e5.m23626u(obj, i13, i11)) {
                        interfaceC4827k6.mo23811C(i13, m23619n(obj, j8));
                    }
                    break;
                case 67:
                    if (c4546e5.m23626u(obj, i13, i11)) {
                        interfaceC4827k6.mo23832m(i13, m23620o(obj, j8));
                    }
                    break;
                case 68:
                    if (c4546e5.m23626u(obj, i13, i11)) {
                        interfaceC4827k6.mo23814F(i13, unsafe.getObject(obj, j8), c4546e5.m23604F(i11));
                    }
                    break;
            }
            i11 += 3;
            i9 = 1048575;
            c4546e5 = this;
        }
        ((AbstractC4745b5) obj).zzc.m24187f(interfaceC4827k6);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4618M5
    /* JADX INFO: renamed from: i */
    public final boolean mo23641i(Object obj, Object obj2) {
        boolean zM23888b;
        for (int i8 = 0; i8 < this.f20937a.length; i8 += 3) {
            int iM23612N = m23612N(i8);
            long j8 = iM23612N & 1048575;
            switch (m23614P(iM23612N)) {
                case 0:
                    if (!m23622q(obj, obj2, i8) || Double.doubleToLongBits(AbstractC4773e6.m24520q(obj, j8)) != Double.doubleToLongBits(AbstractC4773e6.m24520q(obj2, j8))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!m23622q(obj, obj2, i8) || Float.floatToIntBits(AbstractC4773e6.m24518o(obj, j8)) != Float.floatToIntBits(AbstractC4773e6.m24518o(obj2, j8))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!m23622q(obj, obj2, i8) || AbstractC4773e6.m24514k(obj, j8) != AbstractC4773e6.m24514k(obj2, j8)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!m23622q(obj, obj2, i8) || AbstractC4773e6.m24514k(obj, j8) != AbstractC4773e6.m24514k(obj2, j8)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!m23622q(obj, obj2, i8) || AbstractC4773e6.m24512i(obj, j8) != AbstractC4773e6.m24512i(obj2, j8)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!m23622q(obj, obj2, i8) || AbstractC4773e6.m24514k(obj, j8) != AbstractC4773e6.m24514k(obj2, j8)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!m23622q(obj, obj2, i8) || AbstractC4773e6.m24512i(obj, j8) != AbstractC4773e6.m24512i(obj2, j8)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!m23622q(obj, obj2, i8) || AbstractC4773e6.m24516m(obj, j8) != AbstractC4773e6.m24516m(obj2, j8)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!m23622q(obj, obj2, i8) || !AbstractC4636O5.m23888b(AbstractC4773e6.m24522s(obj, j8), AbstractC4773e6.m24522s(obj2, j8))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case DateTimeConstants.SEPTEMBER /* 9 */:
                    if (!m23622q(obj, obj2, i8) || !AbstractC4636O5.m23888b(AbstractC4773e6.m24522s(obj, j8), AbstractC4773e6.m24522s(obj2, j8))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case DateTimeConstants.OCTOBER /* 10 */:
                    if (!m23622q(obj, obj2, i8) || !AbstractC4636O5.m23888b(AbstractC4773e6.m24522s(obj, j8), AbstractC4773e6.m24522s(obj2, j8))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case DateTimeConstants.NOVEMBER /* 11 */:
                    if (!m23622q(obj, obj2, i8) || AbstractC4773e6.m24512i(obj, j8) != AbstractC4773e6.m24512i(obj2, j8)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case DateTimeConstants.DECEMBER /* 12 */:
                    if (!m23622q(obj, obj2, i8) || AbstractC4773e6.m24512i(obj, j8) != AbstractC4773e6.m24512i(obj2, j8)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!m23622q(obj, obj2, i8) || AbstractC4773e6.m24512i(obj, j8) != AbstractC4773e6.m24512i(obj2, j8)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!m23622q(obj, obj2, i8) || AbstractC4773e6.m24514k(obj, j8) != AbstractC4773e6.m24514k(obj2, j8)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!m23622q(obj, obj2, i8) || AbstractC4773e6.m24512i(obj, j8) != AbstractC4773e6.m24512i(obj2, j8)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!m23622q(obj, obj2, i8) || AbstractC4773e6.m24514k(obj, j8) != AbstractC4773e6.m24514k(obj2, j8)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!m23622q(obj, obj2, i8) || !AbstractC4636O5.m23888b(AbstractC4773e6.m24522s(obj, j8), AbstractC4773e6.m24522s(obj2, j8))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case DateTimeConstants.HOURS_PER_DAY /* 24 */:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zM23888b = AbstractC4636O5.m23888b(AbstractC4773e6.m24522s(obj, j8), AbstractC4773e6.m24522s(obj2, j8));
                    break;
                case 50:
                    zM23888b = AbstractC4636O5.m23888b(AbstractC4773e6.m24522s(obj, j8), AbstractC4773e6.m24522s(obj2, j8));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long jM23613O = m23613O(i8) & 1048575;
                    if (AbstractC4773e6.m24512i(obj, jM23613O) != AbstractC4773e6.m24512i(obj2, jM23613O) || !AbstractC4636O5.m23888b(AbstractC4773e6.m24522s(obj, j8), AbstractC4773e6.m24522s(obj2, j8))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!zM23888b) {
                return false;
            }
        }
        if (!((AbstractC4745b5) obj).zzc.equals(((AbstractC4745b5) obj2).zzc)) {
            return false;
        }
        if (!this.f20942f) {
            return true;
        }
        AbstractC3307b.m14783a(obj);
        throw null;
    }
}
