package p120N2;

import android.os.Build;
import android.os.StrictMode;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: N2.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1745b implements Closeable {

    /* JADX INFO: renamed from: n */
    private final File f7595n;

    /* JADX INFO: renamed from: o */
    private final File f7596o;

    /* JADX INFO: renamed from: p */
    private final File f7597p;

    /* JADX INFO: renamed from: q */
    private final File f7598q;

    /* JADX INFO: renamed from: r */
    private final int f7599r;

    /* JADX INFO: renamed from: s */
    private long f7600s;

    /* JADX INFO: renamed from: t */
    private final int f7601t;

    /* JADX INFO: renamed from: u */
    private final boolean f7602u;

    /* JADX INFO: renamed from: w */
    private Writer f7604w;

    /* JADX INFO: renamed from: y */
    private int f7606y;

    /* JADX INFO: renamed from: v */
    private long f7603v = 0;

    /* JADX INFO: renamed from: x */
    private final LinkedHashMap f7605x = new LinkedHashMap(0, 0.75f, true);

    /* JADX INFO: renamed from: z */
    private long f7607z = 0;

    /* JADX INFO: renamed from: A */
    final ThreadPoolExecutor f7593A = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b(null));

    /* JADX INFO: renamed from: B */
    private final Callable f7594B = new a();

    /* JADX INFO: renamed from: N2.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Callable {
        a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            synchronized (C1745b.this) {
                try {
                    if (C1745b.this.f7604w == null) {
                        return null;
                    }
                    C1745b.this.m8305S0();
                    if (C1745b.this.m8297A0()) {
                        C1745b.this.m8302L0();
                        C1745b.this.f7606y = 0;
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: N2.b$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b implements ThreadFactory {
        private b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: N2.b$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public final class c {

        /* JADX INFO: renamed from: a */
        private final d f7609a;

        /* JADX INFO: renamed from: b */
        private final boolean[] f7610b;

        /* JADX INFO: renamed from: c */
        private boolean f7611c;

        /* synthetic */ c(C1745b c1745b, d dVar, a aVar) {
            this(dVar);
        }

        /* JADX INFO: renamed from: a */
        public void m8327a() {
            C1745b.this.m8307X(this, false);
        }

        /* JADX INFO: renamed from: b */
        public void m8328b() {
            if (this.f7611c) {
                return;
            }
            try {
                m8327a();
            } catch (IOException unused) {
            }
        }

        /* JADX INFO: renamed from: e */
        public void m8329e() {
            C1745b.this.m8307X(this, true);
            this.f7611c = true;
        }

        /* JADX INFO: renamed from: f */
        public File m8330f(int i8) {
            File fileM8343k;
            synchronized (C1745b.this) {
                try {
                    if (this.f7609a.f7618f != this) {
                        throw new IllegalStateException();
                    }
                    if (!this.f7609a.f7617e) {
                        this.f7610b[i8] = true;
                    }
                    fileM8343k = this.f7609a.m8343k(i8);
                    C1745b.this.f7595n.mkdirs();
                } catch (Throwable th) {
                    throw th;
                }
            }
            return fileM8343k;
        }

        private c(d dVar) {
            this.f7609a = dVar;
            this.f7610b = dVar.f7617e ? null : new boolean[C1745b.this.f7601t];
        }
    }

    /* JADX INFO: renamed from: N2.b$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class d {

        /* JADX INFO: renamed from: a */
        private final String f7613a;

        /* JADX INFO: renamed from: b */
        private final long[] f7614b;

        /* JADX INFO: renamed from: c */
        File[] f7615c;

        /* JADX INFO: renamed from: d */
        File[] f7616d;

        /* JADX INFO: renamed from: e */
        private boolean f7617e;

        /* JADX INFO: renamed from: f */
        private c f7618f;

        /* JADX INFO: renamed from: g */
        private long f7619g;

        /* synthetic */ d(C1745b c1745b, String str, a aVar) {
            this(str);
        }

        /* JADX INFO: renamed from: m */
        private IOException m8340m(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: n */
        public void m8341n(String[] strArr) throws IOException {
            if (strArr.length != C1745b.this.f7601t) {
                throw m8340m(strArr);
            }
            for (int i8 = 0; i8 < strArr.length; i8++) {
                try {
                    this.f7614b[i8] = Long.parseLong(strArr[i8]);
                } catch (NumberFormatException unused) {
                    throw m8340m(strArr);
                }
            }
        }

        /* JADX INFO: renamed from: j */
        public File m8342j(int i8) {
            File[] fileArr = this.f7615c;
            if (fileArr != null) {
                return fileArr[i8];
            }
            return new File(C1745b.this.f7595n, this.f7613a + "." + i8);
        }

        /* JADX INFO: renamed from: k */
        public File m8343k(int i8) {
            File[] fileArr = this.f7616d;
            if (fileArr != null) {
                return fileArr[i8];
            }
            return new File(C1745b.this.f7595n, this.f7613a + "." + i8 + ".tmp");
        }

        /* JADX INFO: renamed from: l */
        public String m8344l() {
            StringBuilder sb = new StringBuilder();
            for (long j8 : this.f7614b) {
                sb.append(' ');
                sb.append(j8);
            }
            return sb.toString();
        }

        private d(String str) {
            this.f7613a = str;
            this.f7614b = new long[C1745b.this.f7601t];
            if (C1745b.this.f7602u) {
                this.f7615c = new File[C1745b.this.f7601t];
                this.f7616d = new File[C1745b.this.f7601t];
                StringBuilder sb = new StringBuilder(str);
                sb.append('.');
                int length = sb.length();
                for (int i8 = 0; i8 < C1745b.this.f7601t; i8++) {
                    sb.append(i8);
                    this.f7615c[i8] = new File(C1745b.this.f7595n, sb.toString());
                    sb.append(".tmp");
                    this.f7616d[i8] = new File(C1745b.this.f7595n, sb.toString());
                    sb.setLength(length);
                }
            }
        }
    }

    /* JADX INFO: renamed from: N2.b$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public final class e {

        /* JADX INFO: renamed from: a */
        private final String f7621a;

        /* JADX INFO: renamed from: b */
        private final long f7622b;

        /* JADX INFO: renamed from: c */
        private final long[] f7623c;

        /* JADX INFO: renamed from: d */
        private final File[] f7624d;

        /* synthetic */ e(C1745b c1745b, String str, long j8, File[] fileArr, long[] jArr, a aVar) {
            this(str, j8, fileArr, jArr);
        }

        /* JADX INFO: renamed from: a */
        public File m8345a(int i8) {
            File[] fileArr = this.f7624d;
            if (fileArr != null) {
                return fileArr[i8];
            }
            return new File(C1745b.this.f7595n, this.f7621a + "." + i8);
        }

        private e(String str, long j8, File[] fileArr, long[] jArr) {
            this.f7621a = str;
            this.f7622b = j8;
            this.f7624d = fileArr;
            this.f7623c = jArr;
        }
    }

    private C1745b(File file, int i8, int i9, long j8, boolean z8) {
        this.f7595n = file;
        this.f7599r = i8;
        this.f7596o = new File(file, "journal");
        this.f7597p = new File(file, "journal.tmp");
        this.f7598q = new File(file, "journal.bkp");
        this.f7601t = i9;
        this.f7600s = j8;
        this.f7602u = z8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A0 */
    public boolean m8297A0() {
        int i8 = this.f7606y;
        return i8 >= 2000 && i8 >= this.f7605x.size();
    }

    /* JADX INFO: renamed from: D0 */
    private void m8298D0() throws IOException {
        m8308Z(this.f7597p);
        Iterator it = this.f7605x.values().iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            int i8 = 0;
            if (dVar.f7618f == null) {
                while (i8 < this.f7601t) {
                    this.f7603v += dVar.f7614b[i8];
                    i8++;
                }
            } else {
                dVar.f7618f = null;
                while (i8 < this.f7601t) {
                    m8308Z(dVar.m8342j(i8));
                    m8308Z(dVar.m8343k(i8));
                    i8++;
                }
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: F0 */
    private void m8299F0() {
        C1746c c1746c = new C1746c(new FileInputStream(this.f7596o), AbstractC1747d.f7632a);
        try {
            String strM8349k = c1746c.m8349k();
            String strM8349k2 = c1746c.m8349k();
            String strM8349k3 = c1746c.m8349k();
            String strM8349k4 = c1746c.m8349k();
            String strM8349k5 = c1746c.m8349k();
            if (!"libcore.io.DiskLruCache".equals(strM8349k) || !"1".equals(strM8349k2) || !Integer.toString(this.f7599r).equals(strM8349k3) || !Integer.toString(this.f7601t).equals(strM8349k4) || !"".equals(strM8349k5)) {
                throw new IOException("unexpected journal header: [" + strM8349k + ", " + strM8349k2 + ", " + strM8349k4 + ", " + strM8349k5 + "]");
            }
            int i8 = 0;
            while (true) {
                try {
                    m8300H0(c1746c.m8349k());
                    i8++;
                } catch (EOFException unused) {
                    this.f7606y = i8 - this.f7605x.size();
                    if (c1746c.m8348c()) {
                        m8302L0();
                    } else {
                        this.f7604w = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f7596o, true), AbstractC1747d.f7632a));
                    }
                    AbstractC1747d.m8350a(c1746c);
                    return;
                }
            }
        } catch (Throwable th) {
            AbstractC1747d.m8350a(c1746c);
            throw th;
        }
    }

    /* JADX INFO: renamed from: H0 */
    private void m8300H0(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i8 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i8);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i8);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.f7605x.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i8, iIndexOf2);
        }
        d dVar = (d) this.f7605x.get(strSubstring);
        a aVar = null;
        if (dVar == null) {
            dVar = new d(this, strSubstring, aVar);
            this.f7605x.put(strSubstring, dVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            dVar.f7617e = true;
            dVar.f7618f = null;
            dVar.m8341n(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            dVar.f7618f = new c(this, dVar, aVar);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
            return;
        }
        throw new IOException("unexpected journal line: " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L0 */
    public synchronized void m8302L0() {
        try {
            Writer writer = this.f7604w;
            if (writer != null) {
                m8306V(writer);
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f7597p), AbstractC1747d.f7632a));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write("1");
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f7599r));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f7601t));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (d dVar : this.f7605x.values()) {
                    if (dVar.f7618f != null) {
                        bufferedWriter.write("DIRTY " + dVar.f7613a + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + dVar.f7613a + dVar.m8344l() + '\n');
                    }
                }
                m8306V(bufferedWriter);
                if (this.f7596o.exists()) {
                    m8304P0(this.f7596o, this.f7598q, true);
                }
                m8304P0(this.f7597p, this.f7596o, false);
                this.f7598q.delete();
                this.f7604w = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f7596o, true), AbstractC1747d.f7632a));
            } catch (Throwable th) {
                m8306V(bufferedWriter);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: O */
    private void m8303O() {
        if (this.f7604w == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* JADX INFO: renamed from: P0 */
    private static void m8304P0(File file, File file2, boolean z8) throws IOException {
        if (z8) {
            m8308Z(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S0 */
    public void m8305S0() {
        while (this.f7603v > this.f7600s) {
            m8320M0((String) ((Map.Entry) this.f7605x.entrySet().iterator().next()).getKey());
        }
    }

    /* JADX INFO: renamed from: V */
    private static void m8306V(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.close();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public synchronized void m8307X(c cVar, boolean z8) {
        d dVar = cVar.f7609a;
        if (dVar.f7618f != cVar) {
            throw new IllegalStateException();
        }
        if (z8 && !dVar.f7617e) {
            for (int i8 = 0; i8 < this.f7601t; i8++) {
                if (!cVar.f7610b[i8]) {
                    cVar.m8327a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i8);
                }
                if (!dVar.m8343k(i8).exists()) {
                    cVar.m8327a();
                    return;
                }
            }
        }
        for (int i9 = 0; i9 < this.f7601t; i9++) {
            File fileM8343k = dVar.m8343k(i9);
            if (!z8) {
                m8308Z(fileM8343k);
            } else if (fileM8343k.exists()) {
                File fileM8342j = dVar.m8342j(i9);
                fileM8343k.renameTo(fileM8342j);
                long j8 = dVar.f7614b[i9];
                long length = fileM8342j.length();
                dVar.f7614b[i9] = length;
                this.f7603v = (this.f7603v - j8) + length;
            }
        }
        this.f7606y++;
        dVar.f7618f = null;
        if (dVar.f7617e || z8) {
            dVar.f7617e = true;
            this.f7604w.append((CharSequence) "CLEAN");
            this.f7604w.append(' ');
            this.f7604w.append((CharSequence) dVar.f7613a);
            this.f7604w.append((CharSequence) dVar.m8344l());
            this.f7604w.append('\n');
            if (z8) {
                long j9 = this.f7607z;
                this.f7607z = 1 + j9;
                dVar.f7619g = j9;
            }
        } else {
            this.f7605x.remove(dVar.f7613a);
            this.f7604w.append((CharSequence) "REMOVE");
            this.f7604w.append(' ');
            this.f7604w.append((CharSequence) dVar.f7613a);
            this.f7604w.append('\n');
        }
        m8317n0(this.f7604w);
        if (this.f7603v > this.f7600s || m8297A0()) {
            this.f7593A.submit(this.f7594B);
        }
    }

    /* JADX INFO: renamed from: Z */
    private static void m8308Z(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    /* JADX INFO: renamed from: d0 */
    private synchronized c m8312d0(String str, long j8) {
        m8303O();
        d dVar = (d) this.f7605x.get(str);
        a aVar = null;
        if (j8 != -1 && (dVar == null || dVar.f7619g != j8)) {
            return null;
        }
        if (dVar == null) {
            dVar = new d(this, str, aVar);
            this.f7605x.put(str, dVar);
        } else if (dVar.f7618f != null) {
            return null;
        }
        c cVar = new c(this, dVar, aVar);
        dVar.f7618f = cVar;
        this.f7604w.append((CharSequence) "DIRTY");
        this.f7604w.append(' ');
        this.f7604w.append((CharSequence) str);
        this.f7604w.append('\n');
        m8317n0(this.f7604w);
        return cVar;
    }

    /* JADX INFO: renamed from: k0 */
    public static C1745b m8314k0(File file, int i8, int i9, long j8, boolean z8) throws IOException {
        if (j8 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i9 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                m8304P0(file2, file3, false);
            }
        }
        C1745b c1745b = new C1745b(file, i8, i9, j8, z8);
        if (c1745b.f7596o.exists()) {
            try {
                c1745b.m8299F0();
                c1745b.m8298D0();
                return c1745b;
            } catch (IOException e9) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e9.getMessage() + ", removing");
                c1745b.m8321Y();
            }
        }
        file.mkdirs();
        C1745b c1745b2 = new C1745b(file, i8, i9, j8, z8);
        c1745b2.m8302L0();
        return c1745b2;
    }

    /* JADX INFO: renamed from: n0 */
    private static void m8317n0(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.flush();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* JADX INFO: renamed from: M0 */
    public synchronized boolean m8320M0(String str) {
        try {
            m8303O();
            d dVar = (d) this.f7605x.get(str);
            if (dVar != null && dVar.f7618f == null) {
                for (int i8 = 0; i8 < this.f7601t; i8++) {
                    File fileM8342j = dVar.m8342j(i8);
                    if (fileM8342j.exists() && !fileM8342j.delete()) {
                        throw new IOException("failed to delete " + fileM8342j);
                    }
                    this.f7603v -= dVar.f7614b[i8];
                    dVar.f7614b[i8] = 0;
                }
                this.f7606y++;
                this.f7604w.append((CharSequence) "REMOVE");
                this.f7604w.append(' ');
                this.f7604w.append((CharSequence) str);
                this.f7604w.append('\n');
                this.f7605x.remove(str);
                if (m8297A0()) {
                    this.f7593A.submit(this.f7594B);
                }
                return true;
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: Y */
    public void m8321Y() throws IOException {
        close();
        AbstractC1747d.m8351b(this.f7595n);
    }

    /* JADX INFO: renamed from: c0 */
    public c m8322c0(String str) {
        return m8312d0(str, -1L);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            if (this.f7604w == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.f7605x.values());
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                d dVar = (d) obj;
                if (dVar.f7618f != null) {
                    dVar.f7618f.m8327a();
                }
            }
            m8305S0();
            m8306V(this.f7604w);
            this.f7604w = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: y0 */
    public synchronized e m8323y0(String str) {
        Throwable th;
        try {
            try {
                m8303O();
                d dVar = (d) this.f7605x.get(str);
                if (dVar == null) {
                    return null;
                }
                if (!dVar.f7617e) {
                    return null;
                }
                for (int i8 = 0; i8 < this.f7601t; i8++) {
                    try {
                        if (!dVar.m8342j(i8).exists()) {
                            return null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                this.f7606y++;
                this.f7604w.append((CharSequence) "READ");
                this.f7604w.append(' ');
                this.f7604w.append((CharSequence) str);
                this.f7604w.append('\n');
                if (m8297A0()) {
                    this.f7593A.submit(this.f7594B);
                }
                return new e(this, str, dVar.f7619g, dVar.f7615c, dVar.f7614b, null);
            } catch (Throwable th3) {
                th = th3;
                th = th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
        }
        throw th;
    }
}
