package p183U2;

import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: U2.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2537j implements InterfaceC2531d {

    /* JADX INFO: renamed from: k */
    private static final Bitmap.Config f10807k = Bitmap.Config.ARGB_8888;

    /* JADX INFO: renamed from: a */
    private final InterfaceC2538k f10808a;

    /* JADX INFO: renamed from: b */
    private final Set f10809b;

    /* JADX INFO: renamed from: c */
    private final long f10810c;

    /* JADX INFO: renamed from: d */
    private final a f10811d;

    /* JADX INFO: renamed from: e */
    private long f10812e;

    /* JADX INFO: renamed from: f */
    private long f10813f;

    /* JADX INFO: renamed from: g */
    private int f10814g;

    /* JADX INFO: renamed from: h */
    private int f10815h;

    /* JADX INFO: renamed from: i */
    private int f10816i;

    /* JADX INFO: renamed from: j */
    private int f10817j;

    /* JADX INFO: renamed from: U2.j$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private interface a {
        /* JADX INFO: renamed from: a */
        void mo12106a(Bitmap bitmap);

        /* JADX INFO: renamed from: b */
        void mo12107b(Bitmap bitmap);
    }

    C2537j(long j8, InterfaceC2538k interfaceC2538k, Set set) {
        this.f10810c = j8;
        this.f10812e = j8;
        this.f10808a = interfaceC2538k;
        this.f10809b = set;
        this.f10811d = new b();
    }

    /* JADX INFO: renamed from: g */
    private static void m12094g(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE) {
            throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
        }
    }

    /* JADX INFO: renamed from: h */
    private static Bitmap m12095h(int i8, int i9, Bitmap.Config config) {
        if (config == null) {
            config = f10807k;
        }
        return Bitmap.createBitmap(i8, i9, config);
    }

    /* JADX INFO: renamed from: i */
    private void m12096i() {
        if (Log.isLoggable("LruBitmapPool", 2)) {
            m12097j();
        }
    }

    /* JADX INFO: renamed from: j */
    private void m12097j() {
        Log.v("LruBitmapPool", "Hits=" + this.f10814g + ", misses=" + this.f10815h + ", puts=" + this.f10816i + ", evictions=" + this.f10817j + ", currentSize=" + this.f10813f + ", maxSize=" + this.f10812e + "\nStrategy=" + this.f10808a);
    }

    /* JADX INFO: renamed from: k */
    private void m12098k() {
        m12104r(this.f10812e);
    }

    /* JADX INFO: renamed from: l */
    private static Set m12099l() {
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        int i8 = Build.VERSION.SDK_INT;
        hashSet.add(null);
        if (i8 >= 26) {
            hashSet.remove(Bitmap.Config.HARDWARE);
        }
        return Collections.unmodifiableSet(hashSet);
    }

    /* JADX INFO: renamed from: m */
    private static InterfaceC2538k m12100m() {
        return new C2541n();
    }

    /* JADX INFO: renamed from: n */
    private synchronized Bitmap m12101n(int i8, int i9, Bitmap.Config config) {
        Bitmap bitmapMo12112e;
        try {
            m12094g(config);
            bitmapMo12112e = this.f10808a.mo12112e(i8, i9, config != null ? config : f10807k);
            if (bitmapMo12112e == null) {
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    Log.d("LruBitmapPool", "Missing bitmap=" + this.f10808a.mo12108a(i8, i9, config));
                }
                this.f10815h++;
            } else {
                this.f10814g++;
                this.f10813f -= (long) this.f10808a.mo12109b(bitmapMo12112e);
                this.f10811d.mo12106a(bitmapMo12112e);
                m12103q(bitmapMo12112e);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Log.v("LruBitmapPool", "Get bitmap=" + this.f10808a.mo12108a(i8, i9, config));
            }
            m12096i();
        } catch (Throwable th) {
            throw th;
        }
        return bitmapMo12112e;
    }

    /* JADX INFO: renamed from: p */
    private static void m12102p(Bitmap bitmap) {
        bitmap.setPremultiplied(true);
    }

    /* JADX INFO: renamed from: q */
    private static void m12103q(Bitmap bitmap) {
        bitmap.setHasAlpha(true);
        m12102p(bitmap);
    }

    /* JADX INFO: renamed from: r */
    private synchronized void m12104r(long j8) {
        while (this.f10813f > j8) {
            try {
                Bitmap bitmapRemoveLast = this.f10808a.removeLast();
                if (bitmapRemoveLast == null) {
                    if (Log.isLoggable("LruBitmapPool", 5)) {
                        Log.w("LruBitmapPool", "Size mismatch, resetting");
                        m12097j();
                    }
                    this.f10813f = 0L;
                    return;
                }
                this.f10811d.mo12106a(bitmapRemoveLast);
                this.f10813f -= (long) this.f10808a.mo12109b(bitmapRemoveLast);
                this.f10817j++;
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    Log.d("LruBitmapPool", "Evicting bitmap=" + this.f10808a.mo12110c(bitmapRemoveLast));
                }
                m12096i();
                bitmapRemoveLast.recycle();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p183U2.InterfaceC2531d
    /* JADX INFO: renamed from: a */
    public void mo12059a(int i8) {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "trimMemory, level=" + i8);
        }
        if (i8 >= 40 || i8 >= 20) {
            mo12060b();
        } else if (i8 >= 20 || i8 == 15) {
            m12104r(m12105o() / 2);
        }
    }

    @Override // p183U2.InterfaceC2531d
    /* JADX INFO: renamed from: b */
    public void mo12060b() {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "clearMemory");
        }
        m12104r(0L);
    }

    @Override // p183U2.InterfaceC2531d
    /* JADX INFO: renamed from: c */
    public synchronized void mo12061c(float f9) {
        this.f10812e = Math.round(this.f10810c * f9);
        m12098k();
    }

    @Override // p183U2.InterfaceC2531d
    /* JADX INFO: renamed from: d */
    public synchronized void mo12062d(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if (bitmap.isMutable() && this.f10808a.mo12109b(bitmap) <= this.f10812e && this.f10809b.contains(bitmap.getConfig())) {
                int iMo12109b = this.f10808a.mo12109b(bitmap);
                this.f10808a.mo12111d(bitmap);
                this.f10811d.mo12107b(bitmap);
                this.f10816i++;
                this.f10813f += (long) iMo12109b;
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    Log.v("LruBitmapPool", "Put bitmap in pool=" + this.f10808a.mo12110c(bitmap));
                }
                m12096i();
                m12098k();
                return;
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Log.v("LruBitmapPool", "Reject bitmap from pool, bitmap: " + this.f10808a.mo12110c(bitmap) + ", is mutable: " + bitmap.isMutable() + ", is allowed config: " + this.f10809b.contains(bitmap.getConfig()));
            }
            bitmap.recycle();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p183U2.InterfaceC2531d
    /* JADX INFO: renamed from: e */
    public Bitmap mo12063e(int i8, int i9, Bitmap.Config config) {
        Bitmap bitmapM12101n = m12101n(i8, i9, config);
        if (bitmapM12101n == null) {
            return m12095h(i8, i9, config);
        }
        bitmapM12101n.eraseColor(0);
        return bitmapM12101n;
    }

    @Override // p183U2.InterfaceC2531d
    /* JADX INFO: renamed from: f */
    public Bitmap mo12064f(int i8, int i9, Bitmap.Config config) {
        Bitmap bitmapM12101n = m12101n(i8, i9, config);
        return bitmapM12101n == null ? m12095h(i8, i9, config) : bitmapM12101n;
    }

    /* JADX INFO: renamed from: o */
    public long m12105o() {
        return this.f10812e;
    }

    public C2537j(long j8) {
        this(j8, m12100m(), m12099l());
    }

    /* JADX INFO: renamed from: U2.j$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b implements a {
        b() {
        }

        @Override // p183U2.C2537j.a
        /* JADX INFO: renamed from: a */
        public void mo12106a(Bitmap bitmap) {
        }

        @Override // p183U2.C2537j.a
        /* JADX INFO: renamed from: b */
        public void mo12107b(Bitmap bitmap) {
        }
    }
}
