package defpackage;

import android.view.ScaleGestureDetector;

/* JADX INFO: loaded from: classes.dex */
public final class TK1 extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final /* synthetic */ WK1 a;

    public TK1(WK1 wk1) {
        this.a = wk1;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        this.a.getClass();
        return true;
    }
}
