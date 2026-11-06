package androidx.media3.exoplayer;

import android.media.MediaFormat;
import android.os.Bundle;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: androidx.media3.exoplayer.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3880b {

    /* JADX INFO: renamed from: b */
    public static final C3880b f17658b = new b().m19471a();

    /* JADX INFO: renamed from: a */
    private final Map f17659a;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.b$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private final Map f17660a;

        /* JADX INFO: renamed from: a */
        public C3880b m19471a() {
            return new C3880b(this.f17660a);
        }

        /* JADX INFO: renamed from: b */
        public b m19472b(String str) {
            this.f17660a.remove(str);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m19473c(String str, ByteBuffer byteBuffer) {
            if (byteBuffer == null) {
                this.f17660a.put(str, null);
                return this;
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
            byteBufferAllocate.put(byteBuffer.duplicate());
            byteBufferAllocate.flip();
            this.f17660a.put(str, byteBufferAllocate);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m19474d(String str, float f9) {
            this.f17660a.put(str, Float.valueOf(f9));
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m19475e(String str, int i8) {
            this.f17660a.put(str, Integer.valueOf(i8));
            return this;
        }

        /* JADX INFO: renamed from: f */
        public b m19476f(String str, long j8) {
            this.f17660a.put(str, Long.valueOf(j8));
            return this;
        }

        /* JADX INFO: renamed from: g */
        public b m19477g(String str, String str2) {
            this.f17660a.put(str, str2);
            return this;
        }

        public b() {
            this.f17660a = new HashMap();
        }

        private b(C3880b c3880b) {
            this.f17660a = new HashMap(c3880b.f17659a);
        }
    }

    /* JADX INFO: renamed from: d */
    public static b m19466d(MediaFormat mediaFormat, Set set) {
        b bVar = new b();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (mediaFormat.containsKey(str)) {
                int valueTypeForKey = mediaFormat.getValueTypeForKey(str);
                if (valueTypeForKey == 1) {
                    bVar.m19475e(str, mediaFormat.getInteger(str));
                } else if (valueTypeForKey == 2) {
                    bVar.m19476f(str, mediaFormat.getLong(str));
                } else if (valueTypeForKey == 3) {
                    bVar.m19474d(str, mediaFormat.getFloat(str));
                } else if (valueTypeForKey == 4) {
                    bVar.m19477g(str, mediaFormat.getString(str));
                } else if (valueTypeForKey == 5) {
                    bVar.m19473c(str, mediaFormat.getByteBuffer(str));
                }
            }
        }
        return bVar;
    }

    /* JADX INFO: renamed from: b */
    public void m19467b(MediaFormat mediaFormat) {
        for (Map.Entry entry : this.f17659a.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value == null) {
                mediaFormat.setString(str, null);
            } else if (value instanceof Integer) {
                mediaFormat.setInteger(str, ((Integer) value).intValue());
            } else if (value instanceof Long) {
                mediaFormat.setLong(str, ((Long) value).longValue());
            } else if (value instanceof Float) {
                mediaFormat.setFloat(str, ((Float) value).floatValue());
            } else if (value instanceof String) {
                mediaFormat.setString(str, (String) value);
            } else if (value instanceof ByteBuffer) {
                mediaFormat.setByteBuffer(str, (ByteBuffer) value);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public b m19468c() {
        return new b();
    }

    /* JADX INFO: renamed from: e */
    public Set m19469e() {
        return this.f17659a.keySet();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C3880b) {
            return this.f17659a.equals(((C3880b) obj).f17659a);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public Bundle m19470f() {
        Bundle bundle = new Bundle();
        for (Map.Entry entry : this.f17659a.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value != null) {
                if (value instanceof Integer) {
                    bundle.putInt(str, ((Integer) value).intValue());
                } else if (value instanceof Long) {
                    bundle.putLong(str, ((Long) value).longValue());
                } else if (value instanceof Float) {
                    bundle.putFloat(str, ((Float) value).floatValue());
                } else if (value instanceof String) {
                    bundle.putString(str, (String) value);
                } else if (value instanceof ByteBuffer) {
                    ByteBuffer byteBuffer = (ByteBuffer) value;
                    byte[] bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.duplicate().get(bArr);
                    bundle.putByteArray(str, bArr);
                }
            }
        }
        return bundle;
    }

    public int hashCode() {
        return this.f17659a.hashCode();
    }

    private C3880b(Map map) {
        this.f17659a = Collections.unmodifiableMap(map);
    }
}
