package defpackage;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: ac, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2870ac extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ HJ1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2870ac(HJ1 hj1, int i) {
        super(1);
        this.P = i;
        this.Q = hj1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                this.Q.m(((InterfaceC7876tI0) obj).l());
                break;
            case 1:
                C3568dC0 c3568dC0 = new C3568dC0(((C3568dC0) obj).a);
                HJ1 hj1 = this.Q;
                hj1.m1setPopupContentSizefhxjrPA(c3568dC0);
                hj1.n();
                break;
            default:
                InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) obj;
                HJ1 hj2 = this.Q;
                Handler handler = hj2.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    interfaceC0035Ai0.a();
                } else {
                    Handler handler2 = hj2.getHandler();
                    if (handler2 != null) {
                        handler2.post(new RunnableC6072ma(5, interfaceC0035Ai0));
                    }
                }
                break;
        }
        return UG2.a;
    }
}
