package p158R4;

import android.text.TextUtils;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import p176T4.InterfaceC2457a;

/* JADX INFO: renamed from: R4.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2264b {

    /* JADX INFO: renamed from: g */
    private static final String[] f9576g = {"experimentId", "experimentStartTime", "timeToLiveMillis", "triggerTimeoutMillis", "variantId"};

    /* JADX INFO: renamed from: h */
    static final DateFormat f9577h = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);

    /* JADX INFO: renamed from: a */
    private final String f9578a;

    /* JADX INFO: renamed from: b */
    private final String f9579b;

    /* JADX INFO: renamed from: c */
    private final String f9580c;

    /* JADX INFO: renamed from: d */
    private final Date f9581d;

    /* JADX INFO: renamed from: e */
    private final long f9582e;

    /* JADX INFO: renamed from: f */
    private final long f9583f;

    public C2264b(String str, String str2, String str3, Date date, long j8, long j9) {
        this.f9578a = str;
        this.f9579b = str2;
        this.f9580c = str3;
        this.f9581d = date;
        this.f9582e = j8;
        this.f9583f = j9;
    }

    /* JADX INFO: renamed from: a */
    static C2264b m10644a(InterfaceC2457a.c cVar) {
        String str = cVar.f10389d;
        if (str == null) {
            str = "";
        }
        return new C2264b(cVar.f10387b, String.valueOf(cVar.f10388c), str, new Date(cVar.f10398m), cVar.f10390e, cVar.f10395j);
    }

    /* JADX INFO: renamed from: b */
    static C2264b m10645b(Map map) throws C2263a {
        m10646g(map);
        try {
            return new C2264b((String) map.get("experimentId"), (String) map.get("variantId"), map.containsKey("triggerEvent") ? (String) map.get("triggerEvent") : "", f9577h.parse((String) map.get("experimentStartTime")), Long.parseLong((String) map.get("triggerTimeoutMillis")), Long.parseLong((String) map.get("timeToLiveMillis")));
        } catch (NumberFormatException e9) {
            throw new C2263a("Could not process experiment: one of the durations could not be converted into a long.", e9);
        } catch (ParseException e10) {
            throw new C2263a("Could not process experiment: parsing experiment start time failed.", e10);
        }
    }

    /* JADX INFO: renamed from: g */
    private static void m10646g(Map map) throws C2263a {
        ArrayList arrayList = new ArrayList();
        for (String str : f9576g) {
            if (!map.containsKey(str)) {
                arrayList.add(str);
            }
        }
        if (!arrayList.isEmpty()) {
            throw new C2263a(String.format("The following keys are missing from the experiment info map: %s", arrayList));
        }
    }

    /* JADX INFO: renamed from: c */
    String m10647c() {
        return this.f9578a;
    }

    /* JADX INFO: renamed from: d */
    long m10648d() {
        return this.f9581d.getTime();
    }

    /* JADX INFO: renamed from: e */
    String m10649e() {
        return this.f9579b;
    }

    /* JADX INFO: renamed from: f */
    InterfaceC2457a.c m10650f(String str) {
        InterfaceC2457a.c cVar = new InterfaceC2457a.c();
        cVar.f10386a = str;
        cVar.f10398m = m10648d();
        cVar.f10387b = this.f9578a;
        cVar.f10388c = this.f9579b;
        cVar.f10389d = TextUtils.isEmpty(this.f9580c) ? null : this.f9580c;
        cVar.f10390e = this.f9582e;
        cVar.f10395j = this.f9583f;
        return cVar;
    }
}
