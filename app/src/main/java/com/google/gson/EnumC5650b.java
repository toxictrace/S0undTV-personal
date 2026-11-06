package com.google.gson;

import java.lang.reflect.Field;
import java.util.Locale;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.google.gson.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class EnumC5650b implements InterfaceC5651c {

    /* JADX INFO: renamed from: n */
    public static final EnumC5650b f24505n;

    /* JADX INFO: renamed from: o */
    public static final EnumC5650b f24506o;

    /* JADX INFO: renamed from: p */
    public static final EnumC5650b f24507p;

    /* JADX INFO: renamed from: q */
    public static final EnumC5650b f24508q;

    /* JADX INFO: renamed from: r */
    public static final EnumC5650b f24509r;

    /* JADX INFO: renamed from: s */
    public static final EnumC5650b f24510s;

    /* JADX INFO: renamed from: t */
    public static final EnumC5650b f24511t;

    /* JADX INFO: renamed from: u */
    private static final /* synthetic */ EnumC5650b[] f24512u;

    /* JADX INFO: renamed from: com.google.gson.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    final enum a extends EnumC5650b {
        a(String str, int i8) {
            super(str, i8, null);
        }

        @Override // com.google.gson.InterfaceC5651c
        /* JADX INFO: renamed from: b */
        public String mo28138b(Field field) {
            return field.getName();
        }
    }

    static {
        a aVar = new a("IDENTITY", 0);
        f24505n = aVar;
        EnumC5650b enumC5650b = new EnumC5650b("UPPER_CAMEL_CASE", 1) { // from class: com.google.gson.b.b
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.InterfaceC5651c
            /* JADX INFO: renamed from: b */
            public String mo28138b(Field field) {
                return EnumC5650b.m28137i(field.getName());
            }
        };
        f24506o = enumC5650b;
        EnumC5650b enumC5650b2 = new EnumC5650b("UPPER_CAMEL_CASE_WITH_SPACES", 2) { // from class: com.google.gson.b.c
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.InterfaceC5651c
            /* JADX INFO: renamed from: b */
            public String mo28138b(Field field) {
                return EnumC5650b.m28137i(EnumC5650b.m28136f(field.getName(), ' '));
            }
        };
        f24507p = enumC5650b2;
        EnumC5650b enumC5650b3 = new EnumC5650b("UPPER_CASE_WITH_UNDERSCORES", 3) { // from class: com.google.gson.b.d
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.InterfaceC5651c
            /* JADX INFO: renamed from: b */
            public String mo28138b(Field field) {
                return EnumC5650b.m28136f(field.getName(), '_').toUpperCase(Locale.ENGLISH);
            }
        };
        f24508q = enumC5650b3;
        EnumC5650b enumC5650b4 = new EnumC5650b("LOWER_CASE_WITH_UNDERSCORES", 4) { // from class: com.google.gson.b.e
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.InterfaceC5651c
            /* JADX INFO: renamed from: b */
            public String mo28138b(Field field) {
                return EnumC5650b.m28136f(field.getName(), '_').toLowerCase(Locale.ENGLISH);
            }
        };
        f24509r = enumC5650b4;
        EnumC5650b enumC5650b5 = new EnumC5650b("LOWER_CASE_WITH_DASHES", 5) { // from class: com.google.gson.b.f
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.InterfaceC5651c
            /* JADX INFO: renamed from: b */
            public String mo28138b(Field field) {
                return EnumC5650b.m28136f(field.getName(), '-').toLowerCase(Locale.ENGLISH);
            }
        };
        f24510s = enumC5650b5;
        EnumC5650b enumC5650b6 = new EnumC5650b("LOWER_CASE_WITH_DOTS", 6) { // from class: com.google.gson.b.g
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.InterfaceC5651c
            /* JADX INFO: renamed from: b */
            public String mo28138b(Field field) {
                return EnumC5650b.m28136f(field.getName(), '.').toLowerCase(Locale.ENGLISH);
            }
        };
        f24511t = enumC5650b6;
        f24512u = new EnumC5650b[]{aVar, enumC5650b, enumC5650b2, enumC5650b3, enumC5650b4, enumC5650b5, enumC5650b6};
    }

    private EnumC5650b(String str, int i8) {
        super(str, i8);
    }

    /* JADX INFO: renamed from: f */
    static String m28136f(String str, char c9) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i8 = 0; i8 < length; i8++) {
            char cCharAt = str.charAt(i8);
            if (Character.isUpperCase(cCharAt) && sb.length() != 0) {
                sb.append(c9);
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: i */
    static String m28137i(String str) {
        int length = str.length();
        for (int i8 = 0; i8 < length; i8++) {
            char cCharAt = str.charAt(i8);
            if (Character.isLetter(cCharAt)) {
                if (Character.isUpperCase(cCharAt)) {
                    break;
                }
                char upperCase = Character.toUpperCase(cCharAt);
                if (i8 == 0) {
                    return upperCase + str.substring(1);
                }
                return str.substring(0, i8) + upperCase + str.substring(i8 + 1);
            }
        }
        return str;
    }

    public static EnumC5650b valueOf(String str) {
        return (EnumC5650b) Enum.valueOf(EnumC5650b.class, str);
    }

    public static EnumC5650b[] values() {
        return (EnumC5650b[]) f24512u.clone();
    }

    /* synthetic */ EnumC5650b(String str, int i8, a aVar) {
        this(str, i8);
    }
}
