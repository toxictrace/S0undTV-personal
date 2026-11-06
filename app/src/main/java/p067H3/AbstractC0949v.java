package p067H3;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.io.Reader;

/* JADX INFO: renamed from: H3.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0949v {
    /* JADX INFO: renamed from: a */
    static AbstractC0949v m4159a(long j8) {
        return new C0939l(j8);
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC0949v m4160b(Reader reader) throws IOException {
        JsonReader jsonReader = new JsonReader(reader);
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (jsonReader.nextName().equals("nextRequestWaitMillis")) {
                    if (jsonReader.peek() == JsonToken.STRING) {
                        AbstractC0949v abstractC0949vM4159a = m4159a(Long.parseLong(jsonReader.nextString()));
                        jsonReader.close();
                        return abstractC0949vM4159a;
                    }
                    AbstractC0949v abstractC0949vM4159a2 = m4159a(jsonReader.nextLong());
                    jsonReader.close();
                    return abstractC0949vM4159a2;
                }
                jsonReader.skipValue();
            }
            throw new IOException("Response is missing nextRequestWaitMillis field.");
        } catch (Throwable th) {
            jsonReader.close();
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract long mo4140c();
}
