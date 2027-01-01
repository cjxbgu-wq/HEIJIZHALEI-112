package androidx.appcompat.widget;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f1216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextClassifier f1217b;

    x(TextView textView) {
        this.f1216a = (TextView) x.h.c(textView);
    }

    public TextClassifier a() {
        TextClassifier textClassifier = this.f1217b;
        if (textClassifier != null) {
            return textClassifier;
        }
        TextClassificationManager textClassificationManager = (TextClassificationManager) this.f1216a.getContext().getSystemService(TextClassificationManager.class);
        return textClassificationManager != null ? textClassificationManager.getTextClassifier() : TextClassifier.NO_OP;
    }

    public void b(TextClassifier textClassifier) {
        this.f1217b = textClassifier;
    }
}
