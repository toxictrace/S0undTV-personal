package androidx.appcompat.widget;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import p126O.AbstractC1770h;

/* JADX INFO: renamed from: androidx.appcompat.widget.w */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3426w {

    /* JADX INFO: renamed from: a */
    private TextView f14141a;

    /* JADX INFO: renamed from: b */
    private TextClassifier f14142b;

    /* JADX INFO: renamed from: androidx.appcompat.widget.w$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {
        /* JADX INFO: renamed from: a */
        static TextClassifier m15501a(TextView textView) {
            TextClassificationManager textClassificationManager = (TextClassificationManager) textView.getContext().getSystemService(TextClassificationManager.class);
            return textClassificationManager != null ? textClassificationManager.getTextClassifier() : TextClassifier.NO_OP;
        }
    }

    C3426w(TextView textView) {
        this.f14141a = (TextView) AbstractC1770h.m8443g(textView);
    }

    /* JADX INFO: renamed from: a */
    public TextClassifier m15499a() {
        TextClassifier textClassifier = this.f14142b;
        return textClassifier == null ? a.m15501a(this.f14141a) : textClassifier;
    }

    /* JADX INFO: renamed from: b */
    public void m15500b(TextClassifier textClassifier) {
        this.f14142b = textClassifier;
    }
}
