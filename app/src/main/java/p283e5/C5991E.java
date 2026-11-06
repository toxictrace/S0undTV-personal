package p283e5;

/* JADX INFO: renamed from: e5.E */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C5991E extends AbstractC5993G.c {

    /* JADX INFO: renamed from: a */
    private final String f26682a;

    /* JADX INFO: renamed from: b */
    private final String f26683b;

    /* JADX INFO: renamed from: c */
    private final boolean f26684c;

    C5991E(String str, String str2, boolean z8) {
        if (str == null) {
            throw new NullPointerException("Null osRelease");
        }
        this.f26682a = str;
        if (str2 == null) {
            throw new NullPointerException("Null osCodeName");
        }
        this.f26683b = str2;
        this.f26684c = z8;
    }

    @Override // p283e5.AbstractC5993G.c
    /* JADX INFO: renamed from: b */
    public boolean mo30061b() {
        return this.f26684c;
    }

    @Override // p283e5.AbstractC5993G.c
    /* JADX INFO: renamed from: c */
    public String mo30062c() {
        return this.f26683b;
    }

    @Override // p283e5.AbstractC5993G.c
    /* JADX INFO: renamed from: d */
    public String mo30063d() {
        return this.f26682a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5993G.c) {
            AbstractC5993G.c cVar = (AbstractC5993G.c) obj;
            if (this.f26682a.equals(cVar.mo30063d()) && this.f26683b.equals(cVar.mo30062c()) && this.f26684c == cVar.mo30061b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f26682a.hashCode() ^ 1000003) * 1000003) ^ this.f26683b.hashCode()) * 1000003) ^ (this.f26684c ? 1231 : 1237);
    }

    public String toString() {
        return "OsData{osRelease=" + this.f26682a + ", osCodeName=" + this.f26683b + ", isRooted=" + this.f26684c + "}";
    }
}
