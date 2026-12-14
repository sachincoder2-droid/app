package defpackage;

import android.graphics.Rect;
import android.view.ScrollCaptureSession;
import java.util.function.Consumer;

/* JADX INFO: renamed from: dQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3623dQ extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ ScrollCaptureCallbackC4426gQ T;
    public final /* synthetic */ ScrollCaptureSession U;
    public final /* synthetic */ Rect V;
    public final /* synthetic */ Consumer W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3623dQ(ScrollCaptureCallbackC4426gQ scrollCaptureCallbackC4426gQ, ScrollCaptureSession scrollCaptureSession, Rect rect, Consumer consumer, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = scrollCaptureCallbackC4426gQ;
        this.U = scrollCaptureSession;
        this.V = rect;
        this.W = consumer;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3623dQ) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3623dQ(this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            ScrollCaptureSession scrollCaptureSession = this.U;
            Rect rect = this.V;
            C2765aC0 c2765aC0 = new C2765aC0(rect.left, rect.top, rect.right, rect.bottom);
            this.S = 1;
            obj = ScrollCaptureCallbackC4426gQ.a(this.T, scrollCaptureSession, c2765aC0, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        this.W.accept(Lf3.f((C2765aC0) obj));
        return UG2.a;
    }
}
