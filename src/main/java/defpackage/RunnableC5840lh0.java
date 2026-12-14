package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: renamed from: lh0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC5840lh0 implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ ViewOnTouchListenerC7000q2 P;

    public /* synthetic */ RunnableC5840lh0(ViewOnTouchListenerC7000q2 viewOnTouchListenerC7000q2, int i) {
        this.O = i;
        this.P = viewOnTouchListenerC7000q2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.O) {
            case 0:
                ViewParent parent = this.P.R.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                break;
            default:
                ViewOnTouchListenerC7000q2 viewOnTouchListenerC7000q2 = this.P;
                viewOnTouchListenerC7000q2.a();
                View view = viewOnTouchListenerC7000q2.R;
                if (view.isEnabled() && !view.isLongClickable() && viewOnTouchListenerC7000q2.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    viewOnTouchListenerC7000q2.U = true;
                    break;
                }
                break;
        }
    }
}
