package androidx.appcompat.widget;

/* JADX INFO: renamed from: androidx.appcompat.widget.U */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C3388U {

    /* JADX INFO: renamed from: a */
    private int f13964a = 0;

    /* JADX INFO: renamed from: b */
    private int f13965b = 0;

    /* JADX INFO: renamed from: c */
    private int f13966c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d */
    private int f13967d = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: e */
    private int f13968e = 0;

    /* JADX INFO: renamed from: f */
    private int f13969f = 0;

    /* JADX INFO: renamed from: g */
    private boolean f13970g = false;

    /* JADX INFO: renamed from: h */
    private boolean f13971h = false;

    C3388U() {
    }

    /* JADX INFO: renamed from: a */
    public int m15323a() {
        return this.f13970g ? this.f13964a : this.f13965b;
    }

    /* JADX INFO: renamed from: b */
    public int m15324b() {
        return this.f13964a;
    }

    /* JADX INFO: renamed from: c */
    public int m15325c() {
        return this.f13965b;
    }

    /* JADX INFO: renamed from: d */
    public int m15326d() {
        return this.f13970g ? this.f13965b : this.f13964a;
    }

    /* JADX INFO: renamed from: e */
    public void m15327e(int i8, int i9) {
        this.f13971h = false;
        if (i8 != Integer.MIN_VALUE) {
            this.f13968e = i8;
            this.f13964a = i8;
        }
        if (i9 != Integer.MIN_VALUE) {
            this.f13969f = i9;
            this.f13965b = i9;
        }
    }

    /* JADX INFO: renamed from: f */
    public void m15328f(boolean z8) {
        if (z8 == this.f13970g) {
            return;
        }
        this.f13970g = z8;
        if (!this.f13971h) {
            this.f13964a = this.f13968e;
            this.f13965b = this.f13969f;
            return;
        }
        if (z8) {
            int i8 = this.f13967d;
            if (i8 == Integer.MIN_VALUE) {
                i8 = this.f13968e;
            }
            this.f13964a = i8;
            int i9 = this.f13966c;
            if (i9 == Integer.MIN_VALUE) {
                i9 = this.f13969f;
            }
            this.f13965b = i9;
            return;
        }
        int i10 = this.f13966c;
        if (i10 == Integer.MIN_VALUE) {
            i10 = this.f13968e;
        }
        this.f13964a = i10;
        int i11 = this.f13967d;
        if (i11 == Integer.MIN_VALUE) {
            i11 = this.f13969f;
        }
        this.f13965b = i11;
    }

    /* JADX INFO: renamed from: g */
    public void m15329g(int i8, int i9) {
        this.f13966c = i8;
        this.f13967d = i9;
        this.f13971h = true;
        if (this.f13970g) {
            if (i9 != Integer.MIN_VALUE) {
                this.f13964a = i9;
            }
            if (i8 != Integer.MIN_VALUE) {
                this.f13965b = i8;
                return;
            }
            return;
        }
        if (i8 != Integer.MIN_VALUE) {
            this.f13964a = i8;
        }
        if (i9 != Integer.MIN_VALUE) {
            this.f13965b = i9;
        }
    }
}
