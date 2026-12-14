package defpackage;

import android.view.inputmethod.InputConnectionWrapper;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class JQ1 extends InputConnectionWrapper {
    public static final AtomicBoolean a = new AtomicBoolean(false);

    public static void a(int i) {
        if (a.compareAndSet(false, true)) {
            try {
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("IME cursor updates refused mode=" + i + " - legacy text field crash guard (Compose 1.7.3)");
            } catch (Throwable unused) {
            }
        }
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int i) {
        a(i);
        return false;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int i, int i2) {
        a(i);
        return false;
    }
}
