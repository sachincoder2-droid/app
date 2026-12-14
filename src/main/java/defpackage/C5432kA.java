package defpackage;

import android.graphics.Canvas;

/* JADX INFO: renamed from: kA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5432kA {
    public static final C5432kA a = new C5432kA();

    public final void a(Canvas canvas, boolean z) {
        if (z) {
            canvas.enableZ();
        } else {
            canvas.disableZ();
        }
    }
}
