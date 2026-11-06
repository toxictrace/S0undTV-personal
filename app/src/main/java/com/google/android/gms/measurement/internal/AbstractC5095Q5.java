package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.EnumC4870p4;
import com.google.android.gms.internal.measurement.EnumC4879q4;
import java.util.Map;
import p095K4.AbstractC1397C;
import p095K4.AbstractC1451w;
import p095K4.AbstractC1453y;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.Q5 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5095Q5 {

    /* JADX INFO: renamed from: a */
    static final AbstractC1451w f22035a = AbstractC1451w.m6722I("Version", "GoogleConsent", "VendorConsent", "VendorLegitimateInterest", "gdprApplies", "EnableAdvertiserConsentMode", "PolicyVersion", "PurposeConsents", "PurposeOneTreatment", "Purpose1", "Purpose3", "Purpose4", "Purpose7", "CmpSdkID", "PublisherCC", "PublisherRestrictions1", "PublisherRestrictions3", "PublisherRestrictions4", "PublisherRestrictions7", "AuthorizePurpose1", "AuthorizePurpose3", "AuthorizePurpose4", "AuthorizePurpose7", "PurposeDiagnostics");

    /* JADX INFO: renamed from: a */
    static String m25349a(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getString(str, "");
        } catch (ClassCastException unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    static int m25350b(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getInt(str, -1);
        } catch (ClassCastException unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: c */
    static final boolean m25351c(EnumC4870p4 enumC4870p4, AbstractC1453y abstractC1453y, AbstractC1453y abstractC1453y2, AbstractC1397C abstractC1397C, char[] cArr, int i8, int i9, int i10, int i11, int i12, String str, String str2, String str3, boolean z8, boolean z9, boolean z10) {
        int i13;
        int i14;
        AbstractC1397C abstractC1397C2;
        String str4;
        EnumC5088P5 enumC5088P5;
        char c9;
        int iM25353e = m25353e(enumC4870p4, abstractC1453y, abstractC1453y2, abstractC1397C, cArr, i8, i9, i10, i11, i12, str, str2, str3, z8, z9, true);
        if (iM25353e > 0) {
            i14 = i10;
            if (i14 == 1) {
                i13 = i9;
                if (i13 != 1) {
                    i14 = 1;
                } else {
                    i13 = 1;
                    i14 = 1;
                }
            } else {
                i13 = i9;
            }
            cArr[iM25353e] = '2';
        } else {
            i13 = i9;
            i14 = i10;
        }
        if (m25357i(enumC4870p4, abstractC1453y, abstractC1453y2, abstractC1397C, cArr, i8, i13, i14, i11, i12, str, str2, str3, z8, z9, true) == EnumC4879q4.PURPOSE_RESTRICTION_NOT_ALLOWED) {
            c9 = '3';
        } else {
            int i15 = i12;
            if (enumC4870p4 == EnumC4870p4.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE) {
                abstractC1397C2 = abstractC1397C;
                str4 = str;
                if (i15 == 1) {
                    if (abstractC1397C2.contains(str4)) {
                        if (iM25353e > 0 && cArr[iM25353e] != '2') {
                            cArr[iM25353e] = '1';
                        }
                        return true;
                    }
                    i15 = 1;
                }
            } else {
                abstractC1397C2 = abstractC1397C;
                str4 = str;
            }
            if (abstractC1453y.containsKey(enumC4870p4) && (enumC5088P5 = (EnumC5088P5) abstractC1453y.get(enumC4870p4)) != null) {
                int iOrdinal = enumC5088P5.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        if (iOrdinal == 2) {
                            return m25357i(enumC4870p4, abstractC1453y, abstractC1453y2, abstractC1397C, cArr, i8, i13, i14, i11, i15, str, str2, str3, z8, z9, true) == EnumC4879q4.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST ? m25356h(enumC4870p4, abstractC1453y, abstractC1453y2, abstractC1397C, cArr, i8, i13, i14, i11, i15, str, str2, str3, z8, z9, true) : m25355g(enumC4870p4, abstractC1453y, abstractC1453y2, abstractC1397C, cArr, i8, i13, i14, i11, i15, str, str2, str3, z8, z9, true);
                        }
                        if (iOrdinal == 3) {
                            return m25357i(enumC4870p4, abstractC1453y, abstractC1453y2, abstractC1397C2, cArr, i8, i13, i14, i11, i15, str4, str2, str3, z8, z9, true) == EnumC4879q4.PURPOSE_RESTRICTION_REQUIRE_CONSENT ? m25355g(enumC4870p4, abstractC1453y, abstractC1453y2, abstractC1397C, cArr, i8, i13, i14, i11, i15, str, str2, str3, z8, z9, true) : m25356h(enumC4870p4, abstractC1453y, abstractC1453y2, abstractC1397C, cArr, i8, i13, i14, i11, i15, str, str2, str3, z8, z9, true);
                        }
                        c9 = '0';
                    } else if (m25357i(enumC4870p4, abstractC1453y, abstractC1453y2, abstractC1397C, cArr, i8, i13, i14, i11, i15, str, str2, str3, z8, z9, true) != EnumC4879q4.PURPOSE_RESTRICTION_REQUIRE_CONSENT) {
                        return m25356h(enumC4870p4, abstractC1453y, abstractC1453y2, abstractC1397C, cArr, i8, i13, i14, i11, i15, str, str2, str3, z8, z9, true);
                    }
                } else if (m25357i(enumC4870p4, abstractC1453y, abstractC1453y2, abstractC1397C, cArr, i8, i13, i14, i11, i15, str, str2, str3, z8, z9, true) != EnumC4879q4.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST) {
                    return m25355g(enumC4870p4, abstractC1453y, abstractC1453y2, abstractC1397C, cArr, i8, i13, i14, i11, i15, str, str2, str3, z8, z9, true);
                }
                c9 = '8';
            } else {
                c9 = '0';
            }
        }
        if (iM25353e <= 0 || cArr[iM25353e] == '2') {
            return false;
        }
        cArr[iM25353e] = c9;
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static final Map m25352d(AbstractC1453y abstractC1453y, AbstractC1453y abstractC1453y2, AbstractC1397C abstractC1397C, char[] cArr, int i8, int i9, int i10, int i11, int i12, String str, String str2, String str3, boolean z8, boolean z9, boolean z10) {
        if (!z10) {
            return AbstractC1453y.m6750j();
        }
        EnumC4870p4 enumC4870p4 = EnumC4870p4.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE;
        EnumC4879q4 enumC4879q4 = (EnumC4879q4) abstractC1453y2.get(enumC4870p4);
        EnumC4870p4 enumC4870p5 = EnumC4870p4.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE;
        EnumC4879q4 enumC4879q5 = (EnumC4879q4) abstractC1453y2.get(enumC4870p5);
        EnumC4870p4 enumC4870p6 = EnumC4870p4.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS;
        EnumC4879q4 enumC4879q6 = (EnumC4879q4) abstractC1453y2.get(enumC4870p6);
        EnumC4870p4 enumC4870p7 = EnumC4870p4.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE;
        EnumC4879q4 enumC4879q7 = (EnumC4879q4) abstractC1453y2.get(enumC4870p7);
        return AbstractC1453y.m6747a().m6765g("Version", "2").m6765g("VendorConsent", true != z8 ? "0" : "1").m6765g("VendorLegitimateInterest", true != z9 ? "0" : "1").m6765g("gdprApplies", i10 != 1 ? "0" : "1").m6765g("EnableAdvertiserConsentMode", i9 != 1 ? "0" : "1").m6765g("PolicyVersion", String.valueOf(i11)).m6765g("CmpSdkID", String.valueOf(i8)).m6765g("PurposeOneTreatment", i12 != 1 ? "0" : "1").m6765g("PublisherCC", str).m6765g("PublisherRestrictions1", String.valueOf(enumC4879q4 != null ? enumC4879q4.mo24464a() : EnumC4879q4.PURPOSE_RESTRICTION_UNDEFINED.mo24464a())).m6765g("PublisherRestrictions3", String.valueOf(enumC4879q5 != null ? enumC4879q5.mo24464a() : EnumC4879q4.PURPOSE_RESTRICTION_UNDEFINED.mo24464a())).m6765g("PublisherRestrictions4", String.valueOf(enumC4879q6 != null ? enumC4879q6.mo24464a() : EnumC4879q4.PURPOSE_RESTRICTION_UNDEFINED.mo24464a())).m6765g("PublisherRestrictions7", String.valueOf(enumC4879q7 != null ? enumC4879q7.mo24464a() : EnumC4879q4.PURPOSE_RESTRICTION_UNDEFINED.mo24464a())).m6768j(AbstractC1453y.m6752l("Purpose1", m25354f(enumC4870p4, abstractC1453y, abstractC1453y2, abstractC1397C, cArr, i8, i9, i10, i11, i12, str, str2, str3, z8, z9, true), "Purpose3", m25354f(enumC4870p5, abstractC1453y, abstractC1453y2, abstractC1397C, cArr, i8, i9, i10, i11, i12, str, str2, str3, z8, z9, true), "Purpose4", m25354f(enumC4870p6, abstractC1453y, abstractC1453y2, abstractC1397C, cArr, i8, i9, i10, i11, i12, str, str2, str3, z8, z9, true), "Purpose7", m25354f(enumC4870p7, abstractC1453y, abstractC1453y2, abstractC1397C, cArr, i8, i9, i10, i11, i12, str, str2, str3, z8, z9, true))).m6768j(AbstractC1453y.m6753m("AuthorizePurpose1", true != m25351c(enumC4870p4, abstractC1453y, abstractC1453y2, abstractC1397C, cArr, i8, i9, i10, i11, i12, str, str2, str3, z8, z9, true) ? "0" : "1", "AuthorizePurpose3", true != m25351c(enumC4870p5, abstractC1453y, abstractC1453y2, abstractC1397C, cArr, i8, i9, i10, i11, i12, str, str2, str3, z8, z9, true) ? "0" : "1", "AuthorizePurpose4", true != m25351c(enumC4870p6, abstractC1453y, abstractC1453y2, abstractC1397C, cArr, i8, i9, i10, i11, i12, str, str2, str3, z8, z9, true) ? "0" : "1", "AuthorizePurpose7", true != m25351c(enumC4870p7, abstractC1453y, abstractC1453y2, abstractC1397C, cArr, i8, i9, i10, i11, i12, str, str2, str3, z8, z9, true) ? "0" : "1", "PurposeDiagnostics", new String(cArr))).m6764d();
    }

    /* JADX INFO: renamed from: e */
    private static final int m25353e(EnumC4870p4 enumC4870p4, AbstractC1453y abstractC1453y, AbstractC1453y abstractC1453y2, AbstractC1397C abstractC1397C, char[] cArr, int i8, int i9, int i10, int i11, int i12, String str, String str2, String str3, boolean z8, boolean z9, boolean z10) {
        if (enumC4870p4 == EnumC4870p4.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE) {
            return 1;
        }
        if (enumC4870p4 == EnumC4870p4.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE) {
            return 2;
        }
        if (enumC4870p4 == EnumC4870p4.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS) {
            return 3;
        }
        return enumC4870p4 == EnumC4870p4.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE ? 4 : -1;
    }

    /* JADX INFO: renamed from: f */
    private static final String m25354f(EnumC4870p4 enumC4870p4, AbstractC1453y abstractC1453y, AbstractC1453y abstractC1453y2, AbstractC1397C abstractC1397C, char[] cArr, int i8, int i9, int i10, int i11, int i12, String str, String str2, String str3, boolean z8, boolean z9, boolean z10) {
        String strValueOf = "0";
        String strValueOf2 = (TextUtils.isEmpty(str2) || str2.length() < enumC4870p4.mo24464a()) ? "0" : String.valueOf(str2.charAt(enumC4870p4.mo24464a() - 1));
        if (!TextUtils.isEmpty(str3) && str3.length() >= enumC4870p4.mo24464a()) {
            strValueOf = String.valueOf(str3.charAt(enumC4870p4.mo24464a() - 1));
        }
        return String.valueOf(strValueOf2).concat(String.valueOf(strValueOf));
    }

    /* JADX INFO: renamed from: g */
    private static final boolean m25355g(EnumC4870p4 enumC4870p4, AbstractC1453y abstractC1453y, AbstractC1453y abstractC1453y2, AbstractC1397C abstractC1397C, char[] cArr, int i8, int i9, int i10, int i11, int i12, String str, String str2, String str3, boolean z8, boolean z9, boolean z10) {
        char c9;
        int iM25353e = m25353e(enumC4870p4, abstractC1453y, abstractC1453y2, abstractC1397C, cArr, i8, i9, i10, i11, i12, str, str2, str3, z8, z9, true);
        if (!z8) {
            c9 = '4';
        } else {
            if (str2.length() >= enumC4870p4.mo24464a()) {
                char cCharAt = str2.charAt(enumC4870p4.mo24464a() - 1);
                boolean z11 = cCharAt == '1';
                if (iM25353e > 0 && cArr[iM25353e] != '2') {
                    cArr[iM25353e] = cCharAt != '1' ? '6' : '1';
                }
                return z11;
            }
            c9 = '0';
        }
        if (iM25353e > 0 && cArr[iM25353e] != '2') {
            cArr[iM25353e] = c9;
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    private static final boolean m25356h(EnumC4870p4 enumC4870p4, AbstractC1453y abstractC1453y, AbstractC1453y abstractC1453y2, AbstractC1397C abstractC1397C, char[] cArr, int i8, int i9, int i10, int i11, int i12, String str, String str2, String str3, boolean z8, boolean z9, boolean z10) {
        char c9;
        int iM25353e = m25353e(enumC4870p4, abstractC1453y, abstractC1453y2, abstractC1397C, cArr, i8, i9, i10, i11, i12, str, str2, str3, z8, z9, true);
        if (!z9) {
            c9 = '5';
        } else {
            if (str3.length() >= enumC4870p4.mo24464a()) {
                char cCharAt = str3.charAt(enumC4870p4.mo24464a() - 1);
                boolean z11 = cCharAt == '1';
                if (iM25353e > 0 && cArr[iM25353e] != '2') {
                    cArr[iM25353e] = cCharAt != '1' ? '7' : '1';
                }
                return z11;
            }
            c9 = '0';
        }
        if (iM25353e > 0 && cArr[iM25353e] != '2') {
            cArr[iM25353e] = c9;
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    private static final EnumC4879q4 m25357i(EnumC4870p4 enumC4870p4, AbstractC1453y abstractC1453y, AbstractC1453y abstractC1453y2, AbstractC1397C abstractC1397C, char[] cArr, int i8, int i9, int i10, int i11, int i12, String str, String str2, String str3, boolean z8, boolean z9, boolean z10) {
        return (EnumC4879q4) abstractC1453y2.getOrDefault(enumC4870p4, EnumC4879q4.PURPOSE_RESTRICTION_UNDEFINED);
    }
}
