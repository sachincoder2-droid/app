package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: j7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5149j7 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC4414gN S;
    public int T;
    public final /* synthetic */ InterfaceC4414gN U;
    public final /* synthetic */ H7 V;
    public final /* synthetic */ String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5149j7(C4682hN c4682hN, H7 h7, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c4682hN;
        this.V = h7;
        this.W = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5149j7) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5149j7((C4682hN) this.U, this.V, this.W, interfaceC4174fU);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object obj2;
        XU xu = XU.O;
        int i = this.T;
        InterfaceC4414gN interfaceC4414gN = this.U;
        try {
            if (i == 0) {
                Gg3.i(obj);
                H7 h7 = this.V;
                String str = this.W;
                this.S = interfaceC4414gN;
                this.T = 1;
                obj = h7.A0(this, str, true);
                if (obj == xu) {
                    return xu;
                }
                obj2 = interfaceC4414gN;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj3 = this.S;
                Gg3.i(obj);
                obj2 = obj3;
            }
            ((C4682hN) obj2).j0(obj);
        } catch (CancellationException e) {
            ((C5181jE0) interfaceC4414gN).g(null);
            throw e;
        } catch (Throwable th) {
            ((C4682hN) interfaceC4414gN).v0(th);
        }
        return UG2.a;
    }
}
