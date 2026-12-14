package defpackage;

import android.view.Choreographer;
import java.util.List;

/* JADX INFO: renamed from: Dc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0322Dc implements InterfaceC6114mi1 {
    public final /* synthetic */ int O;
    public final Object P;
    public final Object Q;

    public C0322Dc(Choreographer choreographer, C0114Bc c0114Bc) {
        this.O = 0;
        this.P = choreographer;
        this.Q = c0114Bc;
    }

    @Override // defpackage.PU
    public final Object C(Object obj, InterfaceC0555Fi0 interfaceC0555Fi0) {
        switch (this.O) {
            case 0:
                break;
        }
        return interfaceC0555Fi0.j(obj, this);
    }

    @Override // defpackage.PU
    public final PU H(PU pu) {
        switch (this.O) {
            case 0:
                break;
        }
        return AbstractC1743Qt1.b(this, pu);
    }

    @Override // defpackage.PU
    public final NU N(OU ou) {
        switch (this.O) {
            case 0:
                break;
        }
        return UN1.b(this, ou);
    }

    @Override // defpackage.PU
    public final PU f0(OU ou) {
        switch (this.O) {
            case 0:
                break;
        }
        return UN1.c(this, ou);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    @Override // defpackage.InterfaceC6114mi1
    public final Object k0(InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC4174fU interfaceC4174fU) {
        C5647kz1 c5647kz1;
        boolean z;
        Object objU;
        C0322Dc c0322Dc;
        switch (this.O) {
            case 0:
                C0114Bc c0114Bc = (C0114Bc) this.Q;
                if (c0114Bc == null) {
                    NU nuN = interfaceC4174fU.h().N(Ki3.S);
                    c0114Bc = nuN instanceof C0114Bc ? (C0114Bc) nuN : null;
                }
                C2181Uz c2181Uz = new C2181Uz(1, AbstractC3162bg3.d(interfaceC4174fU));
                c2181Uz.w();
                ChoreographerFrameCallbackC0218Cc choreographerFrameCallbackC0218Cc = new ChoreographerFrameCallbackC0218Cc(c2181Uz, this, interfaceC0139Bi0);
                if (c0114Bc == null || !AbstractC2894ag3.b(c0114Bc.P, (Choreographer) this.P)) {
                    ((Choreographer) this.P).postFrameCallback(choreographerFrameCallbackC0218Cc);
                    c2181Uz.y(new C1(10, this, choreographerFrameCallbackC0218Cc));
                } else {
                    synchronized (c0114Bc.R) {
                        c0114Bc.T.add(choreographerFrameCallbackC0218Cc);
                        if (!c0114Bc.W) {
                            c0114Bc.W = true;
                            c0114Bc.P.postFrameCallback(c0114Bc.X);
                        }
                        break;
                    }
                    c2181Uz.y(new C1(9, c0114Bc, choreographerFrameCallbackC0218Cc));
                }
                return c2181Uz.u();
            default:
                if (interfaceC4174fU instanceof C5647kz1) {
                    c5647kz1 = (C5647kz1) interfaceC4174fU;
                    int i = c5647kz1.V;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c5647kz1.V = i - Integer.MIN_VALUE;
                    } else {
                        c5647kz1 = new C5647kz1(this, interfaceC4174fU);
                    }
                } else {
                    c5647kz1 = new C5647kz1(this, interfaceC4174fU);
                }
                Object objK0 = c5647kz1.T;
                XU xu = XU.O;
                int i2 = c5647kz1.V;
                if (i2 != 0) {
                    if (i2 == 1) {
                        interfaceC0139Bi0 = c5647kz1.S;
                        c0322Dc = c5647kz1.R;
                        Gg3.i(objK0);
                    } else {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Gg3.i(objK0);
                    }
                    return objK0;
                }
                Gg3.i(objK0);
                C2881ae0 c2881ae0 = (C2881ae0) this.Q;
                c5647kz1.R = this;
                c5647kz1.S = interfaceC0139Bi0;
                c5647kz1.V = 1;
                synchronized (c2881ae0.b) {
                    z = c2881ae0.a;
                }
                if (z) {
                    objU = UG2.a;
                } else {
                    C2181Uz c2181Uz2 = new C2181Uz(1, AbstractC3162bg3.d(c5647kz1));
                    c2181Uz2.w();
                    synchronized (c2881ae0.b) {
                        ((List) c2881ae0.c).add(c2181Uz2);
                    }
                    c2181Uz2.y(new C1562Pa0(8, c2881ae0, c2181Uz2));
                    objU = c2181Uz2.u();
                    if (objU != xu) {
                        objU = UG2.a;
                    }
                }
                if (objU == xu) {
                    return xu;
                }
                c0322Dc = this;
                InterfaceC6114mi1 interfaceC6114mi1 = (InterfaceC6114mi1) c0322Dc.P;
                c5647kz1.R = null;
                c5647kz1.S = null;
                c5647kz1.V = 2;
                objK0 = interfaceC6114mi1.k0(interfaceC0139Bi0, c5647kz1);
                if (objK0 == xu) {
                    return xu;
                }
                return objK0;
        }
    }

    public C0322Dc(InterfaceC6114mi1 interfaceC6114mi1) {
        this.O = 1;
        this.P = interfaceC6114mi1;
        this.Q = new C2881ae0(2, false);
    }
}
