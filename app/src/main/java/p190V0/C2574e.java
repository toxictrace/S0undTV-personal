package p190V0;

import android.net.Uri;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import p095K4.AbstractC1451w;
import p181U0.C2522q;
import p463y0.C7849G;

/* JADX INFO: renamed from: V0.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2574e implements C2522q.c {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V0.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface a {
        /* JADX INFO: renamed from: a */
        Object mo12166a(String str);
    }

    /* JADX INFO: renamed from: d */
    private static void m12168d(JsonReader jsonReader, a aVar, Map map) throws IOException {
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (jsonReader.peek().equals(JsonToken.STRING)) {
                map.put(strNextName, aVar.mo12166a(jsonReader.nextString()));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
    }

    /* JADX INFO: renamed from: e */
    private static C2571b.a m12169e(JsonReader jsonReader) throws IOException {
        jsonReader.beginObject();
        String strNextString = null;
        String strNextString2 = null;
        C2571b.b bVarM12172h = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (strNextName.equals("BASE-ID") && jsonReader.peek().equals(JsonToken.STRING)) {
                strNextString = jsonReader.nextString();
            } else if (strNextName.equals("ID") && jsonReader.peek().equals(JsonToken.STRING)) {
                strNextString2 = jsonReader.nextString();
            } else if (strNextName.equals("URI-REPLACEMENT") && jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                bVarM12172h = m12172h(jsonReader);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        if (strNextString == null) {
            throw C7849G.m36773d("BASE-ID field is missing in a PATHWAY-CLONE object", null);
        }
        if (strNextString2 == null) {
            throw C7849G.m36773d("ID field is missing in a PATHWAY-CLONE object", null);
        }
        if (bVarM12172h != null) {
            return new C2571b.a(strNextString, strNextString2, bVarM12172h);
        }
        throw C7849G.m36773d("URI-REPLACEMENT field is missing in a PATHWAY-CLONE object", null);
    }

    /* JADX INFO: renamed from: f */
    private static void m12170f(JsonReader jsonReader, AbstractC1451w.a aVar) throws IOException {
        jsonReader.beginArray();
        boolean z8 = false;
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                aVar.mo6354a(m12169e(jsonReader));
                z8 = true;
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (!z8) {
            throw C7849G.m36773d("The PATHWAY-CLONES array is present but empty", null);
        }
    }

    /* JADX INFO: renamed from: g */
    private static void m12171g(JsonReader jsonReader, AbstractC1451w.a aVar) throws IOException {
        HashSet hashSet = new HashSet();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.STRING)) {
                String strNextString = jsonReader.nextString();
                if (!hashSet.add(strNextString)) {
                    throw C7849G.m36773d("The pathway ID (" + strNextString + ") appears more than once in the PATHWAY-PRIORITY array", null);
                }
                aVar.mo6354a(strNextString);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (hashSet.isEmpty()) {
            throw C7849G.m36773d("The PATHWAY-PRIORITY array is present but empty", null);
        }
    }

    /* JADX INFO: renamed from: h */
    private static C2571b.b m12172h(JsonReader jsonReader) throws IOException {
        jsonReader.beginObject();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        String strNextString = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (strNextName.equals("HOST") && jsonReader.peek().equals(JsonToken.STRING)) {
                strNextString = jsonReader.nextString();
                if (strNextString.isEmpty()) {
                    throw C7849G.m36773d("The HOST string is present but empty", null);
                }
            } else if (strNextName.equals("PARAMS") && jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                m12168d(jsonReader, new a() { // from class: V0.c
                    @Override // p190V0.C2574e.a
                    /* JADX INFO: renamed from: a */
                    public final Object mo12166a(String str) {
                        return C2574e.m12167b(str);
                    }
                }, map);
            } else if (strNextName.equals("PER-VARIANT-URIS") && jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                m12168d(jsonReader, new a() { // from class: V0.d
                    @Override // p190V0.C2574e.a
                    /* JADX INFO: renamed from: a */
                    public final Object mo12166a(String str) {
                        return Uri.parse(str);
                    }
                }, map2);
            } else if (strNextName.equals("PER-RENDITION-URIS") && jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                m12168d(jsonReader, new a() { // from class: V0.d
                    @Override // p190V0.C2574e.a
                    /* JADX INFO: renamed from: a */
                    public final Object mo12166a(String str) {
                        return Uri.parse(str);
                    }
                }, map3);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return new C2571b.b(strNextString, map, map2, map3);
    }

    @Override // p181U0.C2522q.c
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public C2571b mo7197a(Uri uri, InputStream inputStream) throws IOException {
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream));
        try {
            if (!jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                throw C7849G.m36773d("Steering manifest JSON should be an object at root", null);
            }
            AbstractC1451w.a aVar = new AbstractC1451w.a();
            AbstractC1451w.a aVar2 = new AbstractC1451w.a();
            jsonReader.beginObject();
            Uri uri2 = null;
            int iNextInt = 1;
            long jNextInt = -9223372036854775807L;
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (strNextName.equals("VERSION") && jsonReader.peek().equals(JsonToken.NUMBER)) {
                    iNextInt = jsonReader.nextInt();
                } else if (strNextName.equals("TTL") && jsonReader.peek().equals(JsonToken.NUMBER)) {
                    jNextInt = ((long) jsonReader.nextInt()) * 1000;
                } else if (strNextName.equals("RELOAD-URI") && jsonReader.peek().equals(JsonToken.STRING)) {
                    uri2 = Uri.parse(jsonReader.nextString());
                } else if (strNextName.equals("PATHWAY-PRIORITY") && jsonReader.peek().equals(JsonToken.BEGIN_ARRAY)) {
                    m12171g(jsonReader, aVar);
                } else if (strNextName.equals("PATHWAY-CLONES") && jsonReader.peek().equals(JsonToken.BEGIN_ARRAY)) {
                    m12170f(jsonReader, aVar2);
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
            AbstractC1451w abstractC1451wM6738k = aVar.m6738k();
            if (abstractC1451wM6738k.isEmpty()) {
                throw C7849G.m36773d("PATHWAY-PRIORITY field is missing", null);
            }
            C2571b c2571b = new C2571b(iNextInt, jNextInt, uri2, abstractC1451wM6738k, aVar2.m6738k());
            jsonReader.close();
            return c2571b;
        } catch (Throwable th) {
            try {
                jsonReader.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ String m12167b(String str) {
        return str;
    }
}
