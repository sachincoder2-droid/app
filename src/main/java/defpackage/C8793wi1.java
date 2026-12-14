package defpackage;

import android.view.MotionEvent;

/* JADX INFO: renamed from: wi1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8793wi1 {
    public static final C8793wi1 a = new C8793wi1();

    public final boolean a(MotionEvent motionEvent, int i) {
        float rawX = motionEvent.getRawX(i);
        if (!Float.isInfinite(rawX) && !Float.isNaN(rawX)) {
            float rawY = motionEvent.getRawY(i);
            if (!Float.isInfinite(rawY) && !Float.isNaN(rawY)) {
                return true;
            }
        }
        return false;
    }
}
