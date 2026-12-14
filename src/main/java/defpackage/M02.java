package defpackage;

import android.graphics.Point;
import android.view.ScrollCaptureTarget;
import android.view.View;
import java.util.Arrays;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final class M02 {
    public final C9126xy1 a = T03.h(Boolean.FALSE, H53.Y);

    public final void a(View view, C7280r42 c7280r42, PU pu, Consumer<ScrollCaptureTarget> consumer) {
        C8266uk1 c8266uk1 = new C8266uk1(new N02[16]);
        AbstractC8254uh3.d(c7280r42.a(), 0, new L02(c8266uk1));
        Arrays.sort(c8266uk1.O, 0, c8266uk1.Q, B52.b(C7677sZ1.W, C7677sZ1.X));
        N02 n02 = (N02) (c8266uk1.l() ? null : c8266uk1.O[c8266uk1.Q - 1]);
        if (n02 == null) {
            return;
        }
        C3639dU c3639dUD = AbstractC8746wY2.d(pu);
        C6477o42 c6477o42 = n02.a;
        C2765aC0 c2765aC0 = n02.c;
        ScrollCaptureCallbackC4426gQ scrollCaptureCallbackC4426gQ = new ScrollCaptureCallbackC4426gQ(c6477o42, c2765aC0, c3639dUD, this);
        AbstractC0472En1 abstractC0472En1 = (AbstractC0472En1) n02.d;
        C6298nP1 c6298nP1P = Sg3.f(abstractC0472En1).P(abstractC0472En1, true);
        long jA = Kf3.a(c2765aC0.a, c2765aC0.b);
        ScrollCaptureTarget scrollCaptureTargetI = CS1.i(view, Lf3.f(Lf3.e(c6298nP1P)), new Point((int) (jA >> 32), (int) (jA & 4294967295L)), scrollCaptureCallbackC4426gQ);
        scrollCaptureTargetI.setScrollBounds(Lf3.f(c2765aC0));
        consumer.accept(scrollCaptureTargetI);
    }
}
