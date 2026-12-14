package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class AW0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ BW0 T;
    public final /* synthetic */ DW0 U;
    public final /* synthetic */ InterfaceC4414gN V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AW0(BW0 bw0, DW0 dw0, C4682hN c4682hN, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = bw0;
        this.U = dw0;
        this.V = c4682hN;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((AW0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new AW0(this.T, this.U, (C4682hN) this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        IW0 iw0H;
        XU xu = XU.O;
        int i = this.S;
        boolean z = true;
        try {
            if (i == 0) {
                Gg3.i(obj);
                BW0 bw0 = this.T;
                DW0 dw0 = this.U;
                this.S = 1;
                obj = BW0.a(bw0, dw0, this);
                if (obj == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            iw0H = (IW0) obj;
        } catch (CancellationException e) {
            ((C5181jE0) this.V).g(null);
            throw e;
        } catch (Exception e2) {
            String message = e2.getMessage();
            if (message == null) {
                message = e2.getClass().getSimpleName();
            }
            String strConcat = "Kaam beech me ruk gaya: ".concat(message);
            String str = this.T.l;
            if (str != null) {
                this.T.e.d(str, "failed", strConcat);
            }
            this.T.l = null;
            BW0 bw1 = this.T;
            DW0 dw1 = this.U;
            bw1.getClass();
            iw0H = BW0.h(dw1, strConcat);
        }
        BW0 bw2 = this.T;
        InterfaceC4414gN interfaceC4414gN = this.V;
        AtomicReference atomicReference = bw2.n;
        EnumC6325nW0 enumC6325nW0 = EnumC6325nW0.O;
        EnumC6325nW0 enumC6325nW1 = EnumC6325nW0.P;
        while (!atomicReference.compareAndSet(enumC6325nW0, enumC6325nW1)) {
            if (atomicReference.get() != enumC6325nW0) {
                z = false;
                break;
            }
        }
        IW0 iw0 = new IW0(iw0H.a, iw0H.b, iw0H.c, iw0H.d, iw0H.e, iw0H.f, z);
        ((C4682hN) interfaceC4414gN).j0(iw0);
        bw2.j.k(iw0);
        return UG2.a;
    }
}
