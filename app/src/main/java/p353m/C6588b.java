package p353m;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;
import p297g.AbstractC6159h;

/* JADX INFO: renamed from: m.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6588b extends ContextWrapper {

    /* JADX INFO: renamed from: f */
    private static Configuration f28908f;

    /* JADX INFO: renamed from: a */
    private int f28909a;

    /* JADX INFO: renamed from: b */
    private Resources.Theme f28910b;

    /* JADX INFO: renamed from: c */
    private LayoutInflater f28911c;

    /* JADX INFO: renamed from: d */
    private Configuration f28912d;

    /* JADX INFO: renamed from: e */
    private Resources f28913e;

    public C6588b(Context context, int i8) {
        super(context);
        this.f28909a = i8;
    }

    /* JADX INFO: renamed from: b */
    private Resources m32102b() {
        if (this.f28913e == null) {
            Configuration configuration = this.f28912d;
            if (configuration == null || (Build.VERSION.SDK_INT >= 26 && m32104e(configuration))) {
                this.f28913e = super.getResources();
            } else {
                this.f28913e = createConfigurationContext(this.f28912d).getResources();
            }
        }
        return this.f28913e;
    }

    /* JADX INFO: renamed from: d */
    private void m32103d() {
        boolean z8 = this.f28910b == null;
        if (z8) {
            this.f28910b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f28910b.setTo(theme);
            }
        }
        m32107f(this.f28910b, this.f28909a, z8);
    }

    /* JADX INFO: renamed from: e */
    private static boolean m32104e(Configuration configuration) {
        if (configuration == null) {
            return true;
        }
        if (f28908f == null) {
            Configuration configuration2 = new Configuration();
            configuration2.fontScale = 0.0f;
            f28908f = configuration2;
        }
        return configuration.equals(f28908f);
    }

    /* JADX INFO: renamed from: a */
    public void m32105a(Configuration configuration) {
        if (this.f28913e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f28912d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f28912d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    /* JADX INFO: renamed from: c */
    public int m32106c() {
        return this.f28909a;
    }

    /* JADX INFO: renamed from: f */
    protected void m32107f(Resources.Theme theme, int i8, boolean z8) {
        theme.applyStyle(i8, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return m32102b();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f28911c == null) {
            this.f28911c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f28911c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f28910b;
        if (theme != null) {
            return theme;
        }
        if (this.f28909a == 0) {
            this.f28909a = AbstractC6159h.f27501c;
        }
        m32103d();
        return this.f28910b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i8) {
        if (this.f28909a != i8) {
            this.f28909a = i8;
            m32103d();
        }
    }

    public C6588b(Context context, Resources.Theme theme) {
        super(context);
        this.f28910b = theme;
    }
}
