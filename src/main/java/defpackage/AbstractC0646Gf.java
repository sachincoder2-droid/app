package defpackage;

import android.text.StaticLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: Gf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0646Gf {
    public abstract void a(StaticLayout.Builder builder, TextView textView);

    public boolean b(TextView textView) {
        return ((Boolean) C0750Hf.e(textView, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue();
    }
}
