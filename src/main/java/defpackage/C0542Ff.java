package defpackage;

import android.text.StaticLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: Ff, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0542Ff extends C0438Ef {
    @Override // defpackage.C0438Ef, defpackage.AbstractC0646Gf
    public void a(StaticLayout.Builder builder, TextView textView) {
        builder.setTextDirection(textView.getTextDirectionHeuristic());
    }

    @Override // defpackage.AbstractC0646Gf
    public boolean b(TextView textView) {
        return textView.isHorizontallyScrollable();
    }
}
