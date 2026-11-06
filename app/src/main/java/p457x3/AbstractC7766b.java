package p457x3;

import android.graphics.Color;
import java.util.List;
import p013B3.InterfaceC0181a;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: x3.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7766b extends AbstractC7772h implements InterfaceC0181a {

    /* JADX INFO: renamed from: w */
    private int f33658w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC7766b(List list, String str) {
        super(list, str);
        AbstractC6232n.m31003e(list, "entries");
        AbstractC6232n.m31003e(str, "label");
        this.f33658w = Color.rgb(255, 187, 115);
    }

    @Override // p013B3.InterfaceC0181a
    /* JADX INFO: renamed from: I */
    public int mo667I() {
        return this.f33658w;
    }
}
