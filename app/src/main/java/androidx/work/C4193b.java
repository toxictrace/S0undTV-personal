package androidx.work;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p169S6.AbstractC2364j;
import p169S6.AbstractC2370p;
import p264c7.AbstractC4373c;
import p295f7.InterfaceC6123l;
import p305g7.AbstractC6215C;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p305g7.AbstractC6233o;
import p320i2.AbstractC6324f;
import p320i2.AbstractC6340v;
import p361m7.InterfaceC6677b;

/* JADX INFO: renamed from: androidx.work.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4193b {

    /* JADX INFO: renamed from: b */
    public static final b f19681b = new b(null);

    /* JADX INFO: renamed from: c */
    public static final C4193b f19682c = new a().m22054a();

    /* JADX INFO: renamed from: a */
    private final Map f19683a;

    /* JADX INFO: renamed from: androidx.work.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final Map f19684a = new LinkedHashMap();

        /* JADX INFO: renamed from: e */
        private final a m22053e(String str, Object obj) {
            this.f19684a.put(str, obj);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final C4193b m22054a() {
            C4193b c4193b = new C4193b(this.f19684a);
            C4193b.f19681b.m22066e(c4193b);
            return c4193b;
        }

        /* JADX INFO: renamed from: b */
        public final a m22055b(String str, Object obj) {
            AbstractC6232n.m31003e(str, "key");
            Map map = this.f19684a;
            if (obj == null) {
                obj = null;
            } else {
                InterfaceC6677b interfaceC6677bM30953b = AbstractC6215C.m30953b(obj.getClass());
                if (!(AbstractC6232n.m30999a(interfaceC6677bM30953b, AbstractC6215C.m30953b(Boolean.TYPE)) ? true : AbstractC6232n.m30999a(interfaceC6677bM30953b, AbstractC6215C.m30953b(Byte.TYPE)) ? true : AbstractC6232n.m30999a(interfaceC6677bM30953b, AbstractC6215C.m30953b(Integer.TYPE)) ? true : AbstractC6232n.m30999a(interfaceC6677bM30953b, AbstractC6215C.m30953b(Long.TYPE)) ? true : AbstractC6232n.m30999a(interfaceC6677bM30953b, AbstractC6215C.m30953b(Float.TYPE)) ? true : AbstractC6232n.m30999a(interfaceC6677bM30953b, AbstractC6215C.m30953b(Double.TYPE)) ? true : AbstractC6232n.m30999a(interfaceC6677bM30953b, AbstractC6215C.m30953b(String.class)) ? true : AbstractC6232n.m30999a(interfaceC6677bM30953b, AbstractC6215C.m30953b(Boolean[].class)) ? true : AbstractC6232n.m30999a(interfaceC6677bM30953b, AbstractC6215C.m30953b(Byte[].class)) ? true : AbstractC6232n.m30999a(interfaceC6677bM30953b, AbstractC6215C.m30953b(Integer[].class)) ? true : AbstractC6232n.m30999a(interfaceC6677bM30953b, AbstractC6215C.m30953b(Long[].class)) ? true : AbstractC6232n.m30999a(interfaceC6677bM30953b, AbstractC6215C.m30953b(Float[].class)) ? true : AbstractC6232n.m30999a(interfaceC6677bM30953b, AbstractC6215C.m30953b(Double[].class)) ? true : AbstractC6232n.m30999a(interfaceC6677bM30953b, AbstractC6215C.m30953b(String[].class)))) {
                    if (AbstractC6232n.m30999a(interfaceC6677bM30953b, AbstractC6215C.m30953b(boolean[].class))) {
                        obj = AbstractC6324f.m31299h((boolean[]) obj);
                    } else if (AbstractC6232n.m30999a(interfaceC6677bM30953b, AbstractC6215C.m30953b(byte[].class))) {
                        obj = AbstractC6324f.m31300i((byte[]) obj);
                    } else if (AbstractC6232n.m30999a(interfaceC6677bM30953b, AbstractC6215C.m30953b(int[].class))) {
                        obj = AbstractC6324f.m31303l((int[]) obj);
                    } else if (AbstractC6232n.m30999a(interfaceC6677bM30953b, AbstractC6215C.m30953b(long[].class))) {
                        obj = AbstractC6324f.m31304m((long[]) obj);
                    } else if (AbstractC6232n.m30999a(interfaceC6677bM30953b, AbstractC6215C.m30953b(float[].class))) {
                        obj = AbstractC6324f.m31302k((float[]) obj);
                    } else {
                        if (!AbstractC6232n.m30999a(interfaceC6677bM30953b, AbstractC6215C.m30953b(double[].class))) {
                            throw new IllegalArgumentException("Key " + str + " has invalid type " + interfaceC6677bM30953b);
                        }
                        obj = AbstractC6324f.m31301j((double[]) obj);
                    }
                }
            }
            map.put(str, obj);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public final a m22056c(C4193b c4193b) {
            AbstractC6232n.m31003e(c4193b, "data");
            m22057d(c4193b.f19683a);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public final a m22057d(Map map) {
            AbstractC6232n.m31003e(map, "values");
            for (Map.Entry entry : map.entrySet()) {
                m22055b((String) entry.getKey(), entry.getValue());
            }
            return this;
        }

        /* JADX INFO: renamed from: f */
        public final a m22058f(String str, String str2) {
            AbstractC6232n.m31003e(str, "key");
            return m22053e(str, str2);
        }
    }

    /* JADX INFO: renamed from: androidx.work.b$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {
        public /* synthetic */ b(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: b */
        private static final boolean m22059b(ByteArrayInputStream byteArrayInputStream) throws IOException {
            byte[] bArr = new byte[2];
            byteArrayInputStream.read(bArr);
            byte b9 = (byte) (-21267);
            boolean z8 = false;
            if (bArr[0] == ((byte) 16777132) && bArr[1] == b9) {
                z8 = true;
            }
            byteArrayInputStream.reset();
            return z8;
        }

        /* JADX INFO: renamed from: c */
        private static final void m22060c(DataInputStream dataInputStream) throws IOException {
            short s8 = dataInputStream.readShort();
            if (s8 != -21521) {
                throw new IllegalStateException(("Magic number doesn't match: " + ((int) s8)).toString());
            }
            short s9 = dataInputStream.readShort();
            if (s9 == 1) {
                return;
            }
            throw new IllegalStateException(("Unsupported version number: " + ((int) s9)).toString());
        }

        /* JADX INFO: renamed from: d */
        private static final Object m22061d(DataInputStream dataInputStream, byte b9) throws IOException {
            if (b9 == 0) {
                return null;
            }
            if (b9 == 1) {
                return Boolean.valueOf(dataInputStream.readBoolean());
            }
            if (b9 == 2) {
                return Byte.valueOf(dataInputStream.readByte());
            }
            if (b9 == 3) {
                return Integer.valueOf(dataInputStream.readInt());
            }
            if (b9 == 4) {
                return Long.valueOf(dataInputStream.readLong());
            }
            if (b9 == 5) {
                return Float.valueOf(dataInputStream.readFloat());
            }
            if (b9 == 6) {
                return Double.valueOf(dataInputStream.readDouble());
            }
            if (b9 == 7) {
                return dataInputStream.readUTF();
            }
            int i8 = 0;
            if (b9 == 8) {
                int i9 = dataInputStream.readInt();
                Boolean[] boolArr = new Boolean[i9];
                while (i8 < i9) {
                    boolArr[i8] = Boolean.valueOf(dataInputStream.readBoolean());
                    i8++;
                }
                return boolArr;
            }
            if (b9 == 9) {
                int i10 = dataInputStream.readInt();
                Byte[] bArr = new Byte[i10];
                while (i8 < i10) {
                    bArr[i8] = Byte.valueOf(dataInputStream.readByte());
                    i8++;
                }
                return bArr;
            }
            if (b9 == 10) {
                int i11 = dataInputStream.readInt();
                Integer[] numArr = new Integer[i11];
                while (i8 < i11) {
                    numArr[i8] = Integer.valueOf(dataInputStream.readInt());
                    i8++;
                }
                return numArr;
            }
            if (b9 == 11) {
                int i12 = dataInputStream.readInt();
                Long[] lArr = new Long[i12];
                while (i8 < i12) {
                    lArr[i8] = Long.valueOf(dataInputStream.readLong());
                    i8++;
                }
                return lArr;
            }
            if (b9 == 12) {
                int i13 = dataInputStream.readInt();
                Float[] fArr = new Float[i13];
                while (i8 < i13) {
                    fArr[i8] = Float.valueOf(dataInputStream.readFloat());
                    i8++;
                }
                return fArr;
            }
            if (b9 == 13) {
                int i14 = dataInputStream.readInt();
                Double[] dArr = new Double[i14];
                while (i8 < i14) {
                    dArr[i8] = Double.valueOf(dataInputStream.readDouble());
                    i8++;
                }
                return dArr;
            }
            if (b9 != 14) {
                throw new IllegalStateException("Unsupported type " + ((int) b9));
            }
            int i15 = dataInputStream.readInt();
            String[] strArr = new String[i15];
            while (i8 < i15) {
                String utf = dataInputStream.readUTF();
                if (AbstractC6232n.m30999a(utf, "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d")) {
                    utf = null;
                }
                strArr[i8] = utf;
                i8++;
            }
            return strArr;
        }

        /* JADX INFO: renamed from: f */
        private static final void m22062f(DataOutputStream dataOutputStream, Object[] objArr) throws IOException {
            int i8;
            InterfaceC6677b interfaceC6677bM30953b = AbstractC6215C.m30953b(objArr.getClass());
            if (AbstractC6232n.m30999a(interfaceC6677bM30953b, AbstractC6215C.m30953b(Boolean[].class))) {
                i8 = 8;
            } else if (AbstractC6232n.m30999a(interfaceC6677bM30953b, AbstractC6215C.m30953b(Byte[].class))) {
                i8 = 9;
            } else if (AbstractC6232n.m30999a(interfaceC6677bM30953b, AbstractC6215C.m30953b(Integer[].class))) {
                i8 = 10;
            } else if (AbstractC6232n.m30999a(interfaceC6677bM30953b, AbstractC6215C.m30953b(Long[].class))) {
                i8 = 11;
            } else if (AbstractC6232n.m30999a(interfaceC6677bM30953b, AbstractC6215C.m30953b(Float[].class))) {
                i8 = 12;
            } else if (AbstractC6232n.m30999a(interfaceC6677bM30953b, AbstractC6215C.m30953b(Double[].class))) {
                i8 = 13;
            } else {
                if (!AbstractC6232n.m30999a(interfaceC6677bM30953b, AbstractC6215C.m30953b(String[].class))) {
                    throw new IllegalArgumentException("Unsupported value type " + AbstractC6215C.m30953b(objArr.getClass()).mo30986a());
                }
                i8 = 14;
            }
            dataOutputStream.writeByte(i8);
            dataOutputStream.writeInt(objArr.length);
            for (Object obj : objArr) {
                if (i8 == 8) {
                    Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
                    dataOutputStream.writeBoolean(bool != null ? bool.booleanValue() : false);
                } else if (i8 == 9) {
                    Byte b9 = obj instanceof Byte ? (Byte) obj : null;
                    dataOutputStream.writeByte(b9 != null ? b9.byteValue() : (byte) 0);
                } else if (i8 == 10) {
                    Integer num = obj instanceof Integer ? (Integer) obj : null;
                    dataOutputStream.writeInt(num != null ? num.intValue() : 0);
                } else if (i8 == 11) {
                    Long l8 = obj instanceof Long ? (Long) obj : null;
                    dataOutputStream.writeLong(l8 != null ? l8.longValue() : 0L);
                } else if (i8 == 12) {
                    Float f9 = obj instanceof Float ? (Float) obj : null;
                    dataOutputStream.writeFloat(f9 != null ? f9.floatValue() : 0.0f);
                } else if (i8 == 13) {
                    Double d9 = obj instanceof Double ? (Double) obj : null;
                    dataOutputStream.writeDouble(d9 != null ? d9.doubleValue() : 0.0d);
                } else if (i8 == 14) {
                    String str = obj instanceof String ? (String) obj : null;
                    if (str == null) {
                        str = "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d";
                    }
                    dataOutputStream.writeUTF(str);
                }
            }
        }

        /* JADX INFO: renamed from: g */
        private static final void m22063g(DataOutputStream dataOutputStream, String str, Object obj) throws IOException {
            if (obj == null) {
                dataOutputStream.writeByte(0);
            } else if (obj instanceof Boolean) {
                dataOutputStream.writeByte(1);
                dataOutputStream.writeBoolean(((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                dataOutputStream.writeByte(2);
                dataOutputStream.writeByte(((Number) obj).byteValue());
            } else if (obj instanceof Integer) {
                dataOutputStream.writeByte(3);
                dataOutputStream.writeInt(((Number) obj).intValue());
            } else if (obj instanceof Long) {
                dataOutputStream.writeByte(4);
                dataOutputStream.writeLong(((Number) obj).longValue());
            } else if (obj instanceof Float) {
                dataOutputStream.writeByte(5);
                dataOutputStream.writeFloat(((Number) obj).floatValue());
            } else if (obj instanceof Double) {
                dataOutputStream.writeByte(6);
                dataOutputStream.writeDouble(((Number) obj).doubleValue());
            } else if (obj instanceof String) {
                dataOutputStream.writeByte(7);
                dataOutputStream.writeUTF((String) obj);
            } else {
                if (!(obj instanceof Object[])) {
                    throw new IllegalArgumentException("Unsupported value type " + AbstractC6215C.m30953b(obj.getClass()).mo30987b());
                }
                m22062f(dataOutputStream, (Object[]) obj);
            }
            dataOutputStream.writeUTF(str);
        }

        /* JADX INFO: renamed from: h */
        private static final void m22064h(DataOutputStream dataOutputStream) throws IOException {
            dataOutputStream.writeShort(-21521);
            dataOutputStream.writeShort(1);
        }

        /* JADX INFO: renamed from: a */
        public final C4193b m22065a(byte[] bArr) {
            AbstractC6232n.m31003e(bArr, "bytes");
            if (bArr.length > 10240) {
                throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
            }
            if (bArr.length == 0) {
                return C4193b.f19682c;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                int i8 = 0;
                if (m22059b(byteArrayInputStream)) {
                    ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                    try {
                        int i9 = objectInputStream.readInt();
                        while (i8 < i9) {
                            String utf = objectInputStream.readUTF();
                            AbstractC6232n.m31002d(utf, "readUTF()");
                            linkedHashMap.put(utf, objectInputStream.readObject());
                            i8++;
                        }
                        AbstractC4373c.m22937a(objectInputStream, null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AbstractC4373c.m22937a(objectInputStream, th);
                            throw th2;
                        }
                    }
                } else {
                    DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
                    try {
                        m22060c(dataInputStream);
                        int i10 = dataInputStream.readInt();
                        while (i8 < i10) {
                            Object objM22061d = m22061d(dataInputStream, dataInputStream.readByte());
                            String utf2 = dataInputStream.readUTF();
                            AbstractC6232n.m31002d(utf2, "key");
                            linkedHashMap.put(utf2, objM22061d);
                            i8++;
                        }
                        AbstractC4373c.m22937a(dataInputStream, null);
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            AbstractC4373c.m22937a(dataInputStream, th3);
                            throw th4;
                        }
                    }
                }
            } catch (IOException e9) {
                AbstractC6340v.m31329e().mo31335d(AbstractC6324f.f28138a, "Error in Data#fromByteArray: ", e9);
            } catch (ClassNotFoundException e10) {
                AbstractC6340v.m31329e().mo31335d(AbstractC6324f.f28138a, "Error in Data#fromByteArray: ", e10);
            }
            return new C4193b(linkedHashMap);
        }

        /* JADX INFO: renamed from: e */
        public final byte[] m22066e(C4193b c4193b) {
            AbstractC6232n.m31003e(c4193b, "data");
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                try {
                    m22064h(dataOutputStream);
                    dataOutputStream.writeInt(c4193b.m22052f());
                    for (Map.Entry entry : c4193b.f19683a.entrySet()) {
                        m22063g(dataOutputStream, (String) entry.getKey(), entry.getValue());
                    }
                    dataOutputStream.flush();
                    if (dataOutputStream.size() > 10240) {
                        throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
                    }
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    AbstractC4373c.m22937a(dataOutputStream, null);
                    AbstractC6232n.m31002d(byteArray, "{\n                ByteAr…          }\n            }");
                    return byteArray;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC4373c.m22937a(dataOutputStream, th);
                        throw th2;
                    }
                }
            } catch (IOException e9) {
                AbstractC6340v.m31329e().mo31335d(AbstractC6324f.f28138a, "Error in Data#toByteArray: ", e9);
                return new byte[0];
            }
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: androidx.work.b$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class c extends AbstractC6233o implements InterfaceC6123l {

        /* JADX INFO: renamed from: o */
        public static final c f19685o = new c();

        c() {
            super(1);
        }

        @Override // p295f7.InterfaceC6123l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final CharSequence mo103a(Map.Entry entry) {
            AbstractC6232n.m31003e(entry, "<name for destructuring parameter 0>");
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(" : ");
            if (value instanceof Object[]) {
                value = Arrays.toString((Object[]) value);
                AbstractC6232n.m31002d(value, "toString(this)");
            }
            sb.append(value);
            return sb.toString();
        }
    }

    public C4193b(C4193b c4193b) {
        AbstractC6232n.m31003e(c4193b, "other");
        this.f19683a = new HashMap(c4193b.f19683a);
    }

    /* JADX INFO: renamed from: b */
    public static final C4193b m22047b(byte[] bArr) {
        return f19681b.m22065a(bArr);
    }

    /* JADX INFO: renamed from: g */
    public static final byte[] m22048g(C4193b c4193b) {
        return f19681b.m22066e(c4193b);
    }

    /* JADX INFO: renamed from: c */
    public final Map m22049c() {
        Map mapUnmodifiableMap = Collections.unmodifiableMap(this.f19683a);
        AbstractC6232n.m31002d(mapUnmodifiableMap, "unmodifiableMap(values)");
        return mapUnmodifiableMap;
    }

    /* JADX INFO: renamed from: d */
    public final String m22050d(String str) {
        AbstractC6232n.m31003e(str, "key");
        Object obj = this.f19683a.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m22051e(String str, Class cls) {
        AbstractC6232n.m31003e(str, "key");
        AbstractC6232n.m31003e(cls, "klass");
        Object obj = this.f19683a.get(str);
        return obj != null && cls.isAssignableFrom(obj.getClass());
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005c  */
    public boolean equals(Object obj) {
        boolean zM30999a;
        if (this == obj) {
            return true;
        }
        if (obj == null || !AbstractC6232n.m30999a(C4193b.class, obj.getClass())) {
            return false;
        }
        C4193b c4193b = (C4193b) obj;
        Set<String> setKeySet = this.f19683a.keySet();
        if (!AbstractC6232n.m30999a(setKeySet, c4193b.f19683a.keySet())) {
            return false;
        }
        for (String str : setKeySet) {
            Object obj2 = this.f19683a.get(str);
            Object obj3 = c4193b.f19683a.get(str);
            if (obj2 == null || obj3 == null) {
                zM30999a = obj2 == obj3;
            } else if (obj2 instanceof Object[]) {
                Object[] objArr = (Object[]) obj2;
                if (obj3 instanceof Object[]) {
                    zM30999a = AbstractC2364j.m10981d(objArr, (Object[]) obj3);
                } else {
                    zM30999a = AbstractC6232n.m30999a(obj2, obj3);
                }
            } else {
                zM30999a = AbstractC6232n.m30999a(obj2, obj3);
            }
            if (!zM30999a) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final int m22052f() {
        return this.f19683a.size();
    }

    public int hashCode() {
        int iHashCode = 0;
        for (Map.Entry entry : this.f19683a.entrySet()) {
            Object value = entry.getValue();
            iHashCode += value instanceof Object[] ? Objects.hashCode(entry.getKey()) ^ AbstractC2364j.m10979b((Object[]) value) : entry.hashCode();
        }
        return iHashCode * 31;
    }

    public String toString() {
        String str = "Data {" + AbstractC2370p.m11073U(this.f19683a.entrySet(), null, null, null, 0, null, c.f19685o, 31, null) + "}";
        AbstractC6232n.m31002d(str, "StringBuilder().apply(builderAction).toString()");
        return str;
    }

    public C4193b(Map map) {
        AbstractC6232n.m31003e(map, "values");
        this.f19683a = new HashMap(map);
    }
}
