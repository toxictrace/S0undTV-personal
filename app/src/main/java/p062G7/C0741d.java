package p062G7;

import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: G7.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0741d {

    /* JADX INFO: renamed from: a */
    private final boolean f3220a;

    /* JADX INFO: renamed from: b */
    private final boolean f3221b;

    /* JADX INFO: renamed from: c */
    private final boolean f3222c;

    /* JADX INFO: renamed from: d */
    private final boolean f3223d;

    /* JADX INFO: renamed from: e */
    private final boolean f3224e;

    /* JADX INFO: renamed from: f */
    private final boolean f3225f;

    /* JADX INFO: renamed from: g */
    private final String f3226g;

    /* JADX INFO: renamed from: h */
    private final boolean f3227h;

    /* JADX INFO: renamed from: i */
    private final boolean f3228i;

    /* JADX INFO: renamed from: j */
    private final String f3229j;

    /* JADX INFO: renamed from: k */
    private final boolean f3230k;

    /* JADX INFO: renamed from: l */
    private final boolean f3231l;

    /* JADX INFO: renamed from: m */
    private final boolean f3232m;

    /* JADX INFO: renamed from: n */
    private final boolean f3233n;

    /* JADX INFO: renamed from: o */
    private final boolean f3234o;

    /* JADX INFO: renamed from: p */
    private EnumC0738a f3235p;

    public C0741d(boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, String str, boolean z14, boolean z15, String str2, boolean z16, boolean z17, InterfaceC0744g interfaceC0744g, boolean z18, boolean z19, boolean z20, EnumC0738a enumC0738a) {
        AbstractC6232n.m31003e(str, "prettyPrintIndent");
        AbstractC6232n.m31003e(str2, "classDiscriminator");
        AbstractC6232n.m31003e(enumC0738a, "classDiscriminatorMode");
        this.f3220a = z8;
        this.f3221b = z9;
        this.f3222c = z10;
        this.f3223d = z11;
        this.f3224e = z12;
        this.f3225f = z13;
        this.f3226g = str;
        this.f3227h = z14;
        this.f3228i = z15;
        this.f3229j = str2;
        this.f3230k = z16;
        this.f3231l = z17;
        this.f3232m = z18;
        this.f3233n = z19;
        this.f3234o = z20;
        this.f3235p = enumC0738a;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m3490a() {
        return this.f3234o;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m3491b() {
        return this.f3230k;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m3492c() {
        return this.f3223d;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m3493d() {
        return this.f3233n;
    }

    /* JADX INFO: renamed from: e */
    public final String m3494e() {
        return this.f3229j;
    }

    /* JADX INFO: renamed from: f */
    public final EnumC0738a m3495f() {
        return this.f3235p;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m3496g() {
        return this.f3227h;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m3497h() {
        return this.f3232m;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m3498i() {
        return this.f3220a;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m3499j() {
        return this.f3225f;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m3500k() {
        return this.f3221b;
    }

    /* JADX INFO: renamed from: l */
    public final InterfaceC0744g m3501l() {
        return null;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m3502m() {
        return this.f3224e;
    }

    /* JADX INFO: renamed from: n */
    public final String m3503n() {
        return this.f3226g;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m3504o() {
        return this.f3231l;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m3505p() {
        return this.f3228i;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m3506q() {
        return this.f3222c;
    }

    public String toString() {
        return "JsonConfiguration(encodeDefaults=" + this.f3220a + ", ignoreUnknownKeys=" + this.f3221b + ", isLenient=" + this.f3222c + ", allowStructuredMapKeys=" + this.f3223d + ", prettyPrint=" + this.f3224e + ", explicitNulls=" + this.f3225f + ", prettyPrintIndent='" + this.f3226g + "', coerceInputValues=" + this.f3227h + ", useArrayPolymorphism=" + this.f3228i + ", classDiscriminator='" + this.f3229j + "', allowSpecialFloatingPointValues=" + this.f3230k + ", useAlternativeNames=" + this.f3231l + ", namingStrategy=" + ((Object) null) + ", decodeEnumsCaseInsensitive=" + this.f3232m + ", allowTrailingComma=" + this.f3233n + ", allowComments=" + this.f3234o + ", classDiscriminatorMode=" + this.f3235p + ')';
    }

    public /* synthetic */ C0741d(boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, String str, boolean z14, boolean z15, String str2, boolean z16, boolean z17, InterfaceC0744g interfaceC0744g, boolean z18, boolean z19, boolean z20, EnumC0738a enumC0738a, int i8, AbstractC6226h abstractC6226h) {
        this((i8 & 1) != 0 ? false : z8, (i8 & 2) != 0 ? false : z9, (i8 & 4) != 0 ? false : z10, (i8 & 8) != 0 ? false : z11, (i8 & 16) != 0 ? false : z12, (i8 & 32) != 0 ? true : z13, (i8 & 64) != 0 ? "    " : str, (i8 & 128) != 0 ? false : z14, (i8 & 256) != 0 ? false : z15, (i8 & 512) != 0 ? "type" : str2, (i8 & 1024) != 0 ? false : z16, (i8 & 2048) == 0 ? z17 : true, (i8 & 4096) != 0 ? null : interfaceC0744g, (i8 & 8192) != 0 ? false : z18, (i8 & 16384) != 0 ? false : z19, (i8 & 32768) != 0 ? false : z20, (i8 & 65536) != 0 ? EnumC0738a.POLYMORPHIC : enumC0738a);
    }
}
