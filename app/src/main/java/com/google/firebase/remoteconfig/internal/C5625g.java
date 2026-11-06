package com.google.firebase.remoteconfig.internal;

import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.google.firebase.remoteconfig.internal.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C5625g {

    /* JADX INFO: renamed from: h */
    private static final Date f24353h = new Date(0);

    /* JADX INFO: renamed from: a */
    private JSONObject f24354a;

    /* JADX INFO: renamed from: b */
    private JSONObject f24355b;

    /* JADX INFO: renamed from: c */
    private Date f24356c;

    /* JADX INFO: renamed from: d */
    private JSONArray f24357d;

    /* JADX INFO: renamed from: e */
    private JSONObject f24358e;

    /* JADX INFO: renamed from: f */
    private long f24359f;

    /* JADX INFO: renamed from: g */
    private JSONArray f24360g;

    /* JADX INFO: renamed from: com.google.firebase.remoteconfig.internal.g$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class b {

        /* JADX INFO: renamed from: a */
        private JSONObject f24361a;

        /* JADX INFO: renamed from: b */
        private Date f24362b;

        /* JADX INFO: renamed from: c */
        private JSONArray f24363c;

        /* JADX INFO: renamed from: d */
        private JSONObject f24364d;

        /* JADX INFO: renamed from: e */
        private long f24365e;

        /* JADX INFO: renamed from: f */
        private JSONArray f24366f;

        /* JADX INFO: renamed from: a */
        public C5625g m27978a() {
            return new C5625g(this.f24361a, this.f24362b, this.f24363c, this.f24364d, this.f24365e, this.f24366f);
        }

        /* JADX INFO: renamed from: b */
        public b m27979b(JSONObject jSONObject) {
            try {
                this.f24361a = new JSONObject(jSONObject.toString());
            } catch (JSONException unused) {
            }
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m27980c(JSONArray jSONArray) {
            try {
                this.f24363c = new JSONArray(jSONArray.toString());
            } catch (JSONException unused) {
            }
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m27981d(Date date) {
            this.f24362b = date;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m27982e(JSONObject jSONObject) {
            try {
                this.f24364d = new JSONObject(jSONObject.toString());
            } catch (JSONException unused) {
            }
            return this;
        }

        /* JADX INFO: renamed from: f */
        public b m27983f(JSONArray jSONArray) {
            try {
                this.f24366f = new JSONArray(jSONArray.toString());
            } catch (JSONException unused) {
            }
            return this;
        }

        /* JADX INFO: renamed from: g */
        public b m27984g(long j8) {
            this.f24365e = j8;
            return this;
        }

        private b() {
            this.f24361a = new JSONObject();
            this.f24362b = C5625g.f24353h;
            this.f24363c = new JSONArray();
            this.f24364d = new JSONObject();
            this.f24365e = 0L;
            this.f24366f = new JSONArray();
        }
    }

    /* JADX INFO: renamed from: b */
    static C5625g m27967b(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("personalization_metadata_key");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        JSONObject jSONObject2 = jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("rollout_metadata_key");
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        return new C5625g(jSONObject.getJSONObject("configs_key"), new Date(jSONObject.getLong("fetch_time_key")), jSONObject.getJSONArray("abt_experiments_key"), jSONObject2, jSONObject.optLong("template_version_number_key"), jSONArrayOptJSONArray);
    }

    /* JADX INFO: renamed from: c */
    private Map m27968c() throws JSONException {
        HashMap map = new HashMap();
        for (int i8 = 0; i8 < m27976j().length(); i8++) {
            JSONObject jSONObject = m27976j().getJSONObject(i8);
            String string = jSONObject.getString("rolloutId");
            String string2 = jSONObject.getString("variantId");
            JSONArray jSONArray = jSONObject.getJSONArray("affectedParameterKeys");
            for (int i9 = 0; i9 < jSONArray.length(); i9++) {
                String string3 = jSONArray.getString(i9);
                if (!map.containsKey(string3)) {
                    map.put(string3, new HashMap());
                }
                Map map2 = (Map) map.get(string3);
                if (map2 != null) {
                    map2.put(string, string2);
                }
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: d */
    private static C5625g m27969d(JSONObject jSONObject) {
        return m27967b(new JSONObject(jSONObject.toString()));
    }

    /* JADX INFO: renamed from: l */
    public static b m27970l() {
        return new b();
    }

    /* JADX INFO: renamed from: e */
    public JSONArray m27971e() {
        return this.f24357d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C5625g) {
            return this.f24354a.toString().equals(((C5625g) obj).toString());
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public Set m27972f(C5625g c5625g) throws JSONException {
        JSONObject jSONObjectM27973g = m27969d(c5625g.f24354a).m27973g();
        Map mapM27968c = m27968c();
        Map mapM27968c2 = c5625g.m27968c();
        HashSet hashSet = new HashSet();
        Iterator<String> itKeys = m27973g().keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!c5625g.m27973g().has(next)) {
                hashSet.add(next);
            } else if (!m27973g().get(next).equals(c5625g.m27973g().get(next))) {
                hashSet.add(next);
            } else if ((m27975i().has(next) && !c5625g.m27975i().has(next)) || (!m27975i().has(next) && c5625g.m27975i().has(next))) {
                hashSet.add(next);
            } else if (m27975i().has(next) && c5625g.m27975i().has(next) && !m27975i().getJSONObject(next).toString().equals(c5625g.m27975i().getJSONObject(next).toString())) {
                hashSet.add(next);
            } else if (mapM27968c.containsKey(next) != mapM27968c2.containsKey(next)) {
                hashSet.add(next);
            } else if (mapM27968c.containsKey(next) && mapM27968c2.containsKey(next) && !((Map) mapM27968c.get(next)).equals(mapM27968c2.get(next))) {
                hashSet.add(next);
            } else {
                jSONObjectM27973g.remove(next);
            }
        }
        Iterator<String> itKeys2 = jSONObjectM27973g.keys();
        while (itKeys2.hasNext()) {
            hashSet.add(itKeys2.next());
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: g */
    public JSONObject m27973g() {
        return this.f24355b;
    }

    /* JADX INFO: renamed from: h */
    public Date m27974h() {
        return this.f24356c;
    }

    public int hashCode() {
        return this.f24354a.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public JSONObject m27975i() {
        return this.f24358e;
    }

    /* JADX INFO: renamed from: j */
    public JSONArray m27976j() {
        return this.f24360g;
    }

    /* JADX INFO: renamed from: k */
    public long m27977k() {
        return this.f24359f;
    }

    public String toString() {
        return this.f24354a.toString();
    }

    private C5625g(JSONObject jSONObject, Date date, JSONArray jSONArray, JSONObject jSONObject2, long j8, JSONArray jSONArray2) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("configs_key", jSONObject);
        jSONObject3.put("fetch_time_key", date.getTime());
        jSONObject3.put("abt_experiments_key", jSONArray);
        jSONObject3.put("personalization_metadata_key", jSONObject2);
        jSONObject3.put("template_version_number_key", j8);
        jSONObject3.put("rollout_metadata_key", jSONArray2);
        this.f24355b = jSONObject;
        this.f24356c = date;
        this.f24357d = jSONArray;
        this.f24358e = jSONObject2;
        this.f24359f = j8;
        this.f24360g = jSONArray2;
        this.f24354a = jSONObject3;
    }
}
