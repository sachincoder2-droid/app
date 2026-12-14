package defpackage;

import android.window.BackEvent;

/* JADX INFO: renamed from: le, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5824le {
    public static final C5824le a = new C5824le();

    public final BackEvent a(float f, float f2, float f3, int i) {
        return new BackEvent(f, f2, f3, i);
    }

    public final float b(BackEvent backEvent) {
        return backEvent.getProgress();
    }

    public final int c(BackEvent backEvent) {
        return backEvent.getSwipeEdge();
    }

    public final float d(BackEvent backEvent) {
        return backEvent.getTouchX();
    }

    public final float e(BackEvent backEvent) {
        return backEvent.getTouchY();
    }
}
