package androidx.recyclerview.widget;

/* JADX INFO: renamed from: androidx.recyclerview.widget.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4110c implements InterfaceC4118k {

    /* JADX INFO: renamed from: a */
    final InterfaceC4118k f19087a;

    /* JADX INFO: renamed from: b */
    int f19088b = 0;

    /* JADX INFO: renamed from: c */
    int f19089c = -1;

    /* JADX INFO: renamed from: d */
    int f19090d = -1;

    /* JADX INFO: renamed from: e */
    Object f19091e = null;

    public C4110c(InterfaceC4118k interfaceC4118k) {
        this.f19087a = interfaceC4118k;
    }

    @Override // androidx.recyclerview.widget.InterfaceC4118k
    /* JADX INFO: renamed from: a */
    public void mo5200a(int i8, int i9) {
        m21437e();
        this.f19087a.mo5200a(i8, i9);
    }

    @Override // androidx.recyclerview.widget.InterfaceC4118k
    /* JADX INFO: renamed from: b */
    public void mo5201b(int i8, int i9) {
        int i10;
        if (this.f19088b == 1 && i8 >= (i10 = this.f19089c)) {
            int i11 = this.f19090d;
            if (i8 <= i10 + i11) {
                this.f19090d = i11 + i9;
                this.f19089c = Math.min(i8, i10);
                return;
            }
        }
        m21437e();
        this.f19089c = i8;
        this.f19090d = i9;
        this.f19088b = 1;
    }

    @Override // androidx.recyclerview.widget.InterfaceC4118k
    /* JADX INFO: renamed from: c */
    public void mo5202c(int i8, int i9) {
        int i10;
        if (this.f19088b == 2 && (i10 = this.f19089c) >= i8 && i10 <= i8 + i9) {
            this.f19090d += i9;
            this.f19089c = i8;
        } else {
            m21437e();
            this.f19089c = i8;
            this.f19090d = i9;
            this.f19088b = 2;
        }
    }

    @Override // androidx.recyclerview.widget.InterfaceC4118k
    /* JADX INFO: renamed from: d */
    public void mo5203d(int i8, int i9, Object obj) {
        int i10;
        if (this.f19088b == 3) {
            int i11 = this.f19089c;
            int i12 = this.f19090d;
            if (i8 <= i11 + i12 && (i10 = i8 + i9) >= i11 && this.f19091e == obj) {
                this.f19089c = Math.min(i8, i11);
                this.f19090d = Math.max(i12 + i11, i10) - this.f19089c;
                return;
            }
        }
        m21437e();
        this.f19089c = i8;
        this.f19090d = i9;
        this.f19091e = obj;
        this.f19088b = 3;
    }

    /* JADX INFO: renamed from: e */
    public void m21437e() {
        int i8 = this.f19088b;
        if (i8 == 0) {
            return;
        }
        if (i8 == 1) {
            this.f19087a.mo5201b(this.f19089c, this.f19090d);
        } else if (i8 == 2) {
            this.f19087a.mo5202c(this.f19089c, this.f19090d);
        } else if (i8 == 3) {
            this.f19087a.mo5203d(this.f19089c, this.f19090d, this.f19091e);
        }
        this.f19091e = null;
        this.f19088b = 0;
    }
}
