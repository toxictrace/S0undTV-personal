package androidx.leanback.widget;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.media.SoundPool;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.speech.RecognitionListener;
import android.speech.SpeechRecognizer;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.joda.time.DateTimeConstants;
import p354m0.AbstractC6592c;
import p354m0.AbstractC6593d;
import p354m0.AbstractC6596g;
import p354m0.AbstractC6597h;
import p354m0.AbstractC6598i;
import p354m0.AbstractC6599j;
import p354m0.AbstractC6600k;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class SearchBar extends RelativeLayout {

    /* JADX INFO: renamed from: N */
    static final String f16721N = "SearchBar";

    /* JADX INFO: renamed from: A */
    private final int f16722A;

    /* JADX INFO: renamed from: B */
    private final int f16723B;

    /* JADX INFO: renamed from: C */
    private final int f16724C;

    /* JADX INFO: renamed from: D */
    private int f16725D;

    /* JADX INFO: renamed from: E */
    private int f16726E;

    /* JADX INFO: renamed from: F */
    private int f16727F;

    /* JADX INFO: renamed from: G */
    private SpeechRecognizer f16728G;

    /* JADX INFO: renamed from: H */
    private boolean f16729H;

    /* JADX INFO: renamed from: I */
    SoundPool f16730I;

    /* JADX INFO: renamed from: J */
    SparseIntArray f16731J;

    /* JADX INFO: renamed from: K */
    boolean f16732K;

    /* JADX INFO: renamed from: L */
    private final Context f16733L;

    /* JADX INFO: renamed from: M */
    private InterfaceC3707l f16734M;

    /* JADX INFO: renamed from: n */
    InterfaceC3706k f16735n;

    /* JADX INFO: renamed from: o */
    SearchEditText f16736o;

    /* JADX INFO: renamed from: p */
    SpeechOrbView f16737p;

    /* JADX INFO: renamed from: q */
    private ImageView f16738q;

    /* JADX INFO: renamed from: r */
    String f16739r;

    /* JADX INFO: renamed from: s */
    private String f16740s;

    /* JADX INFO: renamed from: t */
    private String f16741t;

    /* JADX INFO: renamed from: u */
    private Drawable f16742u;

    /* JADX INFO: renamed from: v */
    final Handler f16743v;

    /* JADX INFO: renamed from: w */
    private final InputMethodManager f16744w;

    /* JADX INFO: renamed from: x */
    boolean f16745x;

    /* JADX INFO: renamed from: y */
    private Drawable f16746y;

    /* JADX INFO: renamed from: z */
    private final int f16747z;

    /* JADX INFO: renamed from: androidx.leanback.widget.SearchBar$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class RunnableC3696a implements Runnable {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ int f16748n;

        RunnableC3696a(int i8) {
            this.f16748n = i8;
        }

        @Override // java.lang.Runnable
        public void run() {
            SearchBar.this.f16730I.play(SearchBar.this.f16731J.get(this.f16748n), 1.0f, 1.0f, 1, 0, 1.0f);
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.SearchBar$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class ViewOnFocusChangeListenerC3697b implements View.OnFocusChangeListener {
        ViewOnFocusChangeListenerC3697b() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z8) {
            if (z8) {
                SearchBar.this.m18453h();
            } else {
                SearchBar.this.m18449a();
            }
            SearchBar.this.m18458n(z8);
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.SearchBar$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class RunnableC3698c implements Runnable {
        RunnableC3698c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SearchBar searchBar = SearchBar.this;
            searchBar.setSearchQueryInternal(searchBar.f16736o.getText().toString());
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.SearchBar$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C3700e implements SearchEditText.InterfaceC3709b {
        C3700e() {
        }

        @Override // androidx.leanback.widget.SearchEditText.InterfaceC3709b
        /* JADX INFO: renamed from: a */
        public void mo18459a() {
            SearchBar searchBar = SearchBar.this;
            InterfaceC3706k interfaceC3706k = searchBar.f16735n;
            if (interfaceC3706k != null) {
                interfaceC3706k.mo18462c(searchBar.f16739r);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.SearchBar$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C3701f implements TextView.OnEditorActionListener {

        /* JADX INFO: renamed from: androidx.leanback.widget.SearchBar$f$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SearchBar.this.m18456k();
            }
        }

        /* JADX INFO: renamed from: androidx.leanback.widget.SearchBar$f$b */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SearchBar searchBar = SearchBar.this;
                searchBar.f16735n.mo18462c(searchBar.f16739r);
            }
        }

        /* JADX INFO: renamed from: androidx.leanback.widget.SearchBar$f$c */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class c implements Runnable {
            c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SearchBar searchBar = SearchBar.this;
                searchBar.f16745x = true;
                searchBar.f16737p.requestFocus();
            }
        }

        C3701f() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i8, KeyEvent keyEvent) {
            if (3 == i8 || i8 == 0) {
                SearchBar searchBar = SearchBar.this;
                if (searchBar.f16735n != null) {
                    searchBar.m18449a();
                    SearchBar.this.f16743v.postDelayed(new a(), 500L);
                    return true;
                }
            }
            if (1 == i8) {
                SearchBar searchBar2 = SearchBar.this;
                if (searchBar2.f16735n != null) {
                    searchBar2.m18449a();
                    SearchBar.this.f16743v.postDelayed(new b(), 500L);
                    return true;
                }
            }
            if (2 != i8) {
                return false;
            }
            SearchBar.this.m18449a();
            SearchBar.this.f16743v.postDelayed(new c(), 500L);
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.SearchBar$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class ViewOnClickListenerC3702g implements View.OnClickListener {
        ViewOnClickListenerC3702g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SearchBar.this.m18457l();
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.SearchBar$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class ViewOnFocusChangeListenerC3703h implements View.OnFocusChangeListener {
        ViewOnFocusChangeListenerC3703h() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z8) {
            if (z8) {
                SearchBar.this.m18449a();
                SearchBar searchBar = SearchBar.this;
                if (searchBar.f16745x) {
                    searchBar.m18454i();
                    SearchBar.this.f16745x = false;
                }
            } else {
                SearchBar.this.m18455j();
            }
            SearchBar.this.m18458n(z8);
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.SearchBar$i */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class RunnableC3704i implements Runnable {
        RunnableC3704i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SearchBar.this.f16736o.requestFocusFromTouch();
            SearchBar.this.f16736o.dispatchTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 0, SearchBar.this.f16736o.getWidth(), SearchBar.this.f16736o.getHeight(), 0));
            SearchBar.this.f16736o.dispatchTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 1, SearchBar.this.f16736o.getWidth(), SearchBar.this.f16736o.getHeight(), 0));
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.SearchBar$k */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface InterfaceC3706k {
        /* JADX INFO: renamed from: a */
        void mo18460a(String str);

        /* JADX INFO: renamed from: b */
        void mo18461b(String str);

        /* JADX INFO: renamed from: c */
        void mo18462c(String str);
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.SearchBar$l */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface InterfaceC3707l {
        /* JADX INFO: renamed from: a */
        void mo18463a();
    }

    public SearchBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: renamed from: b */
    private boolean m18445b() {
        return this.f16737p.isFocused();
    }

    /* JADX INFO: renamed from: c */
    private void m18446c(Context context) {
        int[] iArr = {AbstractC6599j.f29205a, AbstractC6599j.f29207c, AbstractC6599j.f29206b, AbstractC6599j.f29208d};
        for (int i8 = 0; i8 < 4; i8++) {
            int i9 = iArr[i8];
            this.f16731J.put(i9, this.f16730I.load(context, i9, 1));
        }
    }

    /* JADX INFO: renamed from: d */
    private void m18447d(int i8) {
        this.f16743v.post(new RunnableC3696a(i8));
    }

    /* JADX INFO: renamed from: m */
    private void m18448m() {
        String string = getResources().getString(AbstractC6600k.f29211c);
        if (!TextUtils.isEmpty(this.f16741t)) {
            string = m18445b() ? getResources().getString(AbstractC6600k.f29214f, this.f16741t) : getResources().getString(AbstractC6600k.f29213e, this.f16741t);
        } else if (m18445b()) {
            string = getResources().getString(AbstractC6600k.f29212d);
        }
        this.f16740s = string;
        SearchEditText searchEditText = this.f16736o;
        if (searchEditText != null) {
            searchEditText.setHint(string);
        }
    }

    /* JADX INFO: renamed from: a */
    void m18449a() {
        this.f16744w.hideSoftInputFromWindow(this.f16736o.getWindowToken(), 0);
    }

    /* JADX INFO: renamed from: e */
    void m18450e() {
        m18447d(AbstractC6599j.f29205a);
    }

    /* JADX INFO: renamed from: f */
    void m18451f() {
        m18447d(AbstractC6599j.f29207c);
    }

    /* JADX INFO: renamed from: g */
    void m18452g() {
        m18447d(AbstractC6599j.f29208d);
    }

    public Drawable getBadgeDrawable() {
        return this.f16742u;
    }

    public CharSequence getHint() {
        return this.f16740s;
    }

    public String getTitle() {
        return this.f16741t;
    }

    /* JADX INFO: renamed from: h */
    void m18453h() {
        this.f16743v.post(new RunnableC3704i());
    }

    /* JADX INFO: renamed from: i */
    public void m18454i() {
        if (this.f16732K) {
            return;
        }
        if (!hasFocus()) {
            requestFocus();
        }
        if (this.f16728G == null) {
            return;
        }
        if (getContext().checkCallingOrSelfPermission("android.permission.RECORD_AUDIO") != 0) {
            InterfaceC3707l interfaceC3707l = this.f16734M;
            if (interfaceC3707l == null) {
                throw new IllegalStateException("android.permission.RECORD_AUDIO required for search");
            }
            interfaceC3707l.mo18463a();
            return;
        }
        this.f16732K = true;
        this.f16736o.setText("");
        Intent intent = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "free_form");
        intent.putExtra("android.speech.extra.PARTIAL_RESULTS", true);
        this.f16728G.setRecognitionListener(new C3705j());
        this.f16729H = true;
        this.f16728G.startListening(intent);
    }

    /* JADX INFO: renamed from: j */
    public void m18455j() {
        if (this.f16732K) {
            this.f16736o.setText(this.f16739r);
            this.f16736o.setHint(this.f16740s);
            this.f16732K = false;
            if (this.f16728G == null) {
                return;
            }
            this.f16737p.m18474i();
            if (this.f16729H) {
                this.f16728G.cancel();
                this.f16729H = false;
            }
            this.f16728G.setRecognitionListener(null);
        }
    }

    /* JADX INFO: renamed from: k */
    void m18456k() {
        InterfaceC3706k interfaceC3706k;
        if (TextUtils.isEmpty(this.f16739r) || (interfaceC3706k = this.f16735n) == null) {
            return;
        }
        interfaceC3706k.mo18461b(this.f16739r);
    }

    /* JADX INFO: renamed from: l */
    void m18457l() {
        if (this.f16732K) {
            m18455j();
        } else {
            m18454i();
        }
    }

    /* JADX INFO: renamed from: n */
    void m18458n(boolean z8) {
        if (z8) {
            this.f16746y.setAlpha(this.f16726E);
            if (m18445b()) {
                this.f16736o.setTextColor(this.f16724C);
                this.f16736o.setHintTextColor(this.f16724C);
            } else {
                this.f16736o.setTextColor(this.f16722A);
                this.f16736o.setHintTextColor(this.f16724C);
            }
        } else {
            this.f16746y.setAlpha(this.f16725D);
            this.f16736o.setTextColor(this.f16747z);
            this.f16736o.setHintTextColor(this.f16723B);
        }
        m18448m();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f16730I = new SoundPool(2, 1, 0);
        m18446c(this.f16733L);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        m18455j();
        this.f16730I.release();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f16746y = ((RelativeLayout) findViewById(AbstractC6596g.f29116f0)).getBackground();
        this.f16736o = (SearchEditText) findViewById(AbstractC6596g.f29122i0);
        ImageView imageView = (ImageView) findViewById(AbstractC6596g.f29114e0);
        this.f16738q = imageView;
        Drawable drawable = this.f16742u;
        if (drawable != null) {
            imageView.setImageDrawable(drawable);
        }
        this.f16736o.setOnFocusChangeListener(new ViewOnFocusChangeListenerC3697b());
        this.f16736o.addTextChangedListener(new C3699d(new RunnableC3698c()));
        this.f16736o.setOnKeyboardDismissListener(new C3700e());
        this.f16736o.setOnEditorActionListener(new C3701f());
        this.f16736o.setPrivateImeOptions("escapeNorth,voiceDismiss");
        SpeechOrbView speechOrbView = (SpeechOrbView) findViewById(AbstractC6596g.f29118g0);
        this.f16737p = speechOrbView;
        speechOrbView.setOnOrbClickedListener(new ViewOnClickListenerC3702g());
        this.f16737p.setOnFocusChangeListener(new ViewOnFocusChangeListenerC3703h());
        m18458n(hasFocus());
        m18448m();
    }

    public void setBadgeDrawable(Drawable drawable) {
        this.f16742u = drawable;
        ImageView imageView = this.f16738q;
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
            if (drawable != null) {
                this.f16738q.setVisibility(0);
            } else {
                this.f16738q.setVisibility(8);
            }
        }
    }

    @Override // android.view.View
    public void setNextFocusDownId(int i8) {
        this.f16737p.setNextFocusDownId(i8);
        this.f16736o.setNextFocusDownId(i8);
    }

    public void setPermissionListener(InterfaceC3707l interfaceC3707l) {
        this.f16734M = interfaceC3707l;
    }

    public void setSearchAffordanceColors(SearchOrbView.C3710a c3710a) {
        SpeechOrbView speechOrbView = this.f16737p;
        if (speechOrbView != null) {
            speechOrbView.setNotListeningOrbColors(c3710a);
        }
    }

    public void setSearchAffordanceColorsInListening(SearchOrbView.C3710a c3710a) {
        SpeechOrbView speechOrbView = this.f16737p;
        if (speechOrbView != null) {
            speechOrbView.setListeningOrbColors(c3710a);
        }
    }

    public void setSearchBarListener(InterfaceC3706k interfaceC3706k) {
        this.f16735n = interfaceC3706k;
    }

    public void setSearchQuery(String str) {
        m18455j();
        this.f16736o.setText(str);
        setSearchQueryInternal(str);
    }

    void setSearchQueryInternal(String str) {
        if (TextUtils.equals(this.f16739r, str)) {
            return;
        }
        this.f16739r = str;
        InterfaceC3706k interfaceC3706k = this.f16735n;
        if (interfaceC3706k != null) {
            interfaceC3706k.mo18460a(str);
        }
    }

    public void setSpeechRecognizer(SpeechRecognizer speechRecognizer) {
        m18455j();
        SpeechRecognizer speechRecognizer2 = this.f16728G;
        if (speechRecognizer2 != null) {
            speechRecognizer2.setRecognitionListener(null);
            if (this.f16729H) {
                this.f16728G.cancel();
                this.f16729H = false;
            }
        }
        this.f16728G = speechRecognizer;
    }

    public void setTitle(String str) {
        this.f16741t = str;
        m18448m();
    }

    public SearchBar(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f16743v = new Handler();
        this.f16745x = false;
        this.f16731J = new SparseIntArray();
        this.f16732K = false;
        this.f16733L = context;
        Resources resources = getResources();
        LayoutInflater.from(getContext()).inflate(AbstractC6598i.f29172H, (ViewGroup) this, true);
        this.f16727F = getResources().getDimensionPixelSize(AbstractC6593d.f29024T);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, this.f16727F);
        layoutParams.addRule(10, -1);
        setLayoutParams(layoutParams);
        setBackgroundColor(0);
        setClipChildren(false);
        this.f16739r = "";
        this.f16744w = (InputMethodManager) context.getSystemService("input_method");
        this.f16722A = resources.getColor(AbstractC6592c.f28999l);
        this.f16747z = resources.getColor(AbstractC6592c.f28998k);
        this.f16726E = resources.getInteger(AbstractC6597h.f29161e);
        this.f16725D = resources.getInteger(AbstractC6597h.f29162f);
        this.f16724C = resources.getColor(AbstractC6592c.f28997j);
        this.f16723B = resources.getColor(AbstractC6592c.f28996i);
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.SearchBar$j */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C3705j implements RecognitionListener {
        C3705j() {
        }

        @Override // android.speech.RecognitionListener
        public void onError(int i8) {
            switch (i8) {
                case 1:
                    Log.w(SearchBar.f16721N, "recognizer network timeout");
                    break;
                case 2:
                    Log.w(SearchBar.f16721N, "recognizer network error");
                    break;
                case 3:
                    Log.w(SearchBar.f16721N, "recognizer audio error");
                    break;
                case 4:
                    Log.w(SearchBar.f16721N, "recognizer server error");
                    break;
                case 5:
                    Log.w(SearchBar.f16721N, "recognizer client error");
                    break;
                case 6:
                    Log.w(SearchBar.f16721N, "recognizer speech timeout");
                    break;
                case 7:
                    Log.w(SearchBar.f16721N, "recognizer no match");
                    break;
                case 8:
                    Log.w(SearchBar.f16721N, "recognizer busy");
                    break;
                case DateTimeConstants.SEPTEMBER /* 9 */:
                    Log.w(SearchBar.f16721N, "recognizer insufficient permissions");
                    break;
                default:
                    Log.d(SearchBar.f16721N, "recognizer other error");
                    break;
            }
            SearchBar.this.m18455j();
            SearchBar.this.m18450e();
        }

        @Override // android.speech.RecognitionListener
        public void onPartialResults(Bundle bundle) {
            ArrayList<String> stringArrayList = bundle.getStringArrayList("results_recognition");
            if (stringArrayList == null || stringArrayList.size() == 0) {
                return;
            }
            SearchBar.this.f16736o.mo17962g(stringArrayList.get(0), stringArrayList.size() > 1 ? stringArrayList.get(1) : null);
        }

        @Override // android.speech.RecognitionListener
        public void onReadyForSpeech(Bundle bundle) {
            SearchBar.this.f16737p.m18473h();
            SearchBar.this.m18451f();
        }

        @Override // android.speech.RecognitionListener
        public void onResults(Bundle bundle) {
            ArrayList<String> stringArrayList = bundle.getStringArrayList("results_recognition");
            if (stringArrayList != null) {
                SearchBar.this.f16739r = stringArrayList.get(0);
                SearchBar searchBar = SearchBar.this;
                searchBar.f16736o.setText(searchBar.f16739r);
                SearchBar.this.m18456k();
            }
            SearchBar.this.m18455j();
            SearchBar.this.m18452g();
        }

        @Override // android.speech.RecognitionListener
        public void onRmsChanged(float f9) {
            SearchBar.this.f16737p.setSoundLevel(f9 < 0.0f ? 0 : (int) (f9 * 10.0f));
        }

        @Override // android.speech.RecognitionListener
        public void onBeginningOfSpeech() {
        }

        @Override // android.speech.RecognitionListener
        public void onEndOfSpeech() {
        }

        @Override // android.speech.RecognitionListener
        public void onBufferReceived(byte[] bArr) {
        }

        @Override // android.speech.RecognitionListener
        public void onEvent(int i8, Bundle bundle) {
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.SearchBar$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C3699d implements TextWatcher {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ Runnable f16752n;

        C3699d(Runnable runnable) {
            this.f16752n = runnable;
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i8, int i9, int i10) {
            SearchBar searchBar = SearchBar.this;
            if (searchBar.f16732K) {
                return;
            }
            searchBar.f16743v.removeCallbacks(this.f16752n);
            SearchBar.this.f16743v.post(this.f16752n);
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i8, int i9, int i10) {
        }
    }

    @Deprecated
    public void setSpeechRecognitionCallback(InterfaceC3771x0 interfaceC3771x0) {
    }
}
