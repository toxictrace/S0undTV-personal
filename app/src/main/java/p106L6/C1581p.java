package p106L6;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.media3.p245ui.PlayerView;
import com.bumptech.glide.ComponentCallbacks2C4420d;
import com.s0und.s0undtv.AbstractC5842n;
import com.s0und.s0undtv.AbstractC5843o;
import com.s0und.s0undtv.AbstractC5844p;
import p034D6.C0358h;
import p305g7.AbstractC6232n;
import p330j3.C6471h;

/* JADX INFO: renamed from: L6.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1581p {

    /* JADX INFO: renamed from: a */
    public static final C1581p f6820a = new C1581p();

    private C1581p() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m7411a(PlayerView playerView) {
        FrameLayout overlayFrameLayout;
        View viewFindViewById;
        if (playerView == null || (overlayFrameLayout = playerView.getOverlayFrameLayout()) == null || (viewFindViewById = overlayFrameLayout.findViewById(AbstractC5842n.f25863c2)) == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    /* JADX INFO: renamed from: b */
    public static final void m7412b(PlayerView playerView, C0358h c0358h) {
        AbstractC6232n.m31003e(playerView, "playerView");
        AbstractC6232n.m31003e(c0358h, "stream");
        FrameLayout overlayFrameLayout = playerView.getOverlayFrameLayout();
        if (overlayFrameLayout == null) {
            return;
        }
        View viewFindViewById = overlayFrameLayout.findViewById(AbstractC5842n.f25863c2);
        if (viewFindViewById == null) {
            viewFindViewById = LayoutInflater.from(playerView.getContext()).inflate(AbstractC5843o.f25971E, (ViewGroup) overlayFrameLayout, false);
            overlayFrameLayout.addView(viewFindViewById);
        }
        ((TextView) viewFindViewById.findViewById(AbstractC5842n.f25867d2)).setText(playerView.getContext().getString(AbstractC5844p.f26173w1, c0358h.m1531j()));
        ImageView imageView = (ImageView) viewFindViewById.findViewById(AbstractC5842n.f25859b2);
        String strM1517c = c0358h.m1517c();
        if (strM1517c == null || strM1517c.length() == 0) {
            imageView.setVisibility(8);
        } else {
            imageView.setVisibility(0);
            AbstractC6232n.m31000b(ComponentCallbacks2C4420d.m23162A(imageView).mo7843u(c0358h.m1517c()).mo7785a(C6471h.m31731q0()).m23322B0(imageView));
        }
        viewFindViewById.setVisibility(0);
    }
}
