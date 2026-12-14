package defpackage;

import java.io.File;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class XI extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ ZI T;
    public final /* synthetic */ C3064bK U;
    public final /* synthetic */ String V;
    public final /* synthetic */ boolean W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XI(ZI zi, C3064bK c3064bK, String str, boolean z, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = zi;
        this.U = c3064bK;
        this.V = str;
        this.W = z;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((XI) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new XI(this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object objH;
        XU xu = XU.O;
        int i = this.S;
        C3064bK c3064bK = this.U;
        ZI zi = this.T;
        try {
            if (i == 0) {
                Gg3.i(obj);
                ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                WI wi = new WI(this.T, this.U, this.V, this.W, null);
                this.S = 1;
                objH = AbstractC5030if3.h(executorC8203uX, wi, this);
                if (objH == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
                objH = obj;
            }
            QI qi = (QI) objH;
            C3064bK c3064bKI = zi.c.i(c3064bK.a);
            if (c3064bKI == null) {
                c3064bKI = c3064bK;
            }
            if (qi instanceof OI) {
                zi.i.i(Boolean.TRUE, c3064bKI, ((OI) qi).a);
            } else if (qi instanceof PI) {
                zi.i.i(Boolean.FALSE, c3064bKI, ((PI) qi).a);
            } else if (qi instanceof NI) {
                zi.i.i(Boolean.FALSE, c3064bKI, "ASK:" + ((NI) qi).a);
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            String strH = AbstractC1329Mu.h("Coding beech me ruk gayi: ", e2.getMessage());
            QK.a.c(strH);
            C8951xJ.a.f(strH);
            C4410gM c4410gM = zi.c;
            String str = c3064bK.a;
            c4410gM.getClass();
            MK mk = new MK(new File(c4410gM.j(str), "session.json"));
            synchronized (mk.b) {
                LK lkD = mk.d();
                mk.h(LK.a(lkD, null, AbstractC6552oM.d0(new KK(System.currentTimeMillis(), "fail", AbstractC5868ln2.p0(600, strH)), lkD.b), lkD.c, null, 0, lkD.f, lkD.g, null, 153));
                InterfaceC0659Gi0 interfaceC0659Gi0 = zi.i;
                Boolean bool = Boolean.FALSE;
                C3064bK c3064bKI2 = zi.c.i(c3064bK.a);
                if (c3064bKI2 != null) {
                    c3064bK = c3064bKI2;
                }
                interfaceC0659Gi0.i(bool, c3064bK, strH);
            }
        }
        return UG2.a;
    }
}
