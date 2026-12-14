package defpackage;

import android.os.Debug;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: Id1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0848Id1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ AtomicLong U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0848Id1(AtomicLong atomicLong, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = atomicLong;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0848Id1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C0848Id1 c0848Id1 = new C0848Id1(this.U, interfaceC4174fU);
        c0848Id1.T = obj;
        return c0848Id1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        WU wu;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            wu = (WU) this.T;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wu = (WU) this.T;
            Gg3.i(obj);
        }
        while (AbstractC8746wY2.j(wu)) {
            long pss = Debug.getPss();
            AtomicLong atomicLong = this.U;
            if (pss > atomicLong.get()) {
                atomicLong.set(pss);
            }
            this.T = wu;
            this.S = 1;
            if (R03.b(1000L, this) == xu) {
                return xu;
            }
        }
        return UG2.a;
    }
}
