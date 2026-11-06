package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C4506A1;
import com.google.android.gms.internal.measurement.C4516B2;
import com.google.android.gms.internal.measurement.C4542E1;
import com.google.android.gms.internal.measurement.C4560G1;
import com.google.android.gms.internal.measurement.C4561G2;
import com.google.android.gms.internal.measurement.C4588J2;
import com.google.android.gms.internal.measurement.C4596K1;
import com.google.android.gms.internal.measurement.C4606L2;
import com.google.android.gms.internal.measurement.C4615M2;
import com.google.android.gms.internal.measurement.C4624N2;
import com.google.android.gms.internal.measurement.C4644P4;
import com.google.android.gms.internal.measurement.C4651Q2;
import com.google.android.gms.internal.measurement.C4659R2;
import com.google.android.gms.internal.measurement.C4709X2;
import com.google.android.gms.internal.measurement.C4717Y2;
import com.google.android.gms.internal.measurement.C4725Z2;
import com.google.android.gms.internal.measurement.C4739b;
import com.google.android.gms.internal.measurement.C4770e3;
import com.google.android.gms.internal.measurement.C4788g3;
import com.google.android.gms.internal.measurement.C4792g7;
import com.google.android.gms.internal.measurement.C4860o3;
import com.google.android.gms.internal.measurement.C4869p3;
import com.google.android.gms.internal.measurement.C4878q3;
import com.google.android.gms.internal.measurement.C4909t7;
import com.google.android.gms.internal.measurement.C4922v2;
import com.google.android.gms.internal.measurement.C4948y1;
import com.google.android.gms.internal.measurement.C4958z2;
import com.google.android.gms.internal.measurement.InterfaceC4510A5;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPOutputStream;
import p239a4.AbstractC3261n;
import p251b4.AbstractC4253b;
import p358m4.AbstractC6642P;
import p358m4.AbstractC6665w;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.u6 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5325u6 extends AbstractC5173b6 {
    C5325u6(C5293q6 c5293q6) {
        super(c5293q6);
    }

    /* JADX INFO: renamed from: A */
    private static final String m25798A(boolean z8, boolean z9, boolean z10) {
        StringBuilder sb = new StringBuilder();
        if (z8) {
            sb.append("Dynamic ");
        }
        if (z9) {
            sb.append("Sequence ");
        }
        if (z10) {
            sb.append("Session-Scoped ");
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: B */
    private static final Object m25799B(C4659R2 c4659r2) {
        if (c4659r2.m23958H()) {
            return c4659r2.m23959I();
        }
        if (c4659r2.m23960J()) {
            return Long.valueOf(c4659r2.m23961K());
        }
        if (c4659r2.m23964N()) {
            return Double.valueOf(c4659r2.m23965O());
        }
        if (c4659r2.m23967Q() > 0) {
            return m25809Y(c4659r2.m23966P());
        }
        return null;
    }

    /* JADX INFO: renamed from: C */
    private static final void m25800C(Uri.Builder builder, String[] strArr, Bundle bundle, Set set) {
        for (String str : strArr) {
            String[] strArrSplit = str.split(",");
            String str2 = strArrSplit[0];
            String str3 = strArrSplit[strArrSplit.length - 1];
            String string = bundle.getString(str2);
            if (string != null) {
                m25821z(builder, str3, string, set);
            }
        }
    }

    /* JADX INFO: renamed from: D */
    private static final void m25801D(StringBuilder sb, int i8, String str, C4770e3 c4770e3) {
        if (c4770e3 == null) {
            return;
        }
        m25820y(sb, 3);
        sb.append(str);
        sb.append(" {\n");
        if (c4770e3.m24486I() != 0) {
            m25820y(sb, 4);
            sb.append("results: ");
            int i9 = 0;
            for (Long l8 : c4770e3.m24485H()) {
                int i10 = i9 + 1;
                if (i9 != 0) {
                    sb.append(", ");
                }
                sb.append(l8);
                i9 = i10;
            }
            sb.append('\n');
        }
        if (c4770e3.m24484G() != 0) {
            m25820y(sb, 4);
            sb.append("status: ");
            int i11 = 0;
            for (Long l9 : c4770e3.m24483F()) {
                int i12 = i11 + 1;
                if (i11 != 0) {
                    sb.append(", ");
                }
                sb.append(l9);
                i11 = i12;
            }
            sb.append('\n');
        }
        if (c4770e3.m24488K() != 0) {
            m25820y(sb, 4);
            sb.append("dynamic_filter_timestamps: {");
            int i13 = 0;
            for (C4606L2 c4606l2 : c4770e3.m24487J()) {
                int i14 = i13 + 1;
                if (i13 != 0) {
                    sb.append(", ");
                }
                sb.append(c4606l2.m23763F() ? Integer.valueOf(c4606l2.m23764G()) : null);
                sb.append(":");
                sb.append(c4606l2.m23765H() ? Long.valueOf(c4606l2.m23766I()) : null);
                i13 = i14;
            }
            sb.append("}\n");
        }
        if (c4770e3.m24490M() != 0) {
            m25820y(sb, 4);
            sb.append("sequence_filter_timestamps: {");
            int i15 = 0;
            for (C4788g3 c4788g3 : c4770e3.m24489L()) {
                int i16 = i15 + 1;
                if (i15 != 0) {
                    sb.append(", ");
                }
                sb.append(c4788g3.m24594F() ? Integer.valueOf(c4788g3.m24595G()) : null);
                sb.append(": [");
                Iterator it = c4788g3.m24596H().iterator();
                int i17 = 0;
                while (it.hasNext()) {
                    long jLongValue = ((Long) it.next()).longValue();
                    int i18 = i17 + 1;
                    if (i17 != 0) {
                        sb.append(", ");
                    }
                    sb.append(jLongValue);
                    i17 = i18;
                }
                sb.append("]");
                i15 = i16;
            }
            sb.append("}\n");
        }
        m25820y(sb, 3);
        sb.append("}\n");
    }

    /* JADX INFO: renamed from: E */
    private static final void m25802E(StringBuilder sb, int i8, String str, Object obj) {
        if (obj == null) {
            return;
        }
        m25820y(sb, i8 + 1);
        sb.append(str);
        sb.append(": ");
        sb.append(obj);
        sb.append('\n');
    }

    /* JADX INFO: renamed from: F */
    private static final void m25803F(StringBuilder sb, int i8, String str, C4542E1 c4542e1) {
        String str2;
        if (c4542e1 == null) {
            return;
        }
        m25820y(sb, i8);
        sb.append(str);
        sb.append(" {\n");
        if (c4542e1.m23588F()) {
            int iM23597Q = c4542e1.m23597Q();
            if (iM23597Q == 1) {
                str2 = "UNKNOWN_COMPARISON_TYPE";
            } else if (iM23597Q == 2) {
                str2 = "LESS_THAN";
            } else if (iM23597Q != 3) {
                str2 = iM23597Q != 4 ? "BETWEEN" : "EQUAL";
            } else {
                str2 = "GREATER_THAN";
            }
            m25802E(sb, i8, "comparison_type", str2);
        }
        if (c4542e1.m23589G()) {
            m25802E(sb, i8, "match_as_float", Boolean.valueOf(c4542e1.m23590H()));
        }
        if (c4542e1.m23591I()) {
            m25802E(sb, i8, "comparison_value", c4542e1.m23592J());
        }
        if (c4542e1.m23593K()) {
            m25802E(sb, i8, "min_comparison_value", c4542e1.m23594L());
        }
        if (c4542e1.m23595M()) {
            m25802E(sb, i8, "max_comparison_value", c4542e1.m23596N());
        }
        m25820y(sb, i8);
        sb.append("}\n");
    }

    /* JADX INFO: renamed from: O */
    static boolean m25804O(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    /* JADX INFO: renamed from: P */
    static boolean m25805P(List list, int i8) {
        if (i8 < list.size() * 64) {
            return ((1 << (i8 % 64)) & ((Long) list.get(i8 / 64)).longValue()) != 0;
        }
        return false;
    }

    /* JADX INFO: renamed from: Q */
    static List m25806Q(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i8 = 0; i8 < length; i8++) {
            long j8 = 0;
            for (int i9 = 0; i9 < 64; i9++) {
                int i10 = (i8 * 64) + i9;
                if (i10 >= bitSet.length()) {
                    break;
                }
                if (bitSet.get(i10)) {
                    j8 |= 1 << i9;
                }
            }
            arrayList.add(Long.valueOf(j8));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: W */
    static InterfaceC4510A5 m25807W(InterfaceC4510A5 interfaceC4510A5, byte[] bArr) {
        C4644P4 c4644p4M23927a = C4644P4.m23927a();
        return c4644p4M23927a != null ? interfaceC4510A5.mo23524m(bArr, c4644p4M23927a) : interfaceC4510A5.mo23526v(bArr);
    }

    /* JADX INFO: renamed from: X */
    static int m25808X(C4717Y2 c4717y2, String str) {
        for (int i8 = 0; i8 < c4717y2.m24131Y0(); i8++) {
            if (str.equals(c4717y2.m24133Z0(i8).m24719H())) {
                return i8;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: Y */
    static Bundle[] m25809Y(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C4659R2 c4659r2 = (C4659R2) it.next();
            if (c4659r2 != null) {
                Bundle bundle = new Bundle();
                for (C4659R2 c4659r3 : c4659r2.m23966P()) {
                    if (c4659r3.m23958H()) {
                        bundle.putString(c4659r3.m23957G(), c4659r3.m23959I());
                    } else if (c4659r3.m23960J()) {
                        bundle.putLong(c4659r3.m23957G(), c4659r3.m23961K());
                    } else if (c4659r3.m23964N()) {
                        bundle.putDouble(c4659r3.m23957G(), c4659r3.m23965O());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    /* JADX INFO: renamed from: o */
    static final void m25810o(C4615M2 c4615m2, String str, Object obj) {
        List listM23804w = c4615m2.m23804w();
        int i8 = 0;
        while (true) {
            if (i8 >= listM23804w.size()) {
                i8 = -1;
                break;
            } else if (str.equals(((C4659R2) listM23804w.get(i8)).m23957G())) {
                break;
            } else {
                i8++;
            }
        }
        C4651Q2 c4651q2M23953R = C4659R2.m23953R();
        c4651q2M23953R.m23940x(str);
        c4651q2M23953R.m23931B(((Long) obj).longValue());
        if (i8 >= 0) {
            c4615m2.m23790A(i8, c4651q2M23953R);
        } else {
            c4615m2.m23792C(c4651q2M23953R);
        }
    }

    /* JADX INFO: renamed from: p */
    static final boolean m25811p(C5015G c5015g, C4982B6 c4982b6) {
        AbstractC3261n.m14643j(c5015g);
        AbstractC3261n.m14643j(c4982b6);
        return !TextUtils.isEmpty(c4982b6.f21768o);
    }

    /* JADX INFO: renamed from: q */
    static final Bundle m25812q(List list) {
        Bundle bundle = new Bundle();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C4659R2 c4659r2 = (C4659R2) it.next();
            String strM23957G = c4659r2.m23957G();
            if (c4659r2.m23964N()) {
                bundle.putDouble(strM23957G, c4659r2.m23965O());
            } else if (c4659r2.m23962L()) {
                bundle.putFloat(strM23957G, c4659r2.m23963M());
            } else if (c4659r2.m23958H()) {
                bundle.putString(strM23957G, c4659r2.m23959I());
            } else if (c4659r2.m23960J()) {
                bundle.putLong(strM23957G, c4659r2.m23961K());
            }
        }
        return bundle;
    }

    /* JADX INFO: renamed from: r */
    static final C4659R2 m25813r(C4624N2 c4624n2, String str) {
        for (C4659R2 c4659r2 : c4624n2.m23855F()) {
            if (c4659r2.m23957G().equals(str)) {
                return c4659r2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    static final Map m25814s(C4624N2 c4624n2, String... strArr) {
        Object objM25799B;
        HashMap map = new HashMap();
        for (C4659R2 c4659r2 : c4624n2.m23855F()) {
            if (Arrays.asList(strArr).contains(c4659r2.m23957G()) && (objM25799B = m25799B(c4659r2)) != null) {
                map.put(c4659r2.m23957G(), objM25799B);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: t */
    static final Map m25815t(C4624N2 c4624n2, String str) {
        Object objM25799B;
        HashMap map = new HashMap();
        for (C4659R2 c4659r2 : c4624n2.m23855F()) {
            if (c4659r2.m23957G().startsWith("gad_") && (objM25799B = m25799B(c4659r2)) != null) {
                map.put(c4659r2.m23957G(), objM25799B);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: u */
    static final Object m25816u(C4624N2 c4624n2, String str) {
        C4659R2 c4659r2M25813r = m25813r(c4624n2, str);
        if (c4659r2M25813r == null) {
            return null;
        }
        return m25799B(c4659r2M25813r);
    }

    /* JADX INFO: renamed from: v */
    static final Object m25817v(C4624N2 c4624n2, String str, Object obj) {
        Object objM25816u = m25816u(c4624n2, str);
        return objM25816u == null ? obj : objM25816u;
    }

    /* JADX INFO: renamed from: w */
    private final void m25818w(StringBuilder sb, int i8, List list) {
        if (list == null) {
            return;
        }
        int i9 = i8 + 1;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C4659R2 c4659r2 = (C4659R2) it.next();
            if (c4659r2 != null) {
                m25820y(sb, i9);
                sb.append("param {\n");
                m25802E(sb, i9, "name", c4659r2.m23956F() ? this.f21719a.m25398D().m25512b(c4659r2.m23957G()) : null);
                m25802E(sb, i9, "string_value", c4659r2.m23958H() ? c4659r2.m23959I() : null);
                m25802E(sb, i9, "int_value", c4659r2.m23960J() ? Long.valueOf(c4659r2.m23961K()) : null);
                m25802E(sb, i9, "double_value", c4659r2.m23964N() ? Double.valueOf(c4659r2.m23965O()) : null);
                if (c4659r2.m23967Q() > 0) {
                    m25818w(sb, i9, c4659r2.m23966P());
                }
                m25820y(sb, i9);
                sb.append("}\n");
            }
        }
    }

    /* JADX INFO: renamed from: x */
    private final void m25819x(StringBuilder sb, int i8, C4506A1 c4506a1) {
        String str;
        if (c4506a1 == null) {
            return;
        }
        m25820y(sb, i8);
        sb.append("filter {\n");
        if (c4506a1.m23514J()) {
            m25802E(sb, i8, "complement", Boolean.valueOf(c4506a1.m23515K()));
        }
        if (c4506a1.m23516L()) {
            m25802E(sb, i8, "param_name", this.f21719a.m25398D().m25512b(c4506a1.m23517M()));
        }
        if (c4506a1.m23510F()) {
            int i9 = i8 + 1;
            C4596K1 c4596k1M23511G = c4506a1.m23511G();
            if (c4596k1M23511G != null) {
                m25820y(sb, i9);
                sb.append("string_filter {\n");
                if (c4596k1M23511G.m23735F()) {
                    switch (c4596k1M23511G.m23742O()) {
                        case 1:
                            str = "UNKNOWN_MATCH_TYPE";
                            break;
                        case 2:
                            str = "REGEXP";
                            break;
                        case 3:
                            str = "BEGINS_WITH";
                            break;
                        case 4:
                            str = "ENDS_WITH";
                            break;
                        case 5:
                            str = "PARTIAL";
                            break;
                        case 6:
                            str = "EXACT";
                            break;
                        default:
                            str = "IN_LIST";
                            break;
                    }
                    m25802E(sb, i9, "match_type", str);
                }
                if (c4596k1M23511G.m23736G()) {
                    m25802E(sb, i9, "expression", c4596k1M23511G.m23737H());
                }
                if (c4596k1M23511G.m23738I()) {
                    m25802E(sb, i9, "case_sensitive", Boolean.valueOf(c4596k1M23511G.m23739J()));
                }
                if (c4596k1M23511G.m23741L() > 0) {
                    m25820y(sb, i8 + 2);
                    sb.append("expression_list {\n");
                    for (String str2 : c4596k1M23511G.m23740K()) {
                        m25820y(sb, i8 + 3);
                        sb.append(str2);
                        sb.append("\n");
                    }
                    sb.append("}\n");
                }
                m25820y(sb, i9);
                sb.append("}\n");
            }
        }
        if (c4506a1.m23512H()) {
            m25803F(sb, i8 + 1, "number_filter", c4506a1.m23513I());
        }
        m25820y(sb, i8);
        sb.append("}\n");
    }

    /* JADX INFO: renamed from: y */
    private static final void m25820y(StringBuilder sb, int i8) {
        for (int i9 = 0; i9 < i8; i9++) {
            sb.append("  ");
        }
    }

    /* JADX INFO: renamed from: z */
    private static final void m25821z(Uri.Builder builder, String str, String str2, Set set) {
        if (set.contains(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        builder.appendQueryParameter(str, str2);
    }

    /* JADX INFO: renamed from: G */
    final void m25822G(C4869p3 c4869p3, Object obj) {
        AbstractC3261n.m14643j(obj);
        c4869p3.m24706z();
        c4869p3.m24700B();
        c4869p3.m24702D();
        if (obj instanceof String) {
            c4869p3.m24705y((String) obj);
            return;
        }
        if (obj instanceof Long) {
            c4869p3.m24699A(((Long) obj).longValue());
        } else if (obj instanceof Double) {
            c4869p3.m24701C(((Double) obj).doubleValue());
        } else {
            this.f21719a.mo25154a().m25587o().m25571b("Ignoring invalid (type) user attribute value", obj);
        }
    }

    /* JADX INFO: renamed from: H */
    final void m25823H(C4651Q2 c4651q2, Object obj) {
        AbstractC3261n.m14643j(obj);
        c4651q2.m23930A();
        c4651q2.m23932C();
        c4651q2.m23934E();
        c4651q2.m23938I();
        if (obj instanceof String) {
            c4651q2.m23942z((String) obj);
            return;
        }
        if (obj instanceof Long) {
            c4651q2.m23931B(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            c4651q2.m23933D(((Double) obj).doubleValue());
            return;
        }
        if (!(obj instanceof Bundle[])) {
            this.f21719a.mo25154a().m25587o().m25571b("Ignoring invalid (type) event param value", obj);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : (Bundle[]) obj) {
            if (bundle != null) {
                C4651Q2 c4651q2M23953R = C4659R2.m23953R();
                for (String str : bundle.keySet()) {
                    C4651Q2 c4651q2M23953R2 = C4659R2.m23953R();
                    c4651q2M23953R2.m23940x(str);
                    Object obj2 = bundle.get(str);
                    if (obj2 instanceof Long) {
                        c4651q2M23953R2.m23931B(((Long) obj2).longValue());
                    } else if (obj2 instanceof String) {
                        c4651q2M23953R2.m23942z((String) obj2);
                    } else if (obj2 instanceof Double) {
                        c4651q2M23953R2.m23933D(((Double) obj2).doubleValue());
                    }
                    c4651q2M23953R.m23936G(c4651q2M23953R2);
                }
                if (c4651q2M23953R.m23935F() > 0) {
                    arrayList.add((C4659R2) c4651q2M23953R.m24373s());
                }
            }
        }
        c4651q2.m23937H(arrayList);
    }

    /* JADX INFO: renamed from: I */
    final C5108S5 m25824I(String str, C4717Y2 c4717y2, C4615M2 c4615m2, String str2) {
        int iIndexOf;
        C4792g7.m24609a();
        C5140X2 c5140x2 = this.f21719a;
        if (!c5140x2.m25422w().m25536H(str, AbstractC5185d2.f22282Q0)) {
            return null;
        }
        long jMo23442a = c5140x2.mo25158f().mo23442a();
        Set setM32165a = AbstractC6642P.m32165a(c5140x2.m25422w().m25531C(str, AbstractC5185d2.f22356v0).split(","));
        C5293q6 c5293q6 = this.f22118b;
        C5189d6 c5189d6M25629C0 = c5293q6.m25629C0();
        String strM25345x = c5189d6M25629C0.f22118b.m25631D0().m25345x(str);
        Uri.Builder builder = new Uri.Builder();
        C5140X2 c5140x3 = c5189d6M25629C0.f21719a;
        builder.scheme(c5140x3.m25422w().m25531C(str, AbstractC5185d2.f22342o0));
        if (TextUtils.isEmpty(strM25345x)) {
            builder.authority(c5140x3.m25422w().m25531C(str, AbstractC5185d2.f22344p0));
        } else {
            String strM25531C = c5140x3.m25422w().m25531C(str, AbstractC5185d2.f22344p0);
            StringBuilder sb = new StringBuilder(String.valueOf(strM25345x).length() + 1 + String.valueOf(strM25531C).length());
            sb.append(strM25345x);
            sb.append(".");
            sb.append(strM25531C);
            builder.authority(sb.toString());
        }
        builder.path(c5140x3.m25422w().m25531C(str, AbstractC5185d2.f22346q0));
        m25821z(builder, "gmp_app_id", c4717y2.m24163q0(), setM32165a);
        c5140x2.m25422w().m25529A();
        m25821z(builder, "gmp_version", String.valueOf(133005L), setM32165a);
        String strM24116R = c4717y2.m24116R();
        C5254m c5254mM25422w = c5140x2.m25422w();
        C5177c2 c5177c2 = AbstractC5185d2.f22288T0;
        if (c5254mM25422w.m25536H(str, c5177c2) && c5293q6.m25631D0().m25332N(str)) {
            strM24116R = "";
        }
        m25821z(builder, "app_instance_id", strM24116R, setM32165a);
        m25821z(builder, "rdid", c4717y2.m24104L(), setM32165a);
        m25821z(builder, "bundle_id", c4717y2.m24094G(), setM32165a);
        String strM23796G = c4615m2.m23796G();
        String strM32176a = AbstractC6665w.m32176a(strM23796G);
        if (true != TextUtils.isEmpty(strM32176a)) {
            strM23796G = strM32176a;
        }
        m25821z(builder, "app_event_name", strM23796G, setM32165a);
        m25821z(builder, "app_version", String.valueOf(c4717y2.m24170w0()), setM32165a);
        String strM24175z = c4717y2.m24175z();
        if (c5140x2.m25422w().m25536H(str, c5177c2) && c5293q6.m25631D0().m25329K(str) && !TextUtils.isEmpty(strM24175z) && (iIndexOf = strM24175z.indexOf(".")) != -1) {
            strM24175z = strM24175z.substring(0, iIndexOf);
        }
        m25821z(builder, "os_version", strM24175z, setM32165a);
        m25821z(builder, "timestamp", String.valueOf(c4615m2.m23799J()), setM32165a);
        if (c4717y2.m24110O()) {
            m25821z(builder, "lat", "1", setM32165a);
        }
        m25821z(builder, "privacy_sandbox_version", String.valueOf(c4717y2.m24140d0()), setM32165a);
        m25821z(builder, "trigger_uri_source", "1", setM32165a);
        m25821z(builder, "trigger_uri_timestamp", String.valueOf(jMo23442a), setM32165a);
        m25821z(builder, "request_uuid", str2, setM32165a);
        List<C4659R2> listM23804w = c4615m2.m23804w();
        Bundle bundle = new Bundle();
        for (C4659R2 c4659r2 : listM23804w) {
            String strM23957G = c4659r2.m23957G();
            if (c4659r2.m23964N()) {
                bundle.putString(strM23957G, String.valueOf(c4659r2.m23965O()));
            } else if (c4659r2.m23962L()) {
                bundle.putString(strM23957G, String.valueOf(c4659r2.m23963M()));
            } else if (c4659r2.m23958H()) {
                bundle.putString(strM23957G, c4659r2.m23959I());
            } else if (c4659r2.m23960J()) {
                bundle.putString(strM23957G, String.valueOf(c4659r2.m23961K()));
            }
        }
        m25800C(builder, c5140x2.m25422w().m25531C(str, AbstractC5185d2.f22354u0).split("\\|"), bundle, setM32165a);
        List<C4878q3> listM24129X0 = c4717y2.m24129X0();
        Bundle bundle2 = new Bundle();
        for (C4878q3 c4878q3 : listM24129X0) {
            String strM24719H = c4878q3.m24719H();
            if (c4878q3.m24726O()) {
                bundle2.putString(strM24719H, String.valueOf(c4878q3.m24727P()));
            } else if (c4878q3.m24724M()) {
                bundle2.putString(strM24719H, String.valueOf(c4878q3.m24725N()));
            } else if (c4878q3.m24720I()) {
                bundle2.putString(strM24719H, c4878q3.m24721J());
            } else if (c4878q3.m24722K()) {
                bundle2.putString(strM24719H, String.valueOf(c4878q3.m24723L()));
            }
        }
        m25800C(builder, c5140x2.m25422w().m25531C(str, AbstractC5185d2.f22352t0).split("\\|"), bundle2, setM32165a);
        m25821z(builder, "dma", true != c4717y2.m24132Z() ? "0" : "1", setM32165a);
        if (!c4717y2.m24136b0().isEmpty()) {
            m25821z(builder, "dma_cps", c4717y2.m24136b0(), setM32165a);
        }
        if (c4717y2.m24148h0()) {
            C4922v2 c4922v2M24150i0 = c4717y2.m24150i0();
            if (!c4922v2M24150i0.m25004Q().isEmpty()) {
                m25821z(builder, "dl_gclid", c4922v2M24150i0.m25004Q(), setM32165a);
            }
            if (!c4922v2M24150i0.m25006S().isEmpty()) {
                m25821z(builder, "dl_gbraid", c4922v2M24150i0.m25006S(), setM32165a);
            }
            if (!c4922v2M24150i0.m25008U().isEmpty()) {
                m25821z(builder, "dl_gs", c4922v2M24150i0.m25008U(), setM32165a);
            }
            if (c4922v2M24150i0.m25010W() > 0) {
                m25821z(builder, "dl_ss_ts", String.valueOf(c4922v2M24150i0.m25010W()), setM32165a);
            }
            if (!c4922v2M24150i0.m25012Y().isEmpty()) {
                m25821z(builder, "mr_gclid", c4922v2M24150i0.m25012Y(), setM32165a);
            }
            if (!c4922v2M24150i0.m25014a0().isEmpty()) {
                m25821z(builder, "mr_gbraid", c4922v2M24150i0.m25014a0(), setM32165a);
            }
            if (!c4922v2M24150i0.m25016c0().isEmpty()) {
                m25821z(builder, "mr_gs", c4922v2M24150i0.m25016c0(), setM32165a);
            }
            if (c4922v2M24150i0.m25018e0() > 0) {
                m25821z(builder, "mr_click_ts", String.valueOf(c4922v2M24150i0.m25018e0()), setM32165a);
            }
        }
        return new C5108S5(builder.build().toString(), jMo23442a, 1);
    }

    /* JADX INFO: renamed from: J */
    final C4624N2 m25825J(C4975B c4975b) {
        C4615M2 c4615m2M23852P = C4624N2.m23852P();
        c4615m2M23852P.m23802M(c4975b.f21737e);
        C4999E c4999e = c4975b.f21738f;
        C4991D c4991d = new C4991D(c4999e);
        while (c4991d.hasNext()) {
            String next = c4991d.next();
            C4651Q2 c4651q2M23953R = C4659R2.m23953R();
            c4651q2M23953R.m23940x(next);
            Object objM25213d = c4999e.m25213d(next);
            AbstractC3261n.m14643j(objM25213d);
            m25823H(c4651q2M23953R, objM25213d);
            c4615m2M23852P.m23792C(c4651q2M23953R);
        }
        String str = c4975b.f21735c;
        if (!TextUtils.isEmpty(str) && c4999e.m25213d("_o") == null) {
            C4651Q2 c4651q2M23953R2 = C4659R2.m23953R();
            c4651q2M23953R2.m23940x("_o");
            c4651q2M23953R2.m23942z(str);
            c4615m2M23852P.m23791B((C4659R2) c4651q2M23953R2.m24373s());
        }
        return (C4624N2) c4615m2M23852P.m24373s();
    }

    /* JADX INFO: renamed from: K */
    final String m25826K(C4709X2 c4709x2) {
        String str;
        String str2;
        String str3;
        C4958z2 c4958z2M24291Z0;
        if (c4709x2 == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nbatch {\n");
        if (c4709x2.m24060K()) {
            m25802E(sb, 0, "upload_subdomain", c4709x2.m24061L());
        }
        if (c4709x2.m24058I()) {
            m25802E(sb, 0, "sgtm_join_id", c4709x2.m24059J());
        }
        for (C4725Z2 c4725z2 : c4709x2.m24055F()) {
            if (c4725z2 != null) {
                m25820y(sb, 1);
                sb.append("bundle {\n");
                if (c4725z2.m24308f0()) {
                    m25802E(sb, 1, "protocol_version", Integer.valueOf(c4725z2.m24312g1()));
                }
                C4909t7.m24928a();
                C5140X2 c5140x2 = this.f21719a;
                if (c5140x2.m25422w().m25536H(c4725z2.m24228F(), AbstractC5185d2.f22276N0) && c4725z2.m24252M0()) {
                    m25802E(sb, 1, "session_stitching_token", c4725z2.m24255N0());
                }
                m25802E(sb, 1, "platform", c4725z2.m24215A2());
                if (c4725z2.m24236H()) {
                    m25802E(sb, 1, "gmp_version", Long.valueOf(c4725z2.m24239I()));
                }
                if (c4725z2.m24242J()) {
                    m25802E(sb, 1, "uploading_gmp_version", Long.valueOf(c4725z2.m24245K()));
                }
                if (c4725z2.m24240I0()) {
                    m25802E(sb, 1, "dynamite_version", Long.valueOf(c4725z2.m24243J0()));
                }
                if (c4725z2.m24296b0()) {
                    m25802E(sb, 1, "config_version", Long.valueOf(c4725z2.m24299c0()));
                }
                m25802E(sb, 1, "gmp_app_id", c4725z2.m24275U());
                m25802E(sb, 1, "app_id", c4725z2.m24228F());
                m25802E(sb, 1, "app_version", c4725z2.m24232G());
                if (c4725z2.m24290Z()) {
                    m25802E(sb, 1, "app_version_major", Integer.valueOf(c4725z2.m24293a0()));
                }
                m25802E(sb, 1, "firebase_instance_id", c4725z2.m24287Y());
                if (c4725z2.m24260P()) {
                    m25802E(sb, 1, "dev_cert_hash", Long.valueOf(c4725z2.m24263Q()));
                }
                m25802E(sb, 1, "app_store", c4725z2.m24235G2());
                if (c4725z2.m24338q2()) {
                    m25802E(sb, 1, "upload_timestamp_millis", Long.valueOf(c4725z2.m24341r2()));
                }
                if (c4725z2.m24344s2()) {
                    m25802E(sb, 1, "start_timestamp_millis", Long.valueOf(c4725z2.m24347t2()));
                }
                if (c4725z2.m24350u2()) {
                    m25802E(sb, 1, "end_timestamp_millis", Long.valueOf(c4725z2.m24353v2()));
                }
                if (c4725z2.m24356w2()) {
                    m25802E(sb, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(c4725z2.m24359x2()));
                }
                if (c4725z2.m24362y2()) {
                    m25802E(sb, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(c4725z2.m24365z2()));
                }
                m25802E(sb, 1, "app_instance_id", c4725z2.m24257O());
                m25802E(sb, 1, "resettable_device_id", c4725z2.m24248L());
                m25802E(sb, 1, "ds_id", c4725z2.m24305e0());
                if (c4725z2.m24251M()) {
                    m25802E(sb, 1, "limited_ad_tracking", Boolean.valueOf(c4725z2.m24254N()));
                }
                m25802E(sb, 1, "os_version", c4725z2.m24218B2());
                m25802E(sb, 1, "device_model", c4725z2.m24221C2());
                m25802E(sb, 1, "user_default_language", c4725z2.m24224D2());
                if (c4725z2.m24227E2()) {
                    m25802E(sb, 1, "time_zone_offset_minutes", Integer.valueOf(c4725z2.m24231F2()));
                }
                if (c4725z2.m24266R()) {
                    m25802E(sb, 1, "bundle_sequential_index", Integer.valueOf(c4725z2.m24269S()));
                }
                if (c4725z2.m24294a1()) {
                    m25802E(sb, 1, "delivery_index", Integer.valueOf(c4725z2.m24297b1()));
                }
                if (c4725z2.m24278V()) {
                    m25802E(sb, 1, "service_upload", Boolean.valueOf(c4725z2.m24281W()));
                }
                m25802E(sb, 1, "health_monitor", c4725z2.m24272T());
                if (c4725z2.m24233G0()) {
                    m25802E(sb, 1, "retry_counter", Integer.valueOf(c4725z2.m24237H0()));
                }
                if (c4725z2.m24246K0()) {
                    m25802E(sb, 1, "consent_signals", c4725z2.m24249L0());
                }
                if (c4725z2.m24273T0()) {
                    m25802E(sb, 1, "is_dma_region", Boolean.valueOf(c4725z2.m24276U0()));
                }
                if (c4725z2.m24279V0()) {
                    m25802E(sb, 1, "core_platform_services", c4725z2.m24282W0());
                }
                if (c4725z2.m24267R0()) {
                    m25802E(sb, 1, "consent_diagnostics", c4725z2.m24270S0());
                }
                if (c4725z2.m24258O0()) {
                    m25802E(sb, 1, "target_os_version", Long.valueOf(c4725z2.m24261P0()));
                }
                C4792g7.m24609a();
                if (c5140x2.m25422w().m25536H(c4725z2.m24228F(), AbstractC5185d2.f22282Q0)) {
                    m25802E(sb, 1, "ad_services_version", Integer.valueOf(c4725z2.m24285X0()));
                    if (c4725z2.m24288Y0() && (c4958z2M24291Z0 = c4725z2.m24291Z0()) != null) {
                        m25820y(sb, 2);
                        sb.append("attribution_eligibility_status {\n");
                        m25802E(sb, 2, "eligible", Boolean.valueOf(c4958z2M24291Z0.m25113F()));
                        m25802E(sb, 2, "no_access_adservices_attribution_permission", Boolean.valueOf(c4958z2M24291Z0.m25114G()));
                        m25802E(sb, 2, "pre_r", Boolean.valueOf(c4958z2M24291Z0.m25115H()));
                        m25802E(sb, 2, "r_extensions_too_old", Boolean.valueOf(c4958z2M24291Z0.m25116I()));
                        m25802E(sb, 2, "adservices_extension_too_old", Boolean.valueOf(c4958z2M24291Z0.m25117J()));
                        m25802E(sb, 2, "ad_storage_not_allowed", Boolean.valueOf(c4958z2M24291Z0.m25118K()));
                        m25802E(sb, 2, "measurement_manager_disabled", Boolean.valueOf(c4958z2M24291Z0.m25119L()));
                        m25820y(sb, 2);
                        sb.append("}\n");
                    }
                }
                if (c4725z2.m24300c1()) {
                    C4922v2 c4922v2M24303d1 = c4725z2.m24303d1();
                    m25820y(sb, 2);
                    sb.append("ad_campaign_info {\n");
                    if (c4922v2M24303d1.m25003P()) {
                        m25802E(sb, 2, "deep_link_gclid", c4922v2M24303d1.m25004Q());
                    }
                    if (c4922v2M24303d1.m25005R()) {
                        m25802E(sb, 2, "deep_link_gbraid", c4922v2M24303d1.m25006S());
                    }
                    if (c4922v2M24303d1.m25007T()) {
                        m25802E(sb, 2, "deep_link_gad_source", c4922v2M24303d1.m25008U());
                    }
                    if (c4922v2M24303d1.m25009V()) {
                        m25802E(sb, 2, "deep_link_session_millis", Long.valueOf(c4922v2M24303d1.m25010W()));
                    }
                    if (c4922v2M24303d1.m25011X()) {
                        m25802E(sb, 2, "market_referrer_gclid", c4922v2M24303d1.m25012Y());
                    }
                    if (c4922v2M24303d1.m25013Z()) {
                        m25802E(sb, 2, "market_referrer_gbraid", c4922v2M24303d1.m25014a0());
                    }
                    if (c4922v2M24303d1.m25015b0()) {
                        m25802E(sb, 2, "market_referrer_gad_source", c4922v2M24303d1.m25016c0());
                    }
                    if (c4922v2M24303d1.m25017d0()) {
                        m25802E(sb, 2, "market_referrer_click_millis", Long.valueOf(c4922v2M24303d1.m25018e0()));
                    }
                    m25820y(sb, 2);
                    sb.append("}\n");
                }
                if (c4725z2.m24311g0()) {
                    m25802E(sb, 1, "batching_timestamp_millis", Long.valueOf(c4725z2.m24314h0()));
                }
                if (c4725z2.m24306e1()) {
                    C4860o3 c4860o3M24309f1 = c4725z2.m24309f1();
                    m25820y(sb, 2);
                    sb.append("sgtm_diagnostics {\n");
                    int iM24684K = c4860o3M24309f1.m24684K();
                    if (iM24684K == 1) {
                        str2 = "UPLOAD_TYPE_UNKNOWN";
                    } else if (iM24684K == 2) {
                        str2 = "GA_UPLOAD";
                    } else if (iM24684K != 3) {
                        str2 = iM24684K != 4 ? "SDK_SERVICE_UPLOAD" : "PACKAGE_SERVICE_UPLOAD";
                    } else {
                        str2 = "SDK_CLIENT_UPLOAD";
                    }
                    m25802E(sb, 2, "upload_type", str2);
                    m25802E(sb, 2, "client_upload_eligibility", c4860o3M24309f1.m24682F().name());
                    int iM24685L = c4860o3M24309f1.m24685L();
                    if (iM24685L == 1) {
                        str3 = "SERVICE_UPLOAD_ELIGIBILITY_UNKNOWN";
                    } else if (iM24685L == 2) {
                        str3 = "SERVICE_UPLOAD_ELIGIBLE";
                    } else if (iM24685L == 3) {
                        str3 = "NOT_IN_ROLLOUT";
                    } else if (iM24685L != 4) {
                        str3 = iM24685L != 5 ? "NON_PLAY_MISSING_SGTM_SERVER_URL" : "MISSING_SGTM_PROXY_INFO";
                    } else {
                        str3 = "MISSING_SGTM_SETTINGS";
                    }
                    m25802E(sb, 2, "service_upload_eligibility", str3);
                    m25820y(sb, 2);
                    sb.append("}\n");
                }
                if (c4725z2.m24317i0()) {
                    C4588J2 c4588j2M24319j0 = c4725z2.m24319j0();
                    m25820y(sb, 2);
                    sb.append("consent_info_extra {\n");
                    for (C4561G2 c4561g2 : c4588j2M24319j0.m23701F()) {
                        m25820y(sb, 3);
                        sb.append("limited_data_modes {\n");
                        int iM23673H = c4561g2.m23673H();
                        if (iM23673H == 1) {
                            str = "CONSENT_TYPE_UNSPECIFIED";
                        } else if (iM23673H == 2) {
                            str = "AD_STORAGE";
                        } else if (iM23673H != 3) {
                            str = iM23673H != 4 ? "AD_PERSONALIZATION" : "AD_USER_DATA";
                        } else {
                            str = "ANALYTICS_STORAGE";
                        }
                        m25802E(sb, 3, "type", str);
                        int iM23674I = c4561g2.m23674I();
                        m25802E(sb, 3, "mode", iM23674I != 1 ? iM23674I != 2 ? "NO_DATA_MODE" : "LIMITED_MODE" : "NOT_LIMITED");
                        m25820y(sb, 3);
                        sb.append("}\n");
                    }
                    m25820y(sb, 2);
                    sb.append("}\n");
                }
                List<C4878q3> listM24329n2 = c4725z2.m24329n2();
                if (listM24329n2 != null) {
                    for (C4878q3 c4878q3 : listM24329n2) {
                        if (c4878q3 != null) {
                            m25820y(sb, 2);
                            sb.append("user_property {\n");
                            m25802E(sb, 2, "set_timestamp_millis", c4878q3.m24717F() ? Long.valueOf(c4878q3.m24718G()) : null);
                            m25802E(sb, 2, "name", c5140x2.m25398D().m25513c(c4878q3.m24719H()));
                            m25802E(sb, 2, "string_value", c4878q3.m24721J());
                            m25802E(sb, 2, "int_value", c4878q3.m24722K() ? Long.valueOf(c4878q3.m24723L()) : null);
                            m25802E(sb, 2, "double_value", c4878q3.m24726O() ? Double.valueOf(c4878q3.m24727P()) : null);
                            m25820y(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                List<C4516B2> listM24284X = c4725z2.m24284X();
                if (listM24284X != null) {
                    for (C4516B2 c4516b2 : listM24284X) {
                        if (c4516b2 != null) {
                            m25820y(sb, 2);
                            sb.append("audience_membership {\n");
                            if (c4516b2.m23534F()) {
                                m25802E(sb, 2, "audience_id", Integer.valueOf(c4516b2.m23535G()));
                            }
                            if (c4516b2.m23539K()) {
                                m25802E(sb, 2, "new_audience", Boolean.valueOf(c4516b2.m23540L()));
                            }
                            m25801D(sb, 2, "current_data", c4516b2.m23536H());
                            if (c4516b2.m23537I()) {
                                m25801D(sb, 2, "previous_data", c4516b2.m23538J());
                            }
                            m25820y(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                List<C4624N2> listM24316h2 = c4725z2.m24316h2();
                if (listM24316h2 != null) {
                    for (C4624N2 c4624n2 : listM24316h2) {
                        if (c4624n2 != null) {
                            m25820y(sb, 2);
                            sb.append("event {\n");
                            m25802E(sb, 2, "name", c5140x2.m25398D().m25511a(c4624n2.m23858I()));
                            if (c4624n2.m23859J()) {
                                m25802E(sb, 2, "timestamp_millis", Long.valueOf(c4624n2.m23860K()));
                            }
                            if (c4624n2.m23861L()) {
                                m25802E(sb, 2, "previous_timestamp_millis", Long.valueOf(c4624n2.m23862M()));
                            }
                            if (c4624n2.m23863N()) {
                                m25802E(sb, 2, "count", Integer.valueOf(c4624n2.m23864O()));
                            }
                            if (c4624n2.m23856G() != 0) {
                                m25818w(sb, 2, c4624n2.m23855F());
                            }
                            m25820y(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                m25820y(sb, 1);
                sb.append("}\n");
            }
        }
        sb.append("} // End-of-batch\n");
        return sb.toString();
    }

    /* JADX INFO: renamed from: L */
    final String m25827L(C4948y1 c4948y1) {
        if (c4948y1 == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nevent_filter {\n");
        if (c4948y1.m25083F()) {
            m25802E(sb, 0, "filter_id", Integer.valueOf(c4948y1.m25084G()));
        }
        m25802E(sb, 0, "event_name", this.f21719a.m25398D().m25511a(c4948y1.m25085H()));
        String strM25798A = m25798A(c4948y1.m25091N(), c4948y1.m25092O(), c4948y1.m25094Q());
        if (!strM25798A.isEmpty()) {
            m25802E(sb, 0, "filter_type", strM25798A);
        }
        if (c4948y1.m25089L()) {
            m25803F(sb, 1, "event_count_filter", c4948y1.m25090M());
        }
        if (c4948y1.m25087J() > 0) {
            sb.append("  filters {\n");
            Iterator it = c4948y1.m25086I().iterator();
            while (it.hasNext()) {
                m25819x(sb, 2, (C4506A1) it.next());
            }
        }
        m25820y(sb, 1);
        sb.append("}\n}\n");
        return sb.toString();
    }

    /* JADX INFO: renamed from: M */
    final String m25828M(C4560G1 c4560g1) {
        if (c4560g1 == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nproperty_filter {\n");
        if (c4560g1.m23662F()) {
            m25802E(sb, 0, "filter_id", Integer.valueOf(c4560g1.m23663G()));
        }
        m25802E(sb, 0, "property_name", this.f21719a.m25398D().m25513c(c4560g1.m23664H()));
        String strM25798A = m25798A(c4560g1.m23666J(), c4560g1.m23667K(), c4560g1.m23669M());
        if (!strM25798A.isEmpty()) {
            m25802E(sb, 0, "filter_type", strM25798A);
        }
        m25819x(sb, 1, c4560g1.m23665I());
        sb.append("}\n");
        return sb.toString();
    }

    /* JADX INFO: renamed from: N */
    final Parcelable m25829N(byte[] bArr, Parcelable.Creator creator) {
        Parcelable parcelable = null;
        if (bArr == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.unmarshall(bArr, 0, bArr.length);
            parcelObtain.setDataPosition(0);
            parcelable = (Parcelable) creator.createFromParcel(parcelObtain);
        } catch (AbstractC4253b.a unused) {
            this.f21719a.mo25154a().m25587o().m25570a("Failed to load parcelable from buffer");
        } finally {
            parcelObtain.recycle();
        }
        return parcelable;
    }

    /* JADX INFO: renamed from: R */
    final List m25830R(List list, List list2) {
        int i8;
        ArrayList arrayList = new ArrayList(list);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (num.intValue() < 0) {
                this.f21719a.mo25154a().m25590r().m25571b("Ignoring negative bit index to be cleared", num);
            } else {
                int iIntValue = num.intValue() / 64;
                if (iIntValue >= arrayList.size()) {
                    this.f21719a.mo25154a().m25590r().m25572c("Ignoring bit index greater than bitSet size", num, Integer.valueOf(arrayList.size()));
                } else {
                    arrayList.set(iIntValue, Long.valueOf(((Long) arrayList.get(iIntValue)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            int i9 = size2;
            i8 = size;
            size = i9;
            if (size < 0 || ((Long) arrayList.get(size)).longValue() != 0) {
                break;
            }
            size2 = size - 1;
        }
        return arrayList.subList(0, i8);
    }

    /* JADX INFO: renamed from: S */
    final boolean m25831S(long j8, long j9) {
        return j8 == 0 || j9 <= 0 || Math.abs(this.f21719a.mo25158f().mo23442a() - j8) > j9;
    }

    /* JADX INFO: renamed from: T */
    final long m25832T(byte[] bArr) {
        AbstractC3261n.m14643j(bArr);
        C5140X2 c5140x2 = this.f21719a;
        c5140x2.m25397C().mo25160h();
        MessageDigest messageDigestM26090C = C5365z6.m26090C();
        if (messageDigestM26090C != null) {
            return C5365z6.m26091D(messageDigestM26090C.digest(bArr));
        }
        c5140x2.mo25154a().m25587o().m25570a("Failed to get MD5");
        return 0L;
    }

    /* JADX INFO: renamed from: U */
    final long m25833U(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        return m25832T(str.getBytes(Charset.forName("UTF-8")));
    }

    /* JADX INFO: renamed from: V */
    final byte[] m25834V(byte[] bArr) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e9) {
            this.f21719a.mo25154a().m25587o().m25571b("Failed to gzip content", e9);
            throw e9;
        }
    }

    /* JADX INFO: renamed from: Z */
    final Map m25835Z(Bundle bundle, boolean z8) {
        HashMap map = new HashMap();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            boolean z9 = obj instanceof Parcelable[];
            if (z9 || (obj instanceof ArrayList) || (obj instanceof Bundle)) {
                if (z8) {
                    ArrayList arrayList = new ArrayList();
                    if (z9) {
                        for (Parcelable parcelable : (Parcelable[]) obj) {
                            if (parcelable instanceof Bundle) {
                                arrayList.add(m25835Z((Bundle) parcelable, false));
                            }
                        }
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList2 = (ArrayList) obj;
                        int size = arrayList2.size();
                        for (int i8 = 0; i8 < size; i8++) {
                            Object obj2 = arrayList2.get(i8);
                            if (obj2 instanceof Bundle) {
                                arrayList.add(m25835Z((Bundle) obj2, false));
                            }
                        }
                    } else if (obj instanceof Bundle) {
                        arrayList.add(m25835Z((Bundle) obj, false));
                    }
                    map.put(str, arrayList);
                }
            } else if (obj != null) {
                map.put(str, obj);
            }
        }
        return map;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC5173b6
    /* JADX INFO: renamed from: l */
    protected final boolean mo25191l() {
        return false;
    }

    /* JADX INFO: renamed from: m */
    final C5015G m25836m(C4739b c4739b) {
        Object obj;
        Bundle bundleM25837n = m25837n(c4739b.m24387f(), true);
        String string = (!bundleM25837n.containsKey("_o") || (obj = bundleM25837n.get("_o")) == null) ? "app" : obj.toString();
        String strM32177b = AbstractC6665w.m32177b(c4739b.m24383b());
        if (strM32177b == null) {
            strM32177b = c4739b.m24383b();
        }
        return new C5015G(strM32177b, new C4999E(bundleM25837n), string, c4739b.m24382a());
    }

    /* JADX INFO: renamed from: n */
    final Bundle m25837n(Map map, boolean z8) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (!(obj instanceof ArrayList)) {
                bundle.putString(str, obj.toString());
            } else if (z8) {
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                for (int i8 = 0; i8 < size; i8++) {
                    arrayList2.add(m25837n((Map) arrayList.get(i8), false));
                }
                bundle.putParcelableArray(str, (Parcelable[]) arrayList2.toArray(new Parcelable[0]));
            }
        }
        return bundle;
    }
}
