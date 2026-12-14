package defpackage;

import android.view.autofill.AutofillManager;

/* JADX INFO: renamed from: Qm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1713Qm extends AutofillManager.AutofillCallback {
    public static final C1713Qm a = new C1713Qm();

    public final void a(N9 n9) {
        n9.c.registerCallback(this);
    }

    public final void b(N9 n9) {
        n9.c.unregisterCallback(this);
    }
}
