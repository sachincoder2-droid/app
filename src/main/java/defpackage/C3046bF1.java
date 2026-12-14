package defpackage;

import android.view.View;

/* JADX INFO: renamed from: bF1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3046bF1 implements InterfaceC2142Up0 {
    public final View a;

    public C3046bF1(View view) {
        this.a = view;
    }

    public final void a(int i) {
        boolean z = i == 0;
        View view = this.a;
        if (z) {
            view.performHapticFeedback(0);
        } else if (i == 9) {
            view.performHapticFeedback(9);
        }
    }
}
