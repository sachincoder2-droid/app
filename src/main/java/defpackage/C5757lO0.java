package defpackage;

import android.os.Handler;
import android.widget.AbsListView;

/* JADX INFO: renamed from: lO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5757lO0 implements AbsListView.OnScrollListener {
    public final /* synthetic */ AbstractC6293nO0 a;

    public C5757lO0(AbstractC6293nO0 abstractC6293nO0) {
        this.a = abstractC6293nO0;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        if (i == 1) {
            AbstractC6293nO0 abstractC6293nO0 = this.a;
            if (abstractC6293nO0.j0.getInputMethodMode() == 2 || abstractC6293nO0.j0.getContentView() == null) {
                return;
            }
            Handler handler = abstractC6293nO0.f0;
            RunnableC5489kO0 runnableC5489kO0 = abstractC6293nO0.b0;
            handler.removeCallbacks(runnableC5489kO0);
            runnableC5489kO0.run();
        }
    }
}
