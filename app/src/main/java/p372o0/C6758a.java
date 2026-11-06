package p372o0;

import android.graphics.Rect;

/* JADX INFO: renamed from: o0.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6758a {

    /* JADX INFO: renamed from: a */
    public a f29581a;

    /* JADX INFO: renamed from: b */
    public a f29582b;

    /* JADX INFO: renamed from: c */
    public a f29583c;

    /* JADX INFO: renamed from: d */
    public a f29584d;

    public C6758a() {
    }

    /* JADX INFO: renamed from: b */
    private int m32400b(int i8, a aVar, int i9) {
        return i8 + aVar.f29586b + ((int) (aVar.f29585a * i9));
    }

    /* JADX INFO: renamed from: a */
    public void m32401a(Rect rect, Rect rect2) {
        a aVar = this.f29581a;
        if (aVar == null) {
            rect2.left = rect.left;
        } else {
            rect2.left = m32400b(rect.left, aVar, rect.width());
        }
        a aVar2 = this.f29583c;
        if (aVar2 == null) {
            rect2.right = rect.right;
        } else {
            rect2.right = m32400b(rect.left, aVar2, rect.width());
        }
        a aVar3 = this.f29582b;
        if (aVar3 == null) {
            rect2.top = rect.top;
        } else {
            rect2.top = m32400b(rect.top, aVar3, rect.height());
        }
        a aVar4 = this.f29584d;
        if (aVar4 == null) {
            rect2.bottom = rect.bottom;
        } else {
            rect2.bottom = m32400b(rect.top, aVar4, rect.height());
        }
    }

    public C6758a(C6758a c6758a) {
        a aVar = c6758a.f29581a;
        this.f29581a = aVar != null ? new a(aVar) : null;
        a aVar2 = c6758a.f29583c;
        this.f29583c = aVar2 != null ? new a(aVar2) : null;
        a aVar3 = c6758a.f29582b;
        this.f29582b = aVar3 != null ? new a(aVar3) : null;
        a aVar4 = c6758a.f29584d;
        this.f29584d = aVar4 != null ? new a(aVar4) : null;
    }

    /* JADX INFO: renamed from: o0.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        float f29585a;

        /* JADX INFO: renamed from: b */
        int f29586b;

        a(int i8, float f9) {
            this.f29586b = i8;
            this.f29585a = f9;
        }

        /* JADX INFO: renamed from: a */
        public static a m32402a(int i8) {
            return new a(i8, 0.0f);
        }

        /* JADX INFO: renamed from: d */
        public static a m32403d(float f9) {
            return new a(0, f9);
        }

        /* JADX INFO: renamed from: b */
        public int m32404b() {
            return this.f29586b;
        }

        /* JADX INFO: renamed from: c */
        public float m32405c() {
            return this.f29585a;
        }

        /* JADX INFO: renamed from: e */
        public void m32406e(int i8) {
            this.f29586b = i8;
        }

        /* JADX INFO: renamed from: f */
        public void m32407f(float f9) {
            this.f29585a = f9;
        }

        a(a aVar) {
            this.f29585a = aVar.f29585a;
            this.f29586b = aVar.f29586b;
        }
    }
}
