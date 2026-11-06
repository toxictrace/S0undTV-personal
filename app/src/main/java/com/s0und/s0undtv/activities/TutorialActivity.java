package com.s0und.s0undtv.activities;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.SparseArray;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.p245ui.PlayerView;
import com.s0und.s0undtv.AbstractC5842n;
import com.s0und.s0undtv.AbstractC5843o;
import p115M6.AbstractC1617G;
import p115M6.C1635Z;
import p145Q0.C2092r;
import p438v2.AbstractAsyncTaskC7487c;
import p438v2.C7486b;
import p438v2.C7488d;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class TutorialActivity extends Activity {

    /* JADX INFO: renamed from: n */
    ExoPlayer f25311n;

    /* JADX INFO: renamed from: o */
    PlayerView f25312o;

    /* JADX INFO: renamed from: p */
    InterfaceC5754c f25313p;

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.TutorialActivity$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5752a implements InterfaceC5754c {
        C5752a() {
        }

        @Override // com.s0und.s0undtv.activities.TutorialActivity.InterfaceC5754c
        /* JADX INFO: renamed from: a */
        public void mo28837a(String str) {
            TutorialActivity.this.m28836c(str);
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.TutorialActivity$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class AsyncTaskC5753b extends AbstractAsyncTaskC7487c {
        AsyncTaskC5753b(Context context) {
            super(context);
        }

        @Override // p438v2.AbstractAsyncTaskC7487c
        /* JADX INFO: renamed from: i */
        protected void mo28838i(SparseArray sparseArray, C7486b c7486b) {
            if (sparseArray != null) {
                TutorialActivity.this.f25313p.mo28837a(((C7488d) sparseArray.get(22)).m35164a());
            }
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.TutorialActivity$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface InterfaceC5754c {
        /* JADX INFO: renamed from: a */
        void mo28837a(String str);
    }

    /* JADX INFO: renamed from: b */
    private void m28835b() {
        ExoPlayer exoPlayerM19139g = new ExoPlayer.C3843b(this, new C2092r(this)).m19139g();
        this.f25311n = exoPlayerM19139g;
        exoPlayerM19139g.mo19359J(true);
        this.f25312o.setPlayer(this.f25311n);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(AbstractC1617G.m7609d(context));
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTheme(C1635Z.m7695i());
        setContentView(AbstractC5843o.f25994o);
        this.f25312o = (PlayerView) findViewById(AbstractC5842n.f25804K);
        m28835b();
        this.f25313p = new C5752a();
        new AsyncTaskC5753b(this).m35162g("https://www.youtube.com/watch?v=fXFFNGMv-I0", true, true);
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        this.f25311n.mo19128b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m28836c(String str) {
    }
}
