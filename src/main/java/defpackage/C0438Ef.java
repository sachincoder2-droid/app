package defpackage;

import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.widget.TextView;

/* JADX INFO: renamed from: Ef, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0438Ef extends AbstractC0646Gf {
    @Override // defpackage.AbstractC0646Gf
    public void a(StaticLayout.Builder builder, TextView textView) {
        builder.setTextDirection((TextDirectionHeuristic) C0750Hf.e(textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR));
    }
}
