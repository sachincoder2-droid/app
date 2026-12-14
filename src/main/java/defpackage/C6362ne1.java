package defpackage;

import java.util.List;

/* JADX INFO: renamed from: ne1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6362ne1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public List S;
    public int T;
    public final /* synthetic */ C6630oe1 U;
    public final /* synthetic */ C3952ee1 V;
    public final /* synthetic */ InterfaceC0659Gi0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6362ne1(C6630oe1 c6630oe1, C3952ee1 c3952ee1, InterfaceC0659Gi0 interfaceC0659Gi0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c6630oe1;
        this.V = c3952ee1;
        this.W = interfaceC0659Gi0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6362ne1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6362ne1(this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        List listC;
        List list;
        XU xu = XU.O;
        int i = this.T;
        try {
            if (i == 0) {
                Gg3.i(obj);
                C6630oe1 c6630oe1 = this.U;
                Object obj2 = c6630oe1.e;
                C3952ee1 c3952ee1 = this.V;
                synchronized (obj2) {
                    LQ1 lq1 = AbstractC2199Vd1.a;
                    listC = AbstractC2199Vd1.c(c3952ee1, c6630oe1.g(), System.currentTimeMillis());
                }
                if (listC.isEmpty()) {
                    return UG2.a;
                }
                C6094me1 c6094me1 = new C6094me1(this.W, AbstractC2199Vd1.b(this.V.b, listC), null);
                this.S = listC;
                this.T = 1;
                Object objQ = AbstractC6885pb3.q(10000L, c6094me1, this);
                if (objQ == xu) {
                    return xu;
                }
                list = listC;
                obj = objQ;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = this.S;
                Gg3.i(obj);
            }
            C2095Ud1 c2095Ud1D = AbstractC2199Vd1.d((String) obj, list);
            if (c2095Ud1D.a == 3) {
                return UG2.a;
            }
            C6630oe1.a(this.U, this.V.a, c2095Ud1D);
            return UG2.a;
        } catch (Exception e) {
            e.getMessage();
        }
    }
}
