package p283e5;

/* JADX INFO: renamed from: e5.D */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C5990D extends AbstractC5993G.b {

    /* JADX INFO: renamed from: a */
    private final int f26673a;

    /* JADX INFO: renamed from: b */
    private final String f26674b;

    /* JADX INFO: renamed from: c */
    private final int f26675c;

    /* JADX INFO: renamed from: d */
    private final long f26676d;

    /* JADX INFO: renamed from: e */
    private final long f26677e;

    /* JADX INFO: renamed from: f */
    private final boolean f26678f;

    /* JADX INFO: renamed from: g */
    private final int f26679g;

    /* JADX INFO: renamed from: h */
    private final String f26680h;

    /* JADX INFO: renamed from: i */
    private final String f26681i;

    C5990D(int i8, String str, int i9, long j8, long j9, boolean z8, int i10, String str2, String str3) {
        this.f26673a = i8;
        if (str == null) {
            throw new NullPointerException("Null model");
        }
        this.f26674b = str;
        this.f26675c = i9;
        this.f26676d = j8;
        this.f26677e = j9;
        this.f26678f = z8;
        this.f26679g = i10;
        if (str2 == null) {
            throw new NullPointerException("Null manufacturer");
        }
        this.f26680h = str2;
        if (str3 == null) {
            throw new NullPointerException("Null modelClass");
        }
        this.f26681i = str3;
    }

    @Override // p283e5.AbstractC5993G.b
    /* JADX INFO: renamed from: a */
    public int mo30052a() {
        return this.f26673a;
    }

    @Override // p283e5.AbstractC5993G.b
    /* JADX INFO: renamed from: b */
    public int mo30053b() {
        return this.f26675c;
    }

    @Override // p283e5.AbstractC5993G.b
    /* JADX INFO: renamed from: d */
    public long mo30054d() {
        return this.f26677e;
    }

    @Override // p283e5.AbstractC5993G.b
    /* JADX INFO: renamed from: e */
    public boolean mo30055e() {
        return this.f26678f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5993G.b) {
            AbstractC5993G.b bVar = (AbstractC5993G.b) obj;
            if (this.f26673a == bVar.mo30052a() && this.f26674b.equals(bVar.mo30057g()) && this.f26675c == bVar.mo30053b() && this.f26676d == bVar.mo30060j() && this.f26677e == bVar.mo30054d() && this.f26678f == bVar.mo30055e() && this.f26679g == bVar.mo30059i() && this.f26680h.equals(bVar.mo30056f()) && this.f26681i.equals(bVar.mo30058h())) {
                return true;
            }
        }
        return false;
    }

    @Override // p283e5.AbstractC5993G.b
    /* JADX INFO: renamed from: f */
    public String mo30056f() {
        return this.f26680h;
    }

    @Override // p283e5.AbstractC5993G.b
    /* JADX INFO: renamed from: g */
    public String mo30057g() {
        return this.f26674b;
    }

    @Override // p283e5.AbstractC5993G.b
    /* JADX INFO: renamed from: h */
    public String mo30058h() {
        return this.f26681i;
    }

    public int hashCode() {
        int iHashCode = (((((this.f26673a ^ 1000003) * 1000003) ^ this.f26674b.hashCode()) * 1000003) ^ this.f26675c) * 1000003;
        long j8 = this.f26676d;
        int i8 = (iHashCode ^ ((int) (j8 ^ (j8 >>> 32)))) * 1000003;
        long j9 = this.f26677e;
        return ((((((((i8 ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003) ^ (this.f26678f ? 1231 : 1237)) * 1000003) ^ this.f26679g) * 1000003) ^ this.f26680h.hashCode()) * 1000003) ^ this.f26681i.hashCode();
    }

    @Override // p283e5.AbstractC5993G.b
    /* JADX INFO: renamed from: i */
    public int mo30059i() {
        return this.f26679g;
    }

    @Override // p283e5.AbstractC5993G.b
    /* JADX INFO: renamed from: j */
    public long mo30060j() {
        return this.f26676d;
    }

    public String toString() {
        return "DeviceData{arch=" + this.f26673a + ", model=" + this.f26674b + ", availableProcessors=" + this.f26675c + ", totalRam=" + this.f26676d + ", diskSpace=" + this.f26677e + ", isEmulator=" + this.f26678f + ", state=" + this.f26679g + ", manufacturer=" + this.f26680h + ", modelClass=" + this.f26681i + "}";
    }
}
