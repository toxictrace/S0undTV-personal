package com.google.android.datatransport.cct;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;
import p058G3.C0702b;
import p076I3.InterfaceC1120g;

/* JADX INFO: renamed from: com.google.android.datatransport.cct.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4458a implements InterfaceC1120g {

    /* JADX INFO: renamed from: c */
    static final String f20827c;

    /* JADX INFO: renamed from: d */
    static final String f20828d;

    /* JADX INFO: renamed from: e */
    private static final String f20829e;

    /* JADX INFO: renamed from: f */
    private static final Set f20830f;

    /* JADX INFO: renamed from: g */
    public static final C4458a f20831g;

    /* JADX INFO: renamed from: h */
    public static final C4458a f20832h;

    /* JADX INFO: renamed from: a */
    private final String f20833a;

    /* JADX INFO: renamed from: b */
    private final String f20834b;

    static {
        String strM23415a = AbstractC4462e.m23415a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f20827c = strM23415a;
        String strM23415a2 = AbstractC4462e.m23415a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        f20828d = strM23415a2;
        String strM23415a3 = AbstractC4462e.m23415a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f20829e = strM23415a3;
        f20830f = Collections.unmodifiableSet(new HashSet(Arrays.asList(C0702b.m3170b("proto"), C0702b.m3170b("json"))));
        f20831g = new C4458a(strM23415a, null);
        f20832h = new C4458a(strM23415a2, strM23415a3);
    }

    public C4458a(String str, String str2) {
        this.f20833a = str;
        this.f20834b = str2;
    }

    /* JADX INFO: renamed from: c */
    public static C4458a m23398c(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            throw new IllegalArgumentException("Version marker missing from extras");
        }
        String[] strArrSplit = str.substring(2).split(Pattern.quote("\\"), 2);
        if (strArrSplit.length != 2) {
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        String str2 = strArrSplit[0];
        if (str2.isEmpty()) {
            throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            str3 = null;
        }
        return new C4458a(str2, str3);
    }

    @Override // p076I3.InterfaceC1120g
    /* JADX INFO: renamed from: a */
    public Set mo5044a() {
        return f20830f;
    }

    /* JADX INFO: renamed from: b */
    public byte[] m23399b() {
        String str = this.f20834b;
        if (str == null && this.f20833a == null) {
            return null;
        }
        String str2 = this.f20833a;
        if (str == null) {
            str = "";
        }
        return String.format("%s%s%s%s", "1$", str2, "\\", str).getBytes(Charset.forName("UTF-8"));
    }

    /* JADX INFO: renamed from: d */
    public String m23400d() {
        return this.f20834b;
    }

    /* JADX INFO: renamed from: e */
    public String m23401e() {
        return this.f20833a;
    }

    @Override // p076I3.InterfaceC1119f
    public byte[] getExtras() {
        return m23399b();
    }

    @Override // p076I3.InterfaceC1119f
    public String getName() {
        return "cct";
    }
}
