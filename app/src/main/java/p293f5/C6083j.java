package p293f5;

import android.util.Base64;
import android.util.JsonReader;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p283e5.AbstractC5992F;
import p283e5.C5994a;
import p377o5.InterfaceC6790a;
import p396q5.C6964d;

/* JADX INFO: renamed from: f5.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6083j {

    /* JADX INFO: renamed from: a */
    private static final InterfaceC6790a f27211a = new C6964d().m32976j(C5994a.f26686a).m32977k(true).m32975i();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f5.j$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface a {
        /* JADX INFO: renamed from: a */
        Object mo30590a(JsonReader jsonReader);
    }

    /* JADX INFO: renamed from: A */
    private static AbstractC5992F.e.d.f m30591A(JsonReader jsonReader) throws IOException {
        AbstractC5992F.e.d.f.a aVarM30352a = AbstractC5992F.e.d.f.m30352a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("assignments")) {
                aVarM30352a.mo30355b(m30613n(jsonReader, new a() { // from class: f5.f
                    @Override // p293f5.C6083j.a
                    /* JADX INFO: renamed from: a */
                    public final Object mo30590a(JsonReader jsonReader2) {
                        return C6083j.m30625z(jsonReader2);
                    }
                }));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarM30352a.mo30354a();
    }

    /* JADX INFO: renamed from: B */
    private static AbstractC5992F.e.d.a.b.AbstractC8122d m30592B(JsonReader jsonReader) throws IOException {
        AbstractC5992F.e.d.a.b.AbstractC8122d.AbstractC8123a abstractC8123aM30273a = AbstractC5992F.e.d.a.b.AbstractC8122d.m30273a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "address":
                    abstractC8123aM30273a.mo30278b(jsonReader.nextLong());
                    break;
                case "code":
                    abstractC8123aM30273a.mo30279c(jsonReader.nextString());
                    break;
                case "name":
                    abstractC8123aM30273a.mo30280d(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC8123aM30273a.mo30277a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public static AbstractC5992F.e.d.a.b.AbstractC8124e m30593C(JsonReader jsonReader) throws IOException {
        AbstractC5992F.e.d.a.b.AbstractC8124e.AbstractC8125a abstractC8125aM30281a = AbstractC5992F.e.d.a.b.AbstractC8124e.m30281a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "frames":
                    abstractC8125aM30281a.mo30286b(m30613n(jsonReader, new C6082i()));
                    break;
                case "name":
                    abstractC8125aM30281a.mo30288d(jsonReader.nextString());
                    break;
                case "importance":
                    abstractC8125aM30281a.mo30287c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC8125aM30281a.mo30285a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public static AbstractC5992F.d.b m30594D(JsonReader jsonReader) throws IOException {
        AbstractC5992F.d.b.a aVarM30139a = AbstractC5992F.d.b.m30139a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("filename")) {
                aVarM30139a.mo30144c(jsonReader.nextString());
            } else if (strNextName.equals("contents")) {
                aVarM30139a.mo30143b(Base64.decode(jsonReader.nextString(), 2));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarM30139a.mo30142a();
    }

    /* JADX INFO: renamed from: E */
    private static AbstractC5992F.d m30595E(JsonReader jsonReader) throws IOException {
        AbstractC5992F.d.a aVarM30133a = AbstractC5992F.d.m30133a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("files")) {
                aVarM30133a.mo30137b(m30613n(jsonReader, new a() { // from class: f5.e
                    @Override // p293f5.C6083j.a
                    /* JADX INFO: renamed from: a */
                    public final Object mo30590a(JsonReader jsonReader2) {
                        return C6083j.m30594D(jsonReader2);
                    }
                }));
            } else if (strNextName.equals("orgId")) {
                aVarM30133a.mo30138c(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarM30133a.mo30136a();
    }

    /* JADX INFO: renamed from: F */
    private static AbstractC5992F.e.AbstractC8131e m30596F(JsonReader jsonReader) throws IOException {
        AbstractC5992F.e.AbstractC8131e.a aVarM30356a = AbstractC5992F.e.AbstractC8131e.m30356a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "buildVersion":
                    aVarM30356a.mo30362b(jsonReader.nextString());
                    break;
                case "jailbroken":
                    aVarM30356a.mo30363c(jsonReader.nextBoolean());
                    break;
                case "version":
                    aVarM30356a.mo30365e(jsonReader.nextString());
                    break;
                case "platform":
                    aVarM30356a.mo30364d(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVarM30356a.mo30361a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static AbstractC5992F.e.d.a.c m30597G(JsonReader jsonReader) throws IOException {
        AbstractC5992F.e.d.a.c.AbstractC8128a abstractC8128aM30301a = AbstractC5992F.e.d.a.c.m30301a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "pid":
                    abstractC8128aM30301a.mo30309d(jsonReader.nextInt());
                    break;
                case "processName":
                    abstractC8128aM30301a.mo30310e(jsonReader.nextString());
                    break;
                case "defaultProcess":
                    abstractC8128aM30301a.mo30307b(jsonReader.nextBoolean());
                    break;
                case "importance":
                    abstractC8128aM30301a.mo30308c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC8128aM30301a.mo30306a();
    }

    /* JADX INFO: renamed from: H */
    private static AbstractC5992F m30598H(JsonReader jsonReader) throws IOException {
        AbstractC5992F.b bVarM30065b = AbstractC5992F.m30065b();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "ndkPayload":
                    bVarM30065b.mo30123j(m30595E(jsonReader));
                    break;
                case "sdkVersion":
                    bVarM30065b.mo30125l(jsonReader.nextString());
                    break;
                case "appQualitySessionId":
                    bVarM30065b.mo30116c(jsonReader.nextString());
                    break;
                case "appExitInfo":
                    bVarM30065b.mo30115b(m30612m(jsonReader));
                    break;
                case "buildVersion":
                    bVarM30065b.mo30117d(jsonReader.nextString());
                    break;
                case "firebaseAuthenticationToken":
                    bVarM30065b.mo30119f(jsonReader.nextString());
                    break;
                case "gmpAppId":
                    bVarM30065b.mo30121h(jsonReader.nextString());
                    break;
                case "installationUuid":
                    bVarM30065b.mo30122i(jsonReader.nextString());
                    break;
                case "firebaseInstallationId":
                    bVarM30065b.mo30120g(jsonReader.nextString());
                    break;
                case "platform":
                    bVarM30065b.mo30124k(jsonReader.nextInt());
                    break;
                case "displayVersion":
                    bVarM30065b.mo30118e(jsonReader.nextString());
                    break;
                case "session":
                    bVarM30065b.mo30126m(m30600J(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVarM30065b.mo30114a();
    }

    /* JADX INFO: renamed from: I */
    private static AbstractC5992F.e.d.AbstractC8130e.b m30599I(JsonReader jsonReader) throws IOException {
        AbstractC5992F.e.d.AbstractC8130e.b.a aVarM30346a = AbstractC5992F.e.d.AbstractC8130e.b.m30346a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("variantId")) {
                aVarM30346a.mo30351c(jsonReader.nextString());
            } else if (strNextName.equals("rolloutId")) {
                aVarM30346a.mo30350b(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarM30346a.mo30349a();
    }

    /* JADX INFO: renamed from: J */
    private static AbstractC5992F.e m30600J(JsonReader jsonReader) throws IOException {
        AbstractC5992F.e.b bVarM30145a = AbstractC5992F.e.m30145a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "startedAt":
                    bVarM30145a.mo30190m(jsonReader.nextLong());
                    break;
                case "appQualitySessionId":
                    bVarM30145a.mo30180c(jsonReader.nextString());
                    break;
                case "identifier":
                    bVarM30145a.m30188k(Base64.decode(jsonReader.nextString(), 2));
                    break;
                case "endedAt":
                    bVarM30145a.mo30183f(Long.valueOf(jsonReader.nextLong()));
                    break;
                case "device":
                    bVarM30145a.mo30182e(m30616q(jsonReader));
                    break;
                case "events":
                    bVarM30145a.mo30184g(m30613n(jsonReader, new a() { // from class: f5.d
                        @Override // p293f5.C6083j.a
                        /* JADX INFO: renamed from: a */
                        public final Object mo30590a(JsonReader jsonReader2) {
                            return C6083j.m30617r(jsonReader2);
                        }
                    }));
                    break;
                case "os":
                    bVarM30145a.mo30189l(m30596F(jsonReader));
                    break;
                case "app":
                    bVarM30145a.mo30179b(m30611l(jsonReader));
                    break;
                case "user":
                    bVarM30145a.mo30191n(m30601K(jsonReader));
                    break;
                case "generator":
                    bVarM30145a.mo30185h(jsonReader.nextString());
                    break;
                case "crashed":
                    bVarM30145a.mo30181d(jsonReader.nextBoolean());
                    break;
                case "generatorType":
                    bVarM30145a.mo30186i(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVarM30145a.mo30178a();
    }

    /* JADX INFO: renamed from: K */
    private static AbstractC5992F.e.f m30601K(JsonReader jsonReader) throws IOException {
        AbstractC5992F.e.f.a aVarM30366a = AbstractC5992F.e.f.m30366a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            if (jsonReader.nextName().equals("identifier")) {
                aVarM30366a.mo30042b(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarM30366a.mo30041a();
    }

    /* JADX INFO: renamed from: l */
    private static AbstractC5992F.e.a m30611l(JsonReader jsonReader) throws IOException {
        AbstractC5992F.e.a.AbstractC8116a abstractC8116aM30163a = AbstractC5992F.e.a.m30163a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "identifier":
                    abstractC8116aM30163a.mo30175e(jsonReader.nextString());
                    break;
                case "developmentPlatform":
                    abstractC8116aM30163a.mo30172b(jsonReader.nextString());
                    break;
                case "developmentPlatformVersion":
                    abstractC8116aM30163a.mo30173c(jsonReader.nextString());
                    break;
                case "version":
                    abstractC8116aM30163a.mo30177g(jsonReader.nextString());
                    break;
                case "installationUuid":
                    abstractC8116aM30163a.mo30176f(jsonReader.nextString());
                    break;
                case "displayVersion":
                    abstractC8116aM30163a.mo30174d(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC8116aM30163a.mo30171a();
    }

    /* JADX INFO: renamed from: m */
    private static AbstractC5992F.a m30612m(JsonReader jsonReader) throws IOException {
        AbstractC5992F.a.b bVarM30086a = AbstractC5992F.a.m30086a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "buildIdMappingForArch":
                    bVarM30086a.mo30105b(m30613n(jsonReader, new a() { // from class: f5.a
                        @Override // p293f5.C6083j.a
                        /* JADX INFO: renamed from: a */
                        public final Object mo30590a(JsonReader jsonReader2) {
                            return C6083j.m30614o(jsonReader2);
                        }
                    }));
                    break;
                case "pid":
                    bVarM30086a.mo30107d(jsonReader.nextInt());
                    break;
                case "pss":
                    bVarM30086a.mo30109f(jsonReader.nextLong());
                    break;
                case "rss":
                    bVarM30086a.mo30111h(jsonReader.nextLong());
                    break;
                case "timestamp":
                    bVarM30086a.mo30112i(jsonReader.nextLong());
                    break;
                case "processName":
                    bVarM30086a.mo30108e(jsonReader.nextString());
                    break;
                case "reasonCode":
                    bVarM30086a.mo30110g(jsonReader.nextInt());
                    break;
                case "traceFile":
                    bVarM30086a.mo30113j(jsonReader.nextString());
                    break;
                case "importance":
                    bVarM30086a.mo30106c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVarM30086a.mo30104a();
    }

    /* JADX INFO: renamed from: n */
    private static List m30613n(JsonReader jsonReader, a aVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(aVar.mo30590a(jsonReader));
        }
        jsonReader.endArray();
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static AbstractC5992F.a.AbstractC8114a m30614o(JsonReader jsonReader) throws IOException {
        AbstractC5992F.a.AbstractC8114a.AbstractC8115a abstractC8115aM30096a = AbstractC5992F.a.AbstractC8114a.m30096a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "libraryName":
                    abstractC8115aM30096a.mo30103d(jsonReader.nextString());
                    break;
                case "arch":
                    abstractC8115aM30096a.mo30101b(jsonReader.nextString());
                    break;
                case "buildId":
                    abstractC8115aM30096a.mo30102c(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC8115aM30096a.mo30100a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static AbstractC5992F.c m30615p(JsonReader jsonReader) throws IOException {
        AbstractC5992F.c.a aVarM30127a = AbstractC5992F.c.m30127a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("key")) {
                aVarM30127a.mo30131b(jsonReader.nextString());
            } else if (strNextName.equals("value")) {
                aVarM30127a.mo30132c(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarM30127a.mo30130a();
    }

    /* JADX INFO: renamed from: q */
    private static AbstractC5992F.e.c m30616q(JsonReader jsonReader) throws IOException {
        AbstractC5992F.e.c.a aVarM30192a = AbstractC5992F.e.c.m30192a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "simulator":
                    aVarM30192a.mo30210i(jsonReader.nextBoolean());
                    break;
                case "manufacturer":
                    aVarM30192a.mo30206e(jsonReader.nextString());
                    break;
                case "ram":
                    aVarM30192a.mo30209h(jsonReader.nextLong());
                    break;
                case "arch":
                    aVarM30192a.mo30203b(jsonReader.nextInt());
                    break;
                case "diskSpace":
                    aVarM30192a.mo30205d(jsonReader.nextLong());
                    break;
                case "cores":
                    aVarM30192a.mo30204c(jsonReader.nextInt());
                    break;
                case "model":
                    aVarM30192a.mo30207f(jsonReader.nextString());
                    break;
                case "state":
                    aVarM30192a.mo30211j(jsonReader.nextInt());
                    break;
                case "modelClass":
                    aVarM30192a.mo30208g(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVarM30192a.mo30202a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static AbstractC5992F.e.d m30617r(JsonReader jsonReader) throws IOException {
        AbstractC5992F.e.d.b bVarM30212a = AbstractC5992F.e.d.m30212a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "device":
                    bVarM30212a.mo30313c(m30620u(jsonReader));
                    break;
                case "rollouts":
                    bVarM30212a.mo30315e(m30591A(jsonReader));
                    break;
                case "app":
                    bVarM30212a.mo30312b(m30618s(jsonReader));
                    break;
                case "log":
                    bVarM30212a.mo30314d(m30624y(jsonReader));
                    break;
                case "type":
                    bVarM30212a.mo30317g(jsonReader.nextString());
                    break;
                case "timestamp":
                    bVarM30212a.mo30316f(jsonReader.nextLong());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVarM30212a.mo30311a();
    }

    /* JADX INFO: renamed from: s */
    private static AbstractC5992F.e.d.a m30618s(JsonReader jsonReader) throws IOException {
        AbstractC5992F.e.d.a.AbstractC8117a abstractC8117aM30220a = AbstractC5992F.e.d.a.m30220a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "appProcessDetails":
                    abstractC8117aM30220a.mo30230b(m30613n(jsonReader, new a() { // from class: f5.c
                        @Override // p293f5.C6083j.a
                        /* JADX INFO: renamed from: a */
                        public final Object mo30590a(JsonReader jsonReader2) {
                            return C6083j.m30597G(jsonReader2);
                        }
                    }));
                    break;
                case "background":
                    abstractC8117aM30220a.mo30231c(Boolean.valueOf(jsonReader.nextBoolean()));
                    break;
                case "execution":
                    abstractC8117aM30220a.mo30234f(m30621v(jsonReader));
                    break;
                case "internalKeys":
                    abstractC8117aM30220a.mo30235g(m30613n(jsonReader, new a() { // from class: f5.b
                        @Override // p293f5.C6083j.a
                        /* JADX INFO: renamed from: a */
                        public final Object mo30590a(JsonReader jsonReader2) {
                            return C6083j.m30615p(jsonReader2);
                        }
                    }));
                    break;
                case "customAttributes":
                    abstractC8117aM30220a.mo30233e(m30613n(jsonReader, new a() { // from class: f5.b
                        @Override // p293f5.C6083j.a
                        /* JADX INFO: renamed from: a */
                        public final Object mo30590a(JsonReader jsonReader2) {
                            return C6083j.m30615p(jsonReader2);
                        }
                    }));
                    break;
                case "uiOrientation":
                    abstractC8117aM30220a.mo30236h(jsonReader.nextInt());
                    break;
                case "currentProcessDetails":
                    abstractC8117aM30220a.mo30232d(m30597G(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC8117aM30220a.mo30229a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static AbstractC5992F.e.d.a.b.AbstractC8118a m30619t(JsonReader jsonReader) throws IOException {
        AbstractC5992F.e.d.a.b.AbstractC8118a.AbstractC8119a abstractC8119aM30243a = AbstractC5992F.e.d.a.b.AbstractC8118a.m30243a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "name":
                    abstractC8119aM30243a.mo30251c(jsonReader.nextString());
                    break;
                case "size":
                    abstractC8119aM30243a.mo30252d(jsonReader.nextLong());
                    break;
                case "uuid":
                    abstractC8119aM30243a.m30254f(Base64.decode(jsonReader.nextString(), 2));
                    break;
                case "baseAddress":
                    abstractC8119aM30243a.mo30250b(jsonReader.nextLong());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC8119aM30243a.mo30249a();
    }

    /* JADX INFO: renamed from: u */
    private static AbstractC5992F.e.d.c m30620u(JsonReader jsonReader) throws IOException {
        AbstractC5992F.e.d.c.a aVarM30318a = AbstractC5992F.e.d.c.m30318a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "batteryLevel":
                    aVarM30318a.mo30326b(Double.valueOf(jsonReader.nextDouble()));
                    break;
                case "batteryVelocity":
                    aVarM30318a.mo30327c(jsonReader.nextInt());
                    break;
                case "orientation":
                    aVarM30318a.mo30329e(jsonReader.nextInt());
                    break;
                case "diskUsed":
                    aVarM30318a.mo30328d(jsonReader.nextLong());
                    break;
                case "ramUsed":
                    aVarM30318a.mo30331g(jsonReader.nextLong());
                    break;
                case "proximityOn":
                    aVarM30318a.mo30330f(jsonReader.nextBoolean());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVarM30318a.mo30325a();
    }

    /* JADX INFO: renamed from: v */
    private static AbstractC5992F.e.d.a.b m30621v(JsonReader jsonReader) throws IOException {
        AbstractC5992F.e.d.a.b.AbstractC8120b abstractC8120bM30237a = AbstractC5992F.e.d.a.b.m30237a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "appExitInfo":
                    abstractC8120bM30237a.mo30256b(m30612m(jsonReader));
                    break;
                case "threads":
                    abstractC8120bM30237a.mo30260f(m30613n(jsonReader, new a() { // from class: f5.g
                        @Override // p293f5.C6083j.a
                        /* JADX INFO: renamed from: a */
                        public final Object mo30590a(JsonReader jsonReader2) {
                            return C6083j.m30593C(jsonReader2);
                        }
                    }));
                    break;
                case "signal":
                    abstractC8120bM30237a.mo30259e(m30592B(jsonReader));
                    break;
                case "binaries":
                    abstractC8120bM30237a.mo30257c(m30613n(jsonReader, new a() { // from class: f5.h
                        @Override // p293f5.C6083j.a
                        /* JADX INFO: renamed from: a */
                        public final Object mo30590a(JsonReader jsonReader2) {
                            return C6083j.m30619t(jsonReader2);
                        }
                    }));
                    break;
                case "exception":
                    abstractC8120bM30237a.mo30258d(m30622w(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC8120bM30237a.mo30255a();
    }

    /* JADX INFO: renamed from: w */
    private static AbstractC5992F.e.d.a.b.c m30622w(JsonReader jsonReader) throws IOException {
        AbstractC5992F.e.d.a.b.c.AbstractC8121a abstractC8121aM30261a = AbstractC5992F.e.d.a.b.c.m30261a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "frames":
                    abstractC8121aM30261a.mo30269c(m30613n(jsonReader, new C6082i()));
                    break;
                case "reason":
                    abstractC8121aM30261a.mo30271e(jsonReader.nextString());
                    break;
                case "type":
                    abstractC8121aM30261a.mo30272f(jsonReader.nextString());
                    break;
                case "causedBy":
                    abstractC8121aM30261a.mo30268b(m30622w(jsonReader));
                    break;
                case "overflowCount":
                    abstractC8121aM30261a.mo30270d(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC8121aM30261a.mo30267a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static AbstractC5992F.e.d.a.b.AbstractC8124e.AbstractC8126b m30623x(JsonReader jsonReader) throws IOException {
        AbstractC5992F.e.d.a.b.AbstractC8124e.AbstractC8126b.AbstractC8127a abstractC8127aM30289a = AbstractC5992F.e.d.a.b.AbstractC8124e.AbstractC8126b.m30289a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "offset":
                    abstractC8127aM30289a.mo30298d(jsonReader.nextLong());
                    break;
                case "symbol":
                    abstractC8127aM30289a.mo30300f(jsonReader.nextString());
                    break;
                case "pc":
                    abstractC8127aM30289a.mo30299e(jsonReader.nextLong());
                    break;
                case "file":
                    abstractC8127aM30289a.mo30296b(jsonReader.nextString());
                    break;
                case "importance":
                    abstractC8127aM30289a.mo30297c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC8127aM30289a.mo30295a();
    }

    /* JADX INFO: renamed from: y */
    private static AbstractC5992F.e.d.AbstractC8129d m30624y(JsonReader jsonReader) throws IOException {
        AbstractC5992F.e.d.AbstractC8129d.a aVarM30332a = AbstractC5992F.e.d.AbstractC8129d.m30332a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            if (jsonReader.nextName().equals("content")) {
                aVarM30332a.mo30335b(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarM30332a.mo30334a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public static AbstractC5992F.e.d.AbstractC8130e m30625z(JsonReader jsonReader) throws IOException {
        AbstractC5992F.e.d.AbstractC8130e.a aVarM30336a = AbstractC5992F.e.d.AbstractC8130e.m30336a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "parameterKey":
                    aVarM30336a.mo30342b(jsonReader.nextString());
                    break;
                case "templateVersion":
                    aVarM30336a.mo30345e(jsonReader.nextLong());
                    break;
                case "rolloutVariant":
                    aVarM30336a.mo30344d(m30599I(jsonReader));
                    break;
                case "parameterValue":
                    aVarM30336a.mo30343c(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVarM30336a.mo30341a();
    }

    /* JADX INFO: renamed from: L */
    public AbstractC5992F m30626L(String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                AbstractC5992F abstractC5992FM30598H = m30598H(jsonReader);
                jsonReader.close();
                return abstractC5992FM30598H;
            } catch (Throwable th) {
                try {
                    jsonReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IllegalStateException e9) {
            throw new IOException(e9);
        }
    }

    /* JADX INFO: renamed from: M */
    public String m30627M(AbstractC5992F abstractC5992F) {
        return f27211a.mo32481b(abstractC5992F);
    }

    /* JADX INFO: renamed from: j */
    public AbstractC5992F.e.d m30628j(String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                AbstractC5992F.e.d dVarM30617r = m30617r(jsonReader);
                jsonReader.close();
                return dVarM30617r;
            } catch (Throwable th) {
                try {
                    jsonReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IllegalStateException e9) {
            throw new IOException(e9);
        }
    }

    /* JADX INFO: renamed from: k */
    public String m30629k(AbstractC5992F.e.d dVar) {
        return f27211a.mo32481b(dVar);
    }
}
