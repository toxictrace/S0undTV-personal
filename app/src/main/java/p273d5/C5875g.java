package p273d5;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p221Y4.C2969g;
import p252b5.AbstractC4295j;
import p313h5.C6276g;

/* JADX INFO: renamed from: d5.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C5875g {

    /* JADX INFO: renamed from: b */
    private static final Charset f26317b = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    private final C6276g f26318a;

    /* JADX INFO: renamed from: d5.g$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends JSONObject {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f26319a;

        a(String str) throws JSONException {
            this.f26319a = str;
            put("userId", str);
        }
    }

    public C5875g(C6276g c6276g) {
        this.f26318a = c6276g;
    }

    /* JADX INFO: renamed from: e */
    private static Map m29463e(String str) {
        JSONObject jSONObject = new JSONObject(str);
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, m29471p(jSONObject, next));
        }
        return map;
    }

    /* JADX INFO: renamed from: f */
    private static List m29464f(String str) throws JSONException {
        JSONArray jSONArray = new JSONObject(str).getJSONArray("rolloutsState");
        ArrayList arrayList = new ArrayList();
        for (int i8 = 0; i8 < jSONArray.length(); i8++) {
            String string = jSONArray.getString(i8);
            try {
                arrayList.add(AbstractC5878j.m29513a(string));
            } catch (Exception e9) {
                C2969g.m13753f().m13763l("Failed de-serializing rollouts state. " + string, e9);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    private String m29465g(String str) {
        return m29471p(new JSONObject(str), "userId");
    }

    /* JADX INFO: renamed from: h */
    private static String m29466h(Map map) {
        return new JSONObject(map).toString();
    }

    /* JADX INFO: renamed from: l */
    private static String m29467l(List list) {
        HashMap map = new HashMap();
        JSONArray jSONArray = new JSONArray();
        for (int i8 = 0; i8 < list.size(); i8++) {
            try {
                jSONArray.put(new JSONObject(AbstractC5878j.f26345a.mo32481b(list.get(i8))));
            } catch (JSONException e9) {
                C2969g.m13753f().m13763l("Exception parsing rollout assignment!", e9);
            }
        }
        map.put("rolloutsState", jSONArray);
        return new JSONObject(map).toString();
    }

    /* JADX INFO: renamed from: m */
    private static void m29468m(File file) {
        if (file.exists() && file.delete()) {
            C2969g.m13753f().m13758g("Deleted corrupt file: " + file.getAbsolutePath());
        }
    }

    /* JADX INFO: renamed from: n */
    private static void m29469n(File file, String str) {
        if (file.exists() && file.delete()) {
            C2969g.m13753f().m13758g(String.format("Deleted corrupt file: %s\nReason: %s", file.getAbsolutePath(), str));
        }
    }

    /* JADX INFO: renamed from: o */
    private static String m29470o(String str) {
        return new a(str).toString();
    }

    /* JADX INFO: renamed from: p */
    private static String m29471p(JSONObject jSONObject, String str) {
        if (jSONObject.isNull(str)) {
            return null;
        }
        return jSONObject.optString(str, null);
    }

    /* JADX INFO: renamed from: a */
    public File m29472a(String str) {
        return this.f26318a.m31178q(str, "internal-keys");
    }

    /* JADX INFO: renamed from: b */
    public File m29473b(String str) {
        return this.f26318a.m31178q(str, "keys");
    }

    /* JADX INFO: renamed from: c */
    public File m29474c(String str) {
        return this.f26318a.m31178q(str, "rollouts-state");
    }

    /* JADX INFO: renamed from: d */
    public File m29475d(String str) {
        return this.f26318a.m31178q(str, "user-data");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.io.Closeable] */
    /* JADX INFO: renamed from: i */
    Map m29476i(String str, boolean z8) throws Throwable {
        Throwable th;
        FileInputStream fileInputStream;
        Exception e9;
        File fileM29472a = z8 ? m29472a(str) : m29473b(str);
        if (!fileM29472a.exists() || fileM29472a.length() == 0) {
            m29469n(fileM29472a, "The file has a length of zero for session: " + str);
            return Collections.EMPTY_MAP;
        }
        try {
            try {
                fileInputStream = new FileInputStream(fileM29472a);
                try {
                    Map mapM29463e = m29463e(AbstractC4295j.m22509B(fileInputStream));
                    AbstractC4295j.m22515f(fileInputStream, "Failed to close user metadata file.");
                    return mapM29463e;
                } catch (Exception e10) {
                    e9 = e10;
                    C2969g.m13753f().m13763l("Error deserializing user metadata.", e9);
                    m29468m(fileM29472a);
                    AbstractC4295j.m22515f(fileInputStream, "Failed to close user metadata file.");
                    return Collections.EMPTY_MAP;
                }
            } catch (Throwable th2) {
                th = th2;
                AbstractC4295j.m22515f(fileInputStream, "Failed to close user metadata file.");
                throw th;
            }
        } catch (Exception e11) {
            fileInputStream = null;
            e9 = e11;
        } catch (Throwable th3) {
            FileInputStream r8 = null;
            th = th3;
            AbstractC4295j.m22515f(r8, "Failed to close user metadata file.");
            throw th;
        }
    }

    /* JADX INFO: renamed from: j */
    public List m29477j(String str) throws Throwable {
        File fileM29474c = m29474c(str);
        if (!fileM29474c.exists() || fileM29474c.length() == 0) {
            m29469n(fileM29474c, "The file has a length of zero for session: " + str);
            return Collections.EMPTY_LIST;
        }
        FileInputStream fileInputStream = null;
        try {
            try {
                FileInputStream fileInputStream2 = new FileInputStream(fileM29474c);
                try {
                    List listM29464f = m29464f(AbstractC4295j.m22509B(fileInputStream2));
                    C2969g.m13753f().m13754b("Loaded rollouts state:\n" + listM29464f + "\nfor session " + str);
                    AbstractC4295j.m22515f(fileInputStream2, "Failed to close rollouts state file.");
                    return listM29464f;
                } catch (Exception e9) {
                    e = e9;
                    fileInputStream = fileInputStream2;
                    C2969g.m13753f().m13763l("Error deserializing rollouts state.", e);
                    m29468m(fileM29474c);
                    AbstractC4295j.m22515f(fileInputStream, "Failed to close rollouts state file.");
                    return Collections.EMPTY_LIST;
                } catch (Throwable th) {
                    th = th;
                    fileInputStream = fileInputStream2;
                    AbstractC4295j.m22515f(fileInputStream, "Failed to close rollouts state file.");
                    throw th;
                }
            } catch (Exception e10) {
                e = e10;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: k */
    public String m29478k(String str) throws Throwable {
        FileInputStream fileInputStream;
        File fileM29475d = m29475d(str);
        FileInputStream fileInputStream2 = null;
        if (!fileM29475d.exists() || fileM29475d.length() == 0) {
            C2969g.m13753f().m13754b("No userId set for session " + str);
            m29468m(fileM29475d);
            return null;
        }
        try {
            fileInputStream = new FileInputStream(fileM29475d);
            try {
                try {
                    String strM29465g = m29465g(AbstractC4295j.m22509B(fileInputStream));
                    C2969g.m13753f().m13754b("Loaded userId " + strM29465g + " for session " + str);
                    AbstractC4295j.m22515f(fileInputStream, "Failed to close user metadata file.");
                    return strM29465g;
                } catch (Exception e9) {
                    e = e9;
                    C2969g.m13753f().m13763l("Error deserializing user metadata.", e);
                    m29468m(fileM29475d);
                    AbstractC4295j.m22515f(fileInputStream, "Failed to close user metadata file.");
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                fileInputStream2 = fileInputStream;
                AbstractC4295j.m22515f(fileInputStream2, "Failed to close user metadata file.");
                throw th;
            }
        } catch (Exception e10) {
            e = e10;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            AbstractC4295j.m22515f(fileInputStream2, "Failed to close user metadata file.");
            throw th;
        }
    }

    /* JADX INFO: renamed from: q */
    public void m29479q(String str, Map map) throws Throwable {
        m29480r(str, map, false);
    }

    /* JADX INFO: renamed from: r */
    public void m29480r(String str, Map map, boolean z8) throws Throwable {
        File fileM29472a = z8 ? m29472a(str) : m29473b(str);
        BufferedWriter bufferedWriter = null;
        try {
            try {
                String strM29466h = m29466h(map);
                BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileM29472a), f26317b));
                try {
                    bufferedWriter2.write(strM29466h);
                    bufferedWriter2.flush();
                    AbstractC4295j.m22515f(bufferedWriter2, "Failed to close key/value metadata file.");
                } catch (Exception e9) {
                    e = e9;
                    bufferedWriter = bufferedWriter2;
                    C2969g.m13753f().m13763l("Error serializing key/value metadata.", e);
                    m29468m(fileM29472a);
                    AbstractC4295j.m22515f(bufferedWriter, "Failed to close key/value metadata file.");
                } catch (Throwable th) {
                    th = th;
                    bufferedWriter = bufferedWriter2;
                    AbstractC4295j.m22515f(bufferedWriter, "Failed to close key/value metadata file.");
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e10) {
            e = e10;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Closeable] */
    /* JADX INFO: renamed from: s */
    public void m29481s(String str, List list) throws Throwable {
        Throwable th;
        BufferedWriter bufferedWriter;
        Exception e9;
        File fileM29474c = m29474c(str);
        boolean isEmpty = list.isEmpty();
        if (isEmpty) {
            m29469n(fileM29474c, "Rollout state is empty for session: " + str);
            return;
        }
        try {
            try {
                String strM29467l = m29467l(list);
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileM29474c), f26317b));
                try {
                    bufferedWriter.write(strM29467l);
                    bufferedWriter.flush();
                    AbstractC4295j.m22515f(bufferedWriter, "Failed to close rollouts state file.");
                } catch (Exception e10) {
                    e9 = e10;
                    C2969g.m13753f().m13763l("Error serializing rollouts state.", e9);
                    m29468m(fileM29474c);
                    AbstractC4295j.m22515f(bufferedWriter, "Failed to close rollouts state file.");
                }
            } catch (Throwable th2) {
                th = th2;
                AbstractC4295j.m22515f(IsEmpty, "Failed to close rollouts state file.");
                throw th;
            }
        } catch (Exception e11) {
            bufferedWriter = null;
            e9 = e11;
        } catch (Throwable th3) {
            IsEmpty = 0;
            th = th3;
            AbstractC4295j.m22515f(IsEmpty, "Failed to close rollouts state file.");
            throw th;
        }
    }

    /* JADX INFO: renamed from: t */
    public void m29482t(String str, String str2) throws Throwable {
        File fileM29475d = m29475d(str);
        BufferedWriter bufferedWriter = null;
        try {
            try {
                String strM29470o = m29470o(str2);
                BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileM29475d), f26317b));
                try {
                    bufferedWriter2.write(strM29470o);
                    bufferedWriter2.flush();
                    AbstractC4295j.m22515f(bufferedWriter2, "Failed to close user metadata file.");
                } catch (Exception e9) {
                    e = e9;
                    bufferedWriter = bufferedWriter2;
                    C2969g.m13753f().m13763l("Error serializing user metadata.", e);
                    AbstractC4295j.m22515f(bufferedWriter, "Failed to close user metadata file.");
                } catch (Throwable th) {
                    th = th;
                    bufferedWriter = bufferedWriter2;
                    AbstractC4295j.m22515f(bufferedWriter, "Failed to close user metadata file.");
                    throw th;
                }
            } catch (Exception e10) {
                e = e10;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
