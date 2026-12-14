package defpackage;

import android.R;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public abstract class AN {
    public static final ViewGroup.LayoutParams a = new ViewGroup.LayoutParams(-2, -2);

    public static void a(AbstractActivityC9503zN abstractActivityC9503zN, JN jn) {
        View childAt = ((ViewGroup) abstractActivityC9503zN.getWindow().getDecorView().findViewById(R.id.content)).getChildAt(0);
        C5496kQ c5496kQ = childAt instanceof C5496kQ ? (C5496kQ) childAt : null;
        if (c5496kQ != null) {
            c5496kQ.setParentCompositionContext(null);
            c5496kQ.setContent(jn);
            return;
        }
        C5496kQ c5496kQ2 = new C5496kQ(abstractActivityC9503zN);
        c5496kQ2.setParentCompositionContext(null);
        c5496kQ2.setContent(jn);
        View decorView = abstractActivityC9503zN.getWindow().getDecorView();
        if (AbstractC8244uf3.a(decorView) == null) {
            AbstractC8244uf3.d(decorView, abstractActivityC9503zN);
        }
        if (AbstractC9048xf3.f(decorView) == null) {
            AbstractC9048xf3.i(decorView, abstractActivityC9503zN);
        }
        if (AbstractC8780wf3.b(decorView) == null) {
            AbstractC8780wf3.c(decorView, abstractActivityC9503zN);
        }
        abstractActivityC9503zN.setContentView(c5496kQ2, a);
    }
}
