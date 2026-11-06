package p097K6;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.p245ui.PlayerView;
import com.s0und.s0undtv.AbstractC5842n;

/* JADX INFO: renamed from: K6.s */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C1478s extends AbstractC1460a {

    /* JADX INFO: renamed from: J */
    ImageView f6117J;

    /* JADX INFO: renamed from: K */
    TextView f6118K;

    /* JADX INFO: renamed from: L */
    TextView f6119L;

    /* JADX INFO: renamed from: M */
    TextView f6120M;

    /* JADX INFO: renamed from: N */
    TextView f6121N;

    /* JADX INFO: renamed from: O */
    TextView f6122O;

    /* JADX INFO: renamed from: P */
    CardView f6123P;

    /* JADX INFO: renamed from: Q */
    PlayerView f6124Q;

    /* JADX INFO: renamed from: R */
    ConstraintLayout f6125R;

    public C1478s(View view, boolean z8) {
        super(view);
        this.f6044H = (ImageView) view.findViewById(AbstractC5842n.f25846Y);
        this.f6045I = (ImageView) view.findViewById(AbstractC5842n.f25779B1);
        this.f6123P = (CardView) view.findViewById(AbstractC5842n.f25834U);
        this.f6117J = (ImageView) view.findViewById(AbstractC5842n.f25865d0);
        this.f6120M = (TextView) view.findViewById(AbstractC5842n.f25885i0);
        this.f6121N = (TextView) view.findViewById(AbstractC5842n.f25889j0);
        this.f6122O = (TextView) view.findViewById(AbstractC5842n.f25849Z);
        if (z8) {
            this.f6124Q = (PlayerView) view.findViewById(AbstractC5842n.f25873f0);
        } else {
            this.f6124Q = (PlayerView) view.findViewById(AbstractC5842n.f25869e0);
        }
        this.f6118K = (TextView) view.findViewById(AbstractC5842n.f25785D1);
        this.f6119L = (TextView) view.findViewById(AbstractC5842n.f25788E1);
        this.f6125R = (ConstraintLayout) view.findViewById(AbstractC5842n.f25782C1);
    }

    /* JADX INFO: renamed from: O */
    public PlayerView m6836O() {
        return this.f6124Q;
    }

    /* JADX INFO: renamed from: P */
    public ImageView m6837P() {
        return this.f6044H;
    }
}
