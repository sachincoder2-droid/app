package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: Bq0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0171Bq0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ InterfaceC0139Bi0 T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ C5230jQ1 V;
    public final /* synthetic */ InterfaceC4414gN W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0171Bq0(InterfaceC0139Bi0 interfaceC0139Bi0, Object obj, C5230jQ1 c5230jQ1, InterfaceC4414gN interfaceC4414gN, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = interfaceC0139Bi0;
        this.U = obj;
        this.V = c5230jQ1;
        this.W = interfaceC4414gN;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0171Bq0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0171Bq0(this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        InterfaceC4414gN interfaceC4414gN = this.W;
        C5230jQ1 c5230jQ1 = this.V;
        Object obj2 = this.U;
        Object obj3 = null;
        try {
            if (i == 0) {
                Gg3.i(obj);
                InterfaceC0139Bi0 interfaceC0139Bi0 = this.T;
                this.S = 1;
                obj = interfaceC0139Bi0.k(this);
                if (obj == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            obj3 = obj;
        } catch (CancellationException e) {
            C1799Rh1.a(obj2, c5230jQ1, interfaceC4414gN, obj3);
            throw e;
        } catch (Exception unused) {
        }
        C1799Rh1.a(obj2, c5230jQ1, interfaceC4414gN, obj3);
        return UG2.a;
    }
}
