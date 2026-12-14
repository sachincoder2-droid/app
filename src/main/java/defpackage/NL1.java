package defpackage;

import android.view.Choreographer;

/* JADX INFO: loaded from: classes.dex */
public abstract class NL1 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new ML1(runnable, 0));
    }
}
