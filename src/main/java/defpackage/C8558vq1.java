package defpackage;

import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;

/* JADX INFO: renamed from: vq1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8558vq1 {
    public static final C8558vq1 a = new C8558vq1();

    public final OnBackInvokedCallback a(InterfaceC0035Ai0 interfaceC0035Ai0) {
        return new C5288je(interfaceC0035Ai0, 2);
    }

    public final void b(Object obj, int i, Object obj2) {
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i, (OnBackInvokedCallback) obj2);
    }

    public final void c(Object obj, Object obj2) {
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
