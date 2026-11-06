package p283e5;

/* JADX INFO: renamed from: e5.B */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C5988B extends AbstractC5993G {

    /* JADX INFO: renamed from: a */
    private final AbstractC5993G.a f26664a;

    /* JADX INFO: renamed from: b */
    private final AbstractC5993G.c f26665b;

    /* JADX INFO: renamed from: c */
    private final AbstractC5993G.b f26666c;

    C5988B(AbstractC5993G.a aVar, AbstractC5993G.c cVar, AbstractC5993G.b bVar) {
        if (aVar == null) {
            throw new NullPointerException("Null appData");
        }
        this.f26664a = aVar;
        if (cVar == null) {
            throw new NullPointerException("Null osData");
        }
        this.f26665b = cVar;
        if (bVar == null) {
            throw new NullPointerException("Null deviceData");
        }
        this.f26666c = bVar;
    }

    @Override // p283e5.AbstractC5993G
    /* JADX INFO: renamed from: a */
    public AbstractC5993G.a mo30043a() {
        return this.f26664a;
    }

    @Override // p283e5.AbstractC5993G
    /* JADX INFO: renamed from: c */
    public AbstractC5993G.b mo30044c() {
        return this.f26666c;
    }

    @Override // p283e5.AbstractC5993G
    /* JADX INFO: renamed from: d */
    public AbstractC5993G.c mo30045d() {
        return this.f26665b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5993G) {
            AbstractC5993G abstractC5993G = (AbstractC5993G) obj;
            if (this.f26664a.equals(abstractC5993G.mo30043a()) && this.f26665b.equals(abstractC5993G.mo30045d()) && this.f26666c.equals(abstractC5993G.mo30044c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f26664a.hashCode() ^ 1000003) * 1000003) ^ this.f26665b.hashCode()) * 1000003) ^ this.f26666c.hashCode();
    }

    public String toString() {
        return "StaticSessionData{appData=" + this.f26664a + ", osData=" + this.f26665b + ", deviceData=" + this.f26666c + "}";
    }
}
