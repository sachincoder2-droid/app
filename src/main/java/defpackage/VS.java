package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class VS extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ WS U;
    public final /* synthetic */ C3326cI2 V;
    public final /* synthetic */ InterfaceC1425Ns W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VS(WS ws, C3326cI2 c3326cI2, InterfaceC1425Ns interfaceC1425Ns, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = ws;
        this.V = c3326cI2;
        this.W = interfaceC1425Ns;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((VS) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        VS vs = new VS(this.U, this.V, this.W, interfaceC4174fU);
        vs.T = obj;
        return vs;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        WS ws = this.U;
        try {
            try {
                if (i == 0) {
                    Gg3.i(obj);
                    SD0 sd0I = AbstractC7981tg3.i(((WU) this.T).i());
                    ws.k0 = true;
                    C9141y12 c9141y12 = ws.c0;
                    EnumC8802wk1 enumC8802wk1 = EnumC8802wk1.O;
                    US us = new US(this.V, ws, this.W, sd0I, null);
                    this.S = 1;
                    if (c9141y12.e(enumC8802wk1, us, this) == xu) {
                        return xu;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                ws.f0.e();
                ws.k0 = false;
                ws.f0.b(null);
                ws.i0 = false;
                return UG2.a;
            } catch (CancellationException e) {
                throw e;
            }
        } catch (Throwable th) {
            ws.k0 = false;
            ws.f0.b(null);
            ws.i0 = false;
            throw th;
        }
    }
}
