package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class UI0 extends FI0 {
    public final /* synthetic */ XI0 b;
    public final /* synthetic */ InterfaceC0555Fi0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UI0(XI0 xi0, InterfaceC0555Fi0 interfaceC0555Fi0, String str) {
        super(str);
        this.b = xi0;
        this.c = interfaceC0555Fi0;
    }

    @Override // defpackage.InterfaceC2611Zc1
    public final InterfaceC2877ad1 f(InterfaceC3145bd1 interfaceC3145bd1, List list, long j) {
        XI0 xi0 = this.b;
        xi0.V.O = interfaceC3145bd1.getLayoutDirection();
        xi0.V.P = interfaceC3145bd1.a();
        xi0.V.Q = interfaceC3145bd1.p();
        boolean zU = interfaceC3145bd1.u();
        InterfaceC0555Fi0 interfaceC0555Fi0 = this.c;
        if (zU || xi0.O.Q == null) {
            xi0.R = 0;
            InterfaceC2877ad1 interfaceC2877ad1 = (InterfaceC2877ad1) interfaceC0555Fi0.j(xi0.V, new C5772lS(j));
            return new TI0(interfaceC2877ad1, xi0, xi0.R, interfaceC2877ad1, 1);
        }
        xi0.S = 0;
        InterfaceC2877ad1 interfaceC2877ad2 = (InterfaceC2877ad1) interfaceC0555Fi0.j(xi0.W, new C5772lS(j));
        return new TI0(interfaceC2877ad2, xi0, xi0.S, interfaceC2877ad2, 0);
    }
}
