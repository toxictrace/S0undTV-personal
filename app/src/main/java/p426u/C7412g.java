package p426u;

/* JADX INFO: renamed from: u.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C7412g implements InterfaceC7411f {

    /* JADX INFO: renamed from: a */
    private final Object[] f32107a;

    /* JADX INFO: renamed from: b */
    private int f32108b;

    C7412g(int i8) {
        if (i8 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f32107a = new Object[i8];
    }

    @Override // p426u.InterfaceC7411f
    /* JADX INFO: renamed from: a */
    public boolean mo34906a(Object obj) {
        int i8 = this.f32108b;
        Object[] objArr = this.f32107a;
        if (i8 >= objArr.length) {
            return false;
        }
        objArr[i8] = obj;
        this.f32108b = i8 + 1;
        return true;
    }

    @Override // p426u.InterfaceC7411f
    /* JADX INFO: renamed from: b */
    public Object mo34907b() {
        int i8 = this.f32108b;
        if (i8 <= 0) {
            return null;
        }
        int i9 = i8 - 1;
        Object[] objArr = this.f32107a;
        Object obj = objArr[i9];
        objArr[i9] = null;
        this.f32108b = i8 - 1;
        return obj;
    }

    @Override // p426u.InterfaceC7411f
    /* JADX INFO: renamed from: c */
    public void mo34908c(Object[] objArr, int i8) {
        if (i8 > objArr.length) {
            i8 = objArr.length;
        }
        for (int i9 = 0; i9 < i8; i9++) {
            Object obj = objArr[i9];
            int i10 = this.f32108b;
            Object[] objArr2 = this.f32107a;
            if (i10 < objArr2.length) {
                objArr2[i10] = obj;
                this.f32108b = i10 + 1;
            }
        }
    }
}
