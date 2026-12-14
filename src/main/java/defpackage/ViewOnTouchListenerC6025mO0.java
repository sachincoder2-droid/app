package defpackage;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: mO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnTouchListenerC6025mO0 implements View.OnTouchListener {
    public final /* synthetic */ AbstractC6293nO0 O;

    public ViewOnTouchListenerC6025mO0(AbstractC6293nO0 abstractC6293nO0) {
        this.O = abstractC6293nO0;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        C6901pf c6901pf;
        int action = motionEvent.getAction();
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        AbstractC6293nO0 abstractC6293nO0 = this.O;
        if (action == 0 && (c6901pf = abstractC6293nO0.j0) != null && c6901pf.isShowing() && x >= 0 && x < abstractC6293nO0.j0.getWidth() && y >= 0 && y < abstractC6293nO0.j0.getHeight()) {
            abstractC6293nO0.f0.postDelayed(abstractC6293nO0.b0, 250L);
            return false;
        }
        if (action != 1) {
            return false;
        }
        abstractC6293nO0.f0.removeCallbacks(abstractC6293nO0.b0);
        return false;
    }
}
