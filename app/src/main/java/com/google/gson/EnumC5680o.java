package com.google.gson;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.google.gson.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class EnumC5680o {

    /* JADX INFO: renamed from: n */
    public static final EnumC5680o f24708n;

    /* JADX INFO: renamed from: o */
    public static final EnumC5680o f24709o;

    /* JADX INFO: renamed from: p */
    private static final /* synthetic */ EnumC5680o[] f24710p;

    /* JADX INFO: renamed from: com.google.gson.o$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    final enum a extends EnumC5680o {
        a(String str, int i8) {
            super(str, i8, null);
        }
    }

    static {
        a aVar = new a("DEFAULT", 0);
        f24708n = aVar;
        EnumC5680o enumC5680o = new EnumC5680o("STRING", 1) { // from class: com.google.gson.o.b
            {
                a aVar2 = null;
            }
        };
        f24709o = enumC5680o;
        f24710p = new EnumC5680o[]{aVar, enumC5680o};
    }

    private EnumC5680o(String str, int i8) {
        super(str, i8);
    }

    public static EnumC5680o valueOf(String str) {
        return (EnumC5680o) Enum.valueOf(EnumC5680o.class, str);
    }

    public static EnumC5680o[] values() {
        return (EnumC5680o[]) f24710p.clone();
    }

    /* synthetic */ EnumC5680o(String str, int i8, a aVar) {
        this(str, i8);
    }
}
