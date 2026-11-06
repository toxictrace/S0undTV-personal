package com.s0und.s0undtv.activities;

import android.animation.Animator;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Debug;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.Pair;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.GridLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextClock;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.hls.HlsMediaSource;
import androidx.media3.p245ui.PlayerControlView;
import androidx.media3.p245ui.PlayerView;
import androidx.preference.C4032f;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.bumptech.glide.C4450n;
import com.bumptech.glide.ComponentCallbacks2C4420d;
import com.github.mikephil.charting.charts.LineChart;
import com.google.firebase.remoteconfig.C5616a;
import com.google.gson.C5654f;
import com.google.gson.C5675j;
import com.s0und.s0undtv.AbstractC5840l;
import com.s0und.s0undtv.AbstractC5841m;
import com.s0und.s0undtv.AbstractC5842n;
import com.s0und.s0undtv.AbstractC5843o;
import com.s0und.s0undtv.AbstractC5844p;
import com.s0und.s0undtv.MainApp;
import com.s0und.s0undtv.activities.PlayerActivity;
import com.s0und.s0undtv.chat.ChatRecyclerView;
import com.s0und.s0undtv.database.AppDatabase;
import com.s0und.s0undtv.helpers.AbstractC5832d;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.joda.time.DateTime;
import org.joda.time.DateTimeConstants;
import org.joda.time.DateTimeZone;
import p001A0.C0005c;
import p013B3.InterfaceC0182b;
import p013B3.InterfaceC0183c;
import p016B6.AbstractC0203a;
import p022C3.AbstractRunnableC0260b;
import p022C3.C0259a;
import p025C6.AbstractC0270a;
import p025C6.AbstractC0271b;
import p027D.AbstractC0274b;
import p028D0.InterfaceC0299s;
import p034D6.C0351a;
import p034D6.C0352b;
import p034D6.C0353c;
import p034D6.C0355e;
import p034D6.C0358h;
import p034D6.C0359i;
import p034D6.C0362l;
import p034D6.C0364n;
import p043E6.C0416b;
import p043E6.C0429o;
import p049F3.C0485d;
import p054G.AbstractC0577c;
import p055G0.C0627c;
import p055G0.C0628d;
import p061G6.C0737e;
import p064H0.AbstractC0808b;
import p064H0.InterfaceC0811c;
import p070H6.C0970l;
import p073I0.InterfaceC1037M;
import p079I6.C1155c;
import p079I6.C1170r;
import p079I6.C1173u;
import p079I6.C1177y;
import p082J0.C1199Q;
import p083J1.AbstractC1259x;
import p097K6.C1476q;
import p097K6.C1477r;
import p097K6.C1478s;
import p097K6.C1479t;
import p102L2.AbstractC1541a;
import p106L6.C1580o;
import p106L6.C1581p;
import p111M2.C1603a;
import p115M6.AbstractC1617G;
import p115M6.AbstractC1618H;
import p115M6.AbstractC1622L;
import p115M6.AbstractC1638b;
import p115M6.AbstractC1639b0;
import p115M6.AbstractC1640c;
import p115M6.AbstractC1641d;
import p115M6.AbstractC1642e;
import p115M6.AbstractC1643f;
import p115M6.AbstractC1644g;
import p115M6.AbstractC1653p;
import p115M6.C1620J;
import p115M6.C1625O;
import p115M6.C1632W;
import p115M6.C1635Z;
import p115M6.C1647j;
import p115M6.InterfaceC1613C;
import p124N6.C1757c;
import p124N6.C1758d;
import p138P2.C1947b;
import p145Q0.C2034B;
import p145Q0.C2102y;
import p172T0.C2384a;
import p172T0.C2398o;
import p174T2.AbstractC2441l;
import p181U0.C2515j;
import p181U0.InterfaceC2509d;
import p296f8.C6137c;
import p296f8.InterfaceC6147m;
import p330j3.C6471h;
import p357m3.C6626b;
import p386p4.AbstractC6895l;
import p386p4.InterfaceC6889f;
import p430u3.C7430a;
import p433u6.AbstractC7434a;
import p433u6.AbstractC7435b;
import p433u6.AbstractC7440g;
import p433u6.AbstractC7441h;
import p433u6.AbstractC7452s;
import p433u6.AbstractC7454u;
import p433u6.C7436c;
import p433u6.InterfaceC7442i;
import p433u6.InterfaceC7446m;
import p433u6.InterfaceC7449p;
import p433u6.InterfaceC7450q;
import p433u6.InterfaceC7455v;
import p448w3.C7720e;
import p448w3.C7723h;
import p448w3.C7724i;
import p457x3.C7773i;
import p457x3.C7774j;
import p457x3.C7775k;
import p460x6.AbstractC7803o;
import p460x6.AbstractHandlerThreadC7798j;
import p460x6.C7790b;
import p460x6.C7795g;
import p460x6.C7799k;
import p460x6.C7804p;
import p463y0.AbstractC7850H;
import p463y0.C7843A;
import p463y0.C7845C;
import p463y0.C7847E;
import p463y0.C7851I;
import p463y0.C7859Q;
import p463y0.C7860S;
import p463y0.C7864W;
import p463y0.C7883r;
import p463y0.C7889x;
import p463y0.InterfaceC7852J;
import p469y6.C7933j;
import p478z6.C8004b;
import p478z6.C8005c;
import p478z6.C8007e;
import p478z6.C8008f;
import p478z6.C8009g;
import p478z6.C8010h;
import p478z6.C8011i;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class PlayerActivity extends Activity {

    /* JADX INFO: renamed from: A */
    TextView f24970A;

    /* JADX INFO: renamed from: A1 */
    RecyclerView f24972A1;

    /* JADX INFO: renamed from: A2 */
    boolean f24973A2;

    /* JADX INFO: renamed from: A3 */
    String f24974A3;

    /* JADX INFO: renamed from: B1 */
    C1170r f24977B1;

    /* JADX INFO: renamed from: B2 */
    boolean f24978B2;

    /* JADX INFO: renamed from: B3 */
    String f24979B3;

    /* JADX INFO: renamed from: C */
    ImageView f24980C;

    /* JADX INFO: renamed from: C0 */
    InterfaceC2509d f24981C0;

    /* JADX INFO: renamed from: C1 */
    ConstraintLayout f24982C1;

    /* JADX INFO: renamed from: C2 */
    boolean f24983C2;

    /* JADX INFO: renamed from: C3 */
    boolean f24984C3;

    /* JADX INFO: renamed from: D */
    ImageView f24985D;

    /* JADX INFO: renamed from: D0 */
    HandlerC5724O f24986D0;

    /* JADX INFO: renamed from: D1 */
    RecyclerView f24987D1;

    /* JADX INFO: renamed from: D2 */
    boolean f24988D2;

    /* JADX INFO: renamed from: D3 */
    boolean f24989D3;

    /* JADX INFO: renamed from: E */
    ImageView f24990E;

    /* JADX INFO: renamed from: E0 */
    long f24991E0;

    /* JADX INFO: renamed from: E1 */
    C1177y f24992E1;

    /* JADX INFO: renamed from: E2 */
    boolean f24993E2;

    /* JADX INFO: renamed from: E3 */
    boolean f24994E3;

    /* JADX INFO: renamed from: F */
    ChatRecyclerView f24995F;

    /* JADX INFO: renamed from: F0 */
    long f24996F0;

    /* JADX INFO: renamed from: F1 */
    ConstraintLayout f24997F1;

    /* JADX INFO: renamed from: F2 */
    boolean f24998F2;

    /* JADX INFO: renamed from: F3 */
    boolean f24999F3;

    /* JADX INFO: renamed from: G */
    ChatRecyclerView f25000G;

    /* JADX INFO: renamed from: G0 */
    LinearLayout f25001G0;

    /* JADX INFO: renamed from: G1 */
    RecyclerView f25002G1;

    /* JADX INFO: renamed from: G2 */
    boolean f25003G2;

    /* JADX INFO: renamed from: G3 */
    String f25004G3;

    /* JADX INFO: renamed from: H */
    ImageButton f25005H;

    /* JADX INFO: renamed from: H0 */
    LineChart f25006H0;

    /* JADX INFO: renamed from: H1 */
    C1155c f25007H1;

    /* JADX INFO: renamed from: H2 */
    boolean f25008H2;

    /* JADX INFO: renamed from: H3 */
    String f25009H3;

    /* JADX INFO: renamed from: I */
    ImageButton f25010I;

    /* JADX INFO: renamed from: I0 */
    LineChart f25011I0;

    /* JADX INFO: renamed from: I1 */
    ConstraintLayout f25012I1;

    /* JADX INFO: renamed from: I2 */
    boolean f25013I2;

    /* JADX INFO: renamed from: I3 */
    String f25014I3;

    /* JADX INFO: renamed from: J */
    ImageButton f25015J;

    /* JADX INFO: renamed from: J0 */
    LineChart f25016J0;

    /* JADX INFO: renamed from: J1 */
    RecyclerView f25017J1;

    /* JADX INFO: renamed from: J2 */
    boolean f25018J2;

    /* JADX INFO: renamed from: J3 */
    String f25019J3;

    /* JADX INFO: renamed from: K */
    ImageButton f25020K;

    /* JADX INFO: renamed from: K0 */
    LineChart f25021K0;

    /* JADX INFO: renamed from: K1 */
    C1173u f25022K1;

    /* JADX INFO: renamed from: K2 */
    boolean f25023K2;

    /* JADX INFO: renamed from: K3 */
    String f25024K3;

    /* JADX INFO: renamed from: L */
    ImageButton f25025L;

    /* JADX INFO: renamed from: L0 */
    TextView f25026L0;

    /* JADX INFO: renamed from: L1 */
    ConstraintLayout f25027L1;

    /* JADX INFO: renamed from: L2 */
    boolean f25028L2;

    /* JADX INFO: renamed from: L3 */
    String f25029L3;

    /* JADX INFO: renamed from: M */
    ImageButton f25030M;

    /* JADX INFO: renamed from: M0 */
    TextView f25031M0;

    /* JADX INFO: renamed from: M1 */
    String f25032M1;

    /* JADX INFO: renamed from: M2 */
    boolean f25033M2;

    /* JADX INFO: renamed from: M3 */
    ConstraintLayout f25034M3;

    /* JADX INFO: renamed from: N */
    ImageButton f25035N;

    /* JADX INFO: renamed from: N0 */
    TextView f25036N0;

    /* JADX INFO: renamed from: N1 */
    int f25037N1;

    /* JADX INFO: renamed from: N2 */
    boolean f25038N2;

    /* JADX INFO: renamed from: N3 */
    LinearLayout f25039N3;

    /* JADX INFO: renamed from: O */
    ImageButton f25040O;

    /* JADX INFO: renamed from: O0 */
    TextView f25041O0;

    /* JADX INFO: renamed from: O1 */
    int f25042O1;

    /* JADX INFO: renamed from: O2 */
    boolean f25043O2;

    /* JADX INFO: renamed from: O3 */
    LinearLayout f25044O3;

    /* JADX INFO: renamed from: P */
    ImageButton f25045P;

    /* JADX INFO: renamed from: P0 */
    TextView f25046P0;

    /* JADX INFO: renamed from: P1 */
    int f25047P1;

    /* JADX INFO: renamed from: P2 */
    AbstractC1641d.c f25048P2;

    /* JADX INFO: renamed from: P3 */
    TextClock f25049P3;

    /* JADX INFO: renamed from: Q */
    ImageButton f25050Q;

    /* JADX INFO: renamed from: Q0 */
    TextView f25051Q0;

    /* JADX INFO: renamed from: Q1 */
    int f25052Q1;

    /* JADX INFO: renamed from: Q2 */
    int[] f25053Q2;

    /* JADX INFO: renamed from: Q3 */
    TextClock f25054Q3;

    /* JADX INFO: renamed from: R */
    ImageButton f25055R;

    /* JADX INFO: renamed from: R0 */
    TextView f25056R0;

    /* JADX INFO: renamed from: R1 */
    int f25057R1;

    /* JADX INFO: renamed from: R3 */
    LinearLayout f25059R3;

    /* JADX INFO: renamed from: S */
    ImageButton f25060S;

    /* JADX INFO: renamed from: S0 */
    GridLayout f25061S0;

    /* JADX INFO: renamed from: S1 */
    int f25062S1;

    /* JADX INFO: renamed from: S3 */
    LinearLayout f25064S3;

    /* JADX INFO: renamed from: T */
    ImageButton f25065T;

    /* JADX INFO: renamed from: T1 */
    C0352b f25067T1;

    /* JADX INFO: renamed from: T3 */
    LinearLayout f25069T3;

    /* JADX INFO: renamed from: U */
    ImageButton f25070U;

    /* JADX INFO: renamed from: U1 */
    LottieAnimationView f25072U1;

    /* JADX INFO: renamed from: U3 */
    TextView f25074U3;

    /* JADX INFO: renamed from: V */
    EditText f25075V;

    /* JADX INFO: renamed from: V1 */
    LottieAnimationView f25077V1;

    /* JADX INFO: renamed from: V2 */
    C1603a f25078V2;

    /* JADX INFO: renamed from: V3 */
    TextView f25079V3;

    /* JADX INFO: renamed from: W */
    EditText f25080W;

    /* JADX INFO: renamed from: W1 */
    LottieAnimationView f25082W1;

    /* JADX INFO: renamed from: W2 */
    Runnable f25083W2;

    /* JADX INFO: renamed from: W3 */
    TextView f25084W3;

    /* JADX INFO: renamed from: X */
    CardView f25085X;

    /* JADX INFO: renamed from: X0 */
    int f25086X0;

    /* JADX INFO: renamed from: X1 */
    LottieAnimationView f25087X1;

    /* JADX INFO: renamed from: X2 */
    C5720K f25088X2;

    /* JADX INFO: renamed from: X3 */
    TextClock f25089X3;

    /* JADX INFO: renamed from: Y */
    CardView f25090Y;

    /* JADX INFO: renamed from: Y0 */
    int f25091Y0;

    /* JADX INFO: renamed from: Y2 */
    C5716G f25093Y2;

    /* JADX INFO: renamed from: Y3 */
    TextClock f25094Y3;

    /* JADX INFO: renamed from: Z */
    CardView f25095Z;

    /* JADX INFO: renamed from: Z0 */
    boolean f25096Z0;

    /* JADX INFO: renamed from: Z2 */
    C5721L f25098Z2;

    /* JADX INFO: renamed from: Z3 */
    TextClock f25099Z3;

    /* JADX INFO: renamed from: a0 */
    CardView f25100a0;

    /* JADX INFO: renamed from: a1 */
    boolean f25101a1;

    /* JADX INFO: renamed from: a3 */
    C5719J f25103a3;

    /* JADX INFO: renamed from: a4 */
    TextView f25104a4;

    /* JADX INFO: renamed from: b0 */
    CardView f25105b0;

    /* JADX INFO: renamed from: b1 */
    boolean f25106b1;

    /* JADX INFO: renamed from: b2 */
    AbstractHandlerThreadC7798j f25107b2;

    /* JADX INFO: renamed from: b3 */
    int f25108b3;

    /* JADX INFO: renamed from: c0 */
    CardView f25110c0;

    /* JADX INFO: renamed from: c1 */
    boolean f25111c1;

    /* JADX INFO: renamed from: c2 */
    AbstractHandlerThreadC7798j f25112c2;

    /* JADX INFO: renamed from: c3 */
    int f25113c3;

    /* JADX INFO: renamed from: d0 */
    PlayerView f25115d0;

    /* JADX INFO: renamed from: d1 */
    boolean f25116d1;

    /* JADX INFO: renamed from: d2 */
    C7790b f25117d2;

    /* JADX INFO: renamed from: d3 */
    boolean f25118d3;

    /* JADX INFO: renamed from: e0 */
    PlayerControlView f25120e0;

    /* JADX INFO: renamed from: e1 */
    Handler f25121e1;

    /* JADX INFO: renamed from: e2 */
    C7790b f25122e2;

    /* JADX INFO: renamed from: e3 */
    boolean f25123e3;

    /* JADX INFO: renamed from: f1 */
    Handler f25126f1;

    /* JADX INFO: renamed from: f3 */
    boolean f25128f3;

    /* JADX INFO: renamed from: f4 */
    long f25129f4;

    /* JADX INFO: renamed from: g1 */
    C7795g f25131g1;

    /* JADX INFO: renamed from: g3 */
    boolean f25133g3;

    /* JADX INFO: renamed from: g4 */
    C0416b f25134g4;

    /* JADX INFO: renamed from: h0 */
    C2515j f25135h0;

    /* JADX INFO: renamed from: h1 */
    boolean f25136h1;

    /* JADX INFO: renamed from: h3 */
    boolean f25138h3;

    /* JADX INFO: renamed from: h4 */
    DisplayMetrics f25139h4;

    /* JADX INFO: renamed from: i0 */
    C2398o f25140i0;

    /* JADX INFO: renamed from: i1 */
    boolean f25141i1;

    /* JADX INFO: renamed from: i3 */
    float f25143i3;

    /* JADX INFO: renamed from: j0 */
    ExoPlayer f25145j0;

    /* JADX INFO: renamed from: j1 */
    boolean f25146j1;

    /* JADX INFO: renamed from: j3 */
    float f25148j3;

    /* JADX INFO: renamed from: j4 */
    GestureDetector f25149j4;

    /* JADX INFO: renamed from: k0 */
    PlayerView f25150k0;

    /* JADX INFO: renamed from: k1 */
    int f25151k1;

    /* JADX INFO: renamed from: k3 */
    List f25153k3;

    /* JADX INFO: renamed from: l0 */
    C2398o f25155l0;

    /* JADX INFO: renamed from: l3 */
    Handler f25158l3;

    /* JADX INFO: renamed from: m0 */
    C8007e f25159m0;

    /* JADX INFO: renamed from: m3 */
    Handler f25162m3;

    /* JADX INFO: renamed from: n0 */
    C8007e f25164n0;

    /* JADX INFO: renamed from: n1 */
    boolean f25165n1;

    /* JADX INFO: renamed from: n2 */
    AbstractC1641d.h f25166n2;

    /* JADX INFO: renamed from: n3 */
    C7430a.k f25167n3;

    /* JADX INFO: renamed from: o0 */
    C8007e f25169o0;

    /* JADX INFO: renamed from: o1 */
    int f25170o1;

    /* JADX INFO: renamed from: o3 */
    Handler f25172o3;

    /* JADX INFO: renamed from: p0 */
    C2398o f25174p0;

    /* JADX INFO: renamed from: p1 */
    private boolean f25175p1;

    /* JADX INFO: renamed from: p2 */
    AbstractC1641d.q f25176p2;

    /* JADX INFO: renamed from: p3 */
    boolean f25177p3;

    /* JADX INFO: renamed from: q1 */
    String f25180q1;

    /* JADX INFO: renamed from: q3 */
    boolean f25182q3;

    /* JADX INFO: renamed from: r0 */
    ExoPlayer f25184r0;

    /* JADX INFO: renamed from: r1 */
    RecyclerView f25185r1;

    /* JADX INFO: renamed from: r2 */
    int f25186r2;

    /* JADX INFO: renamed from: r3 */
    boolean f25187r3;

    /* JADX INFO: renamed from: s */
    Context f25188s;

    /* JADX INFO: renamed from: s0 */
    WeakReference f25189s0;

    /* JADX INFO: renamed from: s1 */
    C1476q f25190s1;

    /* JADX INFO: renamed from: t */
    LinearLayout f25193t;

    /* JADX INFO: renamed from: t0 */
    WeakReference f25194t0;

    /* JADX INFO: renamed from: t1 */
    LinearLayout f25195t1;

    /* JADX INFO: renamed from: t2 */
    int f25196t2;

    /* JADX INFO: renamed from: t3 */
    boolean f25197t3;

    /* JADX INFO: renamed from: u */
    LinearLayout f25198u;

    /* JADX INFO: renamed from: u1 */
    ConstraintLayout f25200u1;

    /* JADX INFO: renamed from: u3 */
    C1580o f25202u3;

    /* JADX INFO: renamed from: v */
    ConstraintLayout f25203v;

    /* JADX INFO: renamed from: v1 */
    boolean f25205v1;

    /* JADX INFO: renamed from: v2 */
    AbstractC1641d.r f25206v2;

    /* JADX INFO: renamed from: v3 */
    C1580o f25207v3;

    /* JADX INFO: renamed from: w */
    ConstraintLayout f25208w;

    /* JADX INFO: renamed from: w1 */
    TextView f25210w1;

    /* JADX INFO: renamed from: w2 */
    String f25211w2;

    /* JADX INFO: renamed from: x */
    TextView f25213x;

    /* JADX INFO: renamed from: x1 */
    C1479t f25215x1;

    /* JADX INFO: renamed from: x2 */
    String[] f25216x2;

    /* JADX INFO: renamed from: x3 */
    boolean f25217x3;

    /* JADX INFO: renamed from: y */
    TextView f25218y;

    /* JADX INFO: renamed from: y2 */
    boolean f25221y2;

    /* JADX INFO: renamed from: y3 */
    boolean f25222y3;

    /* JADX INFO: renamed from: z */
    TextView f25223z;

    /* JADX INFO: renamed from: z2 */
    String f25226z2;

    /* JADX INFO: renamed from: z3 */
    boolean f25227z3;

    /* JADX INFO: renamed from: n */
    String f25163n = "";

    /* JADX INFO: renamed from: o */
    C6626b f25168o = new C6626b(Integer.valueOf(DateTime.now().getDayOfYear()));

    /* JADX INFO: renamed from: p */
    final float f25173p = 100.0f;

    /* JADX INFO: renamed from: q */
    float f25178q = 0.0f;

    /* JADX INFO: renamed from: r */
    boolean f25183r = true;

    /* JADX INFO: renamed from: B */
    int f24975B = -1;

    /* JADX INFO: renamed from: f0 */
    boolean f25125f0 = false;

    /* JADX INFO: renamed from: g0 */
    ExoPlayer f25130g0 = null;

    /* JADX INFO: renamed from: q0 */
    int f25179q0 = -1;

    /* JADX INFO: renamed from: u0 */
    String f25199u0 = "        ";

    /* JADX INFO: renamed from: v0 */
    int f25204v0 = 15000000;

    /* JADX INFO: renamed from: w0 */
    int f25209w0 = 1500;

    /* JADX INFO: renamed from: x0 */
    int f25214x0 = 1500;

    /* JADX INFO: renamed from: y0 */
    int f25219y0 = 1500;

    /* JADX INFO: renamed from: z0 */
    float f25224z0 = 0.75f;

    /* JADX INFO: renamed from: A0 */
    float f24971A0 = 0.75f;

    /* JADX INFO: renamed from: B0 */
    long f24976B0 = 500;

    /* JADX INFO: renamed from: T0 */
    int f25066T0 = 0;

    /* JADX INFO: renamed from: U0 */
    int f25071U0 = 0;

    /* JADX INFO: renamed from: V0 */
    int f25076V0 = 0;

    /* JADX INFO: renamed from: W0 */
    final int f25081W0 = 50;

    /* JADX INFO: renamed from: l1 */
    final int f25156l1 = 0;

    /* JADX INFO: renamed from: m1 */
    final int f25160m1 = 1;

    /* JADX INFO: renamed from: y1 */
    boolean f25220y1 = false;

    /* JADX INFO: renamed from: z1 */
    long f25225z1 = 0;

    /* JADX INFO: renamed from: Y1 */
    int f25092Y1 = 0;

    /* JADX INFO: renamed from: Z1 */
    AbstractC1641d.g f25097Z1 = AbstractC1641d.g.LIVE;

    /* JADX INFO: renamed from: a2 */
    List f25102a2 = new ArrayList();

    /* JADX INFO: renamed from: f2 */
    boolean f25127f2 = false;

    /* JADX INFO: renamed from: g2 */
    boolean f25132g2 = false;

    /* JADX INFO: renamed from: h2 */
    boolean f25137h2 = true;

    /* JADX INFO: renamed from: i2 */
    boolean f25142i2 = false;

    /* JADX INFO: renamed from: j2 */
    boolean f25147j2 = false;

    /* JADX INFO: renamed from: k2 */
    boolean f25152k2 = false;

    /* JADX INFO: renamed from: l2 */
    boolean f25157l2 = false;

    /* JADX INFO: renamed from: m2 */
    boolean f25161m2 = true;

    /* JADX INFO: renamed from: o2 */
    int f25171o2 = 60;

    /* JADX INFO: renamed from: q2 */
    int f25181q2 = 0;

    /* JADX INFO: renamed from: s2 */
    boolean f25191s2 = false;

    /* JADX INFO: renamed from: u2 */
    AbstractC1641d.r f25201u2 = AbstractC1641d.r.NORMAL;

    /* JADX INFO: renamed from: R2 */
    final String f25058R2 = "Default";

    /* JADX INFO: renamed from: S2 */
    final String f25063S2 = "Grey";

    /* JADX INFO: renamed from: T2 */
    final String f25068T2 = "Black";

    /* JADX INFO: renamed from: U2 */
    C6626b f25073U2 = new C6626b(Integer.valueOf(DateTime.now().getDayOfYear()));

    /* JADX INFO: renamed from: s3 */
    boolean f25192s3 = false;

    /* JADX INFO: renamed from: w3 */
    boolean f25212w3 = false;

    /* JADX INFO: renamed from: b4 */
    int f25109b4 = 125;

    /* JADX INFO: renamed from: c4 */
    int f25114c4 = -1;

    /* JADX INFO: renamed from: d4 */
    int f25119d4 = 0;

    /* JADX INFO: renamed from: e4 */
    int f25124e4 = 50;

    /* JADX INFO: renamed from: i4 */
    boolean f25144i4 = true;

    /* JADX INFO: renamed from: k4 */
    HandlerC5715F f25154k4 = new HandlerC5715F(this);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.PlayerActivity$C */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public class RunnableC5712C implements Runnable {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ ImageButton f25230n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ PlayerActivity f25231o;

        RunnableC5712C(PlayerActivity playerActivity, ImageButton imageButton) {
            this.f25230n = imageButton;
            this.f25231o = playerActivity;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f25231o.f25061S0.getVisibility() == 8 || !this.f25231o.m28679R2()) {
                return;
            }
            this.f25231o.f25167n3 = C7430a.m34996l(this.f25230n).m35000f(true, 3000L).m34997c(C7430a.d.CENTER).m35004m(C7430a.i.TOP).m35007p(this.f25231o.m28758v2(this.f25230n)).m35008q(-1).m35001g(this.f25231o.f25037N1).m35002h(10).m34999e(15).m34998d(15).m35003i(0).m35005n(Color.parseColor("#000000")).m35009r(true).m35006o();
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.PlayerActivity$F */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class HandlerC5715F extends Handler {

        /* JADX INFO: renamed from: a */
        private final WeakReference f25234a;

        public HandlerC5715F(PlayerActivity playerActivity) {
            this.f25234a = new WeakReference(playerActivity);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            PlayerActivity playerActivity = (PlayerActivity) this.f25234a.get();
            if (playerActivity == null) {
                return;
            }
            int i8 = message.arg1;
            if (i8 == 1) {
                playerActivity.mo28739m3((C7799k) message.obj);
                return;
            }
            if (i8 == 2) {
                playerActivity.m28646G2((C0355e) message.obj);
                return;
            }
            if (i8 == 5) {
                playerActivity.m28729i2((String) message.obj);
                return;
            }
            if (i8 == 6) {
                playerActivity.m28645G1((C0351a) message.obj);
            } else if (i8 == 7) {
                playerActivity.m28643F2((C0353c) message.obj);
            } else {
                if (i8 != 8) {
                    return;
                }
                playerActivity.m28530D1((String) message.obj);
            }
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.PlayerActivity$G */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5716G extends AbstractC5723N {

        /* JADX INFO: renamed from: A */
        int f25235A;

        /* JADX INFO: renamed from: i */
        AbstractC1641d.d f25237i;

        /* JADX INFO: renamed from: j */
        AbstractC1641d.s f25238j;

        /* JADX INFO: renamed from: k */
        boolean f25239k;

        /* JADX INFO: renamed from: l */
        boolean f25240l;

        /* JADX INFO: renamed from: m */
        boolean f25241m;

        /* JADX INFO: renamed from: n */
        boolean f25242n;

        /* JADX INFO: renamed from: o */
        boolean f25243o;

        /* JADX INFO: renamed from: p */
        boolean f25244p;

        /* JADX INFO: renamed from: q */
        boolean f25245q;

        /* JADX INFO: renamed from: r */
        AbstractC1641d.d f25246r;

        /* JADX INFO: renamed from: s */
        AbstractC1641d.d[] f25247s;

        /* JADX INFO: renamed from: t */
        final int f25248t;

        /* JADX INFO: renamed from: u */
        final int f25249u;

        /* JADX INFO: renamed from: v */
        final int f25250v;

        /* JADX INFO: renamed from: w */
        final int f25251w;

        /* JADX INFO: renamed from: x */
        final int f25252x;

        /* JADX INFO: renamed from: y */
        final int f25253y;

        /* JADX INFO: renamed from: z */
        int f25254z;

        public C5716G(int i8, int i9, int i10, boolean z8) {
            super();
            this.f25240l = false;
            this.f25242n = false;
            this.f25243o = false;
            this.f25244p = false;
            this.f25245q = false;
            this.f25247s = AbstractC1641d.d.values();
            this.f25248t = 0;
            this.f25249u = 1;
            this.f25250v = 100;
            DisplayMetrics displayMetrics = PlayerActivity.this.f25139h4;
            this.f25251w = displayMetrics.heightPixels;
            this.f25252x = 100;
            this.f25253y = displayMetrics.widthPixels / 2;
            this.f25235A = 0;
            this.f25268c = PlayerActivity.this.getResources().getString(AbstractC5844p.f26069V);
            this.f25266a = PlayerActivity.this.f24995F;
            this.f25246r = this.f25247s[i9];
            m28788x(((Float) m28768k().get(this.f25246r)).floatValue());
            this.f25237i = this.f25246r;
            AbstractC1641d.s sVar = this.f25271f[i8];
            this.f25270e = sVar;
            mo28817j(sVar);
            this.f25238j = this.f25270e;
            this.f25241m = z8;
            m28769A(i10);
            m28777m(this.f25246r);
        }

        /* JADX INFO: renamed from: k */
        private HashMap m28768k() {
            HashMap map = new HashMap();
            map.put(AbstractC1641d.d.PERC_5, Float.valueOf(0.05f));
            map.put(AbstractC1641d.d.PERC_10, Float.valueOf(0.1f));
            map.put(AbstractC1641d.d.PERC_15, Float.valueOf(0.15f));
            map.put(AbstractC1641d.d.PERC_25, Float.valueOf(0.25f));
            map.put(AbstractC1641d.d.PERC_33, Float.valueOf(0.33f));
            map.put(AbstractC1641d.d.PERC_50, Float.valueOf(0.5f));
            map.put(AbstractC1641d.d.PERC_66, Float.valueOf(0.66f));
            map.put(AbstractC1641d.d.PERC_75, Float.valueOf(0.75f));
            map.put(AbstractC1641d.d.PERC_100, Float.valueOf(1.0f));
            return map;
        }

        /* JADX INFO: renamed from: A */
        void m28769A(int i8) {
            if (i8 == 0) {
                this.f25235A = AbstractC1639b0.m7724e(PlayerActivity.this.f25067T1.m1437a(), PlayerActivity.this.f25139h4);
            } else {
                this.f25235A = AbstractC1639b0.m7724e(i8, PlayerActivity.this.f25139h4);
            }
            PlayerActivity.this.f24995F.getLayoutParams().width = i8;
            ChatRecyclerView chatRecyclerView = PlayerActivity.this.f24995F;
            chatRecyclerView.setLayoutParams(chatRecyclerView.getLayoutParams());
        }

        /* JADX INFO: renamed from: B */
        void m28770B(LinearLayoutManager linearLayoutManager) {
            switch (C5748x.f25304e[this.f25270e.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                    linearLayoutManager.m20789I2(false);
                    break;
                case 6:
                case 7:
                case 8:
                    linearLayoutManager.m20789I2(true);
                    break;
            }
        }

        /* JADX INFO: renamed from: C */
        void m28771C(int i8, int i9) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) PlayerActivity.this.f24995F.getLayoutParams();
            int i10 = layoutParams.height + i9;
            int i11 = layoutParams.width + i9;
            if (i8 == 1 && i10 >= 100 && i10 <= this.f25251w) {
                layoutParams.height = i10;
                this.f25254z = i10;
                this.f25243o = true;
            }
            if (i8 == 0 && i11 >= 100 && i11 <= this.f25253y) {
                layoutParams.width = i11;
                this.f25235A = i11;
                this.f25244p = true;
            }
            PlayerActivity.this.f24995F.setLayoutParams(layoutParams);
        }

        @Override // com.s0und.s0undtv.activities.PlayerActivity.AbstractC5723N
        /* JADX INFO: renamed from: a */
        void mo28772a() {
            super.mo28772a();
            ((TextView) PlayerActivity.this.f25208w.findViewById(AbstractC5842n.f25929t0)).setText(PlayerActivity.this.getResources().getString(AbstractC5844p.f26078Y));
            ((TextView) PlayerActivity.this.f25208w.findViewById(AbstractC5842n.f25787E0)).setText(PlayerActivity.this.getResources().getString(AbstractC5844p.f26081Z));
            TextView textView = (TextView) PlayerActivity.this.f25208w.findViewById(AbstractC5842n.f25786E);
            if (textView.getVisibility() == 0) {
                textView.setVisibility(8);
            }
            if (PlayerActivity.this.f24995F.getAdapter() != null) {
                ChatRecyclerView chatRecyclerView = PlayerActivity.this.f24995F;
                chatRecyclerView.mo18574F1(chatRecyclerView.getAdapter().mo5153m());
            }
            if (this.f25240l && this.f25244p) {
                int i8 = PlayerActivity.this.f24995F.getLayoutParams().width;
                PlayerActivity.this.f25115d0.getLayoutParams().width = PlayerActivity.this.f25139h4.widthPixels - i8;
            }
            if (this.f25243o || this.f25244p) {
                AbstractC1638b.m7719a(PlayerActivity.this.f25188s, "modify_chat_precision");
            }
            this.f25242n = false;
        }

        @Override // com.s0und.s0undtv.activities.PlayerActivity.AbstractC5723N
        /* JADX INFO: renamed from: b */
        void mo28773b() {
            this.f25269d = AbstractC1641d.e.Chat;
            TextView textView = (TextView) PlayerActivity.this.f25208w.findViewById(AbstractC5842n.f25786E);
            if (textView.getVisibility() == 8) {
                textView.setVisibility(0);
            }
            super.mo28773b();
        }

        @Override // com.s0und.s0undtv.activities.PlayerActivity.AbstractC5723N
        /* JADX INFO: renamed from: c */
        void mo28774c() {
            if (this.f25240l && !this.f25242n) {
                m28784t();
            } else if (this.f25242n) {
                m28771C(0, m28779o(0, 1));
            } else {
                super.mo28774c();
            }
            InterfaceC5722M interfaceC5722M = this.f25272g;
            if (interfaceC5722M == null || !this.f25240l) {
                return;
            }
            interfaceC5722M.mo28819a();
        }

        @Override // com.s0und.s0undtv.activities.PlayerActivity.AbstractC5723N
        /* JADX INFO: renamed from: d */
        void mo28775d() {
            if (this.f25240l && !this.f25242n) {
                m28784t();
            } else if (this.f25242n) {
                m28771C(0, m28779o(0, -1));
            } else {
                super.mo28775d();
            }
            InterfaceC5722M interfaceC5722M = this.f25272g;
            if (interfaceC5722M != null) {
                interfaceC5722M.mo28819a();
            }
        }

        /* JADX INFO: renamed from: l */
        void m28776l() {
            TextView textView = (TextView) PlayerActivity.this.f25208w.findViewById(AbstractC5842n.f25929t0);
            TextView textView2 = (TextView) PlayerActivity.this.f25208w.findViewById(AbstractC5842n.f25787E0);
            if (this.f25242n) {
                textView.setText(PlayerActivity.this.getResources().getString(AbstractC5844p.f26085a0));
                textView2.setText(PlayerActivity.this.getResources().getString(AbstractC5844p.f26072W));
            } else {
                textView.setText(PlayerActivity.this.getResources().getString(AbstractC5844p.f26078Y));
                textView2.setText(PlayerActivity.this.getResources().getString(AbstractC5844p.f26081Z));
            }
        }

        /* JADX INFO: renamed from: m */
        void m28777m(AbstractC1641d.d dVar) {
            if (dVar == AbstractC1641d.d.PERC_5) {
                this.f25245q = true;
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) PlayerActivity.this.f24995F.getLayoutParams();
                PlayerActivity playerActivity = PlayerActivity.this;
                layoutParams.width = playerActivity.f25139h4.widthPixels;
                playerActivity.f24995F.setLayoutParams(layoutParams);
                LinearLayoutManager linearLayoutManager = new LinearLayoutManager(PlayerActivity.this.f25188s);
                linearLayoutManager.m20787H2(0);
                m28770B(linearLayoutManager);
                PlayerActivity.this.f24995F.setLayoutManager(linearLayoutManager);
                C7790b c7790b = (C7790b) PlayerActivity.this.f24995F.getAdapter();
                if (c7790b != null) {
                    c7790b.m36187T(true);
                    PlayerActivity.this.f24995F.setAdapter(c7790b);
                    return;
                }
                return;
            }
            this.f25245q = false;
            this.f25239k = false;
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) PlayerActivity.this.f24995F.getLayoutParams();
            layoutParams2.width = this.f25235A;
            PlayerActivity.this.f24995F.setLayoutParams(layoutParams2);
            LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(PlayerActivity.this.f25188s);
            linearLayoutManager2.m20787H2(1);
            linearLayoutManager2.mo20731J2(true);
            PlayerActivity.this.f24995F.setLayoutManager(linearLayoutManager2);
            C7790b c7790b2 = (C7790b) PlayerActivity.this.f24995F.getAdapter();
            if (c7790b2 != null) {
                c7790b2.m36187T(false);
                PlayerActivity.this.f24995F.setAdapter(c7790b2);
            }
        }

        /* JADX INFO: renamed from: n */
        void m28778n() {
            if (this.f25242n) {
                m28771C(1, m28779o(1, 1));
                return;
            }
            this.f25254z = 0;
            this.f25243o = false;
            AbstractC1641d.d dVar = this.f25247s[(this.f25246r.ordinal() + 1) % this.f25247s.length];
            if (m28768k().containsKey(dVar)) {
                m28788x(((Float) m28768k().get(dVar)).floatValue());
                this.f25246r = dVar;
                m28777m(dVar);
            }
        }

        /* JADX INFO: renamed from: o */
        int m28779o(int i8, int i9) {
            if (i8 == 0) {
                switch (C5748x.f25304e[this.f25270e.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                        return i9 * 10;
                    case 6:
                    case 7:
                    case 8:
                        return i9 * (-10);
                    default:
                        return 0;
                }
            }
            switch (C5748x.f25304e[this.f25270e.ordinal()]) {
                case 1:
                case 5:
                case 6:
                    return i9 * 10;
                case 2:
                case 3:
                case 4:
                case 7:
                case 8:
                    return i9 * (-10);
                default:
                    return 0;
            }
        }

        /* JADX INFO: renamed from: p */
        void m28780p() {
            if (this.f25242n) {
                m28771C(1, m28779o(1, -1));
                return;
            }
            this.f25254z = 0;
            this.f25243o = false;
            AbstractC1641d.d[] dVarArr = this.f25247s;
            int iOrdinal = this.f25246r.ordinal() - 1;
            AbstractC1641d.d[] dVarArr2 = this.f25247s;
            AbstractC1641d.d dVar = dVarArr[Math.abs((iOrdinal + dVarArr2.length) % dVarArr2.length)];
            if (m28768k().containsKey(dVar)) {
                m28788x(((Float) m28768k().get(dVar)).floatValue());
                this.f25246r = dVar;
                m28777m(dVar);
            }
        }

        /* JADX INFO: renamed from: q */
        public void m28781q() {
            this.f25242n = !this.f25242n;
            m28776l();
        }

        /* JADX INFO: renamed from: r */
        void m28782r() {
            int i8;
            PlayerActivity playerActivity = PlayerActivity.this;
            if (playerActivity.f25191s2) {
                if (playerActivity.m28685T2()) {
                    PlayerActivity.this.m28695X0();
                }
                m28790z(this.f25237i);
                mo28817j(this.f25270e);
                this.f25240l = false;
                return;
            }
            if (!this.f25243o || (i8 = this.f25254z) <= 0) {
                m28790z(this.f25237i);
            } else {
                m28789y(i8);
            }
            mo28817j(this.f25238j);
            this.f25240l = false;
        }

        /* JADX INFO: renamed from: s */
        void m28783s() {
            this.f25237i = this.f25246r;
            this.f25238j = this.f25270e;
            this.f25240l = true;
            if (!PlayerActivity.this.m28685T2()) {
                PlayerActivity.this.m28695X0();
            }
            AbstractC1641d.s sVar = this.f25270e;
            if (sVar == AbstractC1641d.s.TOP_CENTER || sVar == AbstractC1641d.s.BOTTOM_CENTER) {
                AbstractC1641d.s sVar2 = AbstractC1641d.s.RIGHT_BOTTOM;
                this.f25270e = sVar2;
                mo28817j(sVar2);
            }
        }

        /* JADX INFO: renamed from: t */
        void m28784t() {
            switch (C5748x.f25304e[this.f25270e.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                    mo28817j(AbstractC1641d.s.LEFT_BOTTOM);
                    break;
                case 6:
                case 7:
                case 8:
                    mo28817j(AbstractC1641d.s.RIGHT_BOTTOM);
                    break;
            }
        }

        /* JADX INFO: renamed from: u */
        boolean m28785u() {
            return this.f25240l;
        }

        /* JADX INFO: renamed from: v */
        void m28786v() {
            ChatRecyclerView chatRecyclerView = PlayerActivity.this.f25000G;
            if (chatRecyclerView != null && chatRecyclerView.getVisibility() == 0) {
                PlayerActivity.this.f25000G.setAdapter(null);
                PlayerActivity.this.f25000G.setVisibility(8);
            }
            m28824i(m28822g(AbstractC1641d.s.RIGHT_BOTTOM));
            if (PlayerActivity.this.f25093Y2.f25239k) {
                HashMap mapM28768k = m28768k();
                AbstractC1641d.d dVar = AbstractC1641d.d.PERC_5;
                m28788x(((Float) mapM28768k.get(dVar)).floatValue());
                PlayerActivity.this.f25093Y2.m28777m(dVar);
                mo28817j(this.f25270e);
            } else {
                m28788x(((Float) m28768k().get(this.f25246r)).floatValue());
                mo28817j(this.f25270e);
                if (this.f25235A != 0) {
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f25266a.getLayoutParams();
                    layoutParams.width = this.f25235A;
                    this.f25266a.setLayoutParams(layoutParams);
                }
            }
            if (this.f25241m) {
                return;
            }
            PlayerActivity.this.f24995F.setVisibility(8);
            PlayerActivity.this.f24995F.setAlpha(0.0f);
        }

        /* JADX INFO: renamed from: w */
        void m28787w() {
            String str = PlayerActivity.this.f25226z2;
            str.getClass();
            switch (str) {
                case "Default":
                    PlayerActivity.this.f24995F.setBackground(null);
                    PlayerActivity.this.f25000G.setBackground(null);
                    PlayerActivity playerActivity = PlayerActivity.this;
                    playerActivity.f24995F.setBackgroundColor(playerActivity.getApplicationContext().getResources().getColor(PlayerActivity.this.f25053Q2[0]));
                    PlayerActivity playerActivity2 = PlayerActivity.this;
                    playerActivity2.f25000G.setBackgroundColor(playerActivity2.getApplicationContext().getResources().getColor(PlayerActivity.this.f25053Q2[0]));
                    break;
                case "Grey":
                    PlayerActivity playerActivity3 = PlayerActivity.this;
                    playerActivity3.f24995F.setBackground(playerActivity3.getResources().getDrawable(AbstractC5841m.f25751d));
                    PlayerActivity playerActivity4 = PlayerActivity.this;
                    playerActivity4.f25000G.setBackground(playerActivity4.getResources().getDrawable(AbstractC5841m.f25751d));
                    break;
                case "Black":
                    PlayerActivity.this.f24995F.setBackgroundColor(-16777216);
                    PlayerActivity.this.f25000G.setBackgroundColor(-16777216);
                    break;
            }
        }

        /* JADX INFO: renamed from: x */
        void m28788x(float f9) {
            PlayerActivity.this.f24995F.getLayoutParams().height = Math.round(PlayerActivity.this.f25139h4.heightPixels * f9);
            ChatRecyclerView chatRecyclerView = PlayerActivity.this.f24995F;
            chatRecyclerView.setLayoutParams(chatRecyclerView.getLayoutParams());
            if (PlayerActivity.this.f24995F.getAdapter() != null) {
                ChatRecyclerView chatRecyclerView2 = PlayerActivity.this.f24995F;
                chatRecyclerView2.mo18574F1(chatRecyclerView2.getAdapter().mo5153m());
            }
        }

        /* JADX INFO: renamed from: y */
        void m28789y(int i8) {
            PlayerActivity.this.f24995F.getLayoutParams().height = i8;
            ChatRecyclerView chatRecyclerView = PlayerActivity.this.f24995F;
            chatRecyclerView.setLayoutParams(chatRecyclerView.getLayoutParams());
            if (PlayerActivity.this.f24995F.getAdapter() != null) {
                ChatRecyclerView chatRecyclerView2 = PlayerActivity.this.f24995F;
                chatRecyclerView2.mo18574F1(chatRecyclerView2.getAdapter().mo5153m());
            }
        }

        /* JADX INFO: renamed from: z */
        void m28790z(AbstractC1641d.d dVar) {
            m28788x(((Float) m28768k().get(dVar)).floatValue());
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.PlayerActivity$H */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    protected static final class RunnableC5717H implements Runnable {

        /* JADX INFO: renamed from: n */
        private final WeakReference f25255n;

        /* JADX INFO: renamed from: o */
        private final int f25256o;

        protected RunnableC5717H(RecyclerView recyclerView, int i8) {
            this.f25255n = new WeakReference(recyclerView);
            this.f25256o = i8;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((RecyclerView) this.f25255n.get()).m20930c0(this.f25256o) != null) {
                View view = ((RecyclerView) this.f25255n.get()).m20930c0(this.f25256o).f18936n;
                if (view != null) {
                    view.requestFocus();
                }
                if (view == null || view.hasFocus()) {
                    return;
                }
                view.requestFocusFromTouch();
            }
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.PlayerActivity$I */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class C5718I extends GestureDetector.SimpleOnGestureListener {
        /* JADX INFO: renamed from: a */
        private void m28791a() {
            PlayerActivity.this.dispatchKeyEvent(new KeyEvent(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 0, 20, 0, 0, 0, 103, 8, 769));
            PlayerActivity.this.dispatchKeyEvent(new KeyEvent(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 1, 20, 0, 0, 0, 103, 8, 769));
        }

        /* JADX INFO: renamed from: b */
        private void m28792b() {
            PlayerActivity.this.dispatchKeyEvent(new KeyEvent(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 0, 21, 0, 0, 0, 105, 8, 769));
            PlayerActivity.this.dispatchKeyEvent(new KeyEvent(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 1, 21, 0, 0, 0, 105, 8, 769));
        }

        /* JADX INFO: renamed from: c */
        private void m28793c() {
            PlayerActivity.this.dispatchKeyEvent(new KeyEvent(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 0, 22, 0, 0, 0, 106, 8, 769));
            PlayerActivity.this.dispatchKeyEvent(new KeyEvent(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 1, 22, 0, 0, 0, 106, 8, 769));
        }

        /* JADX INFO: renamed from: d */
        private void m28794d() {
            PlayerActivity.this.dispatchKeyEvent(new KeyEvent(0, 19));
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            PlayerActivity.this.dispatchKeyEvent(new KeyEvent(0, 23));
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f9, float f10) {
            float y8 = motionEvent2.getY() - motionEvent.getY();
            float x8 = motionEvent2.getX() - motionEvent.getX();
            if (Math.abs(x8) > Math.abs(y8)) {
                if (Math.abs(x8) > 100.0f && Math.abs(f9) > 100.0f) {
                    if (x8 > 0.0f) {
                        m28793c();
                        return true;
                    }
                    m28792b();
                    return true;
                }
            } else if (Math.abs(y8) > 100.0f && Math.abs(f10) > 100.0f) {
                if (y8 > 0.0f) {
                    m28791a();
                    return true;
                }
                m28794d();
                return true;
            }
            return super.onFling(motionEvent, motionEvent2, f9, f10);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            PlayerActivity.this.dispatchKeyEvent(new KeyEvent(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 0, 4, 0, 0, 0, 158, 8, 769));
            PlayerActivity.this.dispatchKeyEvent(new KeyEvent(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 1, 4, 0, 0, 0, 158, 8, 769));
        }

        private C5718I() {
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.PlayerActivity$J */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5719J {

        /* JADX INFO: renamed from: a */
        C5716G f25258a;

        /* JADX INFO: renamed from: b */
        C5720K f25259b;

        /* JADX INFO: renamed from: c */
        boolean f25260c = false;

        C5719J(C5716G c5716g, C5720K c5720k) {
            this.f25258a = c5716g;
            this.f25259b = c5720k;
            c5716g.f25272g = new InterfaceC5722M() { // from class: com.s0und.s0undtv.activities.d
                @Override // com.s0und.s0undtv.activities.PlayerActivity.InterfaceC5722M
                /* JADX INFO: renamed from: a */
                public final void mo28819a() {
                    PlayerActivity.C5719J.m28795a(this.f25357a);
                }
            };
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m28795a(C5719J c5719j) {
            if (c5719j.f25260c) {
                c5719j.m28796b();
            }
        }

        /* JADX INFO: renamed from: b */
        void m28796b() {
            C5716G c5716g = PlayerActivity.this.f25093Y2;
            if (!c5716g.f25245q) {
                switch (C5748x.f25304e[c5716g.f25270e.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                        PlayerActivity.this.f25098Z2.mo28817j(AbstractC1641d.s.LEFT_BOTTOM);
                        break;
                    case 6:
                    case 7:
                    case 8:
                        PlayerActivity.this.f25098Z2.mo28817j(AbstractC1641d.s.RIGHT_BOTTOM);
                        break;
                }
                return;
            }
            int i8 = C5748x.f25304e[c5716g.f25270e.ordinal()];
            if (i8 != 1) {
                if (i8 != 3) {
                    if (i8 != 6) {
                        if (i8 != 8) {
                            return;
                        }
                    }
                }
                PlayerActivity.this.f25098Z2.mo28817j(AbstractC1641d.s.BOTTOM_CENTER);
                return;
            }
            PlayerActivity.this.f25098Z2.mo28817j(AbstractC1641d.s.TOP_CENTER);
        }

        /* JADX INFO: renamed from: c */
        void m28797c() {
            PlayerActivity.this.f25201u2 = AbstractC1641d.r.values()[(PlayerActivity.this.f25201u2.ordinal() + 1) % AbstractC1641d.r.values().length];
            m28802h(PlayerActivity.this.f25201u2);
        }

        /* JADX INFO: renamed from: d */
        void m28798d() {
            m28802h(AbstractC1641d.r.NORMAL);
        }

        /* JADX INFO: renamed from: e */
        void m28799e() {
            PlayerActivity playerActivity = PlayerActivity.this;
            if (!playerActivity.f25191s2) {
                m28802h(playerActivity.f25201u2);
                return;
            }
            if (playerActivity.f25201u2 == AbstractC1641d.r.NORMAL) {
                playerActivity.f25201u2 = playerActivity.f25206v2;
            }
            m28802h(playerActivity.f25201u2);
        }

        /* JADX INFO: renamed from: f */
        boolean m28800f() {
            return this.f25258a.m28823h() || this.f25259b.m28823h();
        }

        /* JADX INFO: renamed from: g */
        void m28801g() {
            if (this.f25260c) {
                this.f25258a.f25240l = false;
                m28799e();
            }
        }

        /* JADX INFO: renamed from: h */
        void m28802h(AbstractC1641d.r rVar) {
            if (rVar == AbstractC1641d.r.NORMAL) {
                this.f25260c = false;
                if (this.f25258a.m28785u()) {
                    this.f25258a.m28782r();
                }
                PlayerActivity.this.f25115d0.getLayoutParams().width = -1;
                PlayerActivity.this.f25115d0.getLayoutParams().height = -1;
                PlayerActivity.this.f25115d0.setResizeMode(0);
                PlayerActivity playerActivity = PlayerActivity.this;
                playerActivity.f24995F.setBackgroundColor(playerActivity.getApplicationContext().getResources().getColor(PlayerActivity.this.f25053Q2[0]));
                return;
            }
            if (!this.f25258a.m28785u()) {
                this.f25260c = true;
                PlayerActivity playerActivity2 = PlayerActivity.this;
                if (playerActivity2.f25093Y2.f25245q) {
                    if (!playerActivity2.m28685T2()) {
                        PlayerActivity.this.m28695X0();
                    }
                    this.f25258a.m28783s();
                    int i8 = PlayerActivity.this.f24995F.getLayoutParams().height;
                    PlayerActivity.this.f25115d0.getLayoutParams().height = PlayerActivity.this.f25139h4.heightPixels - i8;
                    m28796b();
                } else {
                    this.f25258a.m28783s();
                    this.f25258a.m28790z(AbstractC1641d.d.PERC_100);
                    int i9 = PlayerActivity.this.f24995F.getLayoutParams().width;
                    PlayerActivity.this.f25115d0.getLayoutParams().width = PlayerActivity.this.f25139h4.widthPixels - i9;
                    this.f25258a.m28787w();
                    m28796b();
                }
            }
            int i10 = C5748x.f25305f[rVar.ordinal()];
            if (i10 == 1) {
                PlayerActivity.this.f25115d0.setResizeMode(0);
            } else {
                if (i10 != 2) {
                    return;
                }
                PlayerActivity.this.f25115d0.setResizeMode(4);
            }
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.PlayerActivity$K */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5720K extends AbstractC5723N {

        /* JADX INFO: renamed from: i */
        AbstractC1641d.i f25262i;

        /* JADX INFO: renamed from: j */
        AbstractC1641d.i[] f25263j;

        /* JADX INFO: renamed from: p */
        private HashMap m28803p() {
            HashMap map = new HashMap();
            map.put(AbstractC1641d.i.SIZE1, new float[]{200.0f, 112.5f});
            map.put(AbstractC1641d.i.SIZE2, new float[]{250.0f, 140.625f});
            map.put(AbstractC1641d.i.SIZE3, new float[]{300.0f, 168.75f});
            map.put(AbstractC1641d.i.SIZE4, new float[]{350.0f, 196.875f});
            map.put(AbstractC1641d.i.SIZE5, new float[]{400.0f, 225.0f});
            return map;
        }

        /* JADX INFO: renamed from: r */
        private HashMap m28804r() {
            HashMap map = new HashMap();
            map.put(AbstractC1641d.i.SIZE1, Float.valueOf(19.5f));
            map.put(AbstractC1641d.i.SIZE2, Float.valueOf(18.0f));
            map.put(AbstractC1641d.i.SIZE3, Float.valueOf(16.5f));
            map.put(AbstractC1641d.i.SIZE4, Float.valueOf(15.5f));
            map.put(AbstractC1641d.i.SIZE5, Float.valueOf(13.75f));
            return map;
        }

        /* JADX INFO: renamed from: w */
        private void m28805w(AbstractC1641d.i iVar) {
            PlayerView playerView = PlayerActivity.this.f25150k0;
            float[] fArr = (float[]) m28803p().get(iVar);
            ViewGroup.LayoutParams layoutParams = playerView.getLayoutParams();
            layoutParams.width = AbstractC1639b0.m7721b(fArr[0], PlayerActivity.this);
            layoutParams.height = AbstractC1639b0.m7721b(fArr[1], PlayerActivity.this);
            playerView.setLayoutParams(layoutParams);
            this.f25262i = iVar;
            m28816x(iVar);
        }

        @Override // com.s0und.s0undtv.activities.PlayerActivity.AbstractC5723N
        /* JADX INFO: renamed from: b */
        void mo28773b() {
            this.f25269d = AbstractC1641d.e.MultiView;
            TextView textView = (TextView) PlayerActivity.this.f25208w.findViewById(AbstractC5842n.f25786E);
            if (textView.getVisibility() == 0) {
                textView.setVisibility(8);
            }
            super.mo28773b();
        }

        @Override // com.s0und.s0undtv.activities.PlayerActivity.AbstractC5723N
        /* JADX INFO: renamed from: c */
        void mo28774c() {
            PlayerView playerView = (PlayerView) this.f25266a;
            InterfaceC7852J player = playerView.getPlayer();
            playerView.setPlayer(null);
            super.mo28774c();
            playerView.setPlayer(player);
            if (PlayerActivity.this.f25111c1) {
                m28810o();
            }
        }

        @Override // com.s0und.s0undtv.activities.PlayerActivity.AbstractC5723N
        /* JADX INFO: renamed from: d */
        void mo28775d() {
            PlayerView playerView = (PlayerView) this.f25266a;
            InterfaceC7852J player = playerView.getPlayer();
            playerView.setPlayer(null);
            super.mo28775d();
            playerView.setPlayer(player);
            if (PlayerActivity.this.f25111c1) {
                m28810o();
            }
        }

        /* JADX INFO: renamed from: k */
        void m28806k() {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) PlayerActivity.this.f25095Z.getLayoutParams();
            layoutParams.removeRule(3);
            layoutParams.addRule(2, AbstractC5842n.f25807L);
        }

        /* JADX INFO: renamed from: l */
        void m28807l() {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) PlayerActivity.this.f25095Z.getLayoutParams();
            layoutParams.removeRule(2);
            layoutParams.addRule(3, AbstractC5842n.f25807L);
        }

        /* JADX INFO: renamed from: m */
        void m28808m() {
            PlayerActivity playerActivity = PlayerActivity.this;
            if (!playerActivity.f25111c1 || playerActivity.f25095Z == null) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = this.f25266a.getLayoutParams();
            PlayerActivity.this.f25095Z.getLayoutParams().width = layoutParams.width;
            m28809n();
        }

        /* JADX INFO: renamed from: n */
        void m28809n() {
            int i8 = C5748x.f25306g[this.f25262i.ordinal()];
            if (i8 == 1 || i8 == 2) {
                m28813t();
            } else if (i8 == 3 || i8 == 4 || i8 == 5) {
                m28814u();
            }
        }

        /* JADX INFO: renamed from: o */
        void m28810o() {
            switch (C5748x.f25304e[this.f25270e.ordinal()]) {
                case 1:
                case 5:
                case 6:
                    m28806k();
                    break;
                case 2:
                case 3:
                case 4:
                case 7:
                case 8:
                    m28807l();
                    break;
            }
        }

        /* JADX INFO: renamed from: q */
        void m28811q() {
            AbstractC1641d.i iVar = this.f25263j[(this.f25262i.ordinal() + 1) % this.f25263j.length];
            if (m28803p().containsKey(iVar)) {
                this.f25266a.setVisibility(8);
                PlayerView playerView = (PlayerView) this.f25266a;
                InterfaceC7852J player = playerView.getPlayer();
                playerView.setPlayer(null);
                m28805w(iVar);
                playerView.setPlayer(player);
                this.f25266a.setVisibility(0);
                m28808m();
                m28816x(iVar);
            }
        }

        /* JADX INFO: renamed from: s */
        void m28812s() {
            AbstractC1641d.i[] iVarArr = this.f25263j;
            int iOrdinal = this.f25262i.ordinal() - 1;
            AbstractC1641d.i[] iVarArr2 = this.f25263j;
            AbstractC1641d.i iVar = iVarArr[Math.abs((iOrdinal + iVarArr2.length) % iVarArr2.length)];
            if (m28803p().containsKey(iVar)) {
                this.f25266a.setVisibility(8);
                PlayerView playerView = (PlayerView) this.f25266a;
                InterfaceC7852J player = playerView.getPlayer();
                playerView.setPlayer(null);
                m28805w(iVar);
                playerView.setPlayer(player);
                this.f25266a.setVisibility(0);
                m28808m();
                m28816x(iVar);
            }
        }

        /* JADX INFO: renamed from: t */
        void m28813t() {
            TextView textView = (TextView) PlayerActivity.this.f25095Z.findViewById(AbstractC5842n.f25845X1);
            TextView textView2 = (TextView) PlayerActivity.this.f25095Z.findViewById(AbstractC5842n.f25851Z1);
            if (textView2.getVisibility() == 0) {
                textView2.setVisibility(8);
                ConstraintLayout.C3444b c3444b = (ConstraintLayout.C3444b) textView.getLayoutParams();
                c3444b.f14330u = -1;
                c3444b.f14332v = 0;
                textView.setLayoutParams(c3444b);
            }
        }

        /* JADX INFO: renamed from: u */
        void m28814u() {
            TextView textView = (TextView) PlayerActivity.this.f25095Z.findViewById(AbstractC5842n.f25845X1);
            TextView textView2 = (TextView) PlayerActivity.this.f25095Z.findViewById(AbstractC5842n.f25851Z1);
            if (textView2.getVisibility() == 8) {
                textView2.setVisibility(0);
                ConstraintLayout.C3444b c3444b = (ConstraintLayout.C3444b) textView.getLayoutParams();
                c3444b.f14332v = -1;
                c3444b.f14330u = textView2.getId();
                textView.setLayoutParams(c3444b);
            }
        }

        /* JADX INFO: renamed from: v */
        void m28815v() {
            int visibility = this.f25266a.getVisibility();
            m28821f();
            this.f25266a.setVisibility(8);
            m28820e(m28822g(this.f25270e));
            if (visibility == 0) {
                this.f25266a.setVisibility(0);
            }
            m28805w(this.f25262i);
            m28810o();
            m28809n();
        }

        /* JADX INFO: renamed from: x */
        void m28816x(AbstractC1641d.i iVar) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) PlayerActivity.this.f25082W1.getLayoutParams();
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) PlayerActivity.this.f25087X1.getLayoutParams();
            int i8 = -AbstractC1639b0.m7721b(((Float) m28804r().get(iVar)).floatValue(), PlayerActivity.this.f25188s);
            layoutParams.setMarginStart(i8);
            layoutParams2.setMarginEnd(i8);
            PlayerActivity.this.f25082W1.setLayoutParams(layoutParams);
            PlayerActivity.this.f25087X1.setLayoutParams(layoutParams2);
        }

        private C5720K(int i8, int i9) {
            super();
            this.f25263j = AbstractC1641d.i.values();
            this.f25268c = PlayerActivity.this.getResources().getString(AbstractC5844p.f26075X);
            this.f25266a = PlayerActivity.this.f25150k0;
            this.f25262i = this.f25263j[i9];
            if (m28803p().containsKey(this.f25262i)) {
                m28805w(this.f25262i);
            }
            m28808m();
            AbstractC1641d.s sVar = this.f25271f[i8];
            this.f25270e = sVar;
            mo28817j(sVar);
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.PlayerActivity$L */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5721L extends AbstractC5723N {
        @Override // com.s0und.s0undtv.activities.PlayerActivity.AbstractC5723N
        /* JADX INFO: renamed from: j */
        void mo28817j(AbstractC1641d.s sVar) {
            m28824i(m28822g(this.f25270e));
            m28820e(m28822g(sVar));
            this.f25270e = sVar;
        }

        /* JADX INFO: renamed from: k */
        void m28818k() {
            PlayerActivity.this.m28535F1(this.f25266a, true);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f25266a.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -1;
            this.f25266a.setLayoutParams(layoutParams);
            mo28817j(this.f25270e);
        }

        private C5721L() {
            super();
            this.f25266a = PlayerActivity.this.f25115d0;
            AbstractC1641d.s sVar = AbstractC1641d.s.LEFT_BOTTOM;
            m28820e(m28822g(sVar));
            this.f25270e = sVar;
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.PlayerActivity$M */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface InterfaceC5722M {
        /* JADX INFO: renamed from: a */
        void mo28819a();
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.PlayerActivity$N */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    abstract class AbstractC5723N {

        /* JADX INFO: renamed from: a */
        View f25266a;

        /* JADX INFO: renamed from: e */
        AbstractC1641d.s f25270e;

        /* JADX INFO: renamed from: g */
        InterfaceC5722M f25272g;

        /* JADX INFO: renamed from: b */
        boolean f25267b = false;

        /* JADX INFO: renamed from: c */
        String f25268c = "";

        /* JADX INFO: renamed from: d */
        AbstractC1641d.e f25269d = AbstractC1641d.e.None;

        /* JADX INFO: renamed from: f */
        AbstractC1641d.s[] f25271f = AbstractC1641d.s.values();

        AbstractC5723N() {
        }

        /* JADX INFO: renamed from: a */
        void mo28772a() {
            this.f25267b = false;
            this.f25269d = AbstractC1641d.e.None;
            PlayerActivity.this.f25208w.setVisibility(8);
        }

        /* JADX INFO: renamed from: b */
        void mo28773b() {
            this.f25267b = true;
            if (PlayerActivity.this.f25203v.getVisibility() == 0) {
                PlayerActivity.this.m28719f1();
            }
            if (this.f25269d == AbstractC1641d.e.MultiView && this.f25266a.getVisibility() == 8) {
                this.f25266a.setVisibility(0);
            }
            if (this.f25268c.length() > 0) {
                ((TextView) PlayerActivity.this.f25208w.findViewById(AbstractC5842n.f25828S)).setText(this.f25268c);
            }
            PlayerActivity.this.f25208w.setVisibility(0);
        }

        /* JADX INFO: renamed from: c */
        void mo28774c() {
            mo28817j(this.f25271f[(this.f25270e.ordinal() + 1) % this.f25271f.length]);
        }

        /* JADX INFO: renamed from: d */
        void mo28775d() {
            AbstractC1641d.s[] sVarArr = this.f25271f;
            int iOrdinal = this.f25270e.ordinal() - 1;
            AbstractC1641d.s[] sVarArr2 = this.f25271f;
            mo28817j(sVarArr[Math.abs((iOrdinal + sVarArr2.length) % sVarArr2.length)]);
        }

        /* JADX INFO: renamed from: e */
        void m28820e(int[] iArr) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f25266a.getLayoutParams();
            layoutParams.addRule(iArr[0]);
            layoutParams.addRule(iArr[1]);
            this.f25266a.setLayoutParams(layoutParams);
        }

        /* JADX INFO: renamed from: f */
        void m28821f() {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f25266a.getLayoutParams();
            int[] rules = layoutParams.getRules();
            for (int i8 = 0; i8 < rules.length; i8++) {
                if (rules[i8] != 0) {
                    layoutParams.removeRule(i8);
                }
            }
        }

        /* JADX INFO: renamed from: g */
        int[] m28822g(AbstractC1641d.s sVar) {
            switch (C5748x.f25304e[sVar.ordinal()]) {
                case 1:
                    return new int[]{21, 12};
                case 2:
                    return new int[]{21, 15};
                case 3:
                    return new int[]{21, 10};
                case 4:
                    return new int[]{10, 14};
                case 5:
                    return new int[]{12, 14};
                case 6:
                    return new int[]{20, 12};
                case 7:
                    return new int[]{20, 15};
                case 8:
                    return new int[]{20, 10};
                default:
                    return new int[0];
            }
        }

        /* JADX INFO: renamed from: h */
        boolean m28823h() {
            return this.f25267b;
        }

        /* JADX INFO: renamed from: i */
        void m28824i(int[] iArr) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f25266a.getLayoutParams();
            layoutParams.removeRule(iArr[0]);
            layoutParams.removeRule(iArr[1]);
            this.f25266a.setLayoutParams(layoutParams);
        }

        /* JADX INFO: renamed from: j */
        void mo28817j(AbstractC1641d.s sVar) {
            int visibility = this.f25266a.getVisibility();
            this.f25266a.setVisibility(8);
            m28824i(m28822g(this.f25270e));
            m28820e(m28822g(sVar));
            this.f25270e = sVar;
            if (visibility == 0) {
                this.f25266a.setVisibility(0);
            }
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.PlayerActivity$O */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class HandlerC5724O extends Handler {

        /* JADX INFO: renamed from: a */
        WeakReference f25274a;

        HandlerC5724O(PlayerActivity playerActivity) {
            this.f25274a = new WeakReference(playerActivity);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            PlayerActivity playerActivity = (PlayerActivity) this.f25274a.get();
            if (playerActivity == null) {
                return;
            }
            int i8 = message.what;
            if (i8 == 10005) {
                playerActivity.m28753t2();
            } else {
                if (i8 != 10006) {
                    return;
                }
                playerActivity.m28750s2();
            }
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.PlayerActivity$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5725a extends HashMap {
        C5725a() {
            put("Referer", "https://player.twitch.tv");
            put("Origin", "https://player.twitch.tv");
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.PlayerActivity$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5726b extends HashMap {
        C5726b() {
            put("Referer", "https://player.twitch.tv");
            put("Origin", "https://player.twitch.tv");
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.PlayerActivity$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5727c extends HashMap {
        C5727c() {
            put("Referer", "https://player.twitch.tv");
            put("Origin", "https://player.twitch.tv");
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.PlayerActivity$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5728d extends HashMap {
        C5728d() {
            put("Referer", "https://player.twitch.tv");
            put("Origin", "https://player.twitch.tv");
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.PlayerActivity$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5729e implements InterfaceC0811c {
        C5729e() {
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: A */
        public /* synthetic */ void mo3558A(InterfaceC0811c.a aVar, int i8, long j8, long j9) {
            AbstractC0808b.m3751m(this, aVar, i8, j8, j9);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: B */
        public /* synthetic */ void mo3559B(InterfaceC0811c.a aVar, C7859Q c7859q) {
            AbstractC0808b.m3744i0(this, aVar, c7859q);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: C */
        public /* synthetic */ void mo3560C(InterfaceC0811c.a aVar, int i8) {
            AbstractC0808b.m3774z(this, aVar, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: D */
        public /* synthetic */ void mo3561D(InterfaceC0811c.a aVar, String str) {
            AbstractC0808b.m3733d(this, aVar, str);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: E */
        public /* synthetic */ void mo3562E(InterfaceC0811c.a aVar, Exception exc) {
            AbstractC0808b.m3750l0(this, aVar, exc);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: F */
        public /* synthetic */ void mo3563F(InterfaceC0811c.a aVar, int i8) {
            AbstractC0808b.m3703C(this, aVar, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: G */
        public /* synthetic */ void mo3564G(InterfaceC0811c.a aVar) {
            AbstractC0808b.m3771w(this, aVar);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: H */
        public /* synthetic */ void mo3565H(InterfaceC0811c.a aVar, int i8) {
            AbstractC0808b.m3732c0(this, aVar, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: I */
        public /* synthetic */ void mo3566I(InterfaceC0811c.a aVar, float f9) {
            AbstractC0808b.m3770v0(this, aVar, f9);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: J */
        public /* synthetic */ void mo3567J(InterfaceC0811c.a aVar, C7889x c7889x, C0628d c0628d) {
            AbstractC0808b.m3739g(this, aVar, c7889x, c0628d);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: K */
        public /* synthetic */ void mo3568K(InterfaceC0811c.a aVar, Exception exc) {
            AbstractC0808b.m3745j(this, aVar, exc);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: L */
        public /* synthetic */ void mo3569L(InterfaceC0811c.a aVar) {
            AbstractC0808b.m3702B(this, aVar);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: M */
        public /* synthetic */ void mo3570M(InterfaceC0811c.a aVar, C2102y c2102y, C2034B c2034b, int i8) {
            AbstractC0808b.m3712L(this, aVar, c2102y, c2034b, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: N */
        public /* synthetic */ void mo3571N(InterfaceC0811c.a aVar, int i8, int i9) {
            AbstractC0808b.m3740g0(this, aVar, i8, i9);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: P */
        public /* synthetic */ void mo3574P(InterfaceC0811c.a aVar, InterfaceC1037M.c cVar) {
            AbstractC0808b.m3747k(this, aVar, cVar);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: Q */
        public /* synthetic */ void mo3575Q(InterfaceC0811c.a aVar, C7889x c7889x, C0628d c0628d) {
            AbstractC0808b.m3764s0(this, aVar, c7889x, c0628d);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: R */
        public /* synthetic */ void mo3576R(InterfaceC0811c.a aVar, C0627c c0627c) {
            AbstractC0808b.m3737f(this, aVar, c0627c);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: S */
        public /* synthetic */ void mo3577S(InterfaceC0811c.a aVar) {
            AbstractC0808b.m3773y(this, aVar);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: T */
        public /* synthetic */ void mo3578T(InterfaceC0811c.a aVar, AbstractC7850H abstractC7850H) {
            AbstractC0808b.m3722V(this, aVar, abstractC7850H);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: U */
        public /* synthetic */ void mo3579U(InterfaceC0811c.a aVar, int i8) {
            AbstractC0808b.m3719S(this, aVar, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: V */
        public /* synthetic */ void mo3580V(InterfaceC0811c.a aVar, long j8) {
            AbstractC0808b.m3741h(this, aVar, j8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: W */
        public /* synthetic */ void mo3581W(InterfaceC0811c.a aVar, boolean z8) {
            AbstractC0808b.m3736e0(this, aVar, z8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: X */
        public /* synthetic */ void mo3582X(InterfaceC0811c.a aVar, int i8) {
            AbstractC0808b.m3743i(this, aVar, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: Y */
        public /* synthetic */ void mo3583Y(InterfaceC0811c.a aVar, C7860S c7860s) {
            AbstractC0808b.m3746j0(this, aVar, c7860s);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: Z */
        public /* synthetic */ void mo3584Z(InterfaceC0811c.a aVar, long j8, int i8) {
            AbstractC0808b.m3762r0(this, aVar, j8, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo3585a(InterfaceC0811c.a aVar, boolean z8) {
            AbstractC0808b.m3713M(this, aVar, z8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: a0 */
        public /* synthetic */ void mo3586a0(InterfaceC0811c.a aVar, int i8) {
            AbstractC0808b.m3742h0(this, aVar, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void mo3587b(InterfaceC0811c.a aVar, C2102y c2102y, C2034B c2034b) {
            AbstractC0808b.m3708H(this, aVar, c2102y, c2034b);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: c */
        public /* synthetic */ void mo3589c(InterfaceC0811c.a aVar, C7883r c7883r) {
            AbstractC0808b.m3761r(this, aVar, c7883r);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: c0 */
        public void mo3590c0(InterfaceC0811c.a aVar, AbstractC7850H abstractC7850H) {
            WeakReference weakReference = PlayerActivity.this.f25189s0;
            if (weakReference != null && weakReference.get() != null) {
                ((ImageView) PlayerActivity.this.f25189s0.get()).setVisibility(8);
            }
            AbstractC1642e.m7753b(abstractC7850H);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: d */
        public /* synthetic */ void mo3591d(InterfaceC0811c.a aVar, C7843A c7843a, int i8) {
            AbstractC0808b.m3714N(this, aVar, c7843a, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: d0 */
        public /* synthetic */ void mo3592d0(InterfaceC0811c.a aVar, InterfaceC7852J.b bVar) {
            AbstractC0808b.m3753n(this, aVar, bVar);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: e */
        public /* synthetic */ void mo3593e(InterfaceC0811c.a aVar, String str, long j8) {
            AbstractC0808b.m3752m0(this, aVar, str, j8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: e0 */
        public /* synthetic */ void mo3594e0(InterfaceC0811c.a aVar, C7864W c7864w) {
            AbstractC0808b.m3768u0(this, aVar, c7864w);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: f */
        public /* synthetic */ void mo3595f(InterfaceC0811c.a aVar, String str) {
            AbstractC0808b.m3756o0(this, aVar, str);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: f0 */
        public /* synthetic */ void mo3596f0(InterfaceC0811c.a aVar, int i8, int i9, int i10, float f9) {
            AbstractC0808b.m3766t0(this, aVar, i8, i9, i10, f9);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: g */
        public /* synthetic */ void mo3597g(InterfaceC0811c.a aVar) {
            AbstractC0808b.m3772x(this, aVar);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: g0 */
        public /* synthetic */ void mo3598g0(InterfaceC0811c.a aVar, int i8, boolean z8) {
            AbstractC0808b.m3763s(this, aVar, i8, z8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: h */
        public /* synthetic */ void mo3599h(InterfaceC0811c.a aVar, C7851I c7851i) {
            AbstractC0808b.m3718R(this, aVar, c7851i);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: h0 */
        public /* synthetic */ void mo3600h0(InterfaceC0811c.a aVar, C2102y c2102y, C2034B c2034b) {
            AbstractC0808b.m3711K(this, aVar, c2102y, c2034b);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: i */
        public /* synthetic */ void mo3601i(InterfaceC0811c.a aVar, int i8) {
            AbstractC0808b.m3725Y(this, aVar, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: i0 */
        public /* synthetic */ void mo3602i0(InterfaceC0811c.a aVar, boolean z8) {
            AbstractC0808b.m3707G(this, aVar, z8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: j */
        public /* synthetic */ void mo3603j(InterfaceC0811c.a aVar, InterfaceC1037M.c cVar) {
            AbstractC0808b.m3749l(this, aVar, cVar);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: j0 */
        public /* synthetic */ void mo3604j0(InterfaceC0811c.a aVar, C2034B c2034b) {
            AbstractC0808b.m3765t(this, aVar, c2034b);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: k */
        public /* synthetic */ void mo3605k(InterfaceC0811c.a aVar, C7847E c7847e) {
            AbstractC0808b.m3716P(this, aVar, c7847e);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: k0 */
        public /* synthetic */ void mo3606k0(InterfaceC0811c.a aVar, C0627c c0627c) {
            AbstractC0808b.m3760q0(this, aVar, c0627c);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: l */
        public /* synthetic */ void mo3607l(InterfaceC0811c.a aVar, boolean z8, int i8) {
            AbstractC0808b.m3717Q(this, aVar, z8, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: l0 */
        public /* synthetic */ void mo3608l0(InterfaceC0811c.a aVar, C7845C c7845c) {
            AbstractC0808b.m3715O(this, aVar, c7845c);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: m */
        public /* synthetic */ void mo3609m(InterfaceC7852J interfaceC7852J, InterfaceC0811c.b bVar) {
            AbstractC0808b.m3705E(this, interfaceC7852J, bVar);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: m0 */
        public /* synthetic */ void mo3610m0(InterfaceC0811c.a aVar, int i8, int i9, boolean z8) {
            AbstractC0808b.m3730b0(this, aVar, i8, i9, z8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: n */
        public /* synthetic */ void mo3611n(InterfaceC0811c.a aVar, int i8, long j8) {
            AbstractC0808b.m3704D(this, aVar, i8, j8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: n0 */
        public void mo3612n0(InterfaceC0811c.a aVar, boolean z8, int i8) {
            if (3 == i8) {
                Log.d("PlayerActivity", "onPlayerStateChanged: player ready");
                WeakReference weakReference = PlayerActivity.this.f25189s0;
                if (weakReference != null && weakReference.get() != null) {
                    ((ImageView) PlayerActivity.this.f25189s0.get()).setVisibility(8);
                }
                if (PlayerActivity.this.m28697X2()) {
                    return;
                }
                ((PlayerView) PlayerActivity.this.f25194t0.get()).setVisibility(8);
                ((PlayerView) PlayerActivity.this.f25194t0.get()).setPlayer(null);
                PlayerActivity.this.f25184r0.stop();
                PlayerActivity.this.f25184r0.mo36793o();
            }
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: o */
        public /* synthetic */ void mo3613o(InterfaceC0811c.a aVar, String str, long j8, long j9) {
            AbstractC0808b.m3731c(this, aVar, str, j8, j9);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: o0 */
        public /* synthetic */ void mo3614o0(InterfaceC0811c.a aVar, String str, long j8) {
            AbstractC0808b.m3729b(this, aVar, str, j8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: p */
        public /* synthetic */ void mo3615p(InterfaceC0811c.a aVar, C2102y c2102y, C2034B c2034b) {
            AbstractC0808b.m3709I(this, aVar, c2102y, c2034b);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: p0 */
        public /* synthetic */ void mo3616p0(InterfaceC0811c.a aVar, boolean z8) {
            AbstractC0808b.m3706F(this, aVar, z8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: q0 */
        public /* synthetic */ void mo3618q0(InterfaceC0811c.a aVar, List list) {
            AbstractC0808b.m3759q(this, aVar, list);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: r */
        public /* synthetic */ void mo3619r(InterfaceC0811c.a aVar, C0627c c0627c) {
            AbstractC0808b.m3758p0(this, aVar, c0627c);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: r0 */
        public /* synthetic */ void mo3620r0(InterfaceC0811c.a aVar, C1199Q c1199q) {
            AbstractC0808b.m3769v(this, aVar, c1199q);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: s0 */
        public /* synthetic */ void mo3622s0(InterfaceC0811c.a aVar, InterfaceC7852J.e eVar, InterfaceC7852J.e eVar2, int i8) {
            AbstractC0808b.m3726Z(this, aVar, eVar, eVar2, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: t */
        public /* synthetic */ void mo3623t(InterfaceC0811c.a aVar, String str, long j8, long j9) {
            AbstractC0808b.m3754n0(this, aVar, str, j8, j9);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: t0 */
        public /* synthetic */ void mo3624t0(InterfaceC0811c.a aVar, boolean z8) {
            AbstractC0808b.m3738f0(this, aVar, z8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: u */
        public /* synthetic */ void mo3625u(InterfaceC0811c.a aVar, C2102y c2102y, C2034B c2034b, IOException iOException, boolean z8) {
            AbstractC0808b.m3710J(this, aVar, c2102y, c2034b, iOException, z8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: u0 */
        public /* synthetic */ void mo3626u0(InterfaceC0811c.a aVar) {
            AbstractC0808b.m3767u(this, aVar);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: v */
        public /* synthetic */ void mo3627v(InterfaceC0811c.a aVar, int i8) {
            AbstractC0808b.m3720T(this, aVar, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: v0 */
        public /* synthetic */ void mo3628v0(InterfaceC0811c.a aVar, int i8, long j8, long j9) {
            AbstractC0808b.m3755o(this, aVar, i8, j8, j9);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: w */
        public /* synthetic */ void mo3629w(InterfaceC0811c.a aVar, Object obj, long j8) {
            AbstractC0808b.m3728a0(this, aVar, obj, j8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: w0 */
        public /* synthetic */ void mo3630w0(InterfaceC0811c.a aVar, C0005c c0005c) {
            AbstractC0808b.m3757p(this, aVar, c0005c);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: x */
        public /* synthetic */ void mo3631x(InterfaceC0811c.a aVar, Exception exc) {
            AbstractC0808b.m3701A(this, aVar, exc);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: x0 */
        public /* synthetic */ void mo3632x0(InterfaceC0811c.a aVar, C0627c c0627c) {
            AbstractC0808b.m3735e(this, aVar, c0627c);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: y */
        public /* synthetic */ void mo3633y(InterfaceC0811c.a aVar) {
            AbstractC0808b.m3734d0(this, aVar);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: y0 */
        public /* synthetic */ void mo3634y0(InterfaceC0811c.a aVar, Exception exc) {
            AbstractC0808b.m3727a(this, aVar, exc);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: z */
        public /* synthetic */ void mo3635z(InterfaceC0811c.a aVar, C2034B c2034b) {
            AbstractC0808b.m3748k0(this, aVar, c2034b);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: z0 */
        public /* synthetic */ void mo3636z0(InterfaceC0811c.a aVar) {
            AbstractC0808b.m3723W(this, aVar);
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.PlayerActivity$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5730f implements InterfaceC0811c {

        /* JADX INFO: renamed from: com.s0und.s0undtv.activities.PlayerActivity$f$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a implements Runnable {
            a() {
            }

            /* JADX WARN: Code duplicated, block: B:14:0x0035  */
            /* JADX WARN: Code duplicated, block: B:16:0x0041  */
            @Override // java.lang.Runnable
            public void run() {
                PlayerActivity playerActivity;
                if (PlayerActivity.this.f25203v.getVisibility() == 0) {
                    PlayerActivity playerActivity2 = PlayerActivity.this;
                    if (playerActivity2.f25137h2) {
                        playerActivity2.m28719f1();
                    }
                }
                if (PlayerActivity.this.f24995F.getVisibility() == 8) {
                    PlayerActivity playerActivity3 = PlayerActivity.this;
                    if (playerActivity3.f25147j2 && !playerActivity3.f25191s2) {
                        playerActivity3.m28692W0();
                    } else if (PlayerActivity.this.f24995F.getVisibility() == 8) {
                        playerActivity = PlayerActivity.this;
                        if (playerActivity.f25147j2 && playerActivity.f25191s2) {
                            playerActivity.f25103a3.m28797c();
                        }
                    }
                } else if (PlayerActivity.this.f24995F.getVisibility() == 8) {
                    playerActivity = PlayerActivity.this;
                    if (playerActivity.f25147j2) {
                        playerActivity.f25103a3.m28797c();
                    }
                }
                PlayerActivity.this.m28683T0();
            }
        }

        C5730f() {
        }

        /* JADX INFO: renamed from: O */
        public static /* synthetic */ void m28825O(C5730f c5730f) {
            if (PlayerActivity.this.m28679R2()) {
                PlayerActivity.this.m28719f1();
            }
        }

        /* JADX INFO: renamed from: q */
        public static /* synthetic */ void m28826q(C5730f c5730f) {
            if (PlayerActivity.this.m28709b3()) {
                PlayerActivity.this.m28740n1();
            }
        }

        /* JADX INFO: renamed from: s */
        public static /* synthetic */ void m28827s(C5730f c5730f) {
            if (PlayerActivity.this.m28706a3()) {
                PlayerActivity.this.m28595m1();
            }
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: A */
        public /* synthetic */ void mo3558A(InterfaceC0811c.a aVar, int i8, long j8, long j9) {
            AbstractC0808b.m3751m(this, aVar, i8, j8, j9);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: B */
        public /* synthetic */ void mo3559B(InterfaceC0811c.a aVar, C7859Q c7859q) {
            AbstractC0808b.m3744i0(this, aVar, c7859q);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: C */
        public /* synthetic */ void mo3560C(InterfaceC0811c.a aVar, int i8) {
            AbstractC0808b.m3774z(this, aVar, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: D */
        public /* synthetic */ void mo3561D(InterfaceC0811c.a aVar, String str) {
            AbstractC0808b.m3733d(this, aVar, str);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: E */
        public /* synthetic */ void mo3562E(InterfaceC0811c.a aVar, Exception exc) {
            AbstractC0808b.m3750l0(this, aVar, exc);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: F */
        public /* synthetic */ void mo3563F(InterfaceC0811c.a aVar, int i8) {
            AbstractC0808b.m3703C(this, aVar, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: G */
        public /* synthetic */ void mo3564G(InterfaceC0811c.a aVar) {
            AbstractC0808b.m3771w(this, aVar);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: H */
        public /* synthetic */ void mo3565H(InterfaceC0811c.a aVar, int i8) {
            AbstractC0808b.m3732c0(this, aVar, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: I */
        public /* synthetic */ void mo3566I(InterfaceC0811c.a aVar, float f9) {
            AbstractC0808b.m3770v0(this, aVar, f9);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: J */
        public /* synthetic */ void mo3567J(InterfaceC0811c.a aVar, C7889x c7889x, C0628d c0628d) {
            AbstractC0808b.m3739g(this, aVar, c7889x, c0628d);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: K */
        public /* synthetic */ void mo3568K(InterfaceC0811c.a aVar, Exception exc) {
            AbstractC0808b.m3745j(this, aVar, exc);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: L */
        public /* synthetic */ void mo3569L(InterfaceC0811c.a aVar) {
            AbstractC0808b.m3702B(this, aVar);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: M */
        public /* synthetic */ void mo3570M(InterfaceC0811c.a aVar, C2102y c2102y, C2034B c2034b, int i8) {
            AbstractC0808b.m3712L(this, aVar, c2102y, c2034b, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: N */
        public /* synthetic */ void mo3571N(InterfaceC0811c.a aVar, int i8, int i9) {
            AbstractC0808b.m3740g0(this, aVar, i8, i9);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: P */
        public /* synthetic */ void mo3574P(InterfaceC0811c.a aVar, InterfaceC1037M.c cVar) {
            AbstractC0808b.m3747k(this, aVar, cVar);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: Q */
        public /* synthetic */ void mo3575Q(InterfaceC0811c.a aVar, C7889x c7889x, C0628d c0628d) {
            AbstractC0808b.m3764s0(this, aVar, c7889x, c0628d);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: R */
        public /* synthetic */ void mo3576R(InterfaceC0811c.a aVar, C0627c c0627c) {
            AbstractC0808b.m3737f(this, aVar, c0627c);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: S */
        public /* synthetic */ void mo3577S(InterfaceC0811c.a aVar) {
            AbstractC0808b.m3773y(this, aVar);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: T */
        public /* synthetic */ void mo3578T(InterfaceC0811c.a aVar, AbstractC7850H abstractC7850H) {
            AbstractC0808b.m3722V(this, aVar, abstractC7850H);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: U */
        public /* synthetic */ void mo3579U(InterfaceC0811c.a aVar, int i8) {
            AbstractC0808b.m3719S(this, aVar, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: V */
        public /* synthetic */ void mo3580V(InterfaceC0811c.a aVar, long j8) {
            AbstractC0808b.m3741h(this, aVar, j8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: W */
        public /* synthetic */ void mo3581W(InterfaceC0811c.a aVar, boolean z8) {
            AbstractC0808b.m3736e0(this, aVar, z8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: X */
        public /* synthetic */ void mo3582X(InterfaceC0811c.a aVar, int i8) {
            AbstractC0808b.m3743i(this, aVar, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: Y */
        public /* synthetic */ void mo3583Y(InterfaceC0811c.a aVar, C7860S c7860s) {
            AbstractC0808b.m3746j0(this, aVar, c7860s);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: Z */
        public /* synthetic */ void mo3584Z(InterfaceC0811c.a aVar, long j8, int i8) {
            AbstractC0808b.m3762r0(this, aVar, j8, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo3585a(InterfaceC0811c.a aVar, boolean z8) {
            AbstractC0808b.m3713M(this, aVar, z8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: a0 */
        public /* synthetic */ void mo3586a0(InterfaceC0811c.a aVar, int i8) {
            AbstractC0808b.m3742h0(this, aVar, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void mo3587b(InterfaceC0811c.a aVar, C2102y c2102y, C2034B c2034b) {
            AbstractC0808b.m3708H(this, aVar, c2102y, c2034b);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: c */
        public /* synthetic */ void mo3589c(InterfaceC0811c.a aVar, C7883r c7883r) {
            AbstractC0808b.m3761r(this, aVar, c7883r);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: c0 */
        public void mo3590c0(InterfaceC0811c.a aVar, AbstractC7850H abstractC7850H) {
            PlayerActivity.this.m28554P0();
            AbstractC1642e.m7753b(abstractC7850H);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: d */
        public /* synthetic */ void mo3591d(InterfaceC0811c.a aVar, C7843A c7843a, int i8) {
            AbstractC0808b.m3714N(this, aVar, c7843a, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: d0 */
        public /* synthetic */ void mo3592d0(InterfaceC0811c.a aVar, InterfaceC7852J.b bVar) {
            AbstractC0808b.m3753n(this, aVar, bVar);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: e */
        public /* synthetic */ void mo3593e(InterfaceC0811c.a aVar, String str, long j8) {
            AbstractC0808b.m3752m0(this, aVar, str, j8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: e0 */
        public /* synthetic */ void mo3594e0(InterfaceC0811c.a aVar, C7864W c7864w) {
            AbstractC0808b.m3768u0(this, aVar, c7864w);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: f */
        public /* synthetic */ void mo3595f(InterfaceC0811c.a aVar, String str) {
            AbstractC0808b.m3756o0(this, aVar, str);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: f0 */
        public /* synthetic */ void mo3596f0(InterfaceC0811c.a aVar, int i8, int i9, int i10, float f9) {
            AbstractC0808b.m3766t0(this, aVar, i8, i9, i10, f9);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: g */
        public /* synthetic */ void mo3597g(InterfaceC0811c.a aVar) {
            AbstractC0808b.m3772x(this, aVar);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: g0 */
        public /* synthetic */ void mo3598g0(InterfaceC0811c.a aVar, int i8, boolean z8) {
            AbstractC0808b.m3763s(this, aVar, i8, z8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: h */
        public /* synthetic */ void mo3599h(InterfaceC0811c.a aVar, C7851I c7851i) {
            AbstractC0808b.m3718R(this, aVar, c7851i);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: h0 */
        public /* synthetic */ void mo3600h0(InterfaceC0811c.a aVar, C2102y c2102y, C2034B c2034b) {
            AbstractC0808b.m3711K(this, aVar, c2102y, c2034b);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: i */
        public /* synthetic */ void mo3601i(InterfaceC0811c.a aVar, int i8) {
            AbstractC0808b.m3725Y(this, aVar, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: i0 */
        public /* synthetic */ void mo3602i0(InterfaceC0811c.a aVar, boolean z8) {
            AbstractC0808b.m3707G(this, aVar, z8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: j */
        public /* synthetic */ void mo3603j(InterfaceC0811c.a aVar, InterfaceC1037M.c cVar) {
            AbstractC0808b.m3749l(this, aVar, cVar);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: j0 */
        public void mo3604j0(InterfaceC0811c.a aVar, C2034B c2034b) {
            PlayerActivity.this.m28722g1(c2034b);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: k */
        public void mo3605k(InterfaceC0811c.a aVar, C7847E c7847e) {
            if (c7847e.m36748j() == 6) {
                try {
                    Matcher matcher = Pattern.compile("(?<=\"stream_offset\":)\\d+").matcher(c7847e.m36743e(5).toString());
                    if (matcher.find()) {
                        String strGroup = matcher.group();
                        PlayerActivity.this.f25179q0 = Integer.parseInt(strGroup);
                    }
                } catch (NumberFormatException e9) {
                    AbstractC1642e.m7753b(e9);
                    e9.printStackTrace();
                }
            }
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: k0 */
        public /* synthetic */ void mo3606k0(InterfaceC0811c.a aVar, C0627c c0627c) {
            AbstractC0808b.m3760q0(this, aVar, c0627c);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: l */
        public /* synthetic */ void mo3607l(InterfaceC0811c.a aVar, boolean z8, int i8) {
            AbstractC0808b.m3717Q(this, aVar, z8, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: l0 */
        public /* synthetic */ void mo3608l0(InterfaceC0811c.a aVar, C7845C c7845c) {
            AbstractC0808b.m3715O(this, aVar, c7845c);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: m */
        public /* synthetic */ void mo3609m(InterfaceC7852J interfaceC7852J, InterfaceC0811c.b bVar) {
            AbstractC0808b.m3705E(this, interfaceC7852J, bVar);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: m0 */
        public /* synthetic */ void mo3610m0(InterfaceC0811c.a aVar, int i8, int i9, boolean z8) {
            AbstractC0808b.m3730b0(this, aVar, i8, i9, z8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: n */
        public /* synthetic */ void mo3611n(InterfaceC0811c.a aVar, int i8, long j8) {
            AbstractC0808b.m3704D(this, aVar, i8, j8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: n0 */
        public void mo3612n0(InterfaceC0811c.a aVar, boolean z8, int i8) {
            String strM1490K;
            PlayerActivity.this.m28725h1(i8);
            if (i8 == 4) {
                PlayerActivity playerActivity = PlayerActivity.this;
                if (playerActivity.f25132g2) {
                    playerActivity.f25115d0.setCustomErrorMessage(playerActivity.getString(AbstractC5844p.f26030I));
                }
            }
            if (3 == i8) {
                PlayerActivity playerActivity2 = PlayerActivity.this;
                if (!playerActivity2.f25132g2) {
                    playerActivity2.f25132g2 = true;
                    playerActivity2.m28737l1();
                    PlayerActivity.this.f25202u3.m7406D(true);
                    PlayerActivity playerActivity3 = PlayerActivity.this;
                    playerActivity3.f25202u3.m7407E(playerActivity3.m28762x2().m1575k().m1563z());
                    PlayerActivity playerActivity4 = PlayerActivity.this;
                    playerActivity4.f25202u3.m7409o(playerActivity4.m28762x2().m1575k(), 0, false);
                    new Handler().postDelayed(new a(), 3000L);
                }
            }
            if (3 == i8 && PlayerActivity.this.f25152k2) {
                String string = PlayerActivity.this.getString(AbstractC5844p.f26158s1) + " ";
                if (PlayerActivity.this.m28762x2().m1575k().m1490K() != null && PlayerActivity.this.m28762x2().m1575k().m1490K().length() > 0) {
                    try {
                        String strM7730a = AbstractC1641d.m7730a(PlayerActivity.this.m28762x2().m1575k().m1490K());
                        StringBuilder sb = new StringBuilder();
                        sb.append(string);
                        if (strM7730a.length() > 0) {
                            strM1490K = strM7730a + " (" + PlayerActivity.this.m28762x2().m1575k().m1490K() + ")";
                        } else {
                            strM1490K = PlayerActivity.this.m28762x2().m1575k().m1490K();
                        }
                        sb.append(strM1490K);
                        string = sb.toString();
                    } catch (Exception e9) {
                        e9.printStackTrace();
                        AbstractC1642e.m7753b(e9);
                    }
                }
                PlayerActivity.this.f25051Q0.setText(string);
            }
            if (3 == i8) {
                PlayerActivity playerActivity5 = PlayerActivity.this;
                if (playerActivity5.f25132g2) {
                    playerActivity5.m28762x2().m1566b();
                    PlayerActivity.this.m28698Y0();
                    PlayerView playerView = PlayerActivity.this.f25115d0;
                    if (playerView != null) {
                        playerView.setCustomErrorMessage(null);
                        C1581p.m7411a(PlayerActivity.this.f25115d0);
                    }
                    PlayerActivity playerActivity6 = PlayerActivity.this;
                    if (playerActivity6.f25150k0 != null && playerActivity6.m28694W2()) {
                        PlayerActivity.this.f25150k0.setCustomErrorMessage(null);
                        C1581p.m7411a(PlayerActivity.this.f25150k0);
                    }
                    if (PlayerActivity.this.f24985D.getVisibility() == 0) {
                        PlayerActivity playerActivity7 = PlayerActivity.this;
                        playerActivity7.m28652I2(playerActivity7.f24985D);
                    }
                    if (PlayerActivity.this.m28694W2() && PlayerActivity.this.m28691V2()) {
                        PlayerActivity playerActivity8 = PlayerActivity.this;
                        playerActivity8.m28652I2(playerActivity8.f24990E);
                    }
                    if (PlayerActivity.this.m28679R2()) {
                        PlayerActivity playerActivity9 = PlayerActivity.this;
                        if (!playerActivity9.f25136h1) {
                            playerActivity9.f25121e1 = new Handler();
                            PlayerActivity.this.f25121e1.postDelayed(new Runnable() { // from class: com.s0und.s0undtv.activities.a
                                @Override // java.lang.Runnable
                                public final void run() {
                                    PlayerActivity.C5730f.m28825O(this.f25354n);
                                }
                            }, 3000L);
                        }
                    }
                    if (PlayerActivity.this.m28709b3()) {
                        PlayerActivity.this.f25158l3 = new Handler();
                        PlayerActivity.this.f25158l3.postDelayed(new Runnable() { // from class: com.s0und.s0undtv.activities.b
                            @Override // java.lang.Runnable
                            public final void run() {
                                PlayerActivity.C5730f.m28826q(this.f25355n);
                            }
                        }, 3000L);
                    }
                    if (PlayerActivity.this.m28706a3()) {
                        PlayerActivity.this.f25162m3 = new Handler();
                        PlayerActivity.this.f25162m3.postDelayed(new Runnable() { // from class: com.s0und.s0undtv.activities.c
                            @Override // java.lang.Runnable
                            public final void run() {
                                PlayerActivity.C5730f.m28827s(this.f25356n);
                            }
                        }, 3000L);
                    }
                }
            }
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: o */
        public /* synthetic */ void mo3613o(InterfaceC0811c.a aVar, String str, long j8, long j9) {
            AbstractC0808b.m3731c(this, aVar, str, j8, j9);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: o0 */
        public /* synthetic */ void mo3614o0(InterfaceC0811c.a aVar, String str, long j8) {
            AbstractC0808b.m3729b(this, aVar, str, j8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: p */
        public /* synthetic */ void mo3615p(InterfaceC0811c.a aVar, C2102y c2102y, C2034B c2034b) {
            AbstractC0808b.m3709I(this, aVar, c2102y, c2034b);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: p0 */
        public /* synthetic */ void mo3616p0(InterfaceC0811c.a aVar, boolean z8) {
            AbstractC0808b.m3706F(this, aVar, z8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: q0 */
        public /* synthetic */ void mo3618q0(InterfaceC0811c.a aVar, List list) {
            AbstractC0808b.m3759q(this, aVar, list);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: r */
        public /* synthetic */ void mo3619r(InterfaceC0811c.a aVar, C0627c c0627c) {
            AbstractC0808b.m3758p0(this, aVar, c0627c);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: r0 */
        public /* synthetic */ void mo3620r0(InterfaceC0811c.a aVar, C1199Q c1199q) {
            AbstractC0808b.m3769v(this, aVar, c1199q);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: s0 */
        public /* synthetic */ void mo3622s0(InterfaceC0811c.a aVar, InterfaceC7852J.e eVar, InterfaceC7852J.e eVar2, int i8) {
            AbstractC0808b.m3726Z(this, aVar, eVar, eVar2, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: t */
        public /* synthetic */ void mo3623t(InterfaceC0811c.a aVar, String str, long j8, long j9) {
            AbstractC0808b.m3754n0(this, aVar, str, j8, j9);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: t0 */
        public /* synthetic */ void mo3624t0(InterfaceC0811c.a aVar, boolean z8) {
            AbstractC0808b.m3738f0(this, aVar, z8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: u */
        public /* synthetic */ void mo3625u(InterfaceC0811c.a aVar, C2102y c2102y, C2034B c2034b, IOException iOException, boolean z8) {
            AbstractC0808b.m3710J(this, aVar, c2102y, c2034b, iOException, z8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: u0 */
        public /* synthetic */ void mo3626u0(InterfaceC0811c.a aVar) {
            AbstractC0808b.m3767u(this, aVar);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: v */
        public /* synthetic */ void mo3627v(InterfaceC0811c.a aVar, int i8) {
            AbstractC0808b.m3720T(this, aVar, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: v0 */
        public /* synthetic */ void mo3628v0(InterfaceC0811c.a aVar, int i8, long j8, long j9) {
            AbstractC0808b.m3755o(this, aVar, i8, j8, j9);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: w */
        public void mo3629w(InterfaceC0811c.a aVar, Object obj, long j8) {
            PlayerActivity.this.m28650H3();
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: w0 */
        public /* synthetic */ void mo3630w0(InterfaceC0811c.a aVar, C0005c c0005c) {
            AbstractC0808b.m3757p(this, aVar, c0005c);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: x */
        public /* synthetic */ void mo3631x(InterfaceC0811c.a aVar, Exception exc) {
            AbstractC0808b.m3701A(this, aVar, exc);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: x0 */
        public /* synthetic */ void mo3632x0(InterfaceC0811c.a aVar, C0627c c0627c) {
            AbstractC0808b.m3735e(this, aVar, c0627c);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: y */
        public /* synthetic */ void mo3633y(InterfaceC0811c.a aVar) {
            AbstractC0808b.m3734d0(this, aVar);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: y0 */
        public /* synthetic */ void mo3634y0(InterfaceC0811c.a aVar, Exception exc) {
            AbstractC0808b.m3727a(this, aVar, exc);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: z */
        public /* synthetic */ void mo3635z(InterfaceC0811c.a aVar, C2034B c2034b) {
            AbstractC0808b.m3748k0(this, aVar, c2034b);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: z0 */
        public /* synthetic */ void mo3636z0(InterfaceC0811c.a aVar) {
            AbstractC0808b.m3723W(this, aVar);
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.PlayerActivity$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5732h implements C7790b.b {
        C5732h() {
        }

        @Override // p460x6.C7790b.b
        /* JADX INFO: renamed from: a */
        public void mo28828a(C7799k c7799k) {
            PlayerActivity.this.m28641E2(c7799k);
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.PlayerActivity$m */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5737m extends HashMap {
        C5737m() {
            put("Referer", "https://player.twitch.tv");
            put("Origin", "https://player.twitch.tv");
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.PlayerActivity$p */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5740p extends HashMap {
        C5740p() {
            put("Referer", "https://player.twitch.tv");
            put("Origin", "https://player.twitch.tv");
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.PlayerActivity$t */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class RunnableC5744t implements Runnable {
        RunnableC5744t() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PlayerActivity.this.f25075V.requestFocusFromTouch();
            ((InputMethodManager) PlayerActivity.this.getApplicationContext().getSystemService("input_method")).showSoftInput(PlayerActivity.this.f25075V, 0);
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.PlayerActivity$x */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class C5748x {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f25300a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f25301b;

        /* JADX INFO: renamed from: c */
        static final /* synthetic */ int[] f25302c;

        /* JADX INFO: renamed from: d */
        static final /* synthetic */ int[] f25303d;

        /* JADX INFO: renamed from: e */
        static final /* synthetic */ int[] f25304e;

        /* JADX INFO: renamed from: f */
        static final /* synthetic */ int[] f25305f;

        /* JADX INFO: renamed from: g */
        static final /* synthetic */ int[] f25306g;

        static {
            int[] iArr = new int[AbstractC1641d.i.values().length];
            f25306g = iArr;
            try {
                iArr[AbstractC1641d.i.SIZE1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25306g[AbstractC1641d.i.SIZE2.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25306g[AbstractC1641d.i.SIZE3.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f25306g[AbstractC1641d.i.SIZE4.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f25306g[AbstractC1641d.i.SIZE5.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[AbstractC1641d.r.values().length];
            f25305f = iArr2;
            try {
                iArr2[AbstractC1641d.r.FIT_TO_SCREEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f25305f[AbstractC1641d.r.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[AbstractC1641d.s.values().length];
            f25304e = iArr3;
            try {
                iArr3[AbstractC1641d.s.RIGHT_BOTTOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f25304e[AbstractC1641d.s.RIGHT_MIDDLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f25304e[AbstractC1641d.s.RIGHT_TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f25304e[AbstractC1641d.s.TOP_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f25304e[AbstractC1641d.s.BOTTOM_CENTER.ordinal()] = 5;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f25304e[AbstractC1641d.s.LEFT_BOTTOM.ordinal()] = 6;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f25304e[AbstractC1641d.s.LEFT_MIDDLE.ordinal()] = 7;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f25304e[AbstractC1641d.s.LEFT_TOP.ordinal()] = 8;
            } catch (NoSuchFieldError unused15) {
            }
            int[] iArr4 = new int[C1757c.a.values().length];
            f25303d = iArr4;
            try {
                iArr4[C1757c.a.FAVORITE_CHANGED.ordinal()] = 1;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f25303d[C1757c.a.FOLLOW_GAME_CHANGED.ordinal()] = 2;
            } catch (NoSuchFieldError unused17) {
            }
            int[] iArr5 = new int[AbstractC1641d.l.values().length];
            f25302c = iArr5;
            try {
                iArr5[AbstractC1641d.l.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f25302c[AbstractC1641d.l.SHOW_HIDE_CHAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f25302c[AbstractC1641d.l.MODIFY_CHAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f25302c[AbstractC1641d.l.MODIFY_MULTIVIEW.ordinal()] = 4;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f25302c[AbstractC1641d.l.VIDEO_SIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f25302c[AbstractC1641d.l.FAST_FORWARD.ordinal()] = 6;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f25302c[AbstractC1641d.l.PLAYER_INFO.ordinal()] = 7;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f25302c[AbstractC1641d.l.SEND_MESSAGE.ordinal()] = 8;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f25302c[AbstractC1641d.l.VIDEO_QUALITY.ordinal()] = 9;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f25302c[AbstractC1641d.l.EXTERNAL_PLAYER.ordinal()] = 10;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f25302c[AbstractC1641d.l.SAVE_POSITION_FOR_VOD.ordinal()] = 11;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f25302c[AbstractC1641d.l.PAUSE_CHAT.ordinal()] = 12;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f25302c[AbstractC1641d.l.CHANGE_CHAT_BACKGROUND.ordinal()] = 13;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                f25302c[AbstractC1641d.l.SWAP_CHAT.ordinal()] = 14;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f25302c[AbstractC1641d.l.PLAY_PAUSE.ordinal()] = 15;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                f25302c[AbstractC1641d.l.VOLUME_CONTROL.ordinal()] = 16;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                f25302c[AbstractC1641d.l.SEARCH.ordinal()] = 17;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                f25302c[AbstractC1641d.l.STREAM_NAVIGATION_PREV.ordinal()] = 18;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                f25302c[AbstractC1641d.l.STREAM_NAVIGATION_PREV_MV.ordinal()] = 19;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                f25302c[AbstractC1641d.l.STREAM_NAVIGATION_NEXT.ordinal()] = 20;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                f25302c[AbstractC1641d.l.STREAM_NAVIGATION_NEXT_MV.ordinal()] = 21;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                f25302c[AbstractC1641d.l.SWAP_MULTIVIEW.ordinal()] = 22;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                f25302c[AbstractC1641d.l.SWAP_MV_AUDIO.ordinal()] = 23;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                f25302c[AbstractC1641d.l.CHAT_BACKGROUND_OPACITY.ordinal()] = 24;
            } catch (NoSuchFieldError unused41) {
            }
            int[] iArr6 = new int[AbstractC1641d.m.values().length];
            f25301b = iArr6;
            try {
                iArr6[AbstractC1641d.m.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                f25301b[AbstractC1641d.m.MULTIWATCH_NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                f25301b[AbstractC1641d.m.MULTIWATCH_BOTTOMBAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused44) {
            }
            int[] iArr7 = new int[AbstractC1641d.q.values().length];
            f25300a = iArr7;
            try {
                iArr7[AbstractC1641d.q.AUTO_1080P.ordinal()] = 1;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                f25300a[AbstractC1641d.q.AUTO_720P.ordinal()] = 2;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                f25300a[AbstractC1641d.q.AUTO_480P.ordinal()] = 3;
            } catch (NoSuchFieldError unused47) {
            }
        }
    }

    /* JADX INFO: renamed from: A2 */
    private void m28519A2(Bundle bundle) {
        if (bundle != null) {
            int i8 = bundle.getInt("key_previous_channel_id", 0);
            AbstractC1641d.n nVar = AbstractC1641d.n.values()[bundle.getInt("key_previous_stream_category", AbstractC1641d.n.GAME.ordinal())];
            if (i8 > 0) {
                m28524B3(i8, null, nVar);
                return;
            }
            return;
        }
        if (getIntent() == null) {
            return;
        }
        Uri data = getIntent().getData();
        C0358h c0358h = (C0358h) getIntent().getSerializableExtra(getResources().getString(AbstractC5844p.f26054Q));
        m28762x2().m1584t(c0358h);
        String stringExtra = getIntent().getStringExtra(getResources().getString(AbstractC5844p.f26123j2));
        if (c0358h == null && stringExtra != null) {
            AbstractC1638b.m7719a(this.f25188s, "open_from_intent");
            m28524B3(-1, stringExtra, AbstractC1641d.n.GAME);
            return;
        }
        if (data == null || data.getScheme() == null) {
            return;
        }
        if (!data.getScheme().equals("s0undtv")) {
            if (data.getScheme().equals("channel")) {
                AbstractC1638b.m7719a(this.f25188s, "open_from_channels");
                m28527C2(getIntent().getData());
                return;
            }
            return;
        }
        String host = data.getHost();
        if (host == null) {
            return;
        }
        List<String> pathSegments = data.getPathSegments();
        if (pathSegments.size() == 0 || pathSegments.size() > 2) {
            return;
        }
        if (host.equals("stream")) {
            m28524B3(-1, pathSegments.get(0), AbstractC1641d.n.GAME);
        } else if (host.equals("vod")) {
            mo28637C3(pathSegments.get(0));
        }
        AbstractC1638b.m7719a(this.f25188s, "open_from_deeplink");
    }

    /* JADX INFO: renamed from: A3 */
    private void m28520A3(boolean z8) {
        int i8;
        float f9;
        float f10;
        float f11 = 16.0f;
        if (z8) {
            f9 = 167.5f;
            f10 = 32.0f;
            i8 = 31;
        } else {
            i8 = 15;
            f11 = 12.0f;
            f9 = 120.0f;
            f10 = 16.0f;
        }
        CardView cardView = this.f25105b0;
        if (cardView != null) {
            ((TextView) cardView.findViewById(AbstractC5842n.f25855a2)).setTextSize(f11);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f25105b0.getLayoutParams();
            layoutParams.width = AbstractC1639b0.m7722c(f9, this.f25139h4);
            layoutParams.height = AbstractC1639b0.m7722c(f10, this.f25139h4);
            this.f25105b0.setLayoutParams(layoutParams);
            ImageView imageView = (ImageView) this.f25105b0.findViewById(AbstractC5842n.f25836U1);
            ConstraintLayout.C3444b c3444b = (ConstraintLayout.C3444b) imageView.getLayoutParams();
            int iM7724e = AbstractC1639b0.m7724e(i8, this.f25139h4);
            ((ViewGroup.MarginLayoutParams) c3444b).height = iM7724e;
            ((ViewGroup.MarginLayoutParams) c3444b).width = iM7724e;
            imageView.setLayoutParams(c3444b);
        }
        CardView cardView2 = this.f25100a0;
        if (cardView2 != null) {
            ((TextView) cardView2.findViewById(AbstractC5842n.f25855a2)).setTextSize(f11);
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f25100a0.getLayoutParams();
            layoutParams2.width = AbstractC1639b0.m7722c(f9, this.f25139h4);
            layoutParams2.height = AbstractC1639b0.m7722c(f10, this.f25139h4);
            this.f25100a0.setLayoutParams(layoutParams2);
            ImageView imageView2 = (ImageView) this.f25100a0.findViewById(AbstractC5842n.f25836U1);
            ConstraintLayout.C3444b c3444b2 = (ConstraintLayout.C3444b) imageView2.getLayoutParams();
            int iM7724e2 = AbstractC1639b0.m7724e(i8, this.f25139h4);
            ((ViewGroup.MarginLayoutParams) c3444b2).height = iM7724e2;
            ((ViewGroup.MarginLayoutParams) c3444b2).width = iM7724e2;
            imageView2.setLayoutParams(c3444b2);
        }
    }

    /* JADX INFO: renamed from: B0 */
    public static /* synthetic */ void m28522B0(PlayerActivity playerActivity, boolean z8, Exception exc, C5675j c5675j) {
        playerActivity.getClass();
        try {
            C5654f c5654fM28318C = c5675j.m28318C("data");
            if (c5654fM28318C != null) {
                if (c5654fM28318C.size() > 0) {
                    playerActivity.f25075V.setEnabled(true);
                    playerActivity.f25075V.setText("");
                    playerActivity.m28743o3(z8);
                } else {
                    playerActivity.f25075V.setEnabled(false);
                    playerActivity.f25075V.setText(AbstractC5844p.f26108g);
                    playerActivity.m28743o3(z8);
                }
            }
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: B2 */
    private String m28523B2(C0358h c0358h, String str) {
        int i8 = 0;
        if (c0358h.m1541o() != null) {
            ArrayList arrayListM1502Q = c0358h.m1502Q();
            int size = arrayListM1502Q.size();
            while (i8 < size) {
                Object obj = arrayListM1502Q.get(i8);
                i8++;
                C0362l c0362l = (C0362l) obj;
                if (c0362l.m1612a().equals(c0358h.m1541o())) {
                    str = c0362l.m1613b();
                }
            }
            return str;
        }
        if (this.f25176p2 != AbstractC1641d.q.SOURCE) {
            return ((C0362l) c0358h.m1502Q().get(0)).m1613b();
        }
        if (c0358h.m1502Q().size() < 2) {
            return ((C0362l) c0358h.m1502Q().get(0)).m1613b();
        }
        String strM1612a = ((C0362l) c0358h.m1502Q().get(0)).m1612a();
        if (strM1612a.equals("Auto")) {
            String strM1613b = ((C0362l) c0358h.m1502Q().get(1)).m1613b();
            this.f25032M1 = ((C0362l) c0358h.m1502Q().get(1)).m1612a();
            return strM1613b;
        }
        if (!strM1612a.equals("chunked")) {
            return str;
        }
        String strM1613b2 = ((C0362l) c0358h.m1502Q().get(0)).m1613b();
        this.f25032M1 = ((C0362l) c0358h.m1502Q().get(0)).m1612a();
        return strM1613b2;
    }

    /* JADX INFO: renamed from: B3 */
    private void m28524B3(int i8, String str, AbstractC1641d.n nVar) {
        String str2;
        if (i8 == -1 || str != null) {
            str2 = "";
        } else {
            try {
                str2 = "user_id=" + i8;
            } catch (Exception e9) {
                e9.printStackTrace();
                AbstractC1642e.m7753b(e9);
                return;
            }
        }
        if (i8 == -1 && str != null) {
            str2 = "user_login=" + str;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C5675j c5675jM1156x = AbstractC0270a.m1156x(this.f25188s, str2);
        StringBuilder sb = new StringBuilder();
        sb.append("stream info for ");
        sb.append(str2);
        sb.append(" from Helix in ");
        sb.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
        sb.append("ms");
        sb.append(c5675jM1156x == null ? ", failed" : "");
        Log.d("StreamStart", sb.toString());
        if (c5675jM1156x != null) {
            C5654f c5654fM28182l = c5675jM1156x.m28317B("data").m28186v() ? null : c5675jM1156x.m28317B("data").m28182l();
            if (c5654fM28182l == null || c5654fM28182l.size() != 1) {
                new C0416b(getApplicationContext(), getString(AbstractC5844p.f26068U1), new C0429o(20.0f, 5, 4000L), 1);
                finish();
                return;
            }
            C0358h c0358hM1167i = AbstractC0271b.m1167i(c5654fM28182l.m28181z(0).m28183m(), nVar);
            ArrayList arrayList = new ArrayList();
            arrayList.add(c0358hM1167i);
            AbstractC7435b.f32308a.m35043b(this.f25188s, arrayList);
            m28762x2().m1584t(c0358hM1167i);
            m28640E1();
        }
    }

    /* JADX INFO: renamed from: C */
    public static /* synthetic */ void m28525C(final PlayerActivity playerActivity, String str) {
        C0359i c0359iM28767z2 = playerActivity.m28767z2((C7790b) playerActivity.f24995F.getAdapter());
        if (c0359iM28767z2 != null && c0359iM28767z2.m1569e() != null && str.length() > 0) {
            c0359iM28767z2.m1569e().mo36175A(str);
        }
        AbstractC1541a.m7236b(new AbstractC1541a.d() { // from class: v6.u0
            @Override // p102L2.AbstractC1541a.d
            /* JADX INFO: renamed from: a */
            public final void mo95a() {
                this.f32813a.f25075V.setText("");
            }
        });
    }

    /* JADX INFO: renamed from: C2 */
    private void m28527C2(Uri uri) {
        AbstractC1641d.n nVar;
        try {
            this.f25192s3 = true;
            List<String> pathSegments = uri.getPathSegments();
            int i8 = 0;
            if (pathSegments.size() == 3 && TextUtils.equals(pathSegments.get(0), "startstream")) {
                i8 = Integer.parseInt(pathSegments.get(1));
                nVar = AbstractC1641d.n.values()[Integer.parseInt(pathSegments.get(2))];
            } else {
                nVar = null;
            }
            if (i8 > 0) {
                m28524B3(i8, null, nVar);
            }
        } catch (NumberFormatException e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: D */
    public static /* synthetic */ void m28528D(PlayerActivity playerActivity, C5616a c5616a, AbstractC6895l abstractC6895l) {
        playerActivity.getClass();
        if (!abstractC6895l.mo32770m() || playerActivity.f25104a4 == null) {
            return;
        }
        playerActivity.f25104a4.setText(c5616a.m27905l("remote_message"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D1 */
    public void m28530D1(String str) {
        if (str == null || str.length() <= 0 || !this.f25187r3) {
            return;
        }
        new C0416b(getApplicationContext(), str, new C0429o(20.0f, 5, 3000L), 1);
    }

    /* JADX INFO: renamed from: E */
    public static /* synthetic */ boolean m28531E(PlayerActivity playerActivity, View view) {
        playerActivity.m28693W1();
        return true;
    }

    /* JADX INFO: renamed from: F */
    public static /* synthetic */ void m28533F(PlayerActivity playerActivity, C0358h c0358h) {
        playerActivity.getClass();
        if (c0358h == null) {
            return;
        }
        if (c0358h.m1527h() == AbstractC1641d.b.STREAM) {
            if (playerActivity.f25205v1) {
                return;
            }
            if (playerActivity.f25123e3) {
                playerActivity.m28648H1();
            }
            if (playerActivity.m28697X2()) {
                playerActivity.m28701Z0();
            }
            playerActivity.m28762x2().m1584t(c0358h);
            playerActivity.f25202u3.m7406D(true);
            playerActivity.f25202u3.m7407E(c0358h.m1563z());
            playerActivity.f25202u3.m7409o(c0358h, 0, true);
            playerActivity.m28681S1(playerActivity.m28762x2());
            playerActivity.mo28656J3(playerActivity.m28762x2(), true);
            playerActivity.m28741n3();
        }
        if (c0358h.m1527h() == AbstractC1641d.b.GAME) {
            playerActivity.f25215x1.m6862w(1);
            playerActivity.f25215x1.m6865z(c0358h);
            playerActivity.f25215x1.m6840A(playerActivity.f25190s1.m6826p0());
            playerActivity.f25215x1.m6843b(true);
            playerActivity.m28670N3(c0358h);
            playerActivity.m28728i1((AbstractC1641d.n) playerActivity.f25215x1.f6127b.get(0), false, c0358h);
        }
        if (c0358h.m1527h() == AbstractC1641d.b.CHANNEL) {
            if (playerActivity.m28697X2()) {
                playerActivity.m28701Z0();
            }
            playerActivity.m28752t1(c0358h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F1 */
    public void m28535F1(View view, boolean z8) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
        int[] rules = layoutParams.getRules();
        Log.d("PlayerActivity", "RemoveAligments: ");
        for (int i8 = 0; i8 < rules.length; i8++) {
            if (z8) {
                if (rules[i8] == -1) {
                    layoutParams.removeRule(i8);
                }
            } else if (i8 == 9 && rules[i8] == -1) {
                layoutParams.removeRule(i8);
            }
        }
        view.setLayoutParams(layoutParams);
        view.requestLayout();
    }

    /* JADX INFO: renamed from: G */
    public static /* synthetic */ void m28536G(PlayerActivity playerActivity, C0358h c0358h, ArrayList arrayList, AbstractC1641d.n nVar, boolean z8, String str) {
        playerActivity.getClass();
        playerActivity.f25210w1.setText(c0358h.m1551t());
        playerActivity.m28639D3(arrayList, nVar, z8, str);
    }

    /* JADX INFO: renamed from: H */
    public static /* synthetic */ void m28538H(final PlayerActivity playerActivity, final C0358h c0358h, final int i8, final C0358h[] c0358hArr, final boolean z8) {
        playerActivity.getClass();
        AbstractC1541a.m7236b(new AbstractC1541a.d() { // from class: v6.F0
            @Override // p102L2.AbstractC1541a.d
            /* JADX INFO: renamed from: a */
            public final void mo95a() {
                PlayerActivity.m28585i0(this.f32659a, c0358h, c0358hArr, z8, i8);
            }
        });
    }

    /* JADX INFO: renamed from: I0 */
    private void m28541I0() {
        int[] iArrM7731b = this.f25053Q2;
        if (iArrM7731b.length <= 0) {
            iArrM7731b = AbstractC1641d.m7731b(this.f25048P2);
        }
        if (this.f25226z2.equals("Default")) {
            this.f24995F.setBackgroundColor(getApplicationContext().getResources().getColor(iArrM7731b[0]));
        } else {
            this.f24995F.setBackground(getResources().getDrawable(AbstractC5841m.f25751d));
        }
    }

    /* JADX INFO: renamed from: J */
    public static /* synthetic */ void m28542J(PlayerActivity playerActivity, View view) {
        playerActivity.m28719f1();
        playerActivity.m28702Z1();
    }

    /* JADX INFO: renamed from: J0 */
    private void m28543J0(int i8) {
        ((RelativeLayout.LayoutParams) this.f25193t.getLayoutParams()).bottomMargin = AbstractC1639b0.m7723d(i8, getApplicationContext());
    }

    /* JADX INFO: renamed from: K */
    public static /* synthetic */ boolean m28544K(PlayerActivity playerActivity, View view) {
        playerActivity.m28755u1();
        return true;
    }

    /* JADX INFO: renamed from: L */
    public static /* synthetic */ void m28545L(final PlayerActivity playerActivity, final AbstractC1641d.n nVar, final C0358h c0358h, final boolean z8, Exception exc, final C5675j c5675j) {
        playerActivity.getClass();
        if (exc != null) {
            try {
                exc.printStackTrace();
            } catch (Exception e9) {
                AbstractC1642e.m7753b(e9);
                e9.printStackTrace();
                return;
            }
        }
        if (c5675j != null) {
            final C5654f c5654fM28318C = c5675j.m28318C("data");
            if (c5654fM28318C != null) {
                AbstractC1541a.m7235a(new AbstractC1541a.c() { // from class: v6.r0
                    @Override // p102L2.AbstractC1541a.c
                    /* JADX INFO: renamed from: a */
                    public final void mo96a() {
                        PlayerActivity.m28618u0(this.f32798a, c5675j, nVar, c5654fM28318C, c0358h, z8);
                    }
                });
                return;
            }
            playerActivity.m28634A1();
            if (playerActivity.f25215x1.m6849h() == 1) {
                playerActivity.m28728i1(playerActivity.f25215x1.m6845d(), true, null);
            } else {
                playerActivity.m28728i1(playerActivity.f25215x1.m6846e(), false, null);
            }
        }
    }

    /* JADX INFO: renamed from: L3 */
    private void m28546L3(CardView cardView, C0358h c0358h) {
        if (cardView == null || c0358h == null) {
            return;
        }
        cardView.setVisibility(0);
        try {
            ((TextView) cardView.findViewById(AbstractC5842n.f25845X1)).setText(c0358h.m1531j());
            ((TextView) cardView.findViewById(AbstractC5842n.f25848Y1)).setText(c0358h.m1488J());
            ((TextView) cardView.findViewById(AbstractC5842n.f25851Z1)).setText(String.format("%,d", Integer.valueOf(c0358h.m1505S())));
            ImageView imageView = (ImageView) cardView.findViewById(AbstractC5842n.f25842W1);
            if (c0358h.m1517c() != null) {
                ((C4450n) ((C4450n) ComponentCallbacks2C4420d.m23174z(this.f25188s).mo7843u(c0358h.m1517c()).mo7785a(C6471h.m31734t0()).mo7785a(C6471h.m31737w0(this.f25168o)).mo7794h(AbstractC2441l.f10265a)).mo7800k0(true)).m23322B0(imageView);
            }
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: M */
    public static /* synthetic */ void m28547M(PlayerActivity playerActivity, boolean z8, C0358h c0358h, C0359i c0359i, ArrayList arrayList, String str) {
        playerActivity.getClass();
        if (z8) {
            C8010h.m37560h("qualities loaded: " + arrayList.size());
        }
        c0358h.m1481F0(str);
        c0358h.m1493L0(arrayList);
        playerActivity.mo28653I3(c0359i);
    }

    /* JADX INFO: renamed from: N0 */
    private void m28548N0() {
        m28520A3(false);
        m28605p2(this.f25085X);
        m28605p2(this.f25090Y);
    }

    /* JADX INFO: renamed from: O */
    public static /* synthetic */ void m28549O(PlayerActivity playerActivity, C0359i c0359i, C0359i.b bVar, Exception exc, C5675j c5675j) {
        playerActivity.getClass();
        if (exc != null) {
            exc.printStackTrace();
        }
        if (c5675j == null) {
            return;
        }
        C5654f c5654fM28318C = c5675j.m28318C("data");
        if (c5654fM28318C != null && c5654fM28318C.size() > 0) {
            c0359i.m1565a();
            new C0416b(playerActivity.getApplicationContext(), playerActivity.getString(AbstractC5844p.f26179y1), new C0429o(20.0f, 5, 1000L), 1);
            playerActivity.mo28656J3(c0359i, false);
            return;
        }
        if (bVar == C0359i.b.MAIN) {
            if (playerActivity.f24985D.getVisibility() == 0) {
                playerActivity.m28652I2(playerActivity.f24985D);
            }
        } else if (playerActivity.m28694W2() && playerActivity.m28691V2()) {
            playerActivity.m28652I2(playerActivity.f24990E);
        }
        C1581p.m7412b(c0359i.m1573i(), c0359i.m1575k());
        c0359i.m1566b();
    }

    /* JADX INFO: renamed from: O0 */
    private void m28550O0() {
        int iArgb = Color.argb(Math.round(Color.alpha(this.f25042O1) * 0.35f), Color.red(this.f25042O1), Color.green(this.f25042O1), Color.blue(this.f25042O1));
        this.f25193t.setBackgroundColor(iArgb);
        this.f25198u.setBackgroundColor(iArgb);
    }

    /* JADX INFO: renamed from: O2 */
    private void m28551O2() {
        int color = getResources().getColor(AbstractC5840l.f25728y);
        this.f25090Y.setBackgroundColor(color);
        this.f25085X.setBackgroundColor(color);
    }

    /* JADX INFO: renamed from: O3 */
    private void m28552O3() {
        try {
            final C5616a c5616aM27896i = C5616a.m27896i();
            c5616aM27896i.m27903h().mo32760c(new InterfaceC6889f() { // from class: v6.g0
                @Override // p386p4.InterfaceC6889f
                /* JADX INFO: renamed from: a */
                public final void mo98a(AbstractC6895l abstractC6895l) {
                    PlayerActivity.m28528D(this.f32751a, c5616aM27896i, abstractC6895l);
                }
            });
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P0 */
    public void m28554P0() {
        if (this.f25146j1) {
            if (m28762x2().m1567c() == 0) {
                m28556Q0(C0359i.b.MAIN);
                return;
            }
            if (m28762x2().m1567c() >= 5 || m28762x2().m1567c() <= 0) {
                this.f25115d0.setCustomErrorMessage(getString(AbstractC5844p.f26030I));
                m28762x2().m1566b();
            } else {
                Handler handler = new Handler();
                this.f25126f1 = handler;
                handler.postDelayed(new Runnable() { // from class: v6.H0
                    @Override // java.lang.Runnable
                    public final void run() {
                        PlayerActivity.m28616t0(this.f32667n);
                    }
                }, this.f25170o1);
            }
        }
    }

    /* JADX INFO: renamed from: Q */
    public static /* synthetic */ void m28555Q(PlayerActivity playerActivity, boolean z8, int i8) {
        playerActivity.f25127f2 = z8;
        playerActivity.f25030M.setImageResource(i8);
    }

    /* JADX INFO: renamed from: Q0 */
    private void m28556Q0(final C0359i.b bVar) {
        final C0359i c0359iM28762x2 = bVar == C0359i.b.MAIN ? m28762x2() : m28765y2();
        if (c0359iM28762x2 == null) {
            return;
        }
        if (this.f25151k1 == 1) {
            c0359iM28762x2.m1565a();
            new C0416b(getApplicationContext(), getString(AbstractC5844p.f26179y1), new C0429o(20.0f, 5, 1000L), 1);
            mo28656J3(c0359iM28762x2, false);
        }
        if (this.f25151k1 == 0) {
            AbstractC0270a.m1155w(this.f25188s, c0359iM28762x2.m1575k().m1561y(), new InterfaceC1613C() { // from class: v6.K0
                @Override // p115M6.InterfaceC1613C
                /* JADX INFO: renamed from: a */
                public final void mo87a(Exception exc, Object obj) {
                    PlayerActivity.m28549O(this.f32676a, c0359iM28762x2, bVar, exc, (C5675j) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: Q3 */
    private void m28557Q3(CardView cardView, C0358h c0358h, boolean z8) {
        if (!m28679R2() || this.f25203v.getAlpha() < 1.0f) {
            return;
        }
        if (cardView.getVisibility() == 8) {
            cardView.setVisibility(0);
        }
        cardView.setAlpha(1.0f);
        ((TextView) cardView.findViewById(AbstractC5842n.f25855a2)).setText(c0358h.m1531j());
        ImageView imageView = (ImageView) cardView.findViewById(AbstractC5842n.f25836U1);
        ImageView imageView2 = (ImageView) cardView.findViewById(AbstractC5842n.f25839V1);
        if (this.f25101a1 && !this.f25212w3 && !z8 && c0358h.m1523f() != null) {
            ((C4450n) ((C4450n) ((C4450n) ComponentCallbacks2C4420d.m23174z(this.f25188s).mo7843u(c0358h.m1523f()).mo7786a0(AbstractC5841m.f25732C)).mo7785a(C6471h.m31737w0(new C6626b(AbstractC1640c.f7059I))).mo7785a(C6471h.m31735u0(384, 259)).mo7794h(AbstractC2441l.f10268d)).mo7800k0(true)).m23322B0(imageView2);
        }
        if (c0358h.m1517c() != null) {
            ((C4450n) ((C4450n) ComponentCallbacks2C4420d.m23174z(this.f25188s).mo7843u(c0358h.m1517c()).mo7785a(C6471h.m31734t0()).mo7785a(C6471h.m31737w0(this.f25168o)).mo7794h(AbstractC2441l.f10265a)).mo7800k0(true)).m23322B0(imageView);
        }
    }

    /* JADX INFO: renamed from: R */
    public static /* synthetic */ void m28558R(PlayerActivity playerActivity, int i8) {
        playerActivity.m28745q1(i8);
        playerActivity.f25046P0.setText(playerActivity.getString(AbstractC5844p.f26146p1, String.valueOf(i8)));
    }

    /* JADX INFO: renamed from: S */
    public static /* synthetic */ void m28559S(PlayerActivity playerActivity, AbstractC1641d.n nVar, boolean z8, List list) {
        playerActivity.getClass();
        if (list.size() != 0) {
            ArrayList arrayList = new ArrayList(list);
            playerActivity.f25210w1.setText(playerActivity.getResources().getString(AbstractC5844p.f26129l0));
            playerActivity.m28639D3(arrayList, nVar, z8, "");
            return;
        }
        playerActivity.m28634A1();
        if (playerActivity.f25215x1.m6849h() == 1) {
            playerActivity.m28731j1(playerActivity.f25215x1.m6845d(), true);
        } else {
            playerActivity.m28731j1(playerActivity.f25215x1.m6846e(), false);
        }
    }

    /* JADX INFO: renamed from: S0 */
    private void m28560S0() {
        AbstractC1641d.c cVar = AbstractC1641d.c.values()[(this.f25048P2.ordinal() + 1) % AbstractC1641d.c.values().length];
        this.f25048P2 = cVar;
        this.f25053Q2 = AbstractC1641d.m7731b(cVar);
        ChatRecyclerView chatRecyclerView = this.f24995F;
        if (chatRecyclerView != null) {
            chatRecyclerView.setBackgroundColor(getApplicationContext().getResources().getColor(this.f25053Q2[0]));
        }
        C7790b.m36183Y(this.f25053Q2[1]);
        C7790b c7790b = (C7790b) this.f24995F.getAdapter();
        this.f24995F.setAdapter(null);
        this.f24995F.setAdapter(c7790b);
    }

    /* JADX INFO: renamed from: T */
    public static /* synthetic */ void m28561T(PlayerActivity playerActivity, C0362l c0362l) {
        playerActivity.getClass();
        playerActivity.f25032M1 = c0362l.m1612a();
        if (playerActivity.m28762x2() != null && playerActivity.m28762x2().m1575k() != null) {
            playerActivity.m28762x2().m1575k().m1532j0(c0362l.m1612a());
        }
        playerActivity.mo28717e2(c0362l.m1613b());
        playerActivity.m28702Z1();
    }

    /* JADX INFO: renamed from: V */
    public static /* synthetic */ void m28563V(final PlayerActivity playerActivity, C5675j c5675j, final AbstractC1641d.n nVar, C5654f c5654f, final boolean z8) {
        playerActivity.getClass();
        final String strM1162d = AbstractC0271b.m1162d(c5675j);
        final ArrayList arrayListM1160b = AbstractC0271b.m1160b(playerActivity.f25188s, nVar, c5654f);
        AbstractC1541a.m7236b(new AbstractC1541a.d() { // from class: v6.y0
            @Override // p102L2.AbstractC1541a.d
            /* JADX INFO: renamed from: a */
            public final void mo95a() {
                PlayerActivity.m28626x0(this.f32834a, arrayListM1160b, nVar, z8, strM1162d);
            }
        });
    }

    /* JADX INFO: renamed from: X */
    public static /* synthetic */ void m28565X(final PlayerActivity playerActivity, final AbstractC1641d.n nVar, C5654f c5654f, final boolean z8) {
        final ArrayList arrayListM1160b = AbstractC0271b.m1160b(playerActivity.f25188s, nVar, c5654f);
        Collections.sort(arrayListM1160b, new Comparator() { // from class: v6.C0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return PlayerActivity.m28580g((C0358h) obj, (C0358h) obj2);
            }
        });
        AbstractC1653p.m7853i(arrayListM1160b);
        AbstractC1541a.m7236b(new AbstractC1541a.d() { // from class: v6.D0
            @Override // p102L2.AbstractC1541a.d
            /* JADX INFO: renamed from: a */
            public final void mo95a() {
                PlayerActivity.m28620v(this.f32645a, arrayListM1160b, nVar, z8);
            }
        });
    }

    /* JADX INFO: renamed from: Y */
    public static /* synthetic */ void m28566Y(PlayerActivity playerActivity, AbstractC1641d.n nVar, boolean z8, ArrayList arrayList, String str) {
        playerActivity.getClass();
        if (arrayList.size() > 0) {
            playerActivity.f25210w1.setText(playerActivity.getString(AbstractC5844p.f26070V0));
            playerActivity.m28639D3(arrayList, nVar, z8, str);
        } else {
            playerActivity.m28634A1();
            if (playerActivity.f25215x1.m6849h() == 1) {
                playerActivity.m28728i1(playerActivity.f25215x1.m6845d(), true, null);
            } else {
                playerActivity.m28728i1(playerActivity.f25215x1.m6846e(), false, null);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m28568a(PlayerActivity playerActivity, ImageButton imageButton, View view, boolean z8) {
        if (z8) {
            playerActivity.getClass();
            if (imageButton.getVisibility() == 0 && playerActivity.m28682S2()) {
                Handler handler = new Handler();
                playerActivity.f25172o3 = handler;
                handler.postDelayed(new RunnableC5712C(playerActivity, imageButton), 2000L);
                return;
            }
        }
        C7430a.k kVar = playerActivity.f25167n3;
        if (kVar != null) {
            kVar.m35021f();
        }
        Handler handler2 = playerActivity.f25172o3;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
        }
    }

    /* JADX INFO: renamed from: a0 */
    public static /* synthetic */ void m28569a0(final PlayerActivity playerActivity) {
        ActivityManager activityManager = (ActivityManager) playerActivity.getApplication().getSystemService("activity");
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        TreeMap treeMap = new TreeMap();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            treeMap.put(Integer.valueOf(runningAppProcessInfo.pid), runningAppProcessInfo.processName);
        }
        Iterator it = treeMap.keySet().iterator();
        final int totalPrivateDirty = 0;
        while (it.hasNext()) {
            for (Debug.MemoryInfo memoryInfo : activityManager.getProcessMemoryInfo(new int[]{((Integer) it.next()).intValue()})) {
                totalPrivateDirty = memoryInfo.getTotalPrivateDirty() / DateTimeConstants.MILLIS_PER_SECOND;
            }
        }
        AbstractC1541a.m7236b(new AbstractC1541a.d() { // from class: v6.s0
            @Override // p102L2.AbstractC1541a.d
            /* JADX INFO: renamed from: a */
            public final void mo95a() {
                PlayerActivity.m28558R(this.f32805a, totalPrivateDirty);
            }
        });
    }

    /* JADX INFO: renamed from: b0 */
    public static /* synthetic */ void m28571b0(PlayerActivity playerActivity, int i8) {
        if (i8 == -1) {
            C0358h c0358hM1575k = playerActivity.f25215x1.m6850i() == 0 ? playerActivity.m28762x2().m1575k() : playerActivity.f25215x1.m6854o();
            if (playerActivity.f25215x1.m6852m() == 0) {
                playerActivity.m28728i1(playerActivity.f25215x1.m6846e(), false, c0358hM1575k);
                return;
            } else {
                if (playerActivity.f25215x1.m6852m() == 1) {
                    if (c0358hM1575k.m1527h() == AbstractC1641d.b.GAME) {
                        playerActivity.m28728i1(playerActivity.f25215x1.m6846e(), false, c0358hM1575k);
                        return;
                    } else {
                        playerActivity.m28731j1(playerActivity.f25215x1.m6846e(), false);
                        return;
                    }
                }
                return;
            }
        }
        C0358h c0358hM1575k2 = playerActivity.f25215x1.m6850i() == 0 ? playerActivity.m28762x2().m1575k() : playerActivity.f25215x1.m6854o();
        if (playerActivity.f25215x1.m6852m() == 0) {
            playerActivity.m28728i1(playerActivity.f25215x1.m6845d(), false, c0358hM1575k2);
        } else if (playerActivity.f25215x1.m6852m() == 1) {
            if (c0358hM1575k2.m1527h() == AbstractC1641d.b.GAME) {
                playerActivity.m28728i1(playerActivity.f25215x1.m6845d(), false, c0358hM1575k2);
            } else {
                playerActivity.m28731j1(playerActivity.f25215x1.m6845d(), false);
            }
        }
    }

    /* JADX INFO: renamed from: c0 */
    public static /* synthetic */ void m28573c0(PlayerActivity playerActivity) {
        if (playerActivity.m28709b3()) {
            playerActivity.m28740n1();
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m28574d(PlayerActivity playerActivity) {
        if (playerActivity.f25145j0 == null || playerActivity.f25150k0.getVisibility() != 0) {
            return;
        }
        playerActivity.f25150k0.setVisibility(8);
        playerActivity.f25150k0.setVisibility(0);
        if (playerActivity.m28765y2().m1575k() != null) {
            playerActivity.mo28656J3(playerActivity.m28765y2(), true);
        }
    }

    /* JADX INFO: renamed from: d0 */
    public static /* synthetic */ void m28575d0(PlayerActivity playerActivity, Exception exc, C5675j c5675j) {
        C5675j c5675jM28183m;
        C5675j c5675jM28183m2;
        playerActivity.getClass();
        if (exc != null) {
            try {
                exc.printStackTrace();
            } catch (Exception e9) {
                AbstractC1642e.m7753b(e9);
                e9.printStackTrace();
                return;
            }
        }
        if (c5675j != null && playerActivity.m28762x2().m1575k() != null && (c5675jM28183m = c5675j.m28317B("data").m28183m()) != null && (c5675jM28183m2 = c5675jM28183m.m28317B("user").m28183m()) != null) {
            AbstractC1642e.m7755d("UpdateChannelInfo", c5675jM28183m2.toString());
            String strMo28179r = "";
            playerActivity.m28762x2().m1575k().m1534k0(c5675jM28183m2.m28317B("description").m28186v() ? "" : c5675jM28183m2.m28317B("description").mo28179r());
            playerActivity.m28762x2().m1575k().m1511Y(c5675jM28183m2.m28317B("profileImageURL").m28186v() ? "" : c5675jM28183m2.m28317B("profileImageURL").mo28179r());
            C0358h c0358hM1575k = playerActivity.m28762x2().m1575k();
            if (!c5675jM28183m2.m28317B("bannerImageURL").m28186v()) {
                strMo28179r = c5675jM28183m2.m28317B("bannerImageURL").mo28179r();
            }
            c0358hM1575k.m1512Z(strMo28179r);
            playerActivity.m28762x2().m1575k().m1540n0(c5675jM28183m2.m28317B("followers").m28186v() ? 0 : c5675jM28183m2.m28317B("followers").m28183m().m28317B("totalCount").mo28177f());
        }
    }

    /* JADX INFO: renamed from: e0 */
    public static /* synthetic */ void m28577e0(final PlayerActivity playerActivity, C5675j c5675j, final AbstractC1641d.n nVar, C5654f c5654f, final boolean z8) {
        playerActivity.getClass();
        final String strM1162d = AbstractC0271b.m1162d(c5675j);
        final ArrayList arrayListM1160b = AbstractC0271b.m1160b(playerActivity.f25188s, nVar, c5654f);
        AbstractC1541a.m7236b(new AbstractC1541a.d() { // from class: v6.z0
            @Override // p102L2.AbstractC1541a.d
            /* JADX INFO: renamed from: a */
            public final void mo95a() {
                PlayerActivity.m28601o0(this.f32840a, arrayListM1160b, nVar, z8, strM1162d);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ int m28580g(C0358h c0358h, C0358h c0358h2) {
        return c0358h2.m1505S() - c0358h.m1505S();
    }

    /* JADX INFO: renamed from: g0 */
    public static /* synthetic */ void m28581g0(final PlayerActivity playerActivity, C5654f c5654f, C7933j c7933j) {
        final boolean z8;
        final boolean z9;
        playerActivity.getClass();
        ArrayList arrayListM1171m = AbstractC0271b.m1171m(c5654f, AbstractC1641d.n.VOD_CHANNEL_ARCHIVED, "");
        final boolean z10 = false;
        if (arrayListM1171m.size() > 0) {
            C0358h c0358h = (C0358h) arrayListM1171m.get(0);
            C7933j c7933jMo37256b = AppDatabase.m28918c0(playerActivity.f25188s).mo28920b0().mo37256b(c0358h.m1521e());
            int i8 = playerActivity.f25179q0;
            if (i8 == -1) {
                return;
            }
            z9 = true;
            if (c7933jMo37256b == null) {
                c7933j.m37245q(c0358h.m1521e());
                c7933j.m37253y(playerActivity.f25179q0);
                AppDatabase.m28918c0(playerActivity.f25188s).mo28920b0().mo37260f(c7933j);
                z8 = false;
            } else {
                c7933jMo37256b.m37253y(i8);
                AppDatabase.m28918c0(playerActivity.f25188s).mo28920b0().mo37257c(c7933jMo37256b);
                z8 = true;
                z9 = false;
            }
        } else {
            z8 = false;
            z9 = false;
        }
        AbstractC1541a.m7236b(new AbstractC1541a.d() { // from class: v6.v0
            @Override // p102L2.AbstractC1541a.d
            /* JADX INFO: renamed from: a */
            public final void mo95a() {
                PlayerActivity.m28589k0(this.f32815a, z9, z8, z10);
            }
        });
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m28582h(PlayerActivity playerActivity, AbstractC1641d.n nVar, boolean z8, List list) {
        playerActivity.getClass();
        if (list.size() != 0) {
            ArrayList arrayList = new ArrayList(list);
            playerActivity.f25210w1.setText(playerActivity.getResources().getString(AbstractC5844p.f26137n0));
            playerActivity.m28639D3(arrayList, nVar, z8, "");
            return;
        }
        playerActivity.m28634A1();
        playerActivity.f25215x1.m6861v(1);
        if (playerActivity.f25215x1.m6849h() == 1) {
            playerActivity.m28731j1(playerActivity.f25215x1.m6845d(), true);
        } else {
            playerActivity.m28731j1(playerActivity.f25215x1.m6846e(), false);
        }
    }

    /* JADX INFO: renamed from: h0 */
    public static /* synthetic */ void m28583h0(final PlayerActivity playerActivity, final AbstractC1641d.n nVar, final boolean z8, Exception exc, final C5675j c5675j) {
        playerActivity.getClass();
        if (exc != null) {
            try {
                exc.printStackTrace();
            } catch (Exception e9) {
                AbstractC1642e.m7753b(e9);
                e9.printStackTrace();
                return;
            }
        }
        if (c5675j != null) {
            final C5654f c5654fM28318C = c5675j.m28318C("data");
            if (c5654fM28318C == null) {
                playerActivity.m28634A1();
                if (playerActivity.f25215x1.m6849h() == 1) {
                    playerActivity.m28728i1(playerActivity.f25215x1.m6845d(), true, null);
                    return;
                } else {
                    playerActivity.m28728i1(playerActivity.f25215x1.m6846e(), false, null);
                    return;
                }
            }
            if (c5654fM28318C.size() > 0) {
                AbstractC1541a.m7235a(new AbstractC1541a.c() { // from class: v6.o0
                    @Override // p102L2.AbstractC1541a.c
                    /* JADX INFO: renamed from: a */
                    public final void mo96a() {
                        PlayerActivity.m28577e0(this.f32784a, c5675j, nVar, c5654fM28318C, z8);
                    }
                });
                return;
            }
            playerActivity.m28634A1();
            if (playerActivity.f25215x1.m6849h() == 1) {
                playerActivity.m28728i1(playerActivity.f25215x1.m6845d(), true, null);
            } else {
                playerActivity.m28728i1(playerActivity.f25215x1.m6846e(), false, null);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m28584i(PlayerActivity playerActivity, C0359i c0359i, Exception exc, C5675j c5675j) {
        C5675j c5675jM28183m;
        playerActivity.getClass();
        if (exc != null) {
            try {
                exc.printStackTrace();
            } catch (Exception e9) {
                AbstractC1642e.m7753b(e9);
                e9.printStackTrace();
                return;
            }
        }
        if (c5675j == null || (c5675jM28183m = c5675j.m28317B("data").m28182l().m28181z(0).m28183m()) == null) {
            return;
        }
        C0358h c0358hM1167i = AbstractC0271b.m1167i(c5675jM28183m, AbstractC1641d.n.GAME);
        ArrayList arrayList = new ArrayList();
        arrayList.add(c0358hM1167i);
        AbstractC7435b.f32308a.m35043b(playerActivity.f25188s, arrayList);
        c0359i.m1584t(c0358hM1167i);
        if (c0359i.m1576l() == C0359i.b.MAIN) {
            playerActivity.m28640E1();
        }
        playerActivity.mo28656J3(c0359i, true);
    }

    /* JADX INFO: renamed from: i0 */
    public static /* synthetic */ void m28585i0(final PlayerActivity playerActivity, C0358h c0358h, C0358h[] c0358hArr, boolean z8, int i8) {
        playerActivity.getClass();
        try {
            AbstractC1638b.m7719a(playerActivity.f25188s, "stream_navigation_MV");
            if (playerActivity.f25111c1) {
                if (c0358h != null) {
                    playerActivity.m28546L3(playerActivity.f25095Z, c0358h);
                }
                C0358h c0358h2 = c0358hArr[0];
                if (c0358h2 != null) {
                    playerActivity.m28557Q3(playerActivity.f25100a0, c0358h2, true);
                } else if (playerActivity.f25100a0.getVisibility() == 0) {
                    playerActivity.f25100a0.setVisibility(8);
                }
                C0358h c0358h3 = c0358hArr[1];
                if (c0358h3 != null) {
                    playerActivity.m28557Q3(playerActivity.f25105b0, c0358h3, true);
                } else if (playerActivity.f25105b0.getVisibility() == 0) {
                    playerActivity.f25105b0.setVisibility(8);
                }
            }
            if (z8) {
                if (c0358h == null) {
                    playerActivity.m28627x1(i8, true);
                    new Handler().postDelayed(new Runnable() { // from class: v6.J0
                        @Override // java.lang.Runnable
                        public final void run() {
                            PlayerActivity.m28573c0(this.f32672n);
                        }
                    }, 1500L);
                } else {
                    playerActivity.m28765y2().m1584t(c0358h);
                    playerActivity.m28596m2();
                    playerActivity.m28681S1(playerActivity.m28765y2());
                    playerActivity.mo28656J3(playerActivity.m28765y2(), true);
                }
            }
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ boolean m28586j(PlayerActivity playerActivity, View view, int i8, KeyEvent keyEvent) {
        playerActivity.getClass();
        if (keyEvent.getAction() == 0 && (keyEvent.getKeyCode() == 111 || keyEvent.getKeyCode() == 4)) {
            playerActivity.m28649H2(false);
            return true;
        }
        if (keyEvent.getAction() != 0 || (keyEvent.getKeyCode() != 23 && keyEvent.getKeyCode() != 66)) {
            return false;
        }
        String string = playerActivity.f25080W.getText().toString();
        if (string == null || string.length() == 0) {
            playerActivity.m28649H2(false);
            return true;
        }
        playerActivity.m28649H2(false);
        playerActivity.m28747q3(string);
        return true;
    }

    /* JADX INFO: renamed from: j0 */
    public static /* synthetic */ void m28587j0(final PlayerActivity playerActivity, final C0358h c0358h, final int i8, final C0358h[] c0358hArr, final boolean z8) {
        playerActivity.getClass();
        AbstractC1541a.m7236b(new AbstractC1541a.d() { // from class: v6.E0
            @Override // p102L2.AbstractC1541a.d
            /* JADX INFO: renamed from: a */
            public final void mo95a() {
                PlayerActivity.m28604p0(this.f32652a, c0358h, c0358hArr, z8, i8);
            }
        });
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m28588k(final PlayerActivity playerActivity, final AbstractC1641d.n nVar, final boolean z8, Exception exc, C5675j c5675j) {
        playerActivity.getClass();
        if (exc != null) {
            try {
                exc.printStackTrace();
            } catch (Exception e9) {
                AbstractC1642e.m7753b(e9);
                e9.printStackTrace();
                return;
            }
        }
        if (c5675j == null) {
            return;
        }
        final C5654f c5654fM28318C = c5675j.m28318C("data");
        if (c5654fM28318C == null) {
            playerActivity.m28634A1();
            if (playerActivity.f25215x1.m6849h() == 1) {
                playerActivity.m28728i1(playerActivity.f25215x1.m6845d(), true, null);
                return;
            } else {
                playerActivity.m28728i1(playerActivity.f25215x1.m6846e(), false, null);
                return;
            }
        }
        if (c5654fM28318C.size() > 0) {
            AbstractC1541a.m7235a(new AbstractC1541a.c() { // from class: v6.t0
                @Override // p102L2.AbstractC1541a.c
                /* JADX INFO: renamed from: a */
                public final void mo96a() {
                    PlayerActivity.m28565X(this.f32808a, nVar, c5654fM28318C, z8);
                }
            });
            return;
        }
        playerActivity.m28634A1();
        if (playerActivity.f25215x1.m6849h() == 1) {
            playerActivity.m28728i1(playerActivity.f25215x1.m6845d(), true, null);
        } else {
            playerActivity.m28728i1(playerActivity.f25215x1.m6846e(), false, playerActivity.m28762x2().m1575k());
        }
    }

    /* JADX INFO: renamed from: k0 */
    public static /* synthetic */ void m28589k0(PlayerActivity playerActivity, boolean z8, boolean z9, boolean z10) {
        playerActivity.getClass();
        if (z8) {
            new C0416b(playerActivity.getApplicationContext(), playerActivity.getString(AbstractC5844p.f26095c2), new C0429o(20.0f, 5, 4000L), 1);
        }
        if (z9) {
            new C0416b(playerActivity.getApplicationContext(), playerActivity.getString(AbstractC5844p.f26099d2), new C0429o(20.0f, 5, 4000L), 1);
        }
        if (z10) {
            new C0416b(playerActivity.getApplicationContext(), playerActivity.getString(AbstractC5844p.f26087a2), new C0429o(20.0f, 5, 4000L), 1);
        }
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m28590l(final PlayerActivity playerActivity, final C0358h c0358h, final AbstractC1641d.n nVar, final boolean z8, Exception exc, final C5675j c5675j) {
        playerActivity.getClass();
        if (exc != null) {
            try {
                exc.printStackTrace();
            } catch (Exception e9) {
                AbstractC1642e.m7753b(e9);
                e9.printStackTrace();
                return;
            }
        }
        if (c5675j != null) {
            final C5654f c5654fM28318C = c5675j.m28318C("data");
            if (c5654fM28318C != null) {
                AbstractC1541a.m7235a(new AbstractC1541a.c() { // from class: v6.n0
                    @Override // p102L2.AbstractC1541a.c
                    /* JADX INFO: renamed from: a */
                    public final void mo96a() {
                        PlayerActivity.m28622w(this.f32777a, c5675j, c5654fM28318C, c0358h, nVar, z8);
                    }
                });
                return;
            }
            playerActivity.m28634A1();
            if (playerActivity.f25215x1.m6849h() == 1) {
                playerActivity.m28728i1(playerActivity.f25215x1.m6845d(), true, null);
            } else {
                playerActivity.m28728i1(playerActivity.f25215x1.m6846e(), false, null);
            }
        }
    }

    /* JADX INFO: renamed from: l0 */
    public static /* synthetic */ void m28591l0(PlayerActivity playerActivity, AbstractC1641d.n nVar, boolean z8, ArrayList arrayList) {
        playerActivity.getClass();
        try {
            if (arrayList.size() != 0) {
                playerActivity.f25210w1.setText(playerActivity.getString(AbstractC5844p.f26055Q0));
                playerActivity.m28639D3(arrayList, nVar, z8, "");
            } else {
                playerActivity.m28634A1();
                if (playerActivity.f25215x1.m6849h() == 1) {
                    playerActivity.m28728i1(playerActivity.f25215x1.m6845d(), true, null);
                } else {
                    playerActivity.m28728i1(playerActivity.f25215x1.m6846e(), false, null);
                }
            }
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: l2 */
    private void m28592l2() {
        Handler handler = this.f25121e1;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f25121e1 = null;
        }
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m28593m(final PlayerActivity playerActivity, Exception exc, C5675j c5675j) {
        final C7933j c7933jM28738l3;
        playerActivity.getClass();
        if (c5675j != null && exc == null) {
            try {
                final C5654f c5654fM28318C = c5675j.m28318C("data");
                if (c5654fM28318C != null && c5654fM28318C.size() != 0 && (c7933jM28738l3 = playerActivity.m28738l3()) != null) {
                    AbstractC1541a.m7235a(new AbstractC1541a.c() { // from class: v6.m0
                        @Override // p102L2.AbstractC1541a.c
                        /* JADX INFO: renamed from: a */
                        public final void mo96a() {
                            PlayerActivity.m28581g0(this.f32773a, c5654fM28318C, c7933jM28738l3);
                        }
                    });
                }
            } catch (Exception e9) {
                AbstractC1642e.m7753b(e9);
                e9.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m1 */
    public void m28595m1() {
        this.f25110c0.animate().alpha(0.0f).setDuration(this.f25109b4).setListener(new C5735k());
        this.f25085X.animate().alpha(0.0f).setDuration(this.f25109b4).setListener(new C5746v());
        this.f25090Y.animate().alpha(0.0f).setDuration(this.f25109b4).setListener(new C5749y());
    }

    /* JADX INFO: renamed from: m2 */
    private void m28596m2() {
        Handler handler;
        if (!this.f25111c1 || (handler = this.f25158l3) == null) {
            return;
        }
        handler.removeCallbacksAndMessages(null);
        this.f25158l3 = null;
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m28597n(PlayerActivity playerActivity, String str, int i8) {
        C0359i c0359iM28638D2 = playerActivity.m28638D2(str);
        if (c0359iM28638D2 != null) {
            try {
                if (i8 != 0) {
                    c0359iM28638D2.m1572h().mo19384f(((Float) C0364n.f1414e.get(Integer.valueOf(i8))).floatValue());
                } else {
                    c0359iM28638D2.m1572h().mo19384f(0.0f);
                }
            } catch (Exception e9) {
                e9.printStackTrace();
                AbstractC1642e.m7753b(e9);
            }
        }
    }

    /* JADX INFO: renamed from: n2 */
    private void m28599n2() {
        Handler handler;
        if (!this.f25096Z0 || (handler = this.f25162m3) == null) {
            return;
        }
        handler.removeCallbacksAndMessages(null);
        this.f25162m3 = null;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0026  */
    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m28600o(C0358h c0358h, Runnable runnable, Exception exc, C5675j c5675j) {
        C5654f c5654fM28182l;
        if (exc != null) {
            try {
                exc.printStackTrace();
                if (c5675j != null || c5675j.m28317B("data") == null || c5675j.m28317B("data").m28186v()) {
                    c5654fM28182l = null;
                } else {
                    c5654fM28182l = c5675j.m28317B("data").m28182l();
                }
                if (c5654fM28182l != null && c5654fM28182l.size() > 0) {
                    C0358h c0358hM1167i = AbstractC0271b.m1167i(c5654fM28182l.m28181z(0).m28183m(), c0358h.m1529i());
                    c0358h.m1542o0(c0358hM1167i.m1551t());
                    c0358h.m1544p0(c0358hM1167i.m1553u());
                }
            } catch (Exception e9) {
                e9.printStackTrace();
                AbstractC1642e.m7753b(e9);
            }
        } else {
            if (c5675j != null) {
                c5654fM28182l = null;
            } else {
                c5654fM28182l = null;
            }
            if (c5654fM28182l != null) {
                C0358h c0358hM1167i2 = AbstractC0271b.m1167i(c5654fM28182l.m28181z(0).m28183m(), c0358h.m1529i());
                c0358h.m1542o0(c0358hM1167i2.m1551t());
                c0358h.m1544p0(c0358hM1167i2.m1553u());
            }
        }
        runnable.run();
    }

    /* JADX INFO: renamed from: o0 */
    public static /* synthetic */ void m28601o0(PlayerActivity playerActivity, ArrayList arrayList, AbstractC1641d.n nVar, boolean z8, String str) {
        playerActivity.getClass();
        playerActivity.f25210w1.setText(AbstractC1640c.f7092m);
        playerActivity.m28639D3(arrayList, nVar, z8, str);
    }

    /* JADX INFO: renamed from: o2 */
    private void m28602o2() {
        if (m28694W2() && this.f25144i4) {
            this.f25020K.setImageResource(AbstractC5841m.f25756i);
        } else {
            this.f25020K.setImageResource(AbstractC5841m.f25755h);
        }
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ void m28603p(final PlayerActivity playerActivity, final AbstractC1641d.n nVar, final boolean z8, Exception exc, final C5675j c5675j) {
        playerActivity.getClass();
        if (exc != null) {
            try {
                exc.printStackTrace();
            } catch (Exception e9) {
                AbstractC1642e.m7753b(e9);
                e9.printStackTrace();
                return;
            }
        }
        if (c5675j != null) {
            final C5654f c5654fM28318C = c5675j.m28318C("data");
            if (c5654fM28318C != null) {
                AbstractC1541a.m7235a(new AbstractC1541a.c() { // from class: v6.q0
                    @Override // p102L2.AbstractC1541a.c
                    /* JADX INFO: renamed from: a */
                    public final void mo96a() {
                        PlayerActivity.m28563V(this.f32792a, c5675j, nVar, c5654fM28318C, z8);
                    }
                });
                return;
            }
            playerActivity.m28634A1();
            if (playerActivity.f25215x1.m6849h() == 1) {
                playerActivity.m28728i1(playerActivity.f25215x1.m6845d(), true, null);
            } else {
                playerActivity.m28728i1(playerActivity.f25215x1.m6846e(), false, null);
            }
        }
    }

    /* JADX INFO: renamed from: p0 */
    public static /* synthetic */ void m28604p0(final PlayerActivity playerActivity, C0358h c0358h, C0358h[] c0358hArr, boolean z8, int i8) {
        playerActivity.getClass();
        try {
            AbstractC1638b.m7719a(playerActivity.f25188s, "stream_navigation");
            if (playerActivity.f25096Z0) {
                if (c0358h != null && playerActivity.f25212w3 && !playerActivity.m28679R2()) {
                    playerActivity.m28546L3(playerActivity.f25110c0, c0358h);
                }
                C0358h c0358h2 = c0358hArr[0];
                if (c0358h2 != null) {
                    playerActivity.m28557Q3(playerActivity.f25085X, c0358h2, false);
                } else if (playerActivity.f25085X.getVisibility() == 0) {
                    playerActivity.f25085X.setVisibility(8);
                }
                C0358h c0358h3 = c0358hArr[1];
                if (c0358h3 != null) {
                    playerActivity.m28557Q3(playerActivity.f25090Y, c0358h3, false);
                } else if (playerActivity.f25090Y.getVisibility() == 0) {
                    playerActivity.f25090Y.setVisibility(8);
                }
            }
            if (z8) {
                if (c0358h == null) {
                    C8010h.m37557e("no stream in that direction");
                    playerActivity.m28627x1(i8, false);
                    new Handler().postDelayed(new Runnable() { // from class: v6.I0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f32671n.m28595m1();
                        }
                    }, 1500L);
                    return;
                }
                playerActivity.m28762x2().m1584t(c0358h);
                if (playerActivity.f25212w3) {
                    playerActivity.m28599n2();
                } else if (playerActivity.f25116d1) {
                    playerActivity.m28741n3();
                }
                playerActivity.f25061S0.setVisibility(8);
                playerActivity.m28681S1(playerActivity.m28762x2());
                playerActivity.mo28656J3(playerActivity.m28762x2(), true);
            }
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: p2 */
    private void m28605p2(CardView cardView) {
        ImageView imageView;
        boolean z8;
        if (cardView == null || (imageView = (ImageView) cardView.findViewById(AbstractC5842n.f25839V1)) == null) {
            return;
        }
        boolean z9 = this.f25101a1;
        if (!z9 || (z8 = this.f25212w3)) {
            imageView.setVisibility(8);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) cardView.getLayoutParams();
            if (layoutParams.height > 35) {
                layoutParams.height = AbstractC1639b0.m7723d(35, this);
                cardView.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        if (!z9 || z8) {
            return;
        }
        if (imageView.getVisibility() == 8) {
            imageView.setVisibility(0);
        }
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) cardView.getLayoutParams();
        layoutParams2.height = AbstractC1639b0.m7723d(129, this);
        cardView.setLayoutParams(layoutParams2);
    }

    /* JADX INFO: renamed from: p3 */
    private void m28606p3() {
        if (!m28697X2() || this.f25215x1 == null) {
            return;
        }
        C0358h c0358hM6822i0 = this.f25190s1.m6822i0();
        if (c0358hM6822i0 == null) {
            new C0416b(getApplicationContext(), getString(AbstractC5844p.f26141o0), new C0429o(20.0f, 5, 1000L), 1);
            return;
        }
        Intent intent = new Intent(this, (Class<?>) ContextMenuActivity.class);
        intent.putExtra("current_item", c0358hM6822i0);
        startActivity(intent);
    }

    /* JADX INFO: renamed from: q0 */
    public static /* synthetic */ void m28608q0(PlayerActivity playerActivity, int i8, long j8, long j9) {
        playerActivity.f24991E0 = j9;
        playerActivity.f24996F0 = j8;
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ void m28609r(PlayerActivity playerActivity) {
        playerActivity.f25080W.requestFocusFromTouch();
        ((InputMethodManager) playerActivity.getApplicationContext().getSystemService("input_method")).showSoftInput(playerActivity.f25080W, 0);
    }

    /* JADX INFO: renamed from: r0 */
    public static /* synthetic */ void m28610r0(PlayerActivity playerActivity, View view) {
        playerActivity.m28719f1();
        playerActivity.m28662L1(true);
    }

    /* JADX INFO: renamed from: r2 */
    private void m28611r2() {
        ArrayList arrayList = new ArrayList();
        this.f25102a2 = arrayList;
        arrayList.add(new C0359i.a().m1601p(null).m1599n(this.f25107b2).m1598m(this.f25117d2).m1602q(C0359i.b.MAIN).m1597l(m28744p1()).m1600o(this.f24995F).m1596k());
        this.f25102a2.add(new C0359i.a().m1601p(null).m1599n(this.f25112c2).m1598m(this.f25122e2).m1602q(C0359i.b.MULTIVIEW).m1597l(m28744p1()).m1600o(this.f25000G).m1596k());
    }

    /* JADX INFO: renamed from: s0 */
    public static /* synthetic */ void m28613s0(PlayerActivity playerActivity, C0358h c0358h, C7436c c7436c) {
        playerActivity.getClass();
        try {
            if (playerActivity.m28762x2().m1575k() != null && playerActivity.m28762x2().m1575k().m1561y() == c0358h.m1561y()) {
                playerActivity.f24975B = c0358h.m1561y();
                playerActivity.f25223z.setText(c7436c.m35045b());
                playerActivity.f25218y.setText(c7436c.m35046c());
                playerActivity.f25213x.setText(c7436c.m35044a());
            }
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: s1 */
    private void m28614s1() {
        AbstractC1638b.m7719a(this.f25188s, "multiwatch");
        this.f25212w3 = true;
        m28535F1(this.f24995F, true);
        DisplayMetrics displayMetrics = this.f25139h4;
        C0970l c0970l = new C0970l(displayMetrics.heightPixels, displayMetrics.widthPixels);
        if (!m28685T2()) {
            this.f24995F.setAlpha(1.0f);
            this.f24995F.setVisibility(0);
        }
        C5716G c5716g = this.f25093Y2;
        if (c5716g.f25245q) {
            c5716g.m28777m(AbstractC1641d.d.PERC_100);
            this.f25093Y2.f25239k = true;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f24995F.getLayoutParams();
        layoutParams.addRule(21);
        layoutParams.addRule(12);
        layoutParams.removeRule(20);
        this.f24995F.getLayoutParams().height = Math.round(this.f25139h4.heightPixels * 1.0f);
        this.f24995F.getLayoutParams().width = c0970l.m4210a();
        if (this.f24995F.getAdapter() != null) {
            ChatRecyclerView chatRecyclerView = this.f24995F;
            chatRecyclerView.mo18574F1(chatRecyclerView.getAdapter().mo5153m());
        }
        getWindowManager().getDefaultDisplay().getRealMetrics(this.f25139h4);
        this.f25000G.getLayoutParams().height = Math.round(this.f25139h4.heightPixels * 1.0f);
        this.f25000G.getLayoutParams().width = c0970l.m4210a();
        m28535F1(this.f25115d0, true);
        m28535F1(this.f25150k0, true);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f25115d0.getLayoutParams();
        layoutParams2.height = c0970l.m4211b();
        layoutParams2.width = c0970l.m4212c();
        this.f25115d0.setLayoutParams(layoutParams2);
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.f25115d0.getLayoutParams();
        layoutParams3.addRule(10);
        layoutParams3.addRule(14);
        layoutParams3.removeRule(20);
        layoutParams3.removeRule(21);
        layoutParams3.removeRule(9);
        layoutParams3.removeRule(11);
        this.f25115d0.setLayoutParams(layoutParams3);
        this.f25115d0.requestLayout();
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) this.f25150k0.getLayoutParams();
        layoutParams4.height = c0970l.m4211b();
        layoutParams4.width = c0970l.m4212c();
        this.f25150k0.setLayoutParams(layoutParams4);
        RelativeLayout.LayoutParams layoutParams5 = (RelativeLayout.LayoutParams) this.f25150k0.getLayoutParams();
        layoutParams5.addRule(12);
        layoutParams5.addRule(14);
        layoutParams5.removeRule(9);
        layoutParams5.removeRule(11);
        layoutParams5.removeRule(20);
        layoutParams5.removeRule(21);
        this.f25150k0.setLayoutParams(layoutParams5);
        this.f25150k0.requestLayout();
        if (this.f25000G.getVisibility() == 8) {
            this.f25000G.setVisibility(0);
        }
        this.f25000G.setAdapter(m28765y2().m1568d());
        m28624w3(true, false);
        m28624w3(true, true);
        m28630y3(true, false);
        m28630y3(true, true);
        m28605p2(this.f25090Y);
        m28605p2(this.f25085X);
        if (m28679R2()) {
            m28633z3(AbstractC1641d.m.MULTIWATCH_BOTTOMBAR);
        } else {
            m28633z3(AbstractC1641d.m.MULTIWATCH_NORMAL);
        }
        m28520A3(true);
        this.f25088X2.m28814u();
    }

    /* JADX INFO: renamed from: t */
    public static /* synthetic */ void m28615t(PlayerActivity playerActivity, C0358h c0358h, ArrayList arrayList, AbstractC1641d.n nVar, boolean z8, String str) {
        playerActivity.getClass();
        playerActivity.f25210w1.setText(c0358h.m1551t() + " (" + AbstractC1640c.f7092m + ")");
        playerActivity.m28639D3(arrayList, nVar, z8, str);
    }

    /* JADX INFO: renamed from: t0 */
    public static /* synthetic */ void m28616t0(PlayerActivity playerActivity) {
        playerActivity.getClass();
        playerActivity.m28556Q0(C0359i.b.MAIN);
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m28617u(PlayerActivity playerActivity, AbstractC1641d.n nVar, boolean z8, List list) {
        playerActivity.getClass();
        if (list.size() != 0) {
            ArrayList arrayList = new ArrayList(list);
            playerActivity.f25210w1.setText(playerActivity.getResources().getString(AbstractC5844p.f26133m0));
            playerActivity.m28639D3(arrayList, nVar, z8, "");
            return;
        }
        playerActivity.m28634A1();
        if (playerActivity.f25215x1.m6849h() == 1) {
            playerActivity.m28731j1(playerActivity.f25215x1.m6845d(), true);
        } else {
            playerActivity.m28731j1(playerActivity.f25215x1.m6846e(), false);
        }
    }

    /* JADX INFO: renamed from: u0 */
    public static /* synthetic */ void m28618u0(final PlayerActivity playerActivity, C5675j c5675j, final AbstractC1641d.n nVar, C5654f c5654f, final C0358h c0358h, final boolean z8) {
        playerActivity.getClass();
        final String strM1162d = AbstractC0271b.m1162d(c5675j);
        final ArrayList arrayListM1160b = AbstractC0271b.m1160b(playerActivity.f25188s, nVar, c5654f);
        AbstractC1541a.m7236b(new AbstractC1541a.d() { // from class: v6.x0
            @Override // p102L2.AbstractC1541a.d
            /* JADX INFO: renamed from: a */
            public final void mo95a() {
                PlayerActivity.m28536G(this.f32827a, c0358h, arrayListM1160b, nVar, z8, strM1162d);
            }
        });
    }

    /* JADX INFO: renamed from: u2 */
    private void m28619u2() {
        C5721L c5721l = this.f25098Z2;
        if (c5721l == null || this.f25088X2 == null || this.f25093Y2 == null || !this.f25212w3) {
            return;
        }
        c5721l.m28818k();
        this.f25088X2.m28815v();
        this.f25093Y2.m28786v();
        this.f25103a3.m28801g();
        m28624w3(false, false);
        m28630y3(false, false);
        m28630y3(false, true);
        m28520A3(false);
        m28633z3(AbstractC1641d.m.NORMAL);
        if (this.f25110c0.getVisibility() == 0) {
            this.f25110c0.setVisibility(8);
        }
        this.f25212w3 = false;
        m28605p2(this.f25090Y);
        m28605p2(this.f25085X);
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m28620v(PlayerActivity playerActivity, ArrayList arrayList, AbstractC1641d.n nVar, boolean z8) {
        playerActivity.getClass();
        playerActivity.f25210w1.setText(playerActivity.getString(AbstractC5844p.f26040L0, Integer.valueOf(arrayList.size())));
        playerActivity.m28639D3(arrayList, nVar, z8, "");
    }

    /* JADX INFO: renamed from: v0 */
    public static /* synthetic */ void m28621v0(PlayerActivity playerActivity, AbstractC1641d.n nVar, boolean z8, ArrayList arrayList) {
        playerActivity.getClass();
        try {
            if (arrayList.size() > 0) {
                AbstractC1653p.m7854j(arrayList);
                playerActivity.f25210w1.setText(playerActivity.getString(AbstractC5844p.f26046N0, Integer.valueOf(arrayList.size())));
                playerActivity.m28639D3(arrayList, nVar, z8, "");
            } else {
                playerActivity.m28634A1();
                if (playerActivity.f25215x1.m6849h() == 1) {
                    playerActivity.m28728i1(playerActivity.f25215x1.m6845d(), true, null);
                } else {
                    playerActivity.m28728i1(playerActivity.f25215x1.m6846e(), false, null);
                }
            }
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m28622w(final PlayerActivity playerActivity, C5675j c5675j, C5654f c5654f, final C0358h c0358h, final AbstractC1641d.n nVar, final boolean z8) {
        playerActivity.getClass();
        final String strM1162d = AbstractC0271b.m1162d(c5675j);
        final ArrayList arrayListM1160b = AbstractC0271b.m1160b(playerActivity.f25188s, AbstractC1641d.n.GAME_LANGUAGE, c5654f);
        AbstractC1541a.m7236b(new AbstractC1541a.d() { // from class: v6.w0
            @Override // p102L2.AbstractC1541a.d
            /* JADX INFO: renamed from: a */
            public final void mo95a() {
                PlayerActivity.m28615t(this.f32820a, c0358h, arrayListM1160b, nVar, z8, strM1162d);
            }
        });
    }

    /* JADX INFO: renamed from: w0 */
    public static /* synthetic */ boolean m28623w0(final PlayerActivity playerActivity, View view, int i8, KeyEvent keyEvent) {
        playerActivity.getClass();
        if (keyEvent.getAction() == 0 && (keyEvent.getKeyCode() == 111 || keyEvent.getKeyCode() == 4)) {
            playerActivity.f25075V.setText("");
            playerActivity.m28662L1(false);
            playerActivity.f25075V.clearFocus();
            return true;
        }
        if (keyEvent.getAction() != 0 || (keyEvent.getKeyCode() != 23 && keyEvent.getKeyCode() != 66)) {
            return false;
        }
        final String string = playerActivity.f25075V.getText().toString();
        if (string.isEmpty()) {
            playerActivity.m28662L1(false);
            return true;
        }
        AbstractC1541a.m7235a(new AbstractC1541a.c() { // from class: v6.k0
            @Override // p102L2.AbstractC1541a.c
            /* JADX INFO: renamed from: a */
            public final void mo96a() {
                PlayerActivity.m28525C(this.f32767a, string);
            }
        });
        return true;
    }

    /* JADX INFO: renamed from: w3 */
    private void m28624w3(boolean z8, boolean z9) {
        LottieAnimationView lottieAnimationView;
        LottieAnimationView lottieAnimationView2;
        if (z9) {
            lottieAnimationView = this.f25082W1;
            lottieAnimationView2 = this.f25087X1;
        } else {
            lottieAnimationView = this.f25072U1;
            lottieAnimationView2 = this.f25077V1;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) lottieAnimationView.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) lottieAnimationView2.getLayoutParams();
        if (z8) {
            int iM7723d = AbstractC1639b0.m7723d(-12, this.f25188s);
            layoutParams.setMarginStart(iM7723d);
            layoutParams2.setMarginEnd(iM7723d);
        } else {
            layoutParams.setMarginStart(0);
            layoutParams2.setMarginEnd(0);
        }
        lottieAnimationView.setLayoutParams(layoutParams);
        lottieAnimationView2.setLayoutParams(layoutParams2);
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m28625x(PlayerActivity playerActivity, long j8, AbstractC1641d.n nVar) {
        playerActivity.getClass();
        Log.d("PlayerActivity", "PeekView: current game loaded in " + (SystemClock.elapsedRealtime() - j8) + "ms");
        if (playerActivity.f25220y1 && playerActivity.f25215x1.m6850i() == 0 && playerActivity.f25215x1.m6842a() == nVar) {
            playerActivity.m28728i1(nVar, true, playerActivity.m28762x2().m1575k());
        }
    }

    /* JADX INFO: renamed from: x0 */
    public static /* synthetic */ void m28626x0(PlayerActivity playerActivity, ArrayList arrayList, AbstractC1641d.n nVar, boolean z8, String str) {
        playerActivity.f25210w1.setText(playerActivity.getString(AbstractC5844p.f26073W0));
        playerActivity.m28639D3(arrayList, nVar, z8, str);
    }

    /* JADX INFO: renamed from: x1 */
    private void m28627x1(int i8, boolean z8) {
        LottieAnimationView lottieAnimationView;
        LottieAnimationView lottieAnimationView2;
        if (z8) {
            lottieAnimationView = this.f25082W1;
            lottieAnimationView2 = this.f25087X1;
        } else {
            lottieAnimationView = this.f25072U1;
            lottieAnimationView2 = this.f25077V1;
        }
        try {
            if (i8 == -1) {
                if (lottieAnimationView != null) {
                    lottieAnimationView.m23031r();
                }
            } else {
                if (i8 != 0) {
                    if (i8 == 1 && lottieAnimationView2 != null) {
                        lottieAnimationView2.m23031r();
                        return;
                    }
                    return;
                }
                if (lottieAnimationView != null) {
                    lottieAnimationView.m23031r();
                }
                if (lottieAnimationView2 != null) {
                    lottieAnimationView2.m23031r();
                }
            }
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m28628y(final PlayerActivity playerActivity, final C0358h c0358h, final C1478s c1478s, int i8) {
        if (playerActivity.m28644F3() && c0358h.m1527h() == AbstractC1641d.b.STREAM) {
            if (c0358h.m1559x() != null) {
                playerActivity.m28675Q1(c1478s, c0358h);
            } else {
                C0737e.m3472p(playerActivity.f25188s, c0358h, playerActivity.f25028L2, new Runnable() { // from class: v6.B0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f32636n.m28675Q1(c1478s, c0358h);
                    }
                });
            }
        }
        playerActivity.m28658K1(c0358h, i8);
    }

    /* JADX INFO: renamed from: y3 */
    private void m28630y3(boolean z8, boolean z9) {
        int iM7723d = AbstractC1639b0.m7723d(5, this.f25188s);
        int iM7723d2 = AbstractC1639b0.m7723d(10, this.f25188s);
        int iM7723d3 = AbstractC1639b0.m7723d(230, this.f25188s);
        if (z9) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f25100a0.getLayoutParams();
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f25105b0.getLayoutParams();
            if (z8) {
                layoutParams.setMargins(iM7723d, iM7723d, 0, iM7723d3);
                layoutParams2.setMargins(0, iM7723d, iM7723d, iM7723d3);
            } else {
                layoutParams.setMargins(0, 0, 0, 0);
                layoutParams2.setMargins(0, 0, 0, 0);
            }
            this.f25100a0.setLayoutParams(layoutParams);
            this.f25105b0.setLayoutParams(layoutParams2);
            return;
        }
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.f25085X.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) this.f25090Y.getLayoutParams();
        if (z8) {
            layoutParams3.setMargins(iM7723d, 0, 0, iM7723d3);
            layoutParams4.setMargins(0, 0, iM7723d, iM7723d3);
        } else {
            int iM7723d4 = AbstractC1639b0.m7723d(150, this.f25188s);
            layoutParams3.setMargins(iM7723d2, 0, 0, iM7723d4);
            layoutParams4.setMargins(0, 0, iM7723d2, iM7723d4);
        }
        this.f25085X.setLayoutParams(layoutParams3);
        this.f25090Y.setLayoutParams(layoutParams4);
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m28631z(PlayerActivity playerActivity) {
        playerActivity.m28761w2();
        playerActivity.f25078V2.m7509b(playerActivity.f25083W2, 500L);
    }

    /* JADX INFO: renamed from: z0 */
    public static /* synthetic */ void m28632z0(final PlayerActivity playerActivity, C0358h c0358h) {
        AbstractC1638b.m7719a(playerActivity.f25188s, "open_multi_view");
        if (c0358h == null) {
            return;
        }
        playerActivity.f25205v1 = true;
        if (playerActivity.f25123e3) {
            playerActivity.m28648H1();
        }
        if (playerActivity.m28694W2()) {
            playerActivity.m28681S1(playerActivity.m28765y2());
        } else {
            playerActivity.f25150k0.setVisibility(0);
        }
        playerActivity.m28765y2().m1584t(c0358h);
        playerActivity.mo28656J3(playerActivity.m28765y2(), true);
        if (playerActivity.m28697X2()) {
            playerActivity.m28701Z0();
        }
        new Handler().postDelayed(new Runnable() { // from class: v6.G0
            @Override // java.lang.Runnable
            public final void run() {
                this.f32665n.f25205v1 = false;
            }
        }, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z3 */
    public void m28633z3(AbstractC1641d.m mVar) {
        int iM7723d = AbstractC1639b0.m7723d(120, this.f25188s);
        int iM7723d2 = AbstractC1639b0.m7723d(100, this.f25188s);
        int iM7723d3 = AbstractC1639b0.m7723d(5, this.f25188s);
        int i8 = C5748x.f25301b[mVar.ordinal()];
        if (i8 == 1) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f25095Z.getLayoutParams();
            layoutParams.removeRule(8);
            layoutParams.setMargins(0, 0, 0, 0);
            this.f25095Z.setLayoutParams(layoutParams);
            return;
        }
        if (i8 != 2) {
            if (i8 != 3) {
                return;
            }
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f25095Z.getLayoutParams();
            layoutParams2.setMargins(iM7723d2, 0, iM7723d2, iM7723d);
            this.f25095Z.setLayoutParams(layoutParams2);
            return;
        }
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.f25095Z.getLayoutParams();
        layoutParams3.removeRule(3);
        layoutParams3.removeRule(2);
        layoutParams3.addRule(8, AbstractC5842n.f25807L);
        layoutParams3.setMargins(iM7723d2, 0, iM7723d2, iM7723d3);
        this.f25095Z.setLayoutParams(layoutParams3);
    }

    /* JADX INFO: renamed from: A1 */
    void m28634A1() {
        for (int i8 = 0; i8 < this.f25195t1.getChildCount(); i8++) {
            View childAt = this.f25195t1.getChildAt(i8);
            if (i8 == this.f25215x1.m6851j()) {
                ((ImageView) childAt).setImageDrawable(this.f25188s.getResources().getDrawable(AbstractC5841m.f25769v));
            }
        }
    }

    /* JADX INFO: renamed from: B1 */
    void m28635B1() {
        try {
            AbstractC1638b.m7719a(this.f25188s, "play_pause");
            C0359i c0359iM28762x2 = m28762x2();
            if (c0359iM28762x2 != null && c0359iM28762x2.m1572h() != null) {
                if (c0359iM28762x2.m1572h().isPlaying()) {
                    c0359iM28762x2.m1572h().mo19359J(false);
                } else {
                    c0359iM28762x2.m1572h().mo19359J(true);
                }
            }
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: C1 */
    void m28636C1(int i8, boolean z8) {
        for (C1625O c1625o : this.f25153k3) {
            if (c1625o.m7643b().contains(Integer.valueOf(i8)) && c1625o.m7644c() == z8) {
                m28707b1(c1625o.m7642a());
                return;
            }
        }
    }

    /* JADX INFO: renamed from: D2 */
    C0359i m28638D2(String str) {
        C0359i c0359i = null;
        if (this.f25102a2.size() > 0) {
            for (C0359i c0359i2 : this.f25102a2) {
                if (c0359i2.m1574j().equals(str)) {
                    c0359i = c0359i2;
                }
            }
        }
        return c0359i;
    }

    /* JADX INFO: renamed from: D3 */
    void m28639D3(ArrayList arrayList, AbstractC1641d.n nVar, boolean z8, String str) {
        boolean z9;
        if (this.f25225z1 > 0) {
            Log.d("PlayerActivity", "PeekView: " + nVar + " row loaded in " + (SystemClock.elapsedRealtime() - this.f25225z1) + "ms, " + arrayList.size() + " items");
            this.f25225z1 = 0L;
        }
        Context context = this.f25188s;
        C1647j c1647jM7759a = context != null ? AbstractC1644g.m7759a(context) : null;
        if (m28644F3()) {
            m28763x3(AbstractC1639b0.m7723d(180, this));
            z9 = true;
        } else {
            m28763x3(AbstractC1639b0.m7723d(150, this));
            z9 = false;
        }
        if (c1647jM7759a == null) {
            return;
        }
        C1476q c1476q = new C1476q(this, arrayList, c1647jM7759a, str, new C1477r(z9, this.f25138h3, this.f25133g3), new C1476q.f() { // from class: v6.Y
            @Override // p097K6.C1476q.f
            /* JADX INFO: renamed from: a */
            public final void mo6831a(C0358h c0358h) {
                PlayerActivity.m28533F(this.f32723a, c0358h);
            }
        }, new C1476q.g() { // from class: v6.Z
            @Override // p097K6.C1476q.g
            /* JADX INFO: renamed from: a */
            public final void mo6832a(C0358h c0358h) {
                PlayerActivity.m28632z0(this.f32725a, c0358h);
            }
        }, new C1476q.d() { // from class: v6.a0
            @Override // p097K6.C1476q.d
            /* JADX INFO: renamed from: a */
            public final void mo6829a(int i8) {
                PlayerActivity.m28571b0(this.f32728a, i8);
            }
        }, new C1476q.e() { // from class: v6.b0
            @Override // p097K6.C1476q.e
            /* JADX INFO: renamed from: a */
            public final void mo6830a(C0358h c0358h, C1478s c1478s, int i8) {
                PlayerActivity.m28628y(this.f32731a, c0358h, c1478s, i8);
            }
        });
        this.f25190s1 = c1476q;
        this.f25185r1.m20945l(new C1947b(c1647jM7759a, c1476q, c1476q, 10));
        this.f25185r1.setAdapter(this.f25190s1);
        if (z8) {
            this.f25200u1.animate().alpha(1.0f).scaleY(1.0f).setDuration(300L).setInterpolator(new OvershootInterpolator()).setListener(new C5739o());
        }
        int iM28654J1 = (this.f25018J2 && (nVar == AbstractC1641d.n.FOLLOWED || nVar == AbstractC1641d.n.GAME)) ? m28654J1(arrayList, m28762x2().m1575k()) : 0;
        if (this.f25215x1.m6854o() != null && this.f25215x1.m6850i() == 0) {
            if (this.f25215x1.m6855p().size() > 0 && !this.f25215x1.m6844c()) {
                this.f25190s1.m6828t0(this.f25215x1.m6855p());
                arrayList = this.f25215x1.m6855p();
                this.f25215x1.m6860u();
            }
            iM28654J1 = m28654J1(arrayList, this.f25215x1.m6854o());
            this.f25215x1.m6865z(null);
            this.f25215x1.m6843b(false);
        }
        if (arrayList.size() > 0) {
            new Handler().postDelayed(new RunnableC5717H(this.f25185r1, iM28654J1), arrayList.size() > 50 ? 200 : 100);
        }
        for (int i8 = 0; i8 < this.f25195t1.getChildCount(); i8++) {
            View childAt = this.f25195t1.getChildAt(i8);
            if (i8 == this.f25215x1.m6851j()) {
                ((ImageView) childAt).setImageDrawable(this.f25188s.getResources().getDrawable(AbstractC5841m.f25768u));
            } else {
                ((ImageView) childAt).setImageDrawable(this.f25188s.getResources().getDrawable(AbstractC5841m.f25770w));
            }
        }
    }

    /* JADX INFO: renamed from: E1 */
    void m28640E1() {
        final C0358h c0358hM1575k = m28762x2().m1575k();
        if (c0358hM1575k == null) {
            return;
        }
        m28727h3();
        this.f25223z.setText(c0358hM1575k.m1531j());
        this.f25218y.setText(c0358hM1575k.m1488J() == null ? "" : c0358hM1575k.m1488J().replace("\n", ""));
        if (c0358hM1575k.m1480F() != null && c0358hM1575k.m1551t() != null) {
            this.f25213x.setText(AbstractC7434a.f32296a.m35033c(this.f25188s, c0358hM1575k, c0358hM1575k.m1484H()));
        } else if (this.f24975B != c0358hM1575k.m1561y()) {
            this.f25213x.setText("");
        }
        m28756u3();
        AbstractC7434a.f32296a.m35034e(this.f25188s, c0358hM1575k, new InterfaceC7442i() { // from class: v6.U
            @Override // p433u6.InterfaceC7442i
            /* JADX INFO: renamed from: a */
            public final void mo35094a(C7436c c7436c) {
                PlayerActivity.m28613s0(this.f32713a, c0358hM1575k, c7436c);
            }
        });
    }

    /* JADX INFO: renamed from: E2 */
    void m28641E2(C7799k c7799k) {
        String str;
        if (c7799k == null) {
            return;
        }
        if (m28715d3()) {
            String string = this.f25075V.getText().toString();
            if (string.contains("@" + c7799k.m36311i())) {
                return;
            }
            if (string.length() == 0) {
                str = "@" + c7799k.m36311i() + " ";
            } else if (string.endsWith(" ")) {
                str = string + "@" + c7799k.m36311i();
            } else {
                str = string + " @" + c7799k.m36311i();
            }
            this.f25075V.setText(str);
        } else {
            m28662L1(false);
            if (this.f25075V.getText().length() == 0) {
                this.f25075V.setText("@" + c7799k.m36311i() + " ");
            }
        }
        EditText editText = this.f25075V;
        editText.setSelection(editText.getText().length());
    }

    /* JADX INFO: renamed from: E3 */
    boolean m28642E3() {
        return m28724g3() || m28682S2() || m28715d3() || m28718e3() || m28697X2() || m28712c3() || m28700Y2() || m28721f3();
    }

    /* JADX INFO: renamed from: F2 */
    protected void m28643F2(C0353c c0353c) {
        C0359i c0359iM28638D2 = m28638D2(c0353c.m1444c());
        if (c0359iM28638D2.m1568d() != null) {
            if (c0359iM28638D2.m1570f() == null) {
                c0359iM28638D2.m1580p(c0353c);
            } else {
                if (c0353c.m1442a() > -1) {
                    c0359iM28638D2.m1570f().m1447f(c0353c.m1442a());
                }
                if (c0353c.m1443b() > -1) {
                    c0359iM28638D2.m1570f().m1448g(c0353c.m1443b());
                }
                if (c0353c.m1445d() > -1) {
                    c0359iM28638D2.m1570f().m1449h(c0353c.m1445d());
                }
                if (c0353c.m1446e() > -1) {
                    c0359iM28638D2.m1570f().m1450i(c0353c.m1446e());
                }
            }
            if (c0353c.m1442a() == 1) {
                m28754t3(c0359iM28638D2.m1568d(), getString(AbstractC5844p.f26104f));
            }
            if (c0353c.m1446e() == 1) {
                m28754t3(c0359iM28638D2.m1568d(), getString(AbstractC5844p.f26124k));
            }
        }
    }

    /* JADX INFO: renamed from: F3 */
    boolean m28644F3() {
        boolean z8 = this.f25118d3;
        if (z8 && !this.f25128f3) {
            return true;
        }
        if (z8 && this.f25128f3 && this.f25150k0.getVisibility() == 8) {
            return true;
        }
        if (this.f25118d3 && this.f25128f3) {
            this.f25150k0.getVisibility();
        }
        return false;
    }

    @InterfaceC6147m
    public void FavoriteChanged(C1757c c1757c) {
        C1479t c1479t;
        int i8 = C5748x.f25303d[c1757c.m8383a().ordinal()];
        if (i8 != 1) {
            if (i8 == 2 && (c1479t = this.f25215x1) != null && c1479t.m6842a() == AbstractC1641d.n.FOLLOWED_GAMES) {
                m28728i1(this.f25215x1.m6842a(), false, null);
                return;
            }
            return;
        }
        C1479t c1479t2 = this.f25215x1;
        if (c1479t2 == null || c1479t2.m6842a() != AbstractC1641d.n.FOLLOWED) {
            return;
        }
        m28728i1(this.f25215x1.m6842a(), false, null);
    }

    /* JADX INFO: renamed from: G1 */
    protected void m28645G1(C0351a c0351a) {
        C0359i c0359iM28638D2;
        if (this.f25166n2 == AbstractC1641d.h.DO_NOTHING || c0351a == null || c0351a.m1436b() == null || (c0359iM28638D2 = m28638D2(c0351a.m1436b())) == null || c0359iM28638D2.m1568d() == null) {
            return;
        }
        c0359iM28638D2.m1568d().m36185P(c0351a.m1435a(), this.f25166n2);
    }

    /* JADX INFO: renamed from: G2 */
    protected void m28646G2(C0355e c0355e) {
        try {
            final C0359i c0359iM28638D2 = m28638D2(c0355e.m1466c());
            if (c0359iM28638D2 == null) {
                return;
            }
            if (c0359iM28638D2.m1573i() != null && c0359iM28638D2.m1575k() != null && c0359iM28638D2.m1575k().m1531j() != null) {
                c0359iM28638D2.m1573i().setCustomErrorMessage(getString(AbstractC5844p.f26153r0, c0359iM28638D2.m1575k().m1531j(), c0355e.m1465b()));
            }
            m28681S1(c0359iM28638D2);
            AbstractC0270a.m1155w(getApplicationContext(), Long.parseLong(c0355e.m1464a()), new InterfaceC1613C() { // from class: v6.l0
                @Override // p115M6.InterfaceC1613C
                /* JADX INFO: renamed from: a */
                public final void mo87a(Exception exc, Object obj) {
                    PlayerActivity.m28584i(this.f32770a, c0359iM28638D2, exc, (C5675j) obj);
                }
            });
        } catch (NumberFormatException e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: G3 */
    void m28647G3() {
        PlayerControlView playerControlView;
        if (!this.f25125f0 || (playerControlView = this.f25120e0) == null) {
            return;
        }
        playerControlView.m20131v0();
    }

    /* JADX INFO: renamed from: H1 */
    void m28648H1() {
        if (this.f25123e3) {
            ExoPlayer exoPlayer = (ExoPlayer) this.f25115d0.getPlayer();
            ExoPlayer exoPlayer2 = (ExoPlayer) this.f25150k0.getPlayer();
            exoPlayer.mo19384f(this.f25143i3);
            exoPlayer2.mo19384f(this.f25148j3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: H2 */
    public void m28649H2(boolean z8) {
        if (this.f25198u.getVisibility() != 8) {
            this.f25198u.setVisibility(8);
            InputMethodManager inputMethodManager = (InputMethodManager) this.f25188s.getSystemService("input_method");
            if (inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(this.f25080W.getWindowToken(), 0);
            }
            this.f25080W.setText("");
            this.f25080W.clearFocus();
            ((RelativeLayout.LayoutParams) this.f25198u.getLayoutParams()).bottomMargin = AbstractC1639b0.m7723d(150, getApplicationContext());
            return;
        }
        AbstractC1638b.m7719a(this.f25188s, "search_stream");
        ((TextView) this.f25198u.findViewById(AbstractC5842n.f25799I0)).setVisibility(0);
        this.f25198u.setVisibility(0);
        this.f25080W.requestFocus();
        if (z8) {
            m28719f1();
        }
        if (this.f24993E2 && z8) {
            ((RelativeLayout.LayoutParams) this.f25198u.getLayoutParams()).bottomMargin = AbstractC1639b0.m7723d(250, getApplicationContext());
            this.f25080W.post(new Runnable() { // from class: v6.A
                @Override // java.lang.Runnable
                public final void run() {
                    PlayerActivity.m28609r(this.f32630n);
                }
            });
        }
    }

    /* JADX INFO: renamed from: H3 */
    void m28650H3() {
        HandlerC5724O handlerC5724O;
        if (!this.f25152k2 || (handlerC5724O = this.f24986D0) == null) {
            return;
        }
        handlerC5724O.removeMessages(10005);
        this.f24986D0.removeMessages(10006);
        m28753t2();
        m28750s2();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: I1 */
    public void m28651I1() {
        AbstractC1638b.m7719a(this.f25188s, "save_position_for_vod");
        if (m28762x2().m1575k().m1557w() == AbstractC1641d.g.VOD) {
            return;
        }
        AbstractC0270a.m1130B(this.f25188s, m28762x2().m1575k().m1561y() + "", "", "archive", new InterfaceC1613C() { // from class: v6.z
            @Override // p115M6.InterfaceC1613C
            /* JADX INFO: renamed from: a */
            public final void mo87a(Exception exc, Object obj) {
                PlayerActivity.m28593m(this.f32839a, exc, (C5675j) obj);
            }
        });
    }

    /* JADX INFO: renamed from: I2 */
    void m28652I2(ImageView imageView) {
        imageView.setVisibility(8);
        ComponentCallbacks2C4420d.m23174z(this.f25188s).m23331o(imageView);
    }

    /* JADX INFO: renamed from: I3 */
    void mo28653I3(C0359i c0359i) {
        try {
            C0358h c0358hM1575k = c0359i.m1575k();
            if (c0358hM1575k.m1529i() != AbstractC1641d.n.LIVE_CHANNEL_HISTORY && this.f25043O2) {
                AbstractC7441h.f32370a.m35087f(this.f25188s, c0358hM1575k.m1561y());
            }
            if (c0358hM1575k.m1502Q().size() > 0) {
                String strM28523B2 = m28523B2(c0358hM1575k, "");
                if (strM28523B2.isEmpty()) {
                    c0359i.m1573i().setCustomErrorMessage(getString(AbstractC5844p.f26157s0));
                    return;
                }
                c0359i.m1575k().m1477D0();
                Uri uri = Uri.parse(strM28523B2);
                AbstractC1622L.m7626b("S0undTV", new C5737m());
                C7843A c7843aM36599a = new C7843A.c().m36604f(uri).m36600b(C8011i.f35494c).m36599a();
                if (c0359i.m1572h() != null) {
                    if (c0359i.m1576l() == C0359i.b.MAIN) {
                        String strM1612a = "?";
                        ArrayList arrayListM1502Q = c0358hM1575k.m1502Q();
                        int size = arrayListM1502Q.size();
                        int i8 = 0;
                        while (i8 < size) {
                            Object obj = arrayListM1502Q.get(i8);
                            i8++;
                            C0362l c0362l = (C0362l) obj;
                            if (c0362l.m1613b().equals(strM28523B2)) {
                                strM1612a = c0362l.m1612a();
                            }
                        }
                        C8010h.m37560h("player prepare, quality " + strM1612a + ", playlist from " + uri.getHost());
                    }
                    c0359i.m1572h().mo36785d0(c7843aM36599a);
                    c0359i.m1572h().mo19375a();
                    c0359i.m1572h().mo36786g();
                    Log.d("PlayerActivity", "startStream: play()");
                }
            }
        } catch (IllegalStateException e9) {
            e = e9;
            AbstractC1642e.m7753b(e);
            e.printStackTrace();
        } catch (NullPointerException e10) {
            e = e10;
            AbstractC1642e.m7753b(e);
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: J1 */
    int m28654J1(ArrayList arrayList, C0358h c0358h) {
        String strM1551t;
        String strM1551t2;
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            AbstractC1641d.b bVarM1527h = c0358h.m1527h();
            AbstractC1641d.b bVar = AbstractC1641d.b.STREAM;
            if (bVarM1527h == bVar) {
                strM1551t = ((C0358h) arrayList.get(i8)).m1531j();
                strM1551t2 = c0358h.m1531j();
            } else {
                strM1551t = "";
                strM1551t2 = "";
            }
            AbstractC1641d.b bVarM1527h2 = c0358h.m1527h();
            AbstractC1641d.b bVar2 = AbstractC1641d.b.GAME;
            if (bVarM1527h2 == bVar2) {
                strM1551t = ((C0358h) arrayList.get(i8)).m1551t();
                strM1551t2 = c0358h.m1551t();
            }
            if (strM1551t.equals(strM1551t2)) {
                try {
                    int iM7724e = c0358h.m1527h() == bVar ? AbstractC1639b0.m7724e(178, this.f25139h4) : 0;
                    if (c0358h.m1527h() == bVar2) {
                        iM7724e = AbstractC1639b0.m7724e(79, this.f25139h4);
                    }
                    int i9 = (this.f25139h4.widthPixels / 2) - (iM7724e / 2);
                    if (this.f25185r1.getLayoutManager() != null) {
                        ((LinearLayoutManager) this.f25185r1.getLayoutManager()).m20786G2(i8, i9);
                    }
                } catch (Exception e9) {
                    AbstractC1642e.m7753b(e9);
                    e9.printStackTrace();
                }
                return i8;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: J2 */
    void m28655J2() {
        PlayerControlView playerControlView = this.f25120e0;
        if (playerControlView != null) {
            playerControlView.m20124e0();
        }
    }

    /* JADX INFO: renamed from: J3 */
    void mo28656J3(final C0359i c0359i, boolean z8) {
        String str;
        if (c0359i == null || c0359i.m1575k() != null) {
            Log.d("PlayerActivity", "Start Stream for " + c0359i.m1575k().m1531j());
            C0359i.b bVarM1576l = c0359i.m1576l();
            C0359i.b bVar = C0359i.b.MAIN;
            final boolean z9 = bVarM1576l == bVar;
            if (z9) {
                C8010h.m37556d(c0359i.m1575k().m1531j());
            }
            C8004b.m37527i();
            AbstractC1638b.m7719a(this.f25188s, "start_stream");
            this.f25136h1 = false;
            m28671O1(c0359i);
            if (this.f25161m2 && z8) {
                mo28672P1(c0359i, false);
            }
            if (c0359i.m1576l() == bVar) {
                m28711c2();
            }
            if (c0359i.m1572h() != null) {
                c0359i.m1572h().stop();
                c0359i.m1572h().mo36793o();
            }
            if (c0359i.m1573i() != null) {
                c0359i.m1573i().setCustomErrorMessage(null);
                C1581p.m7411a(c0359i.m1573i());
            }
            final C0358h c0358hM1575k = c0359i.m1575k();
            if (c0358hM1575k.m1559x() == null) {
                if (z9) {
                    C8010h.m37560h("qualities not preloaded on the stream, loading them");
                }
                C0737e c0737e = new C0737e(getApplicationContext(), c0358hM1575k.m1474C(), c0358hM1575k.m1557w(), new C0737e.b() { // from class: v6.B
                    @Override // p061G6.C0737e.b
                    /* JADX INFO: renamed from: a */
                    public final void mo3457a(ArrayList arrayList, String str2) {
                        PlayerActivity.m28547M(this.f32632a, z9, c0358hM1575k, c0359i, arrayList, str2);
                    }
                });
                c0737e.m3483z(Boolean.valueOf(this.f25028L2));
                c0737e.m3482h();
                return;
            }
            if (z9) {
                long jM1555v = c0358hM1575k.m1555v();
                StringBuilder sb = new StringBuilder();
                sb.append("using the qualities preloaded on the stream, no stream URL request, ");
                if (jM1555v == -1) {
                    str = "expiry unknown";
                } else {
                    str = "token expires in " + (jM1555v - TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis())) + "s";
                }
                sb.append(str);
                C8010h.m37560h(sb.toString());
            }
            mo28653I3(c0359i);
        }
    }

    /* JADX INFO: renamed from: K0 */
    void m28657K0() {
        if (this.f25175p1) {
            if (this.f24974A3.equals("h:mm a")) {
                this.f25180q1 = "h:mm";
            } else {
                this.f25180q1 = this.f24974A3;
            }
        }
        if (this.f25217x3 && (this.f25222y3 || this.f24984C3 || this.f25227z3)) {
            this.f25034M3.setVisibility(0);
        }
        if (this.f25217x3) {
            if (this.f25222y3) {
                this.f25039N3.setVisibility(0);
            }
            if (this.f25227z3) {
                this.f25049P3.setVisibility(0);
            }
            if (this.f24984C3) {
                this.f25044O3.setVisibility(0);
            }
            this.f25049P3.setFormat12Hour(this.f24979B3);
            this.f25049P3.setFormat24Hour(this.f24979B3);
            this.f25054Q3.setFormat12Hour(this.f24974A3);
            this.f25054Q3.setFormat24Hour(this.f24974A3);
            if (this.f24989D3) {
                try {
                    this.f25059R3.setVisibility(0);
                    this.f25074U3.setText(this.f25004G3);
                    this.f25089X3.setFormat24Hour(this.f24974A3);
                    this.f25089X3.setFormat12Hour(this.f24974A3);
                    this.f25089X3.setTimeZone(this.f25019J3);
                } catch (Exception e9) {
                    new C0416b(getApplicationContext(), getString(AbstractC5844p.f26032I1, 1), new C0429o(20.0f, 5, 4000L), 1);
                    e9.printStackTrace();
                    AbstractC1642e.m7753b(e9);
                }
            }
            if (this.f24994E3) {
                try {
                    this.f25064S3.setVisibility(0);
                    this.f25079V3.setText(this.f25009H3);
                    this.f25094Y3.setFormat24Hour(this.f24974A3);
                    this.f25094Y3.setFormat12Hour(this.f24974A3);
                    this.f25094Y3.setTimeZone(this.f25024K3);
                } catch (Exception e10) {
                    new C0416b(getApplicationContext(), getString(AbstractC5844p.f26032I1, 2), new C0429o(20.0f, 5, 4000L), 1);
                    e10.printStackTrace();
                    AbstractC1642e.m7753b(e10);
                }
            }
            if (this.f24999F3) {
                try {
                    this.f25069T3.setVisibility(0);
                    this.f25084W3.setText(this.f25014I3);
                    this.f25099Z3.setFormat24Hour(this.f24974A3);
                    this.f25099Z3.setFormat12Hour(this.f24974A3);
                    this.f25099Z3.setTimeZone(this.f25029L3);
                } catch (Exception e11) {
                    new C0416b(getApplicationContext(), getString(AbstractC5844p.f26032I1, 3), new C0429o(20.0f, 5, 4000L), 1);
                    e11.printStackTrace();
                    AbstractC1642e.m7753b(e11);
                }
            }
        }
    }

    /* JADX INFO: renamed from: K1 */
    void m28658K1(C0358h c0358h, int i8) {
        try {
            int i9 = c0358h.m1527h() == AbstractC1641d.b.STREAM ? 356 : 0;
            if (c0358h.m1527h() == AbstractC1641d.b.GAME) {
                i9 = 158;
            }
            int i10 = (this.f25139h4.widthPixels / 2) - ((int) (((double) i9) * 0.75d));
            if (this.f25185r1.getLayoutManager() != null) {
                ((LinearLayoutManager) this.f25185r1.getLayoutManager()).m20786G2(i8, i10);
            }
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: K2 */
    public void m28659K2() {
        getWindow().getDecorView().setSystemUiVisibility(2823);
    }

    /* JADX INFO: renamed from: K3 */
    void m28660K3() {
        if (!m28694W2() || this.f25203v.getVisibility() != 8 || this.f25200u1.getVisibility() != 8 || m28688U2() || m28718e3() || m28724g3()) {
            return;
        }
        C0359i c0359iM28762x2 = m28762x2();
        C0359i c0359iM28765y2 = m28765y2();
        float fMo19406z = c0359iM28762x2.m1572h().mo19406z();
        float fMo19406z2 = c0359iM28765y2.m1572h().mo19406z();
        this.f25102a2 = new ArrayList();
        PlayerView playerViewM1573i = c0359iM28762x2.m1573i();
        PlayerView playerViewM1573i2 = c0359iM28765y2.m1573i();
        playerViewM1573i.setCustomErrorMessage(null);
        playerViewM1573i2.setCustomErrorMessage(null);
        C1581p.m7411a(playerViewM1573i);
        C1581p.m7411a(playerViewM1573i2);
        playerViewM1573i.setPlayer(null);
        playerViewM1573i2.setPlayer(null);
        playerViewM1573i.setPlayer(c0359iM28765y2.m1572h());
        playerViewM1573i2.setPlayer(c0359iM28762x2.m1572h());
        c0359iM28762x2.m1585u(C0359i.b.MULTIVIEW);
        c0359iM28765y2.m1585u(C0359i.b.MAIN);
        c0359iM28762x2.m1583s(null);
        c0359iM28765y2.m1583s(null);
        c0359iM28762x2.m1583s(playerViewM1573i2);
        c0359iM28765y2.m1583s(playerViewM1573i);
        this.f25102a2.add(c0359iM28765y2);
        this.f25102a2.add(c0359iM28762x2);
        c0359iM28765y2.m1572h().mo19384f(fMo19406z);
        c0359iM28762x2.m1572h().mo19384f(fMo19406z2);
        this.f24995F.setAdapter(c0359iM28765y2.m1568d());
        if (this.f25212w3) {
            this.f25000G.setAdapter(c0359iM28762x2.m1568d());
            ChatRecyclerView chatRecyclerViewM1571g = c0359iM28762x2.m1571g();
            c0359iM28762x2.m1581q(c0359iM28765y2.m1571g());
            c0359iM28765y2.m1581q(chatRecyclerViewM1571g);
        }
        this.f25197t3 = false;
    }

    /* JADX INFO: renamed from: L0 */
    void m28661L0() {
        if (this.f25118d3) {
            if (this.f25040O.getVisibility() == 8) {
                this.f25040O.setVisibility(0);
            }
            if (this.f25123e3) {
                this.f25040O.setImageResource(AbstractC5841m.f25730A);
            } else {
                this.f25040O.setImageResource(AbstractC5841m.f25773z);
            }
        }
    }

    /* JADX INFO: renamed from: L1 */
    void m28662L1(final boolean z8) {
        if (!AbstractC1640c.f7086g) {
            new C0416b(getApplicationContext(), getResources().getString(AbstractC5844p.f26097d0), new C0429o(20.0f, 5, 4000L), 1);
            return;
        }
        if (this.f25161m2 && m28762x2().m1569e().m36260q()) {
            C0359i c0359iM28762x2 = m28762x2();
            if (c0359iM28762x2.m1570f() == null || c0359iM28762x2.m1570f().m1443b() != 1) {
                this.f25075V.setEnabled(true);
                this.f25075V.setText("");
                m28743o3(z8);
            } else {
                AbstractC0270a.m1145m(this.f25188s, c0359iM28762x2.m1575k().m1561y() + "", new InterfaceC1613C() { // from class: v6.F
                    @Override // p115M6.InterfaceC1613C
                    /* JADX INFO: renamed from: a */
                    public final void mo87a(Exception exc, Object obj) {
                        PlayerActivity.m28522B0(this.f32657a, z8, exc, (C5675j) obj);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: L2 */
    void m28663L2() {
        if (this.f25130g0 == null) {
            C8008f.a aVar = new C8008f.a();
            C2398o c2398o = new C2398o(this.f25188s, m28676Q2() ? aVar : new C2384a.b());
            this.f25140i0 = c2398o;
            m28759v3(c2398o);
            C2515j c2515jM11993a = new C2515j.b(this.f25188s).m11993a();
            this.f25135h0 = c2515jM11993a;
            c2515jM11993a.mo11966a(this.f24986D0, new InterfaceC2509d.b() { // from class: v6.h0
                @Override // p181U0.InterfaceC2509d.b
                /* JADX INFO: renamed from: N */
                public final void mo3873N(int i8, long j8, long j9) {
                    PlayerActivity.m28608q0(this.f32758n, i8, j8, j9);
                }
            });
            C8009g.b bVar = new C8009g.b(new HlsMediaSource.Factory(AbstractC1622L.m7626b("S0undTV", new C5726b())).m19555n(new C8005c()));
            new C2515j.b(this.f25188s).m11993a();
            ExoPlayer exoPlayerM19139g = new ExoPlayer.C3843b(this.f25188s, bVar).m19141i(this.f25140i0).m19140h(this.f25135h0).m19139g();
            this.f25130g0 = exoPlayerM19139g;
            exoPlayerM19139g.mo19359J(true);
            this.f25130g0.mo19130y(new C8010h.a());
            if (m28676Q2()) {
                this.f25159m0 = new C8007e(this.f25130g0, aVar);
            }
        }
        if (this.f25145j0 == null) {
            C8008f.a aVar2 = new C8008f.a();
            C2398o c2398o2 = new C2398o(this.f25188s, m28676Q2() ? aVar2 : new C2384a.b());
            this.f25155l0 = c2398o2;
            m28759v3(c2398o2);
            ExoPlayer exoPlayerM19139g2 = new ExoPlayer.C3843b(this.f25188s, new C8009g.b(new HlsMediaSource.Factory(AbstractC1622L.m7626b("S0undTV", new C5727c())).m19555n(new C8005c()))).m19141i(this.f25155l0).m19139g();
            this.f25145j0 = exoPlayerM19139g2;
            exoPlayerM19139g2.mo19359J(true);
            this.f25145j0.mo19384f(0.0f);
            if (m28676Q2()) {
                this.f25164n0 = new C8007e(this.f25145j0, aVar2);
            }
        }
        if (this.f25184r0 == null) {
            C8008f.a aVar3 = new C8008f.a();
            this.f25174p0 = new C2398o(this.f25188s, aVar3);
            C7859Q.c cVar = new C7859Q.c(this.f25188s);
            int[] iArr = AbstractC1640c.f7073W;
            this.f25174p0.mo11211n(cVar.mo11258Q(iArr[0], iArr[1]).mo11254J());
            ExoPlayer exoPlayerM19139g3 = new ExoPlayer.C3843b(this.f25188s, new HlsMediaSource.Factory(AbstractC1622L.m7626b("S0undTV", new C5728d())).m19555n(new C8005c())).m19141i(this.f25174p0).m19139g();
            this.f25184r0 = exoPlayerM19139g3;
            exoPlayerM19139g3.mo19359J(true);
            this.f25169o0 = new C8007e(this.f25184r0, aVar3);
            this.f25184r0.mo19130y(new C5729e());
        }
        m28762x2().m1582r(this.f25130g0);
        m28765y2().m1582r(this.f25145j0);
    }

    @InterfaceC6147m
    public void LiveHistoryRemovedChannel(C1758d c1758d) {
        C1476q c1476q = this.f25190s1;
        if (c1476q != null) {
            c1476q.m6827s0(c1758d.m8385a());
        }
    }

    /* JADX INFO: renamed from: M0 */
    void m28664M0() {
        this.f25206v2 = AbstractC1641d.r.values()[this.f25196t2];
        this.f25088X2 = new C5720K(this.f25113c3, this.f25108b3);
        C5716G c5716g = new C5716G(this.f25047P1, this.f25052Q1, this.f25057R1, this.f25147j2);
        this.f25093Y2 = c5716g;
        this.f25103a3 = new C5719J(c5716g, this.f25088X2);
        this.f25098Z2 = new C5721L();
        m28550O0();
        if (this.f25191s2 && this.f25147j2) {
            AbstractC1641d.r rVar = this.f25206v2;
            this.f25201u2 = rVar;
            this.f25103a3.m28802h(rVar);
        }
        if (this.f25191s2 && !this.f25147j2) {
            this.f25201u2 = this.f25206v2;
        }
        if (!this.f25221y2) {
            this.f25061S0.setVisibility(0);
        }
        if (!this.f25152k2) {
            this.f25060S.setVisibility(8);
        }
        if (this.f25152k2 && this.f25157l2) {
            m28734k1();
        }
        if (this.f25023K2 && this.f25152k2) {
            this.f25046P0.setVisibility(0);
        }
        if (!this.f24993E2) {
            this.f25080W.setInputType(0);
            this.f25075V.setInputType(0);
        }
        if (this.f25165n1) {
            getWindow().addFlags(128);
        }
        m28543J0(this.f25186r2);
        m28661L0();
        m28657K0();
        m28548N0();
        m28541I0();
    }

    /* JADX INFO: renamed from: M1 */
    void m28665M1() {
        String strM1488J = m28762x2().m1575k().m1557w() == AbstractC1641d.g.VOD ? m28762x2().m1575k().m1488J() : "";
        this.f25223z.setText(m28762x2().m1575k().m1531j());
        this.f25218y.setText(strM1488J);
        this.f25213x.setText("");
        this.f25203v.animate().alpha(1.0f).setDuration(this.f25109b4).setListener(new C5747w());
    }

    /* JADX INFO: renamed from: M2 */
    void mo28666M2() {
        this.f25115d0.setPlayer(this.f25130g0);
        this.f25115d0.setUseController(false);
        this.f25115d0.setShowBuffering(2);
        this.f25115d0.setErrorMessageProvider(new C1620J(this, 3, this.f25033M2));
        this.f25115d0.findViewById(AbstractC1259x.f5029n).setScaleX(2.0f);
        this.f25115d0.findViewById(AbstractC1259x.f5029n).setScaleY(2.0f);
        ProgressBar progressBar = (ProgressBar) this.f25115d0.findViewById(AbstractC1259x.f5021f);
        int iM7697j = new C1635Z(getApplicationContext()).m7697j(AbstractC1641d.p.BRIGHT);
        progressBar.setIndeterminateTintList(ColorStateList.valueOf(iM7697j));
        progressBar.setScaleX(1.5f);
        progressBar.setScaleY(1.5f);
        this.f25150k0.setPlayer(this.f25145j0);
        this.f25150k0.setUseController(false);
        this.f25150k0.setShowBuffering(2);
        this.f25150k0.setErrorMessageProvider(new C1620J(this, 3, this.f25033M2));
        this.f25150k0.findViewById(AbstractC1259x.f5029n).setScaleX(2.0f);
        this.f25150k0.findViewById(AbstractC1259x.f5029n).setScaleY(2.0f);
        ProgressBar progressBar2 = (ProgressBar) this.f25150k0.findViewById(AbstractC1259x.f5021f);
        progressBar2.setIndeterminateTintList(ColorStateList.valueOf(iM7697j));
        progressBar2.setScaleX(1.5f);
        progressBar2.setScaleY(1.5f);
        m28762x2().m1583s(this.f25115d0);
        m28765y2().m1583s(this.f25150k0);
    }

    /* JADX INFO: renamed from: M3 */
    void m28667M3() {
        if (this.f25195t1.getChildCount() > 0) {
            this.f25195t1.removeAllViews();
        }
        if (this.f25195t1.getChildCount() == 0) {
            for (int i8 = 0; i8 < this.f25215x1.f6126a.size(); i8++) {
                ImageView imageView = new ImageView(this);
                imageView.setImageResource(AbstractC5841m.f25770w);
                imageView.setPadding(4, 4, 4, 4);
                imageView.setLayoutParams(new RelativeLayout.LayoutParams(40, 40));
                this.f25195t1.addView(imageView);
            }
        }
    }

    /* JADX INFO: renamed from: N1 */
    void m28668N1() {
        ExoPlayer exoPlayer;
        if (!this.f25123e3 && (exoPlayer = this.f25184r0) != null) {
            exoPlayer.mo19384f(0.0f);
            return;
        }
        ExoPlayer exoPlayer2 = this.f25184r0;
        if (exoPlayer2 != null) {
            exoPlayer2.mo19384f(1.0f);
        }
        ExoPlayer exoPlayer3 = (ExoPlayer) this.f25115d0.getPlayer();
        ExoPlayer exoPlayer4 = (ExoPlayer) this.f25150k0.getPlayer();
        if (exoPlayer3 == null || exoPlayer4 == null) {
            return;
        }
        this.f25143i3 = exoPlayer3.mo19406z();
        this.f25148j3 = exoPlayer4.mo19406z();
        if (this.f25143i3 > 0.0f) {
            exoPlayer3.mo19384f(0.25f);
        }
        if (this.f25148j3 > 0.0f) {
            exoPlayer4.mo19384f(0.25f);
        }
    }

    /* JADX INFO: renamed from: N2 */
    void m28669N2(LineChart lineChart) {
        lineChart.getDescription().m35498g(false);
        C7720e legend = lineChart.getLegend();
        legend.m35499h(-1);
        legend.m35500i(11.0f);
        legend.m35518M(7.0f);
        legend.m35519N(6.0f);
        legend.m35521P(C7720e.e.TOP);
        legend.m35520O(C7720e.c.LEFT);
        lineChart.setMinOffset(2.0f);
        lineChart.setTouchEnabled(false);
        lineChart.setDragEnabled(false);
        lineChart.setScaleEnabled(false);
        lineChart.setDrawGridBackgroundEnabled(false);
        lineChart.setPinchZoomEnabled(false);
        lineChart.setVisibleXRangeMaximum(50.0f);
        lineChart.setBackgroundColor(0);
        lineChart.getXAxis().m35498g(false);
        C7723h xAxis = lineChart.getXAxis();
        xAxis.m35471X(false);
        xAxis.m35470W(false);
        xAxis.m35554i0(true);
        xAxis.m35559n0(C7723h.a.BOTTOM);
        xAxis.m35498g(true);
        C7724i axisRight = lineChart.getAxisRight();
        axisRight.m35471X(false);
        axisRight.m35466S(0.0f);
        axisRight.m35465R(7.0f);
        axisRight.m35470W(false);
        axisRight.m35498g(true);
        C7724i axisLeft = lineChart.getAxisLeft();
        axisLeft.m35498g(true);
        axisLeft.m35471X(false);
        axisLeft.m35469V(false);
        axisLeft.m35466S(0.0f);
        axisLeft.m35573p0(25.0f);
        axisLeft.m35476c0(3);
        axisLeft.m35474a0(654311423);
        axisLeft.m35475b0(0.5f);
        axisLeft.m35480o(6.0f, 6.0f, 0.0f);
        lineChart.setData(new C7774j());
    }

    /* JADX INFO: renamed from: N3 */
    void m28670N3(C0358h c0358h) {
        if (this.f25195t1.getChildCount() > 0) {
            this.f25195t1.removeAllViews();
        }
        if (this.f25195t1.getChildCount() == 0) {
            if (this.f25215x1.m6847f()) {
                try {
                    C5675j c5675jM1150r = AbstractC0270a.m1150r(this.f25188s, c0358h.m1553u(), "");
                    if (c5675jM1150r != null) {
                        if (c5675jM1150r.m28317B("data").m28182l().size() == 0) {
                            this.f25215x1.m6859t();
                        } else {
                            ArrayList arrayList = this.f25215x1.f6127b;
                            AbstractC1641d.n nVar = AbstractC1641d.n.GAME_LANGUAGE;
                            if (!arrayList.contains(nVar)) {
                                if (this.f25215x1.m6857r()) {
                                    this.f25215x1.f6127b.add(0, nVar);
                                } else {
                                    this.f25215x1.f6127b.add(1, nVar);
                                }
                            }
                        }
                    }
                } catch (Exception e9) {
                    AbstractC1642e.m7753b(e9);
                    e9.printStackTrace();
                    this.f25215x1.m6859t();
                }
            }
            for (int i8 = 0; i8 < this.f25215x1.f6127b.size(); i8++) {
                if (i8 != 1 || this.f25215x1.m6858s()) {
                    ImageView imageView = new ImageView(this);
                    imageView.setImageResource(AbstractC5841m.f25770w);
                    imageView.setPadding(4, 4, 4, 4);
                    imageView.setLayoutParams(new RelativeLayout.LayoutParams(40, 40));
                    this.f25195t1.addView(imageView);
                }
            }
        }
    }

    /* JADX INFO: renamed from: O1 */
    void m28671O1(C0359i c0359i) {
        if (c0359i.m1575k() == null) {
            return;
        }
        C0359i.b bVarM1576l = c0359i.m1576l();
        C0359i.b bVar = C0359i.b.MAIN;
        if (bVarM1576l == bVar) {
            m28727h3();
        }
        if (c0359i.m1575k().m1523f() == null || c0359i.m1575k().m1523f().length() <= 0) {
            return;
        }
        ImageView imageView = c0359i.m1576l() == bVar ? this.f24985D : this.f24990E;
        if (imageView.getVisibility() == 8) {
            imageView.setAlpha(1.0f);
            imageView.setVisibility(0);
        }
        ((C4450n) ((C4450n) ComponentCallbacks2C4420d.m23174z(this.f25188s).mo7843u(c0359i.m1575k().m1523f()).mo7785a(new C6471h().mo7797i0(new C6626b(AbstractC1640c.f7059I))).mo7794h(AbstractC2441l.f10268d)).mo7800k0(true)).m23322B0(imageView);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: P1 */
    public void mo28672P1(C0359i c0359i, boolean z8) {
        if (c0359i == null) {
            return;
        }
        try {
            if (c0359i.m1568d() != null) {
                c0359i.m1568d().m36184O();
            }
            C7790b c7790b = new C7790b(this.f25188s, this.f25067T1.m1439c(), this.f25053Q2[1], new C5732h());
            c0359i.m1578n(c7790b);
            if (this.f25093Y2.f25245q) {
                c7790b.m36187T(true);
            }
            if (c0359i.m1576l() == C0359i.b.MAIN && !this.f25197t3) {
                this.f24995F.setAdapter(c7790b);
            }
            if (c0359i.m1576l() == C0359i.b.MULTIVIEW && this.f25212w3) {
                this.f25000G.setAdapter(c7790b);
            }
            String strM1531j = c0359i.m1575k().m1531j();
            String string = getString(AbstractC5844p.f26132m, strM1531j);
            int iIndexOf = string.indexOf(strM1531j);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(AbstractC0274b.m1180c(this.f25188s, AbstractC5840l.f25718o)), 0, spannableStringBuilder.length(), 33);
            if (iIndexOf >= 0) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f25042O1), iIndexOf, strM1531j.length() + iIndexOf, 33);
            }
            c0359i.m1568d().m36186Q(new C7799k.a().m36378Y(spannableStringBuilder).m36377X(true).m36366M());
            m28704a1();
            c0359i.m1579o(new AbstractHandlerThreadC7798j.b().m36295u(this.f25188s).m36299y(AbstractHandlerThreadC7798j.c.IRC).m36292r(c0359i.m1575k().m1533k()).m36291q(c0359i.m1575k().m1561y()).m36298x(this.f25154k4).m36297w(this.f25067T1.m1440d()).m36296v(this.f25067T1.m1438b()).m36294t(this.f25131g1).m36293s(this.f25181q2).m36283A(this.f24998F2).m36290H(z8).m36285C(this.f25003G2).m36300z(c0359i.m1574j()).m36289G(this.f25008H2).m36284B(this.f25180q1).m36288F());
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: P2 */
    void m28673P2() {
        for (final ImageButton imageButton : Arrays.asList(this.f25055R, this.f25045P, this.f25005H, this.f25010I, this.f25015J, this.f25035N, this.f25050Q, this.f25030M, this.f25025L, this.f25020K, this.f25060S, this.f25040O, this.f25065T, this.f25070U)) {
            imageButton.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: v6.d0
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z8) {
                    PlayerActivity.m28568a(this.f32738a, imageButton, view, z8);
                }
            });
        }
    }

    /* JADX INFO: renamed from: P3 */
    void m28674P3(LineChart lineChart, float f9, int i8, String str, int i9) {
        C7774j c7774j;
        if (lineChart == null || (c7774j = (C7774j) lineChart.getData()) == null) {
            return;
        }
        InterfaceC0182b interfaceC0182bM28746q2 = (InterfaceC0183c) c7774j.m36046f(0);
        if (interfaceC0182bM28746q2 == null) {
            interfaceC0182bM28746q2 = m28746q2(i8);
            c7774j.m36041a(interfaceC0182bM28746q2);
        }
        interfaceC0182bM28746q2.mo693h0(str);
        c7774j.m36042b(new C7773i(i9, f9, null, null), 0);
        if (c7774j.m36049i() > 51) {
            interfaceC0182bM28746q2.mo684W(0);
        }
        c7774j.m36059s();
        lineChart.mo23372u();
        lineChart.m23366U(c7774j.m36049i());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: Q1 */
    public void m28675Q1(C1478s c1478s, C0358h c0358h) {
        if (c1478s != null) {
            try {
                C1476q c1476q = this.f25190s1;
                if (c1476q == null) {
                    return;
                }
                C0358h c0358hM6822i0 = c1476q.m6822i0();
                if (c0358hM6822i0 != null && c0358h != null) {
                    if (c0358hM6822i0.m1561y() != c0358h.m1561y()) {
                        Log.d("PlayerActivity", "current: " + c0358hM6822i0.m1533k() + " vs. stream: " + c0358h.m1533k());
                        return;
                    }
                    this.f25184r0.stop();
                    this.f25184r0.mo36793o();
                }
                this.f25189s0 = new WeakReference(c1478s.m6837P());
                WeakReference weakReference = new WeakReference(c1478s.m6836O());
                this.f25194t0 = weakReference;
                ((PlayerView) weakReference.get()).setPlayer(this.f25184r0);
                ((PlayerView) this.f25194t0.get()).setVisibility(0);
                c1478s.m6836O().setErrorMessageProvider(new C1620J(this, 3, this.f25033M2));
                c1478s.m6836O().findViewById(AbstractC1259x.f5029n).setScaleX(1.0f);
                c1478s.m6836O().findViewById(AbstractC1259x.f5029n).setScaleY(1.0f);
                if (c0358h.m1559x() == null) {
                    return;
                }
                Uri uri = Uri.parse(c0358h.m1559x());
                HlsMediaSource hlsMediaSourceMo9681d = new HlsMediaSource.Factory(AbstractC1622L.m7626b("S0undTV", new C5740p())).m19555n(new C8005c()).mo9681d(new C7843A.c().m36604f(uri).m36599a());
                ExoPlayer exoPlayer = this.f25184r0;
                if (exoPlayer != null) {
                    exoPlayer.mo19129m(hlsMediaSourceMo9681d);
                    this.f25184r0.mo19375a();
                }
            } catch (Exception e9) {
                e9.printStackTrace();
                AbstractC1642e.m7753b(e9);
            }
        }
    }

    /* JADX INFO: renamed from: Q2 */
    boolean m28676Q2() {
        AbstractC1641d.q qVar = this.f25176p2;
        return qVar == AbstractC1641d.q.AUTO || qVar == AbstractC1641d.q.AUTO_1080P || qVar == AbstractC1641d.q.AUTO_720P || qVar == AbstractC1641d.q.AUTO_480P;
    }

    /* JADX INFO: renamed from: R0 */
    void m28677R0() {
        byte b9 = 1;
        new Bundle().putBoolean("", true);
        AbstractC1638b.m7719a(this.f25188s, "change_chat_background");
        String str = this.f25226z2;
        str.getClass();
        switch (str.hashCode()) {
            case -1085510111:
                b9 = !str.equals("Default") ? (byte) -1 : (byte) 0;
                break;
            case 2227967:
                if (!str.equals("Grey")) {
                    b9 = -1;
                }
                break;
            case 64266207:
                b9 = !str.equals("Black") ? (byte) -1 : (byte) 2;
                break;
            default:
                b9 = -1;
                break;
        }
        switch (b9) {
            case 0:
                this.f25226z2 = "Grey";
                break;
            case 1:
                this.f25226z2 = "Black";
                break;
            case 2:
                this.f25226z2 = "Default";
                break;
        }
        C5716G c5716g = this.f25093Y2;
        if (c5716g != null) {
            c5716g.m28787w();
        }
    }

    /* JADX INFO: renamed from: R1 */
    void m28678R1() {
        HandlerC5724O handlerC5724O = this.f24986D0;
        if (handlerC5724O != null) {
            handlerC5724O.removeCallbacksAndMessages(null);
            this.f24986D0 = null;
        }
        try {
            Field declaredField = C0259a.class.getDeclaredField("pool");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            Field declaredField2 = C0485d.class.getDeclaredField("objects");
            declaredField2.setAccessible(true);
            Object[] objArr = (Object[]) declaredField2.get(obj);
            Field declaredField3 = AbstractRunnableC0260b.class.getDeclaredField("view");
            declaredField3.setAccessible(true);
            if (objArr != null) {
                for (Object obj2 : objArr) {
                    if (obj2 instanceof AbstractRunnableC0260b) {
                        declaredField3.set(obj2, null);
                    }
                }
            }
        } catch (Exception e9) {
            AbstractC1642e.m7753b(e9);
            e9.printStackTrace();
        }
        this.f25006H0 = null;
        this.f25011I0 = null;
        this.f25016J0 = null;
    }

    /* JADX INFO: renamed from: R2 */
    boolean m28679R2() {
        return this.f25203v.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: R3 */
    void m28680R3(int i8, int i9) {
        String str;
        try {
            Locale locale = getResources().getConfiguration().locale;
            if (i8 != 0) {
                str = String.format(locale, "%d", Integer.valueOf(i8)) + "p" + String.format(locale, "%d", Integer.valueOf(i9));
            } else {
                str = "NA";
            }
            this.f24970A.setText(str);
        } catch (NumberFormatException | Exception unused) {
        }
    }

    /* JADX INFO: renamed from: S1 */
    void m28681S1(C0359i c0359i) {
        if (c0359i.m1569e() != null) {
            c0359i.m1569e().mo36176C();
        }
    }

    /* JADX INFO: renamed from: S2 */
    boolean m28682S2() {
        return this.f25061S0.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: T1 */
    void m28684T1() {
        if (m28682S2() || m28697X2() || m28718e3() || m28688U2() || m28715d3() || this.f25097Z1 != AbstractC1641d.g.LIVE || this.f25202u3 == null) {
            return;
        }
        if (m28762x2().m1575k() != null) {
            C8010h.m37558f(m28762x2().m1575k().m1531j(), 1);
        }
        this.f25202u3.m7409o(m28762x2().m1575k(), 1, true);
    }

    /* JADX INFO: renamed from: T2 */
    boolean m28685T2() {
        return this.f24995F.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: U0 */
    protected void mo28686U0(C7799k c7799k) {
        ChatRecyclerView chatRecyclerView;
        try {
            C0359i c0359iM28638D2 = m28638D2(c7799k.m36313k());
            if (c0359iM28638D2 == null) {
                return;
            }
            c0359iM28638D2.m1568d().m36186Q(c7799k);
            if (c0359iM28638D2.m1571g() == null || c0359iM28638D2.m1568d() == null) {
                return;
            }
            c0359iM28638D2.m1571g().mo18583w1(c0359iM28638D2.m1568d().mo5153m() - 1);
            if (this.f25212w3 || (chatRecyclerView = this.f24995F) == null || chatRecyclerView.getAdapter() == null) {
                return;
            }
            ChatRecyclerView chatRecyclerViewM1571g = c0359iM28638D2.m1571g();
            ChatRecyclerView chatRecyclerView2 = this.f24995F;
            if (chatRecyclerViewM1571g == chatRecyclerView2 || chatRecyclerView2.getAdapter() != c0359iM28638D2.m1568d()) {
                return;
            }
            this.f24995F.mo18583w1(c0359iM28638D2.m1568d().mo5153m() - 1);
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: U1 */
    void m28687U1() {
        if (m28682S2() || m28697X2() || m28718e3() || m28688U2() || m28715d3() || this.f25097Z1 != AbstractC1641d.g.LIVE || this.f25202u3 == null) {
            return;
        }
        if (m28762x2().m1575k() != null) {
            C8010h.m37558f(m28762x2().m1575k().m1531j(), -1);
        }
        this.f25202u3.m7409o(m28762x2().m1575k(), -1, true);
    }

    /* JADX INFO: renamed from: U2 */
    boolean m28688U2() {
        return this.f25103a3.m28800f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: V0 */
    public void m28689V0() {
        if (!m28685T2()) {
            new C0416b(getApplicationContext(), getResources().getString(AbstractC5844p.f26105f0), new C0429o(20.0f, 5, 2000L), 1);
            return;
        }
        if (this.f25212w3) {
            new C0416b(getApplicationContext(), getResources().getString(AbstractC5844p.f26165u0), new C0429o(20.0f, 5, 2000L), 1);
            return;
        }
        if (this.f25088X2.m28823h()) {
            new C0416b(getApplicationContext(), getResources().getString(AbstractC5844p.f26117i0), new C0429o(20.0f, 5, 2000L), 1);
            return;
        }
        if (this.f25093Y2.m28823h()) {
            this.f25093Y2.mo28772a();
            return;
        }
        AbstractC1638b.m7719a(this.f25188s, "modify_chat");
        if (m28703Z2()) {
            m28655J2();
        }
        this.f25093Y2.mo28773b();
    }

    /* JADX INFO: renamed from: V1 */
    void m28690V1() {
        if (this.f25150k0.getVisibility() != 0) {
            new C0416b(getApplicationContext(), getResources().getString(AbstractC5844p.f26161t0), new C0429o(20.0f, 5, 2000L), 1);
            return;
        }
        AbstractC1638b.m7719a(this.f25188s, "swap_audio");
        float fMo19406z = this.f25130g0.mo19406z();
        this.f25130g0.mo19384f(this.f25145j0.mo19406z());
        this.f25145j0.mo19384f(fMo19406z);
    }

    /* JADX INFO: renamed from: V2 */
    boolean m28691V2() {
        return this.f24990E.getVisibility() == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: W0 */
    public void m28692W0() {
        if (!this.f25161m2) {
            new C0416b(getApplicationContext(), getResources().getString(AbstractC5844p.f26109g0), new C0429o(20.0f, 5, 2000L), 1);
            return;
        }
        if (this.f25212w3) {
            new C0416b(getApplicationContext(), getResources().getString(AbstractC5844p.f26089b0), new C0429o(20.0f, 5, 2000L), 1);
        } else if (m28685T2()) {
            this.f24995F.animate().alpha(0.0f).setDuration(250L).setListener(new C5742r());
        } else {
            this.f24995F.animate().alpha(1.0f).setDuration(250L).setListener(new C5741q());
        }
    }

    /* JADX INFO: renamed from: W1 */
    void m28693W1() {
        if (this.f25212w3) {
            new C0416b(getApplicationContext(), getResources().getString(AbstractC5844p.f26093c0), new C0429o(20.0f, 5, 2000L), 1);
            return;
        }
        if (this.f25097Z1 == AbstractC1641d.g.VOD) {
            new C0416b(getApplicationContext(), getResources().getString(AbstractC5844p.f26093c0), new C0429o(20.0f, 5, 2000L), 1);
            return;
        }
        try {
            if (!m28694W2() || m28765y2() == null) {
                return;
            }
            this.f25197t3 = !this.f25197t3;
            AbstractC1638b.m7719a(this.f25188s, "swap_chat");
            if (this.f24995F.getAdapter() == m28765y2().m1568d()) {
                this.f24995F.setAdapter(m28762x2().m1568d());
                new C0416b(getApplicationContext(), getResources().getString(AbstractC5844p.f26113h0) + " " + m28762x2().m1575k().m1531j(), new C0429o(20.0f, 5, 2000L), 1);
                return;
            }
            this.f24995F.setAdapter(m28765y2().m1568d());
            new C0416b(getApplicationContext(), getResources().getString(AbstractC5844p.f26113h0) + " " + m28765y2().m1575k().m1531j(), new C0429o(20.0f, 5, 2000L), 1);
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: W2 */
    boolean m28694W2() {
        return this.f25150k0.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: X0 */
    void m28695X0() {
        if (!this.f25161m2) {
            new C0416b(getApplicationContext(), getResources().getString(AbstractC5844p.f26109g0), new C0429o(20.0f, 5, 2000L), 1);
        } else if (m28685T2()) {
            this.f24995F.setVisibility(8);
            this.f24995F.setAlpha(0.0f);
        } else {
            this.f24995F.setVisibility(0);
            this.f24995F.setAlpha(1.0f);
        }
    }

    /* JADX INFO: renamed from: X2 */
    boolean m28697X2() {
        return this.f25200u1.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: Y0 */
    void m28698Y0() {
        Handler handler = this.f25126f1;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f25126f1 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: Y1 */
    public void m28699Y1() {
        try {
            this.f25123e3 = !this.f25123e3;
            SharedPreferences.Editor editorEdit = C4032f.m20542c(this.f25188s).edit();
            editorEdit.putBoolean("pref_preview_peek_playaudio", this.f25123e3);
            editorEdit.apply();
            m28661L0();
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: Y2 */
    boolean m28700Y2() {
        return this.f25012I1.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: Z0 */
    void m28701Z0() {
        ExoPlayer exoPlayer;
        this.f25220y1 = false;
        if (this.f25118d3 && (exoPlayer = this.f25184r0) != null) {
            exoPlayer.stop();
            this.f25184r0.mo36793o();
        }
        if (this.f25215x1.m6852m() == 1) {
            m28733j3();
        }
        this.f25200u1.animate().alpha(0.0f).scaleY(0.0f).setDuration(500L).setInterpolator(new OvershootInterpolator()).setListener(new C5738n());
        m28648H1();
        ComponentCallbacks2C4420d.m23165d(this).m23175c();
    }

    /* JADX INFO: renamed from: Z1 */
    void m28702Z1() {
        if (m28762x2().m1575k().m1502Q().size() == 0) {
            return;
        }
        if (m28679R2()) {
            m28719f1();
        }
        if (m28724g3()) {
            m28708b2();
        }
        if (m28697X2()) {
            m28701Z0();
        }
        if (m28721f3()) {
            mo28705a2();
        }
        if (m28700Y2()) {
            mo28696X1();
        }
        if (this.f24982C1.getVisibility() == 8) {
            this.f24982C1.animate().alpha(1.0f).setDuration(250L).setListener(new C5713D());
        } else {
            this.f24982C1.animate().alpha(0.0f).setDuration(250L).setListener(new C5714E());
        }
    }

    /* JADX INFO: renamed from: Z2 */
    boolean m28703Z2() {
        PlayerControlView playerControlView;
        return this.f25125f0 && (playerControlView = this.f25120e0) != null && playerControlView.m20126k0();
    }

    /* JADX INFO: renamed from: a1 */
    void m28704a1() {
        this.f25131g1 = new C7795g.a().m36240l(this.f25211w2).m36239k(this.f25216x2).m36238j(this.f24973A2).m36236h(this.f24988D2).m36235g(this.f24978B2).m36237i(this.f24983C2).m36241m();
    }

    /* JADX INFO: renamed from: a3 */
    boolean m28706a3() {
        return this.f25090Y.getVisibility() == 0 || this.f25085X.getVisibility() == 0 || this.f25110c0.getVisibility() == 0;
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(AbstractC1617G.m7609d(context));
    }

    /* JADX INFO: renamed from: b1 */
    void m28707b1(AbstractC1641d.l lVar) {
        switch (C5748x.f25302c[lVar.ordinal()]) {
            case 2:
                m28692W0();
                break;
            case 3:
                m28689V0();
                break;
            case 4:
                m28748r1();
                break;
            case 5:
                m28720f2();
                break;
            case 6:
                m28710c1();
                break;
            case 7:
                m28734k1();
                break;
            case 8:
                m28662L1(true);
                break;
            case DateTimeConstants.SEPTEMBER /* 9 */:
                m28702Z1();
                break;
            case DateTimeConstants.OCTOBER /* 10 */:
                m28749r3();
                break;
            case DateTimeConstants.NOVEMBER /* 11 */:
                m28651I1();
                break;
            case DateTimeConstants.DECEMBER /* 12 */:
                m28764y1();
                break;
            case 13:
                m28677R0();
                break;
            case 14:
                m28693W1();
                break;
            case 15:
                m28635B1();
                break;
            case 16:
                m28726h2();
                break;
            case 17:
                m28649H2(false);
                break;
            case 18:
                m28687U1();
                break;
            case 19:
                if (m28694W2()) {
                    this.f25207v3.m7409o(m28765y2().m1575k(), -1, true);
                }
                break;
            case 20:
                m28684T1();
                break;
            case 21:
                if (m28694W2()) {
                    this.f25207v3.m7409o(m28765y2().m1575k(), 1, true);
                }
                break;
            case 22:
                if (!m28703Z2()) {
                    m28660K3();
                }
                break;
            case 23:
                m28690V1();
                break;
            case DateTimeConstants.HOURS_PER_DAY /* 24 */:
                m28560S0();
                break;
        }
    }

    /* JADX INFO: renamed from: b2 */
    protected void m28708b2() {
        if (m28724g3()) {
            this.f24997F1.animate().alpha(0.0f).setDuration(this.f25109b4).setListener(new C5734j());
        } else {
            this.f24997F1.animate().alpha(1.0f).setDuration(this.f25109b4).setListener(new C5733i());
        }
    }

    /* JADX INFO: renamed from: b3 */
    boolean m28709b3() {
        return this.f25095Z.getVisibility() == 0 || this.f25105b0.getVisibility() == 0 || this.f25100a0.getVisibility() == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: c1 */
    public void m28710c1() {
        if (m28762x2() == null || m28762x2().m1575k() == null) {
            return;
        }
        AbstractC1638b.m7719a(this.f25188s, "exoplayer_up_to_time");
        mo28656J3(m28762x2(), false);
    }

    /* JADX INFO: renamed from: c2 */
    void m28711c2() {
        if (m28762x2().m1575k() == null) {
            return;
        }
        AbstractC0203a.m747c(getApplicationContext(), m28762x2().m1575k().m1561y(), new InterfaceC1613C() { // from class: v6.j0
            @Override // p115M6.InterfaceC1613C
            /* JADX INFO: renamed from: a */
            public final void mo87a(Exception exc, Object obj) {
                PlayerActivity.m28575d0(this.f32765a, exc, (C5675j) obj);
            }
        });
    }

    /* JADX INFO: renamed from: c3 */
    boolean m28712c3() {
        return this.f25198u.getVisibility() == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: d1 */
    public void m28713d1() {
        m28719f1();
        Intent intent = new Intent(this, (Class<?>) FollowActivity.class);
        intent.putExtra("Stream", m28762x2().m1575k());
        startActivity(intent);
    }

    /* JADX INFO: renamed from: d2 */
    void m28714d2(final Runnable runnable) {
        final C0358h c0358hM1575k = m28762x2() == null ? null : m28762x2().m1575k();
        if (c0358hM1575k == null) {
            runnable.run();
            return;
        }
        try {
            AbstractC0270a.m1155w(this.f25188s, c0358hM1575k.m1561y(), new InterfaceC1613C() { // from class: v6.f0
                @Override // p115M6.InterfaceC1613C
                /* JADX INFO: renamed from: a */
                public final void mo87a(Exception exc, Object obj) {
                    PlayerActivity.m28600o(c0358hM1575k, runnable, exc, (C5675j) obj);
                }
            });
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: d3 */
    boolean m28715d3() {
        return this.f25193t.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: e1 */
    void mo28716e1() {
        try {
            HandlerC5715F handlerC5715F = this.f25154k4;
            if (handlerC5715F != null) {
                handlerC5715F.removeCallbacksAndMessages(null);
                this.f25154k4 = null;
            }
            m28592l2();
            C1603a c1603a = this.f25078V2;
            if (c1603a != null) {
                c1603a.m7510c(null);
                this.f25078V2 = null;
            }
            m28596m2();
            m28599n2();
            C7430a.k kVar = this.f25167n3;
            if (kVar != null) {
                kVar.m35021f();
            }
            Handler handler = this.f25172o3;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            if (this.f24981C0 != null) {
                this.f24981C0 = null;
            }
            m28698Y0();
            ComponentCallbacks2C4420d.m23165d(this).m23175c();
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: e2 */
    void mo28717e2(String str) {
        try {
            Uri uri = Uri.parse(str);
            InterfaceC0299s interfaceC0299sM7626b = AbstractC1622L.m7626b("S0undTV", new C5725a());
            m28762x2().m1572h().mo19129m(new C8009g(new HlsMediaSource.Factory(interfaceC0299sM7626b).m19555n(new C8005c()).mo9681d(new C7843A.c().m36604f(uri).m36600b(C8011i.f35494c).m36599a())));
            m28762x2().m1572h().mo19375a();
        } catch (Exception e9) {
            AbstractC1642e.m7753b(e9);
            e9.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: e3 */
    boolean m28718e3() {
        return this.f24982C1.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: f1 */
    void m28719f1() {
        if (this.f25203v.getVisibility() == 0) {
            this.f25136h1 = true;
            if (m28706a3()) {
                m28595m1();
            }
            if (m28709b3()) {
                m28740n1();
            }
            this.f25203v.animate().alpha(0.0f).setDuration(this.f25109b4).setListener(new C5743s());
            return;
        }
        m28602o2();
        this.f25203v.setVisibility(0);
        m28592l2();
        m28599n2();
        if (this.f25203v.getVisibility() != 0 || m28762x2().m1575k() == null) {
            return;
        }
        if (this.f25212w3) {
            m28633z3(AbstractC1641d.m.MULTIWATCH_BOTTOMBAR);
        }
        if (this.f25106b1 && !m28706a3()) {
            this.f25202u3.m7409o(m28762x2().m1575k(), 0, false);
        }
        if (this.f25106b1 && !m28709b3() && m28682S2() && m28694W2()) {
            this.f25207v3.m7409o(m28765y2().m1575k(), 0, false);
        }
        this.f25203v.requestFocus();
        this.f25005H.requestFocus();
        AbstractC5832d.m29336b(this.f25188s, m28762x2().m1575k().m1561y() + "", new AbstractC5832d.a() { // from class: v6.G
            @Override // com.s0und.s0undtv.helpers.AbstractC5832d.a
            /* JADX INFO: renamed from: a */
            public final void mo89a(boolean z8, int i8) {
                PlayerActivity.m28555Q(this.f32664a, z8, i8);
            }
        });
        try {
            if (m28762x2().m1575k().m1557w() == AbstractC1641d.g.LIVE) {
                m28640E1();
            } else {
                m28665M1();
            }
        } catch (Exception e9) {
            AbstractC1642e.m7753b(e9);
            e9.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: f2 */
    public void m28720f2() {
        if (this.f25161m2) {
            if (!this.f25212w3 && m28694W2() && this.f25144i4) {
                m28614s1();
            } else if (m28694W2() && this.f25144i4) {
                m28619u2();
            } else {
                AbstractC1638b.m7719a(this.f25188s, "video_size");
                this.f25103a3.m28797c();
            }
        }
    }

    /* JADX INFO: renamed from: f3 */
    boolean m28721f3() {
        return this.f25027L1.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: g1 */
    void m28722g1(C2034B c2034b) {
        try {
            C7889x c7889x = c2034b.f8601c;
            if (c7889x == null) {
                return;
            }
            int i8 = c7889x.f34901y;
            if (i8 > 0) {
                m28680R3(i8, (int) Math.ceil(c7889x.f34857C));
            } else {
                String str = this.f25032M1;
                if (str != null) {
                    this.f24970A.setText(str);
                }
            }
            this.f25066T0 = c7889x.f34900x;
            this.f25071U0 = c7889x.f34901y;
            this.f25076V0 = (int) c7889x.f34857C;
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: g3 */
    boolean m28724g3() {
        return this.f24997F1.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: h1 */
    void m28725h1(int i8) {
        if (this.f25165n1) {
            return;
        }
        if (3 == i8) {
            getWindow().addFlags(128);
        } else {
            getWindow().clearFlags(128);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: h2 */
    public void m28726h2() {
        try {
            ArrayList arrayList = new ArrayList();
            for (C0359i c0359i : this.f25102a2) {
                if (c0359i.m1575k() != null && c0359i.m1572h() != null) {
                    arrayList.add(new C0364n(c0359i.m1575k().m1531j(), c0359i.m1574j(), c0359i.m1575k().m1517c(), c0359i.m1572h().mo19406z()));
                }
            }
            AbstractC1638b.m7719a(this.f25188s, "volume_control");
            if (m28679R2()) {
                m28719f1();
            }
            if (m28718e3()) {
                m28702Z1();
            }
            if (m28697X2()) {
                m28701Z0();
            }
            if (m28700Y2()) {
                mo28696X1();
            }
            if (m28721f3()) {
                mo28705a2();
            }
            if (this.f25088X2.m28823h()) {
                this.f25088X2.mo28772a();
            }
            if (this.f25093Y2.m28823h()) {
                this.f25093Y2.mo28772a();
            }
            if (!m28724g3()) {
                m28708b2();
            }
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
            linearLayoutManager.m20787H2(1);
            this.f24987D1.setLayoutManager(linearLayoutManager);
            C1177y c1177y = new C1177y(this.f25188s, this.f25042O1, arrayList, new C1177y.b() { // from class: v6.l
                @Override // p079I6.C1177y.b
                /* JADX INFO: renamed from: a */
                public final void mo5223a(String str, int i8) {
                    PlayerActivity.m28597n(this.f32769a, str, i8);
                }
            });
            this.f24992E1 = c1177y;
            this.f24987D1.setAdapter(c1177y);
            new Handler().postDelayed(new RunnableC5717H(this.f24987D1, 0), this.f25109b4 + 50);
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: h3 */
    void m28727h3() {
        int i8 = (int) ((this.f25178q * 100.0f) + 0.5f);
        if (m28762x2().m1575k().m1517c() == null || m28762x2().m1575k().m1517c().length() <= 0) {
            return;
        }
        ((C4450n) ((C4450n) ComponentCallbacks2C4420d.m23174z(this.f25188s).mo7843u(m28762x2().m1575k().m1517c()).mo7785a(new C6471h().mo7784Z(i8, i8)).mo7785a(C6471h.m31737w0(this.f25073U2)).mo7794h(AbstractC2441l.f10265a)).mo7800k0(true)).m23322B0(this.f24980C);
    }

    /* JADX INFO: renamed from: i1 */
    void m28728i1(final AbstractC1641d.n nVar, final boolean z8, final C0358h c0358h) {
        if (nVar == null) {
            return;
        }
        this.f25225z1 = SystemClock.elapsedRealtime();
        StringBuilder sb = new StringBuilder();
        sb.append("PeekView: ");
        sb.append(nVar);
        sb.append(" row requested");
        sb.append(z8 ? ", opening" : "");
        Log.d("PlayerActivity", sb.toString());
        if (nVar == AbstractC1641d.n.LIVE_CHANNEL_HISTORY) {
            if (c0358h == null) {
                return;
            } else {
                AbstractC7441h.f32370a.m35090k(this.f25188s, new InterfaceC7455v() { // from class: v6.K
                    @Override // p433u6.InterfaceC7455v
                    /* JADX INFO: renamed from: a */
                    public final void mo7376a(ArrayList arrayList) {
                        PlayerActivity.m28591l0(this.f32673a, nVar, z8, arrayList);
                    }
                });
            }
        }
        if (nVar == AbstractC1641d.n.GAME) {
            if (c0358h == null) {
                return;
            }
            AbstractC0270a.m1151s(this.f25188s, c0358h.m1553u(), "", new InterfaceC1613C() { // from class: v6.L
                @Override // p115M6.InterfaceC1613C
                /* JADX INFO: renamed from: a */
                public final void mo87a(Exception exc, Object obj) {
                    PlayerActivity.m28545L(this.f32679a, nVar, c0358h, z8, exc, (C5675j) obj);
                }
            });
            return;
        }
        if (nVar == AbstractC1641d.n.FOLLOWED) {
            AbstractC0270a.m1146n(this.f25188s, new InterfaceC1613C() { // from class: v6.M
                @Override // p115M6.InterfaceC1613C
                /* JADX INFO: renamed from: a */
                public final void mo87a(Exception exc, Object obj) {
                    PlayerActivity.m28588k(this.f32684a, nVar, z8, exc, (C5675j) obj);
                }
            });
            return;
        }
        if (nVar == AbstractC1641d.n.FOLLOWED_GAMES) {
            AbstractC7440g.f32352a.m35073c(this.f25188s, new InterfaceC7446m() { // from class: v6.N
                @Override // p433u6.InterfaceC7446m
                /* JADX INFO: renamed from: a */
                public final void mo29302a(ArrayList arrayList) {
                    PlayerActivity.m28621v0(this.f32688a, nVar, z8, arrayList);
                }
            });
            return;
        }
        if (nVar == AbstractC1641d.n.TOP_STREAMS) {
            AbstractC0270a.m1157y(this.f25188s, "", new InterfaceC1613C() { // from class: v6.O
                @Override // p115M6.InterfaceC1613C
                /* JADX INFO: renamed from: a */
                public final void mo87a(Exception exc, Object obj) {
                    PlayerActivity.m28603p(this.f32692a, nVar, z8, exc, (C5675j) obj);
                }
            });
            return;
        }
        if (nVar == AbstractC1641d.n.LANGUAGE) {
            AbstractC0270a.m1152t(this.f25188s, "", new InterfaceC1613C() { // from class: v6.P
                @Override // p115M6.InterfaceC1613C
                /* JADX INFO: renamed from: a */
                public final void mo87a(Exception exc, Object obj) {
                    PlayerActivity.m28583h0(this.f32695a, nVar, z8, exc, (C5675j) obj);
                }
            });
            return;
        }
        if (nVar == AbstractC1641d.n.TOP_GAMES) {
            AbstractC7454u.f32457a.m35112c(this.f25188s, "", new InterfaceC7450q() { // from class: v6.Q
                @Override // p433u6.InterfaceC7450q
                /* JADX INFO: renamed from: a */
                public final void mo5155a(ArrayList arrayList, String str) {
                    PlayerActivity.m28566Y(this.f32699a, nVar, z8, arrayList, str);
                }
            });
        } else {
            if (nVar != AbstractC1641d.n.GAME_LANGUAGE || c0358h == null) {
                return;
            }
            AbstractC0270a.m1149q(this.f25188s, c0358h.m1553u(), "", new InterfaceC1613C() { // from class: v6.S
                @Override // p115M6.InterfaceC1613C
                /* JADX INFO: renamed from: a */
                public final void mo87a(Exception exc, Object obj) {
                    PlayerActivity.m28590l(this.f32706a, c0358h, nVar, z8, exc, (C5675j) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: i2 */
    protected void m28729i2(String str) {
        AbstractC1638b.m7719a(this.f25188s, "you_are_banned");
        final C0359i c0359iM28638D2 = m28638D2(str);
        if (c0359iM28638D2 == null) {
            return;
        }
        C7799k c7799kM36366M = new C7799k.a().m36357D(getString(AbstractC5844p.f26100e)).m36361H("SYSTEM").m36371R(true).m36358E("#FF0000").m36366M();
        new C7804p(new WeakReference(this.f25188s), this.f25067T1.m1440d(), this.f25067T1.m1438b(), false).m36408d(c7799kM36366M);
        if (c0359iM28638D2.m1568d() != null) {
            c0359iM28638D2.m1568d().m36186Q(c7799kM36366M);
        }
        m28681S1(c0359iM28638D2);
        new Handler().postDelayed(new Runnable() { // from class: v6.c0
            @Override // java.lang.Runnable
            public final void run() {
                this.f32733n.mo28672P1(c0359iM28638D2, true);
            }
        }, 2000L);
    }

    /* JADX INFO: renamed from: i3 */
    void mo28730i3() {
        SharedPreferences sharedPreferencesM20542c = C4032f.m20542c(this);
        MainApp.m28452v(this);
        if (sharedPreferencesM20542c != null) {
            this.f25161m2 = sharedPreferencesM20542c.getBoolean("pref_join_chat", true);
            this.f25147j2 = sharedPreferencesM20542c.getBoolean("pref_show_chat", true);
            this.f25047P1 = Integer.parseInt(sharedPreferencesM20542c.getString("pref_chat_position", "2"));
            this.f25052Q1 = Integer.parseInt(sharedPreferencesM20542c.getString("pref_chat_size2", "2"));
            this.f25057R1 = Integer.parseInt(sharedPreferencesM20542c.getString("pref_chat_width", "0"));
            this.f25062S1 = Integer.parseInt(sharedPreferencesM20542c.getString("pref_chat_emote_size", "0"));
            this.f25181q2 = Integer.parseInt(sharedPreferencesM20542c.getString("prefs_chat_delay", "0"));
            this.f25226z2 = sharedPreferencesM20542c.getString("prefs_chat_background", "Default");
            this.f24993E2 = sharedPreferencesM20542c.getBoolean("pref_chat_open_keyboard", true);
            this.f24998F2 = sharedPreferencesM20542c.getBoolean("pref_show_prime", false);
            this.f25175p1 = sharedPreferencesM20542c.getBoolean("pref_show_timestamp", false);
            this.f25003G2 = sharedPreferencesM20542c.getBoolean("pref_chat_usegifs", true);
            this.f25186r2 = Integer.parseInt(sharedPreferencesM20542c.getString("pref_chat_input_box_position", "150"));
            this.f25166n2 = AbstractC1641d.h.values()[Integer.parseInt(sharedPreferencesM20542c.getString("pref_chat_hide_deleted_messages2", "2"))];
            this.f25008H2 = sharedPreferencesM20542c.getBoolean("pref_chat_recent_messages", false);
            AbstractC1641d.c cVar = AbstractC1641d.c.values()[Integer.parseInt(sharedPreferencesM20542c.getString("pref_chat_background_opacity", "6"))];
            this.f25048P2 = cVar;
            this.f25053Q2 = AbstractC1641d.m7731b(cVar);
            String string = sharedPreferencesM20542c.getString("prefs_chat_font_size", "2");
            if (!string.isEmpty()) {
                try {
                    this.f25067T1 = (C0352b) AbstractC1640c.m7725a().get(string);
                } catch (Exception e9) {
                    this.f25067T1 = (C0352b) AbstractC1640c.m7725a().get("2");
                    e9.printStackTrace();
                    AbstractC1642e.m7753b(e9);
                }
            }
            int i8 = this.f25062S1;
            if (i8 > 1) {
                this.f25067T1.m1441e(i8);
            }
            if (this.f25062S1 == 1) {
                C0352b c0352b = this.f25067T1;
                c0352b.m1441e(c0352b.m1438b() + 6);
            }
            this.f25191s2 = sharedPreferencesM20542c.getBoolean("pref_video_chat_sidebyside", false);
            this.f25196t2 = Integer.parseInt(sharedPreferencesM20542c.getString("pref_video_chat_sidebyside_scale_mode", "1"));
            this.f25152k2 = sharedPreferencesM20542c.getBoolean("pref_streamstats", false);
            this.f25157l2 = sharedPreferencesM20542c.getBoolean("pref_streamstats_auto_on", false);
            this.f25141i1 = sharedPreferencesM20542c.getBoolean("pref_stream_double_tap_back", false);
            this.f25177p3 = sharedPreferencesM20542c.getBoolean("pref_show_tooltips", true);
            this.f25096Z0 = sharedPreferencesM20542c.getBoolean("pref_show_stream_navigation_card", true);
            this.f25111c1 = sharedPreferencesM20542c.getBoolean("pref_show_stream_navigation_card_MW", true);
            this.f25101a1 = sharedPreferencesM20542c.getBoolean("pref_show_stream_navigation_thumbnail_image", false);
            this.f25106b1 = sharedPreferencesM20542c.getBoolean("pref_stream_navigation_show_on_bottombar", false);
            this.f25116d1 = sharedPreferencesM20542c.getBoolean("pref_stream_navigation_show_bottombar_on_switch", true);
            this.f25038N2 = sharedPreferencesM20542c.getBoolean("pref_dss_mibox_audio_sync", false);
            this.f25138h3 = sharedPreferencesM20542c.getBoolean("pref_MV_texture_view", false);
            this.f25176p2 = AbstractC1641d.q.values()[Integer.parseInt(sharedPreferencesM20542c.getString("prefs_video_quality_v3", "0"))];
            this.f25221y2 = sharedPreferencesM20542c.getBoolean("pref_hide_bottom_buttons", true);
            this.f24973A2 = sharedPreferencesM20542c.getBoolean("pref_show_sub_messages", false);
            this.f24978B2 = sharedPreferencesM20542c.getBoolean("pref_filter_bots", false);
            this.f24983C2 = sharedPreferencesM20542c.getBoolean("pref_filter_predit_bots", false);
            this.f24988D2 = sharedPreferencesM20542c.getBoolean("pref_show_giftedsubs", false);
            this.f25013I2 = sharedPreferencesM20542c.getBoolean("pref_peek_text_scroll", false);
            this.f25018J2 = sharedPreferencesM20542c.getBoolean("pref_peek_select_current_streamer", true);
            this.f25023K2 = sharedPreferencesM20542c.getBoolean("pref_dev_show_memory_usage", false);
            this.f25028L2 = sharedPreferencesM20542c.getBoolean("pref_dev_use_stream_token", false);
            this.f25033M2 = sharedPreferencesM20542c.getBoolean("pref_dev_show_errors", false);
            this.f25182q3 = sharedPreferencesM20542c.getBoolean("pref_channels_back_behavior", true);
            this.f25187r3 = sharedPreferencesM20542c.getBoolean("pref_stream_show_incoming_raid_notification", true);
            this.f25146j1 = sharedPreferencesM20542c.getBoolean("pref_stream_autorefresh_usefeature", true);
            this.f25151k1 = Integer.parseInt(sharedPreferencesM20542c.getString("pref_stream_autorefresh_mode", "0"));
            this.f25170o1 = Integer.parseInt(sharedPreferencesM20542c.getString("pref_stream_autorefresh_recinterval", "5000"));
            this.f25165n1 = sharedPreferencesM20542c.getBoolean("pref_stream_keep_screen_on", true);
            this.f25113c3 = Integer.parseInt(sharedPreferencesM20542c.getString("pref_multiview_position", "6"));
            this.f25108b3 = Integer.parseInt(sharedPreferencesM20542c.getString("pref_multiview_size", "2"));
            try {
                this.f25211w2 = sharedPreferencesM20542c.getString("pref_filter_words", "").replace(',', '|');
                this.f25216x2 = sharedPreferencesM20542c.getString("pref_filter_users", "").split(",");
            } catch (Exception e10) {
                e10.printStackTrace();
                AbstractC1642e.m7753b(e10);
            }
            this.f25118d3 = sharedPreferencesM20542c.getBoolean("pref_preview_peek", false);
            this.f25123e3 = sharedPreferencesM20542c.getBoolean("pref_preview_peek_playaudio", false);
            this.f25128f3 = sharedPreferencesM20542c.getBoolean("pref_preview_compatibility_mode", false);
            this.f25133g3 = sharedPreferencesM20542c.getBoolean("pref_peekview_no_card_animation", false);
            this.f25043O2 = sharedPreferencesM20542c.getBoolean("pref_show_LiveStreamHistory", true);
            this.f25217x3 = sharedPreferencesM20542c.getBoolean("pref_clock_showclock", true);
            this.f25222y3 = sharedPreferencesM20542c.getBoolean("pref_clock_showlocal", true);
            this.f24974A3 = sharedPreferencesM20542c.getString("pref_clock_time_format", "H:mm");
            this.f24979B3 = sharedPreferencesM20542c.getString("pref_clock_date_format", "yyyy-MM-dd");
            this.f25227z3 = sharedPreferencesM20542c.getBoolean("pref_clock_showlocal_date", true);
            this.f24984C3 = sharedPreferencesM20542c.getBoolean("pref_clock_show_world", false);
            this.f24989D3 = sharedPreferencesM20542c.getBoolean("pref_clock_custom1_show", false);
            this.f24994E3 = sharedPreferencesM20542c.getBoolean("pref_clock_custom2_show", false);
            this.f24999F3 = sharedPreferencesM20542c.getBoolean("pref_clock_custom3_show", false);
            this.f25004G3 = sharedPreferencesM20542c.getString("pref_clock_custom1_label", "PST");
            this.f25009H3 = sharedPreferencesM20542c.getString("pref_clock_custom2_label", "EST");
            this.f25014I3 = sharedPreferencesM20542c.getString("pref_clock_custom3_label", "KST");
            this.f25019J3 = sharedPreferencesM20542c.getString("pref_clock_custom1_timezone", "America/Los_Angeles");
            this.f25024K3 = sharedPreferencesM20542c.getString("pref_clock_custom2_timezone", "America/New_York");
            this.f25029L3 = sharedPreferencesM20542c.getString("pref_clock_custom3_timezone", "Asia/Seoul");
        }
        AbstractC1653p.m7856l(this.f25188s, new C5731g(this, sharedPreferencesM20542c));
        m28736k3();
    }

    /* JADX INFO: renamed from: j1 */
    void m28731j1(final AbstractC1641d.n nVar, final boolean z8) {
        if (nVar == null) {
            m28733j3();
            new C0416b(getApplicationContext(), getResources().getString(AbstractC5844p.f26121j0), new C0429o(20.0f, 5, 3000L), 1);
            return;
        }
        String strM6853n = this.f25215x1.m6853n();
        if (nVar == AbstractC1641d.n.SEARCH_STREAM) {
            AbstractC7452s.f32421a.m35107f(this.f25188s, strM6853n, new InterfaceC7449p() { // from class: v6.C
                @Override // p433u6.InterfaceC7449p
                /* JADX INFO: renamed from: a */
                public final void mo29304a(List list) {
                    PlayerActivity.m28582h(this.f32639a, nVar, z8, list);
                }
            });
        }
        if (nVar == AbstractC1641d.n.SEARCH_GAME) {
            AbstractC7452s.f32421a.m35106d(this.f25188s, strM6853n, new InterfaceC7449p() { // from class: v6.D
                @Override // p433u6.InterfaceC7449p
                /* JADX INFO: renamed from: a */
                public final void mo29304a(List list) {
                    PlayerActivity.m28617u(this.f32642a, nVar, z8, list);
                }
            });
        }
        if (nVar == AbstractC1641d.n.SEARCH_CHANNEL) {
            AbstractC7452s.f32421a.m35105c(this.f25188s, strM6853n, new InterfaceC7449p() { // from class: v6.E
                @Override // p433u6.InterfaceC7449p
                /* JADX INFO: renamed from: a */
                public final void mo29304a(List list) {
                    PlayerActivity.m28559S(this.f32649a, nVar, z8, list);
                }
            });
        }
    }

    /* JADX INFO: renamed from: j2 */
    void mo28732j2() {
        m28762x2().m1577m(m28744p1());
        m28765y2().m1577m(m28744p1());
    }

    /* JADX INFO: renamed from: j3 */
    void m28733j3() {
        SharedPreferences sharedPreferencesM20542c = C4032f.m20542c(this.f25188s);
        if (sharedPreferencesM20542c == null) {
            return;
        }
        this.f25215x1 = new C1479t(0);
        boolean z8 = sharedPreferencesM20542c.getBoolean("pref_show_Followed", true);
        boolean z9 = sharedPreferencesM20542c.getBoolean("pref_show_FollowedGames", true);
        boolean z10 = sharedPreferencesM20542c.getBoolean("pref_show_language_row", false);
        boolean z11 = sharedPreferencesM20542c.getBoolean("pref_show_language_row_games", false);
        boolean z12 = sharedPreferencesM20542c.getBoolean("pref_show_top_streamers", true);
        boolean z13 = sharedPreferencesM20542c.getBoolean("pref_show_top_games", true);
        boolean z14 = sharedPreferencesM20542c.getBoolean("pref_language_row_as_primary", false);
        if (this.f25043O2) {
            this.f25215x1.f6126a.add(AbstractC1641d.n.LIVE_CHANNEL_HISTORY);
        }
        ArrayList arrayList = this.f25215x1.f6126a;
        AbstractC1641d.n nVar = AbstractC1641d.n.GAME;
        arrayList.add(nVar);
        if (z8 && AbstractC1640c.f7086g) {
            this.f25215x1.f6126a.add(AbstractC1641d.n.FOLLOWED);
        }
        if (z9 && AbstractC1640c.f7086g) {
            this.f25215x1.f6126a.add(AbstractC1641d.n.FOLLOWED_GAMES);
        }
        if (z10) {
            this.f25215x1.f6126a.add(AbstractC1641d.n.LANGUAGE);
        }
        if (z13) {
            this.f25215x1.f6126a.add(AbstractC1641d.n.TOP_GAMES);
        }
        if (z12) {
            this.f25215x1.f6126a.add(AbstractC1641d.n.TOP_STREAMS);
        }
        if (z14 && z11) {
            this.f25215x1.m6864y(true);
            this.f25215x1.m6841B(true);
            this.f25215x1.f6127b.add(AbstractC1641d.n.GAME_LANGUAGE);
            this.f25215x1.f6127b.add(nVar);
        } else {
            this.f25215x1.f6127b.add(nVar);
            if (z11) {
                this.f25215x1.f6127b.add(AbstractC1641d.n.GAME_LANGUAGE);
                this.f25215x1.m6841B(true);
            }
        }
        this.f25215x1.m6863x();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: k1 */
    public void m28734k1() {
        if (this.f25152k2) {
            if (this.f25001G0.getVisibility() == 8) {
                this.f25001G0.setVisibility(0);
            } else {
                this.f25001G0.setVisibility(8);
            }
        }
    }

    /* JADX INFO: renamed from: k2 */
    boolean m28735k2() {
        if (this.f24986D0 != null || this.f25152k2) {
            return true;
        }
        this.f25001G0.setVisibility(8);
        return false;
    }

    /* JADX INFO: renamed from: k3 */
    void m28736k3() {
        SharedPreferences sharedPreferencesM20542c = C4032f.m20542c(this.f25188s);
        if (sharedPreferencesM20542c == null) {
            return;
        }
        this.f25153k3 = Arrays.asList(new C1625O(Arrays.asList(126, 85), false, AbstractC1641d.l.values()[Integer.parseInt(sharedPreferencesM20542c.getString("pref_remote_playpause", "4"))]), new C1625O(Arrays.asList(126, 85), true, AbstractC1641d.l.values()[Integer.parseInt(sharedPreferencesM20542c.getString("pref_remote_playpause_long", "1"))]), new C1625O(Arrays.asList(90, 87), false, AbstractC1641d.l.values()[Integer.parseInt(sharedPreferencesM20542c.getString("pref_remote_FF_next", "3"))]), new C1625O(Arrays.asList(90, 87), true, AbstractC1641d.l.values()[Integer.parseInt(sharedPreferencesM20542c.getString("pref_remote_FF_next_long", "0"))]), new C1625O(Arrays.asList(89, 88), false, AbstractC1641d.l.values()[Integer.parseInt(sharedPreferencesM20542c.getString("pref_remote_RW_Prev", "2"))]), new C1625O(Arrays.asList(89, 88), true, AbstractC1641d.l.values()[Integer.parseInt(sharedPreferencesM20542c.getString("pref_remote_RW_Prev_long", "0"))]), new C1625O(Arrays.asList(82), false, AbstractC1641d.l.values()[Integer.parseInt(sharedPreferencesM20542c.getString("pref_remote_Menu", "0"))]), new C1625O(Arrays.asList(82), true, AbstractC1641d.l.values()[Integer.parseInt(sharedPreferencesM20542c.getString("pref_remote_Menu_long", "0"))]), new C1625O(Arrays.asList(21, 166), false, AbstractC1641d.l.values()[Integer.parseInt(sharedPreferencesM20542c.getString("pref_remote_left", "17"))]), new C1625O(Arrays.asList(21, 166), true, AbstractC1641d.l.values()[Integer.parseInt(sharedPreferencesM20542c.getString("pref_remote_left_long", "18"))]), new C1625O(Arrays.asList(22, 167), false, AbstractC1641d.l.values()[Integer.parseInt(sharedPreferencesM20542c.getString("pref_remote_right", "19"))]), new C1625O(Arrays.asList(22, 167), true, AbstractC1641d.l.values()[Integer.parseInt(sharedPreferencesM20542c.getString("pref_remote_right_long", "20"))]), new C1625O(Arrays.asList(20), false, AbstractC1641d.l.values()[Integer.parseInt(sharedPreferencesM20542c.getString("pref_remote_down", "21"))]), new C1625O(Arrays.asList(20), true, AbstractC1641d.l.values()[Integer.parseInt(sharedPreferencesM20542c.getString("pref_remote_down_long", "22"))]));
    }

    /* JADX INFO: renamed from: l1 */
    void m28737l1() {
        this.f24985D.animate().alpha(0.0f).setDuration(300L).setListener(new C5736l());
    }

    /* JADX INFO: renamed from: l3 */
    C7933j m28738l3() {
        C0358h c0358hM1575k = m28762x2().m1575k();
        if (c0358hM1575k == null) {
            return null;
        }
        C7933j c7933j = new C7933j();
        c7933j.m37245q(c0358hM1575k.m1521e());
        c7933j.m37253y((int) (this.f25130g0.getCurrentPosition() / 1000));
        c7933j.m37251w(new DateTime(DateTimeZone.UTC).toString());
        c7933j.m37254z(c0358hM1575k.m1476D());
        c7933j.m37227B(c0358hM1575k.m1523f());
        c7933j.m37252x(c0358hM1575k.m1517c());
        c7933j.m37228C(c0358hM1575k.m1494M());
        c7933j.m37248t(c0358hM1575k.m1531j());
        c7933j.m37249u(c0358hM1575k.m1533k());
        c7933j.m37246r(c0358hM1575k.m1551t());
        c7933j.m37226A(c0358hM1575k.m1488J());
        c7933j.m37247s(c0358hM1575k.m1561y());
        return c7933j;
    }

    /* JADX INFO: renamed from: m3 */
    protected void mo28739m3(C7799k c7799k) {
        if (c7799k == null) {
            return;
        }
        try {
            if (this.f25142i2) {
                return;
            }
            if (!c7799k.m36316n()) {
                mo28686U0(c7799k);
                return;
            }
            mo28686U0(c7799k);
            String str = AbstractC1640c.f7083d;
            if (str == null || str.length() <= 0 || c7799k.m36315m() != AbstractC1641d.o.GIFTED_SUB || !c7799k.m36307e().equalsIgnoreCase(AbstractC1640c.f7083d)) {
                return;
            }
            new C0416b(getApplicationContext(), c7799k.m36306d(), new C0429o(20.0f, 5, 4000L), 2);
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: n1 */
    void m28740n1() {
        this.f25095Z.animate().alpha(0.0f).setDuration(this.f25109b4).setListener(new C5750z());
        this.f25105b0.animate().alpha(0.0f).setDuration(this.f25109b4).setListener(new C5710A());
        this.f25100a0.animate().alpha(0.0f).setDuration(this.f25109b4).setListener(new C5711B());
    }

    /* JADX INFO: renamed from: n3 */
    void m28741n3() {
        if (!m28679R2()) {
            m28719f1();
        }
        if (m28679R2()) {
            m28592l2();
            m28599n2();
            m28640E1();
        }
    }

    /* JADX INFO: renamed from: o1 */
    void m28742o1() {
        new Handler().postDelayed(new Runnable() { // from class: v6.W
            @Override // java.lang.Runnable
            public final void run() {
                this.f32718n.f25183r = true;
            }
        }, DateTimeConstants.MILLIS_PER_SECOND);
    }

    /* JADX INFO: renamed from: o3 */
    void m28743o3(boolean z8) {
        if (this.f25193t.getVisibility() != 8) {
            this.f25193t.setVisibility(8);
            InputMethodManager inputMethodManager = (InputMethodManager) this.f25188s.getSystemService("input_method");
            if (inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(this.f25075V.getWindowToken(), 0);
            }
            this.f25075V.clearFocus();
            m28543J0(this.f25186r2);
            return;
        }
        AbstractC1638b.m7719a(this.f25188s, "send_chat_message");
        this.f25193t.setVisibility(0);
        this.f25075V.requestFocus();
        if (this.f24993E2 && z8) {
            if (this.f25186r2 <= 150) {
                m28543J0(250);
            }
            this.f25075V.post(new RunnableC5744t());
        }
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i8, int i9, Intent intent) {
        super.onActivityResult(i8, i9, intent);
        if (i8 == 36797 && intent != null && intent.getBooleanExtra("isSuccessful", false)) {
            this.f25127f2 = false;
            this.f25030M.setImageResource(AbstractC5841m.f25765r);
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTheme(C1635Z.m7695i());
        C1635Z.m7688a(this);
        getWindow().setFlags(1024, 1024);
        m28659K2();
        if (Build.VERSION.SDK_INT >= 28) {
            getWindow().getAttributes().layoutInDisplayCutoutMode = 1;
        }
        setContentView(AbstractC5843o.f25991l);
        this.f25188s = getApplicationContext();
        this.f25149j4 = new GestureDetector(this, new C5718I());
        this.f25139h4 = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getRealMetrics(this.f25139h4);
        this.f25213x = (TextView) findViewById(AbstractC5842n.f25917q0);
        this.f25218y = (TextView) findViewById(AbstractC5842n.f25913p0);
        this.f25223z = (TextView) findViewById(AbstractC5842n.f25909o0);
        this.f24980C = (ImageView) findViewById(AbstractC5842n.f25864d);
        this.f24970A = (TextView) findViewById(AbstractC5842n.f25921r0);
        this.f24995F = (ChatRecyclerView) findViewById(AbstractC5842n.f25789F);
        this.f25000G = (ChatRecyclerView) findViewById(AbstractC5842n.f25792G);
        m28611r2();
        m28519A2(bundle);
        mo28730i3();
        this.f25037N1 = new C1635Z(getApplicationContext()).m7697j(AbstractC1641d.p.DARK);
        this.f25042O1 = new C1635Z(getApplicationContext()).m7697j(AbstractC1641d.p.BRIGHT);
        this.f24986D0 = new HandlerC5724O(this);
        if (this.f25138h3) {
            this.f25150k0 = (PlayerView) findViewById(AbstractC5842n.f25810M);
        } else {
            this.f25150k0 = (PlayerView) findViewById(AbstractC5842n.f25807L);
        }
        this.f25115d0 = (PlayerView) findViewById(AbstractC5842n.f25804K);
        this.f25120e0 = (PlayerControlView) findViewById(AbstractC5842n.f25925s0);
        this.f25208w = (ConstraintLayout) findViewById(AbstractC5842n.f25801J);
        this.f25061S0 = (GridLayout) findViewById(AbstractC5842n.f25892k);
        this.f25005H = (ImageButton) findViewById(AbstractC5842n.f25876g);
        this.f25010I = (ImageButton) findViewById(AbstractC5842n.f25880h);
        this.f25015J = (ImageButton) findViewById(AbstractC5842n.f25896l);
        this.f25020K = (ImageButton) findViewById(AbstractC5842n.f25924s);
        this.f25050Q = (ImageButton) findViewById(AbstractC5842n.f25912p);
        this.f25030M = (ImageButton) findViewById(AbstractC5842n.f25888j);
        this.f25025L = (ImageButton) findViewById(AbstractC5842n.f25928t);
        this.f25035N = (ImageButton) findViewById(AbstractC5842n.f25884i);
        this.f25040O = (ImageButton) findViewById(AbstractC5842n.f25900m);
        this.f25045P = (ImageButton) findViewById(AbstractC5842n.f25920r);
        this.f25055R = (ImageButton) findViewById(AbstractC5842n.f25872f);
        this.f25060S = (ImageButton) findViewById(AbstractC5842n.f25916q);
        this.f25065T = (ImageButton) findViewById(AbstractC5842n.f25908o);
        this.f25070U = (ImageButton) findViewById(AbstractC5842n.f25904n);
        try {
            this.f25072U1 = (LottieAnimationView) findViewById(AbstractC5842n.f25942x1);
            this.f25077V1 = (LottieAnimationView) findViewById(AbstractC5842n.f25776A1);
            this.f25082W1 = (LottieAnimationView) findViewById(AbstractC5842n.f25945y1);
            this.f25087X1 = (LottieAnimationView) findViewById(AbstractC5842n.f25948z1);
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
        this.f25085X = (CardView) findViewById(AbstractC5842n.f25775A0);
        this.f25090Y = (CardView) findViewById(AbstractC5842n.f25947z0);
        this.f25110c0 = (CardView) findViewById(AbstractC5842n.f25944y0);
        this.f25095Z = (CardView) findViewById(AbstractC5842n.f25941x0);
        this.f25100a0 = (CardView) findViewById(AbstractC5842n.f25938w0);
        this.f25105b0 = (CardView) findViewById(AbstractC5842n.f25935v0);
        m28551O2();
        this.f25185r1 = (RecyclerView) findViewById(AbstractC5842n.f25857b0);
        if (this.f25177p3) {
            m28673P2();
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) findViewById(AbstractC5842n.f25853a0);
        this.f25200u1 = constraintLayout;
        constraintLayout.setAlpha(0.0f);
        this.f25210w1 = (TextView) findViewById(AbstractC5842n.f25881h0);
        this.f25195t1 = (LinearLayout) findViewById(AbstractC5842n.f25861c0);
        this.f25193t = (LinearLayout) findViewById(AbstractC5842n.f25784D0);
        this.f25198u = (LinearLayout) findViewById(AbstractC5842n.f25778B0);
        this.f25075V = (EditText) this.f25193t.findViewById(AbstractC5842n.f25795H);
        this.f25080W = (EditText) this.f25198u.findViewById(AbstractC5842n.f25795H);
        this.f24972A1 = (RecyclerView) findViewById(AbstractC5842n.f25808L0);
        this.f24982C1 = (ConstraintLayout) findViewById(AbstractC5842n.f25811M0);
        this.f24987D1 = (RecyclerView) findViewById(AbstractC5842n.f25826R0);
        this.f24997F1 = (ConstraintLayout) findViewById(AbstractC5842n.f25829S0);
        this.f25002G1 = (RecyclerView) findViewById(AbstractC5842n.f25897l0);
        this.f25012I1 = (ConstraintLayout) findViewById(AbstractC5842n.f25901m0);
        this.f25017J1 = (RecyclerView) findViewById(AbstractC5842n.f25817O0);
        this.f25027L1 = (ConstraintLayout) findViewById(AbstractC5842n.f25820P0);
        this.f25075V.setOnKeyListener(new View.OnKeyListener() { // from class: v6.n
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i8, KeyEvent keyEvent) {
                return PlayerActivity.m28623w0(this.f32776n, view, i8, keyEvent);
            }
        });
        this.f25080W.setOnKeyListener(new View.OnKeyListener() { // from class: v6.q
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i8, KeyEvent keyEvent) {
                return PlayerActivity.m28586j(this.f32791n, view, i8, keyEvent);
            }
        });
        this.f25005H.setOnClickListener(new View.OnClickListener() { // from class: v6.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f32797n.m28692W0();
            }
        });
        this.f25005H.setOnLongClickListener(new View.OnLongClickListener() { // from class: v6.s
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return PlayerActivity.m28531E(this.f32804n, view);
            }
        });
        this.f25010I.setOnClickListener(new View.OnClickListener() { // from class: v6.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f32807n.m28689V0();
            }
        });
        this.f25015J.setOnClickListener(new View.OnClickListener() { // from class: v6.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f32812n.m28748r1();
            }
        });
        this.f25020K.setOnClickListener(new View.OnClickListener() { // from class: v6.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f32814n.m28720f2();
            }
        });
        this.f25025L.setOnClickListener(new View.OnClickListener() { // from class: v6.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f32826n.m28726h2();
            }
        });
        this.f25030M.setOnClickListener(new View.OnClickListener() { // from class: v6.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f32833n.m28713d1();
            }
        });
        this.f25050Q.setOnClickListener(new View.OnClickListener() { // from class: v6.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PlayerActivity.m28610r0(this.f32819n, view);
            }
        });
        this.f25050Q.setOnLongClickListener(new View.OnLongClickListener() { // from class: v6.H
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return PlayerActivity.m28544K(this.f32666n, view);
            }
        });
        this.f25035N.setOnClickListener(new View.OnClickListener() { // from class: v6.T
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f32711n.m28710c1();
            }
        });
        this.f25045P.setOnClickListener(new View.OnClickListener() { // from class: v6.e0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PlayerActivity.m28542J(this.f32743n, view);
            }
        });
        this.f25055R.setOnClickListener(new View.OnClickListener() { // from class: v6.p0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f32790n.m28752t1(null);
            }
        });
        this.f25060S.setOnClickListener(new View.OnClickListener() { // from class: v6.A0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f32631n.m28734k1();
            }
        });
        this.f25040O.setOnClickListener(new View.OnClickListener() { // from class: v6.L0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f32683n.m28699Y1();
            }
        });
        this.f25065T.setOnClickListener(new View.OnClickListener() { // from class: v6.M0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f32687n.m28649H2(true);
            }
        });
        this.f25070U.setOnClickListener(new View.OnClickListener() { // from class: v6.N0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f32691n.m28651I1();
            }
        });
        this.f24985D = (ImageView) findViewById(AbstractC5842n.f25852a);
        if (this.f25138h3) {
            this.f24990E = (ImageView) findViewById(AbstractC5842n.f25860c);
        } else {
            this.f24990E = (ImageView) findViewById(AbstractC5842n.f25856b);
        }
        this.f25178q = getResources().getDisplayMetrics().density;
        ConstraintLayout constraintLayout2 = (ConstraintLayout) findViewById(AbstractC5842n.f25868e);
        this.f25203v = constraintLayout2;
        constraintLayout2.setVisibility(8);
        this.f25203v.setAlpha(0.0f);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.m20787H2(1);
        linearLayoutManager.mo20731J2(true);
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(this);
        linearLayoutManager2.m20787H2(1);
        linearLayoutManager2.mo20731J2(true);
        this.f24995F.setLayoutManager(linearLayoutManager);
        this.f24995F.setItemAnimator(null);
        this.f24995F.setAlpha(0.0f);
        this.f24995F.setVisibility(8);
        this.f25000G.setLayoutManager(linearLayoutManager2);
        this.f25000G.setItemAnimator(null);
        this.f25202u3 = new C1580o(getApplicationContext(), new C1580o.b() { // from class: v6.m
            @Override // p106L6.C1580o.b
            /* JADX INFO: renamed from: a */
            public final void mo7410a(C0358h c0358h, int i8, C0358h[] c0358hArr, boolean z8) {
                PlayerActivity.m28587j0(this.f32772a, c0358h, i8, c0358hArr, z8);
            }
        });
        this.f25207v3 = new C1580o(getApplicationContext(), new C1580o.b() { // from class: v6.o
            @Override // p106L6.C1580o.b
            /* JADX INFO: renamed from: a */
            public final void mo7410a(C0358h c0358h, int i8, C0358h[] c0358hArr, boolean z8) {
                PlayerActivity.m28538H(this.f32783a, c0358h, i8, c0358hArr, z8);
            }
        });
        this.f25117d2 = new C7790b(this.f25188s, this.f25067T1.m1439c(), this.f25053Q2[1], null);
        if (this.f25152k2) {
            LinearLayout linearLayout = (LinearLayout) findViewById(AbstractC5842n.f25800I1);
            this.f25001G0 = linearLayout;
            linearLayout.setFocusable(false);
            this.f25006H0 = (LineChart) findViewById(AbstractC5842n.f25818O1);
            this.f25011I0 = (LineChart) findViewById(AbstractC5842n.f25809L1);
            this.f25016J0 = (LineChart) findViewById(AbstractC5842n.f25797H1);
            this.f25031M0 = (TextView) findViewById(AbstractC5842n.f25812M1);
            this.f25026L0 = (TextView) findViewById(AbstractC5842n.f25815N1);
            this.f25036N0 = (TextView) findViewById(AbstractC5842n.f25791F1);
            this.f25051Q0 = (TextView) findViewById(AbstractC5842n.f25899l2);
            this.f25056R0 = (TextView) findViewById(AbstractC5842n.f25794G1);
            this.f25056R0.setText(Build.BRAND + " " + Build.MODEL);
            this.f25041O0 = (TextView) findViewById(AbstractC5842n.f25821P1);
            this.f25036N0.setText(getString(AbstractC5844p.f26134m1, "beta_147", 147));
            if (AbstractC1640c.f7085f.length() > 0) {
                this.f25041O0.setText(getString(AbstractC5844p.f26162t1, AbstractC1640c.f7085f));
            } else {
                this.f25041O0.setText(AbstractC5844p.f26166u1);
            }
            this.f25046P0 = (TextView) findViewById(AbstractC5842n.f25803J1);
            if (this.f25023K2) {
                LineChart lineChart = (LineChart) findViewById(AbstractC5842n.f25806K1);
                this.f25021K0 = lineChart;
                lineChart.setVisibility(0);
                this.f25021K0.setBackgroundColor(0);
                this.f25021K0.setMaxVisibleCount(this.f25124e4);
                this.f25021K0.getDescription().m35498g(false);
                this.f25021K0.getLegend().m35498g(false);
                this.f25021K0.getXAxis().m35498g(false);
                this.f25021K0.getAxisRight().m35500i(7.0f);
                this.f25021K0.getAxisRight().m35499h(-1);
                this.f25021K0.getAxisLeft().m35498g(false);
                this.f25078V2 = new C1603a();
                Runnable runnable = new Runnable() { // from class: v6.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        PlayerActivity.m28631z(this.f32789n);
                    }
                };
                this.f25083W2 = runnable;
                this.f25078V2.m7508a(runnable);
            }
            m28669N2(this.f25006H0);
            m28669N2(this.f25011I0);
            m28669N2(this.f25016J0);
        }
        this.f25034M3 = (ConstraintLayout) findViewById(AbstractC5842n.f25926s1);
        this.f25039N3 = (LinearLayout) findViewById(AbstractC5842n.f25930t1);
        this.f25044O3 = (LinearLayout) findViewById(AbstractC5842n.f25933u1);
        this.f25049P3 = (TextClock) findViewById(AbstractC5842n.f25793G0);
        this.f25054Q3 = (TextClock) findViewById(AbstractC5842n.f25796H0);
        this.f25059R3 = (LinearLayout) findViewById(AbstractC5842n.f25832T0);
        this.f25064S3 = (LinearLayout) findViewById(AbstractC5842n.f25841W0);
        this.f25069T3 = (LinearLayout) findViewById(AbstractC5842n.f25850Z0);
        this.f25074U3 = (TextView) findViewById(AbstractC5842n.f25835U0);
        this.f25079V3 = (TextView) findViewById(AbstractC5842n.f25844X0);
        this.f25084W3 = (TextView) findViewById(AbstractC5842n.f25854a1);
        this.f25089X3 = (TextClock) findViewById(AbstractC5842n.f25838V0);
        this.f25094Y3 = (TextClock) findViewById(AbstractC5842n.f25847Y0);
        this.f25099Z3 = (TextClock) findViewById(AbstractC5842n.f25858b1);
        this.f25104a4 = (TextView) findViewById(AbstractC5842n.f25830S1);
        m28552O3();
        m28664M0();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        m28678R1();
        mo28716e1();
        if (this.f25192s3 && this.f25182q3) {
            startActivity(C1632W.m7678f(this).addFlags(67108864).addFlags(536870912));
        }
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i8, KeyEvent keyEvent) {
        if (i8 == 97 || i8 == 4) {
            if (m28715d3()) {
                this.f25193t.setVisibility(8);
                this.f25075V.setText("");
                return true;
            }
            if (m28712c3()) {
                m28649H2(false);
                return true;
            }
            if (this.f25088X2.m28823h()) {
                this.f25088X2.mo28772a();
                return true;
            }
            if (this.f25093Y2.m28823h()) {
                this.f25093Y2.mo28772a();
                return true;
            }
            if (m28718e3()) {
                m28702Z1();
                return true;
            }
            if (m28724g3()) {
                m28708b2();
                return true;
            }
            if (m28700Y2()) {
                mo28696X1();
                return true;
            }
            if (m28721f3()) {
                mo28705a2();
                return true;
            }
            if (m28703Z2()) {
                m28655J2();
                return true;
            }
            if (m28679R2()) {
                m28719f1();
                return true;
            }
            if (m28697X2() && this.f25215x1 != null) {
                keyEvent.startTracking();
                return true;
            }
            if (m28694W2() && !m28688U2()) {
                C0359i c0359iM28762x2 = m28762x2();
                C0359i c0359iM28765y2 = m28765y2();
                c0359iM28765y2.m1572h().stop();
                c0359iM28765y2.m1572h().mo36793o();
                if (c0359iM28765y2.m1569e() != null) {
                    c0359iM28765y2.m1569e().mo36176C();
                }
                c0359iM28765y2.m1573i().setVisibility(8);
                c0359iM28765y2.m1572h().mo19384f(0.0f);
                c0359iM28765y2.m1584t(null);
                c0359iM28762x2.m1572h().mo19384f(1.0f);
                if (this.f24995F.getAdapter() == c0359iM28765y2.m1568d()) {
                    this.f24995F.setAdapter(c0359iM28762x2.m1568d());
                }
                if (m28709b3()) {
                    m28740n1();
                }
                if (this.f25212w3) {
                    m28619u2();
                }
                this.f25197t3 = false;
                return true;
            }
            if (this.f25141i1) {
                if (this.f25129f4 + 2000 > System.currentTimeMillis()) {
                    this.f25134g4.m1907a();
                    return super.onKeyDown(i8, keyEvent);
                }
                this.f25129f4 = System.currentTimeMillis();
                this.f25134g4 = new C0416b(getApplicationContext(), getString(AbstractC5844p.f26145p0), new C0429o(20.0f, 5, 1000L), 1);
                return false;
            }
        }
        if (i8 == 82 && m28697X2() && this.f25215x1 != null) {
            m28606p3();
        }
        if (i8 == 19) {
            if (m28718e3()) {
                return super.onKeyDown(i8, keyEvent);
            }
            if (m28724g3()) {
                return super.onKeyDown(i8, keyEvent);
            }
            if (m28679R2()) {
                return super.onKeyDown(i8, keyEvent);
            }
            if (m28697X2()) {
                return super.onKeyDown(i8, keyEvent);
            }
            if (m28700Y2()) {
                return super.onKeyDown(i8, keyEvent);
            }
            if (m28721f3()) {
                return super.onKeyDown(i8, keyEvent);
            }
            if (m28703Z2()) {
                return super.onKeyDown(i8, keyEvent);
            }
            if (this.f25088X2.m28823h()) {
                this.f25088X2.m28811q();
                return super.onKeyDown(i8, keyEvent);
            }
            if (this.f25093Y2.m28823h()) {
                this.f25093Y2.m28778n();
                return super.onKeyDown(i8, keyEvent);
            }
            if (this.f25097Z1 == AbstractC1641d.g.LIVE) {
                m28757v1();
            }
            if (this.f25097Z1 == AbstractC1641d.g.VOD && this.f25203v.getVisibility() == 8 && this.f25200u1.getVisibility() == 8 && !m28688U2()) {
                keyEvent.startTracking();
                return true;
            }
        }
        if ((i8 == 166 || i8 == 167) && !m28682S2() && !m28697X2() && !m28718e3() && !m28688U2() && this.f25202u3 != null) {
            keyEvent.startTracking();
            return true;
        }
        if (i8 == 19 || i8 == 20 || i8 == 21 || i8 == 22) {
            this.f25137h2 = false;
        }
        if (i8 == 23 || i8 == 66 || i8 == 96) {
            if (this.f25093Y2.m28823h() || this.f25088X2.m28823h()) {
                if (this.f25093Y2.m28823h()) {
                    this.f25093Y2.m28781q();
                }
                if (this.f25088X2.m28823h()) {
                    this.f25088X2.mo28772a();
                }
                return true;
            }
            if (getCurrentFocus() != this.f25185r1 && !this.f25205v1 && !this.f25093Y2.m28823h() && !this.f25088X2.m28823h()) {
                if (this.f25061S0.getVisibility() == 8) {
                    this.f25061S0.setVisibility(0);
                }
                m28719f1();
            }
        }
        if (i8 == 44 || i8 == 32) {
            m28748r1();
            return true;
        }
        if (i8 == 47) {
            m28689V0();
            return true;
        }
        if (C1625O.f6995d.contains(Integer.valueOf(keyEvent.getKeyCode())) && !m28682S2() && !m28697X2() && !m28718e3() && !m28688U2() && !m28715d3() && !m28724g3() && !m28700Y2() && !m28721f3() && !m28703Z2()) {
            if (this.f25097Z1 == AbstractC1641d.g.VOD && (keyEvent.getKeyCode() == 21 || keyEvent.getKeyCode() == 22)) {
                mo28723g2(i8);
                return true;
            }
            keyEvent.startTracking();
            return true;
        }
        if (i8 == 31 && keyEvent.getMetaState() == 0) {
            m28692W0();
            return true;
        }
        if (i8 == 39 && !m28715d3()) {
            m28649H2(false);
        }
        if (i8 == 30) {
            m28690V1();
        }
        if (i8 == 50 && keyEvent.getMetaState() == 0) {
            m28720f2();
        }
        if ((i8 == 34 || i8 == 38) && !m28712c3()) {
            m28662L1(false);
        }
        if (i8 == 40) {
            m28710c1();
        }
        if (i8 == 41) {
            m28734k1();
        }
        return super.onKeyDown(i8, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyLongPress(int i8, KeyEvent keyEvent) {
        Log.d("PlayerActivity", "onKeyLongPress: ");
        if (i8 == 19) {
            this.f25183r = false;
            m28757v1();
            m28742o1();
            return true;
        }
        if (i8 == 4) {
            if (m28697X2() && this.f25215x1 != null) {
                this.f25183r = false;
                m28606p3();
                m28742o1();
                return true;
            }
        } else if (C1625O.f6995d.contains(Integer.valueOf(keyEvent.getKeyCode()))) {
            this.f25183r = false;
            m28636C1(keyEvent.getKeyCode(), true);
            m28742o1();
            return true;
        }
        return super.onKeyLongPress(i8, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i8, KeyEvent keyEvent) {
        C1479t c1479t;
        Log.d("PlayerActivity", "onKeyUp: can do short press:" + this.f25183r);
        if ((keyEvent.getFlags() & 256) == 0 && this.f25183r) {
            if (i8 == 4) {
                if (m28697X2() && (c1479t = this.f25215x1) != null) {
                    if (c1479t.m6850i() == 0) {
                        m28701Z0();
                    } else {
                        m28766z1();
                    }
                    return true;
                }
            } else if (i8 == 19 && !this.f25088X2.m28823h() && !this.f25093Y2.m28823h() && !m28718e3() && !m28679R2() && !m28697X2() && !m28724g3() && !m28700Y2() && !m28721f3()) {
                m28647G3();
                return true;
            }
            if (i8 == 21) {
                if (this.f25088X2.m28823h()) {
                    this.f25088X2.mo28774c();
                    return super.onKeyUp(i8, keyEvent);
                }
                if (m28642E3()) {
                    return super.onKeyUp(i8, keyEvent);
                }
                if (this.f25093Y2.m28823h()) {
                    this.f25093Y2.mo28774c();
                    return super.onKeyUp(i8, keyEvent);
                }
                if (this.f25097Z1 == AbstractC1641d.g.VOD && m28703Z2() && !m28694W2()) {
                    return super.onKeyUp(i8, keyEvent);
                }
            }
            if (i8 == 22) {
                if (this.f25088X2.m28823h()) {
                    this.f25088X2.mo28775d();
                    return super.onKeyUp(i8, keyEvent);
                }
                if (m28642E3()) {
                    return super.onKeyUp(i8, keyEvent);
                }
                if (this.f25093Y2.m28823h()) {
                    this.f25093Y2.mo28775d();
                    return super.onKeyUp(i8, keyEvent);
                }
                if (this.f25097Z1 == AbstractC1641d.g.VOD && m28703Z2()) {
                    return super.onKeyUp(i8, keyEvent);
                }
            }
            if (i8 == 20) {
                if (m28703Z2()) {
                    return super.onKeyUp(i8, keyEvent);
                }
                if (this.f25088X2.m28823h()) {
                    this.f25088X2.m28812s();
                    return super.onKeyUp(i8, keyEvent);
                }
                if (this.f25093Y2.m28823h()) {
                    this.f25093Y2.m28780p();
                    return super.onKeyUp(i8, keyEvent);
                }
                if (m28642E3()) {
                    return super.onKeyUp(i8, keyEvent);
                }
            }
            if (C1625O.f6995d.contains(Integer.valueOf(keyEvent.getKeyCode()))) {
                m28636C1(keyEvent.getKeyCode(), false);
                return true;
            }
        }
        return super.onKeyUp(i8, keyEvent);
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent != null && intent.getData() != null) {
            m28527C2(intent.getData());
        } else {
            m28762x2().m1584t((C0358h) intent.getSerializableExtra(getResources().getString(AbstractC5844p.f26054Q)));
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return true;
    }

    @Override // android.app.Activity
    protected void onPause() {
        Log.d("PlayerActivity", "onPause() was called");
        super.onPause();
    }

    @Override // android.app.Activity
    protected void onResume() {
        Log.d("PlayerActivity", "onResume() was called ");
        super.onResume();
        if (this.f25130g0 == null) {
            C7790b c7790b = this.f25117d2;
            if (c7790b != null) {
                c7790b.m36184O();
            }
            m28663L2();
            mo28666M2();
            mo28732j2();
            mo28656J3(m28762x2(), true);
            new Handler().postDelayed(new Runnable() { // from class: v6.X
                @Override // java.lang.Runnable
                public final void run() {
                    PlayerActivity.m28574d(this.f32721n);
                }
            }, 1000L);
        }
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (m28762x2() == null || m28762x2().m1575k() == null || bundle == null) {
            return;
        }
        bundle.putInt("key_previous_channel_id", m28762x2().m1575k().m1561y());
        if (m28762x2().m1575k().m1529i() != null) {
            bundle.putInt("key_previous_stream_category", m28762x2().m1575k().m1529i().ordinal());
        } else {
            bundle.putInt("key_previous_stream_category", AbstractC1641d.n.GAME.ordinal());
        }
    }

    @Override // android.app.Activity
    protected void onStart() {
        Log.d("PlayerActivity", "onStart was called");
        super.onStart();
        C6137c.m30717c().m30732p(this);
        if (this.f25132g2) {
            return;
        }
        m28719f1();
    }

    @Override // android.app.Activity
    protected void onStop() {
        Log.d("PlayerActivity", "onStop() was called");
        C6137c.m30717c().m30734s(this);
        m28681S1(m28762x2());
        m28681S1(m28765y2());
        m28751s3();
        super.onStop();
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.f25149j4.onTouchEvent(motionEvent);
        return super.onTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: p1 */
    InterfaceC0811c m28744p1() {
        return new C5730f();
    }

    /* JADX INFO: renamed from: q1 */
    void m28745q1(int i8) {
        int i9 = this.f25114c4;
        if (i9 != -1 && i9 != 0 && i9 > i8 && m28762x2() != null && m28762x2().m1575k() != null) {
            AbstractC1618H.m7611b(this.f25188s, m28762x2().m1575k().m1531j(), i8 + "", this.f25114c4 + "");
        }
        this.f25114c4 = i8;
    }

    /* JADX INFO: renamed from: q2 */
    C7775k m28746q2(int i8) {
        C7775k c7775k = new C7775k(new ArrayList(), "Dynamic Data");
        c7775k.m36030k0(C7724i.a.LEFT);
        c7775k.m36076F0(C7775k.a.HORIZONTAL_BEZIER);
        c7775k.m36031l0(i8);
        c7775k.m36080D0(1.5f);
        c7775k.m36075E0(false);
        c7775k.m36033n0(false);
        c7775k.m36035p0(false);
        c7775k.m36078B0(true);
        c7775k.m36079C0(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{AbstractC0577c.m2717p(i8, 110), 0}));
        c7775k.m36034o0(C7720e.b.CIRCLE);
        return c7775k;
    }

    /* JADX INFO: renamed from: q3 */
    void m28747q3(String str) {
        C1479t c1479t = new C1479t(1, str);
        this.f25215x1 = c1479t;
        c1479t.f6126a.add(AbstractC1641d.n.SEARCH_STREAM);
        this.f25215x1.f6126a.add(AbstractC1641d.n.SEARCH_GAME);
        this.f25215x1.f6126a.add(AbstractC1641d.n.SEARCH_CHANNEL);
        SharedPreferences sharedPreferencesM20542c = C4032f.m20542c(this.f25188s);
        if (sharedPreferencesM20542c == null) {
            return;
        }
        boolean z8 = sharedPreferencesM20542c.getBoolean("pref_show_language_row_games", false);
        if (sharedPreferencesM20542c.getBoolean("pref_language_row_as_primary", false) && z8) {
            this.f25215x1.m6864y(true);
            this.f25215x1.m6841B(true);
            this.f25215x1.f6127b.add(AbstractC1641d.n.GAME_LANGUAGE);
            this.f25215x1.f6127b.add(AbstractC1641d.n.GAME);
        } else {
            this.f25215x1.f6127b.add(AbstractC1641d.n.GAME);
            if (z8) {
                this.f25215x1.f6127b.add(AbstractC1641d.n.GAME_LANGUAGE);
                this.f25215x1.m6841B(true);
            }
        }
        this.f25215x1.m6856q();
        this.f25215x1.m6862w(0);
        this.f25215x1.m6861v(0);
        m28667M3();
        m28731j1(this.f25215x1.m6842a(), true);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 1);
        gridLayoutManager.m20787H2(0);
        this.f25185r1.setLayoutManager(gridLayoutManager);
        m28668N1();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: r1 */
    public void m28748r1() {
        if (this.f25150k0.getVisibility() == 8) {
            new C0416b(getApplicationContext(), getResources().getString(AbstractC5844p.f26161t0), new C0429o(20.0f, 5, 2000L), 1);
            return;
        }
        if (this.f25212w3) {
            new C0416b(getApplicationContext(), getResources().getString(AbstractC5844p.f26165u0), new C0429o(20.0f, 5, 2000L), 1);
            return;
        }
        if (this.f25093Y2.m28823h()) {
            new C0416b(getApplicationContext(), getResources().getString(AbstractC5844p.f26101e0), new C0429o(20.0f, 5, 2000L), 1);
            return;
        }
        if (this.f25088X2.m28823h()) {
            this.f25088X2.mo28772a();
            return;
        }
        if (m28703Z2()) {
            m28655J2();
        }
        AbstractC1638b.m7719a(this.f25188s, "modify_multiview");
        this.f25088X2.mo28773b();
    }

    /* JADX INFO: renamed from: r3 */
    void m28749r3() {
        String strM1613b;
        AbstractC1638b.m7719a(this.f25188s, "open_external_player");
        try {
            strM1613b = ((C0362l) m28762x2().m1575k().m1502Q().get(1)).m1613b();
        } catch (Exception e9) {
            AbstractC1642e.m7753b(e9);
            e9.printStackTrace();
            strM1613b = null;
        }
        if (strM1613b != null) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(Uri.parse(strM1613b), "video/*");
            startActivity(Intent.createChooser(intent, getString(AbstractC5844p.f26136n)));
        }
    }

    /* JADX INFO: renamed from: s2 */
    protected void m28750s2() {
        if (m28735k2()) {
            m28674P3(this.f25011I0, (float) (this.f24996F0 / Math.pow(10.0d, 3.0d)), -18611, getString(AbstractC5844p.f26150q1, AbstractC1643f.m7757a(this.f24996F0, true)), this.f25091Y0);
            this.f24996F0 = 0L;
            this.f24986D0.sendEmptyMessageDelayed(10006, 1000L);
            if (m28762x2() != null && m28762x2().m1572h() != null) {
                float fMo36788i = m28762x2().m1572h().mo36788i() / 1000.0f;
                if (fMo36788i > 0.0f) {
                    m28674P3(this.f25016J0, fMo36788i, -1023342, getString(AbstractC5844p.f26142o1, String.format(Locale.US, "%.2f", Float.valueOf(fMo36788i))), this.f25091Y0);
                }
            }
            this.f25091Y0++;
        }
    }

    /* JADX INFO: renamed from: s3 */
    void m28751s3() {
        C8007e c8007e = this.f25159m0;
        if (c8007e != null) {
            c8007e.m37543b();
            this.f25159m0 = null;
        }
        C8007e c8007e2 = this.f25164n0;
        if (c8007e2 != null) {
            c8007e2.m37543b();
            this.f25164n0 = null;
        }
        C8007e c8007e3 = this.f25169o0;
        if (c8007e3 != null) {
            c8007e3.m37543b();
            this.f25169o0 = null;
        }
        ExoPlayer exoPlayer = this.f25130g0;
        if (exoPlayer != null) {
            exoPlayer.stop();
            this.f25130g0.mo19128b();
            this.f25130g0 = null;
            this.f25140i0 = null;
            PlayerView playerView = this.f25115d0;
            if (playerView != null) {
                playerView.setPlayer(null);
            }
            PlayerControlView playerControlView = this.f25120e0;
            if (playerControlView != null) {
                playerControlView.setPlayer(null);
            }
        }
        ExoPlayer exoPlayer2 = this.f25145j0;
        if (exoPlayer2 != null) {
            exoPlayer2.stop();
            this.f25145j0.mo19128b();
            this.f25145j0 = null;
            this.f25155l0 = null;
            PlayerView playerView2 = this.f25150k0;
            if (playerView2 != null) {
                playerView2.setPlayer(null);
            }
        }
        ExoPlayer exoPlayer3 = this.f25184r0;
        if (exoPlayer3 != null) {
            exoPlayer3.stop();
            this.f25184r0.mo19128b();
            this.f25184r0 = null;
            this.f25174p0 = null;
            WeakReference weakReference = this.f25194t0;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            ((PlayerView) this.f25194t0.get()).setPlayer(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: t1 */
    public void m28752t1(C0358h c0358h) {
        if (c0358h == null) {
            c0358h = m28762x2().m1575k();
        }
        Intent intent = new Intent(this, (Class<?>) ChannelDetailsActivity.class);
        intent.putExtra(getString(AbstractC5844p.f26054Q), c0358h);
        startActivityForResult(intent, 5, ActivityOptions.makeSceneTransitionAnimation(this, new Pair[0]).toBundle());
    }

    /* JADX INFO: renamed from: t2 */
    protected void m28753t2() {
        if (!m28735k2()) {
            return;
        }
        try {
            try {
                m28674P3(this.f25006H0, (float) (this.f24991E0 / Math.pow(10.0d, 3.0d)), -10177034, getString(AbstractC5844p.f26138n1, AbstractC1643f.m7758b(this.f24991E0, true, true)), this.f25086X0);
                String string = getString(AbstractC5844p.f26154r1, Integer.valueOf(this.f25115d0.getWidth()), Integer.valueOf(this.f25115d0.getHeight()));
                int i8 = this.f25066T0;
                int i9 = this.f25071U0;
                ExoPlayer exoPlayer = this.f25130g0;
                if (exoPlayer != null && exoPlayer.mo19403x().f34688b > 0) {
                    i8 = this.f25130g0.mo19403x().f34687a;
                    i9 = this.f25130g0.mo19403x().f34688b;
                }
                String string2 = getString(AbstractC5844p.f26170v1, Integer.valueOf(i8), Integer.valueOf(i9));
                this.f25026L0.setText(string);
                this.f25031M0.setText(string2);
                this.f24986D0.sendEmptyMessageDelayed(10005, 1000L);
                this.f25086X0++;
            } catch (Exception e9) {
                e = e9;
                AbstractC1642e.m7753b(e);
                e.printStackTrace();
            }
        } catch (Exception e10) {
            e = e10;
        }
    }

    /* JADX INFO: renamed from: t3 */
    protected void m28754t3(C7790b c7790b, String str) {
        if (c7790b == null) {
            return;
        }
        C7799k c7799kM36366M = new C7799k.a().m36357D(str).m36377X(true).m36366M();
        new C7804p(new WeakReference(this.f25188s), this.f25067T1.m1440d(), this.f25067T1.m1438b(), false).m36408d(c7799kM36366M);
        c7790b.m36186Q(c7799kM36366M);
    }

    /* JADX INFO: renamed from: u1 */
    void m28755u1() {
        m28719f1();
        Intent intent = new Intent(this, (Class<?>) OpenChatInAppQRcodeActivity.class);
        intent.putExtra("Stream", m28762x2().m1575k());
        startActivity(intent);
    }

    /* JADX INFO: renamed from: u3 */
    void m28756u3() {
        this.f25203v.animate().alpha(1.0f).setDuration(this.f25109b4).setListener(new C5745u());
    }

    /* JADX INFO: renamed from: v1 */
    void m28757v1() {
        if (this.f25215x1 == null || this.f25220y1) {
            return;
        }
        this.f25220y1 = true;
        AbstractC1638b.m7719a(this.f25188s, "open_peek_row");
        this.f25215x1.m6863x();
        this.f25215x1.m6862w(0);
        this.f25215x1.m6861v(1);
        m28667M3();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 1);
        gridLayoutManager.m20787H2(0);
        this.f25185r1.setLayoutManager(gridLayoutManager);
        final AbstractC1641d.n nVarM6842a = this.f25215x1.m6842a();
        if (nVarM6842a == AbstractC1641d.n.GAME || nVarM6842a == AbstractC1641d.n.GAME_LANGUAGE) {
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            m28714d2(new Runnable() { // from class: v6.I
                @Override // java.lang.Runnable
                public final void run() {
                    PlayerActivity.m28625x(this.f32668n, jElapsedRealtime, nVarM6842a);
                }
            });
        } else {
            m28714d2(new Runnable() { // from class: v6.J
                @Override // java.lang.Runnable
                public final void run() {
                    PlayerActivity.m28564W();
                }
            });
            m28728i1(nVarM6842a, true, m28762x2().m1575k());
        }
        m28668N1();
    }

    /* JADX INFO: renamed from: v2 */
    String m28758v2(ImageButton imageButton) {
        int id = imageButton.getId();
        if (id == AbstractC5842n.f25876g) {
            if (m28694W2()) {
                return getString(AbstractC5844p.f26103e2);
            }
            return imageButton.getTag() + "";
        }
        if (id != AbstractC5842n.f25924s) {
            return imageButton.getTag() + "";
        }
        if (m28694W2() && this.f25144i4) {
            return getString(AbstractC5844p.f26107f2);
        }
        return imageButton.getTag() + "";
    }

    /* JADX INFO: renamed from: v3 */
    void m28759v3(C2398o c2398o) {
        if (m28676Q2()) {
            C7859Q.c cVar = new C7859Q.c(this.f25188s);
            int i8 = C5748x.f25300a[this.f25176p2.ordinal()];
            if (i8 == 1) {
                cVar.mo11258Q(1920, 1080);
            } else if (i8 == 2) {
                cVar.mo11258Q(1280, 720);
            } else if (i8 == 3) {
                cVar.mo11258Q(852, 480);
            }
            c2398o.mo11211n(cVar.mo11254J());
        }
    }

    /* JADX INFO: renamed from: w1 */
    void m28760w1() {
        if (this.f25088X2.m28823h()) {
            this.f25088X2.mo28772a();
        }
        if (this.f25093Y2.m28823h()) {
            this.f25093Y2.mo28772a();
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.m20787H2(1);
        this.f24972A1.setLayoutManager(linearLayoutManager);
        C1170r c1170r = new C1170r(m28762x2().m1575k().m1502Q(), new C1170r.a() { // from class: v6.V
            @Override // p079I6.C1170r.a
            /* JADX INFO: renamed from: a */
            public final void mo5208a(C0362l c0362l) {
                PlayerActivity.m28561T(this.f32716a, c0362l);
            }
        });
        this.f24977B1 = c1170r;
        this.f24972A1.setAdapter(c1170r);
        new Handler().postDelayed(new RunnableC5717H(this.f24972A1, 0), 100L);
    }

    /* JADX INFO: renamed from: w2 */
    void m28761w2() {
        AbstractC1541a.m7235a(new AbstractC1541a.c() { // from class: v6.i0
            @Override // p102L2.AbstractC1541a.c
            /* JADX INFO: renamed from: a */
            public final void mo96a() {
                PlayerActivity.m28569a0(this.f32762a);
            }
        });
    }

    /* JADX INFO: renamed from: x2 */
    C0359i m28762x2() {
        return (C0359i) this.f25102a2.get(0);
    }

    /* JADX INFO: renamed from: x3 */
    void m28763x3(int i8) {
        this.f25185r1.getLayoutParams().height = i8;
        this.f25185r1.requestLayout();
        this.f25195t1.getLayoutParams().height = i8;
        this.f25195t1.requestLayout();
    }

    /* JADX INFO: renamed from: y1 */
    void m28764y1() {
        AbstractC1638b.m7719a(this.f25188s, "pause_chat");
        boolean z8 = this.f25142i2;
        this.f25142i2 = !z8;
        if (z8) {
            m28762x2().m1568d().m36186Q(new C7799k.a().m36357D(getString(AbstractC5844p.f26120j)).m36377X(true).m36358E("FF0000").m36366M());
        } else {
            m28762x2().m1568d().m36186Q(new C7799k.a().m36357D(getString(AbstractC5844p.f26116i)).m36377X(true).m36358E("FF0000").m36366M());
        }
    }

    /* JADX INFO: renamed from: y2 */
    C0359i m28765y2() {
        return (C0359i) this.f25102a2.get(1);
    }

    /* JADX INFO: renamed from: z1 */
    void m28766z1() {
        this.f25215x1.m6848g();
        m28667M3();
        if (this.f25215x1.m6852m() == 0) {
            m28728i1(this.f25215x1.m6842a(), false, m28762x2().m1575k());
        } else if (this.f25215x1.m6852m() == 1) {
            m28731j1(this.f25215x1.m6842a(), false);
        }
    }

    /* JADX INFO: renamed from: z2 */
    C0359i m28767z2(C7790b c7790b) {
        C0359i c0359i = null;
        if (this.f25102a2.size() > 0) {
            for (C0359i c0359i2 : this.f25102a2) {
                if (c0359i2 != null && c0359i2.m1568d() != null && c0359i2.m1568d() == c7790b) {
                    c0359i = c0359i2;
                }
            }
        }
        return c0359i;
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.PlayerActivity$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5731g implements AbstractC1653p.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ SharedPreferences f25282a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ PlayerActivity f25283b;

        C5731g(PlayerActivity playerActivity, SharedPreferences sharedPreferences) {
            this.f25282a = sharedPreferences;
            this.f25283b = playerActivity;
        }

        @Override // p115M6.AbstractC1653p.a
        /* JADX INFO: renamed from: c */
        public void mo7862c() {
            AbstractC1640c.f7063M = AbstractC1640c.m7728d();
            String string = this.f25282a.getString("prefs_languagerow", "");
            if (!string.equals("")) {
                AbstractC1640c.f7092m = (String) AbstractC1640c.m7729e().get(string);
                AbstractC1640c.f7093n = string;
            }
            if (AbstractC7803o.m36399a() == null) {
                AbstractC7803o.m36401c();
            }
            this.f25283b.m28733j3();
        }

        @Override // p115M6.AbstractC1653p.a
        /* JADX INFO: renamed from: b */
        public void mo7861b() {
        }

        @Override // p115M6.AbstractC1653p.a
        /* JADX INFO: renamed from: d */
        public void mo7863d() {
        }

        @Override // p115M6.AbstractC1653p.a
        /* JADX INFO: renamed from: a */
        public void mo7860a(String str) {
        }
    }

    /* JADX INFO: renamed from: W */
    public static /* synthetic */ void m28564W() {
    }

    /* JADX INFO: renamed from: T0 */
    void m28683T0() {
    }

    /* JADX INFO: renamed from: X1 */
    protected void mo28696X1() {
    }

    /* JADX INFO: renamed from: a2 */
    protected void mo28705a2() {
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.PlayerActivity$A */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5710A implements Animator.AnimatorListener {
        C5710A() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            PlayerActivity.this.f25105b0.setVisibility(8);
            PlayerActivity.this.f25105b0.setAlpha(1.0f);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.PlayerActivity$B */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5711B implements Animator.AnimatorListener {
        C5711B() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            PlayerActivity.this.f25100a0.setVisibility(8);
            PlayerActivity.this.f25100a0.setAlpha(1.0f);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.PlayerActivity$D */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5713D implements Animator.AnimatorListener {
        C5713D() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            PlayerActivity.this.f24982C1.setVisibility(0);
            PlayerActivity.this.m28760w1();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.PlayerActivity$E */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5714E implements Animator.AnimatorListener {
        C5714E() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            PlayerActivity.this.f24982C1.setVisibility(8);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.PlayerActivity$i */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5733i implements Animator.AnimatorListener {
        C5733i() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            PlayerActivity.this.f24997F1.setVisibility(0);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.PlayerActivity$j */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5734j implements Animator.AnimatorListener {
        C5734j() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            PlayerActivity.this.f24997F1.setVisibility(8);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.PlayerActivity$k */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5735k implements Animator.AnimatorListener {
        C5735k() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            PlayerActivity.this.f25110c0.setVisibility(8);
            PlayerActivity.this.f25110c0.setAlpha(1.0f);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.PlayerActivity$l */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5736l implements Animator.AnimatorListener {
        C5736l() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            PlayerActivity playerActivity = PlayerActivity.this;
            playerActivity.m28652I2(playerActivity.f24985D);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.PlayerActivity$n */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5738n implements Animator.AnimatorListener {
        C5738n() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            PlayerActivity.this.f25200u1.setVisibility(8);
            C1476q c1476q = PlayerActivity.this.f25190s1;
            if (c1476q != null) {
                c1476q.m6821h0();
                PlayerActivity.this.f25190s1 = null;
            }
            RecyclerView recyclerView = PlayerActivity.this.f25185r1;
            if (recyclerView != null) {
                recyclerView.setAdapter(null);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.PlayerActivity$o */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5739o implements Animator.AnimatorListener {
        C5739o() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            PlayerActivity.this.f25200u1.setVisibility(0);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.PlayerActivity$q */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5741q implements Animator.AnimatorListener {
        C5741q() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            PlayerActivity.this.f24995F.setVisibility(0);
            PlayerActivity playerActivity = PlayerActivity.this;
            playerActivity.f25093Y2.f25241m = true;
            playerActivity.f25103a3.m28799e();
            if (PlayerActivity.this.f24995F.getAdapter() != null) {
                ChatRecyclerView chatRecyclerView = PlayerActivity.this.f24995F;
                chatRecyclerView.mo18574F1(chatRecyclerView.getAdapter().mo5153m());
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.PlayerActivity$r */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5742r implements Animator.AnimatorListener {
        C5742r() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            PlayerActivity.this.f24995F.setVisibility(8);
            PlayerActivity playerActivity = PlayerActivity.this;
            playerActivity.f25093Y2.f25241m = false;
            playerActivity.f25103a3.m28798d();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.PlayerActivity$s */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5743s implements Animator.AnimatorListener {
        C5743s() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            PlayerActivity.this.f25203v.setVisibility(8);
            PlayerActivity.this.f25061S0.setVisibility(8);
            PlayerActivity playerActivity = PlayerActivity.this;
            if (playerActivity.f25212w3) {
                playerActivity.m28633z3(AbstractC1641d.m.MULTIWATCH_NORMAL);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.PlayerActivity$u */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5745u implements Animator.AnimatorListener {
        C5745u() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            PlayerActivity.this.f25203v.setVisibility(0);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.PlayerActivity$v */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5746v implements Animator.AnimatorListener {
        C5746v() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            PlayerActivity.this.f25085X.setVisibility(8);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.PlayerActivity$w */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5747w implements Animator.AnimatorListener {
        C5747w() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            PlayerActivity.this.f25203v.setVisibility(0);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.PlayerActivity$y */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5749y implements Animator.AnimatorListener {
        C5749y() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            PlayerActivity.this.f25090Y.setVisibility(8);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.PlayerActivity$z */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5750z implements Animator.AnimatorListener {
        C5750z() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            PlayerActivity.this.f25095Z.setVisibility(8);
            PlayerActivity.this.f25095Z.setAlpha(1.0f);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: C3 */
    void mo28637C3(String str) {
    }

    /* JADX INFO: renamed from: g2 */
    void mo28723g2(int i8) {
    }
}
