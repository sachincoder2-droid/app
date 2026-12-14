package defpackage;

import android.os.SystemClock;

/* JADX INFO: renamed from: sR1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7645sR1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ NR1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7645sR1(NR1 nr1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = nr1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7645sR1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C7645sR1 c7645sR1 = new C7645sR1(this.U, interfaceC4174fU);
        c7645sR1.T = obj;
        return c7645sR1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object objB;
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        try {
            if (i == 0) {
                Gg3.i(obj);
                UN0 un0G = UN0.e.g(this.U.a);
                this.S = 1;
                long j = un0G.c;
                if ((j != 0 && SystemClock.elapsedRealtime() - j < 600000) || (objB = un0G.b(this)) != xu) {
                    objB = ug2;
                }
                if (objB == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
        } catch (Throwable unused) {
        }
        return ug2;
    }
}
