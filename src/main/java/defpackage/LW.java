package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class LW extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ PW U;
    public final /* synthetic */ InterfaceC0555Fi0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LW(PW pw, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = pw;
        this.V = interfaceC0555Fi0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((LW) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        LW lw = new LW(this.U, this.V, interfaceC4174fU);
        lw.T = obj;
        return lw;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            WU wu = (WU) this.T;
            C4682hN c4682hNA = Th3.a();
            PW pw = this.U;
            C0232Cf1 c0232Cf1 = new C0232Cf1(this.V, c4682hNA, pw.U.i(), wu.i());
            C6956pr2 c6956pr2 = pw.Y;
            Object objS = ((C2053Tt) c6956pr2.R).s(c0232Cf1);
            if (objS instanceof JD) {
                JD jd = objS instanceof JD ? (JD) objS : null;
                Throwable th = jd != null ? jd.a : null;
                if (th == null) {
                    throw new C8411vI("Channel was closed normally");
                }
                throw th;
            }
            if (!(!(objS instanceof KD))) {
                throw new IllegalStateException("Check failed.".toString());
            }
            if (((AtomicInteger) ((LS1) c6956pr2.S).O).getAndIncrement() == 0) {
                AbstractC5030if3.f((WU) c6956pr2.P, null, 0, new C0421Ea2(c6956pr2, null), 3);
            }
            this.S = 1;
            obj = c4682hNA.A(this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return obj;
    }
}
