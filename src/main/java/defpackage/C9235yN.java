package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: yN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9235yN extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ AbstractActivityC9503zN Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9235yN(AbstractActivityC9503zN abstractActivityC9503zN, int i) {
        super(0);
        this.P = i;
        this.Q = abstractActivityC9503zN;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                AbstractActivityC9503zN abstractActivityC9503zN = this.Q;
                return new ZX1(abstractActivityC9503zN.getApplication(), abstractActivityC9503zN, abstractActivityC9503zN.getIntent() != null ? abstractActivityC9503zN.getIntent().getExtras() : null);
            case 1:
                this.Q.reportFullyDrawn();
                return UG2.a;
            case 2:
                AbstractActivityC9503zN abstractActivityC9503zN2 = this.Q;
                ViewTreeObserverOnDrawListenerC8699wN viewTreeObserverOnDrawListenerC8699wN = abstractActivityC9503zN2.T;
                return new C9596zi0(new C9235yN(abstractActivityC9503zN2, 1));
            default:
                AbstractActivityC9503zN abstractActivityC9503zN3 = this.Q;
                C0068Aq1 c0068Aq1 = new C0068Aq1(new Z9(abstractActivityC9503zN3, 14));
                if (Build.VERSION.SDK_INT >= 33) {
                    if (AbstractC2894ag3.b(Looper.myLooper(), Looper.getMainLooper())) {
                        abstractActivityC9503zN3.getClass();
                        abstractActivityC9503zN3.O.a(new C1625Pq(1, c0068Aq1, abstractActivityC9503zN3));
                    } else {
                        new Handler(Looper.getMainLooper()).post(new M7(17, abstractActivityC9503zN3, c0068Aq1));
                    }
                }
                return c0068Aq1;
        }
    }
}
