package defpackage;

import android.os.CancellationSignal;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;

/* JADX INFO: renamed from: ne, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6360ne {
    public static final C6360ne a = new C6360ne();

    public final void a(C3875eM0 c3875eM0, C4901iA2 c4901iA2, HandwritingGesture handwritingGesture, JL2 jl2, Executor executor, IntConsumer intConsumer, InterfaceC0139Bi0 interfaceC0139Bi0) {
        int i = c3875eM0 != null ? C1934Sp0.a.i(c3875eM0, handwritingGesture, c4901iA2, jl2, interfaceC0139Bi0) : 3;
        if (intConsumer == null) {
            return;
        }
        if (executor != null) {
            executor.execute(new RunnableC6092me(intConsumer, i, 0));
        } else {
            intConsumer.accept(i);
        }
    }

    public final boolean b(C3875eM0 c3875eM0, C4901iA2 c4901iA2, PreviewableHandwritingGesture previewableHandwritingGesture, CancellationSignal cancellationSignal) {
        if (c3875eM0 != null) {
            return C1934Sp0.a.A(c3875eM0, previewableHandwritingGesture, c4901iA2, cancellationSignal);
        }
        return false;
    }
}
