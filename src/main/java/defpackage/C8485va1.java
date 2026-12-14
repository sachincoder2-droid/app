package defpackage;

import java.io.File;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: va1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8485va1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C3937eb1 U;
    public final /* synthetic */ C3932ea1 V;
    public final /* synthetic */ String W;
    public final /* synthetic */ VX X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8485va1(C3937eb1 c3937eb1, C3932ea1 c3932ea1, String str, VX vx, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c3937eb1;
        this.V = c3932ea1;
        this.W = str;
        this.X = vx;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8485va1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8485va1 c8485va1 = new C8485va1(this.U, this.V, this.W, this.X, interfaceC4174fU);
        c8485va1.T = obj;
        return c8485va1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        C3932ea1 c3932ea1;
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        try {
            if (i != 0) {
                if (i == 1) {
                    Gg3.i(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
            }
            Gg3.i(obj);
            VX vx = this.X;
            this.S = 1;
            obj = vx.W(this);
            if (obj == xu) {
                return xu;
            }
            nu1 = (CH2) obj;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj2 = CH2.TIMED_OUT;
        if (nu1 instanceof NU1) {
            nu1 = obj2;
        }
        CH2 ch2 = (CH2) nu1;
        C3937eb1 c3937eb1 = this.U;
        AtomicReference atomicReference = c3937eb1.v1;
        do {
            c3932ea1 = this.V;
            if (atomicReference.compareAndSet(c3932ea1, null)) {
                if (ch2 == CH2.UNLOCKED) {
                    this.S = 2;
                    return C3937eb1.c(c3937eb1, c3932ea1, this) == xu ? xu : ug2;
                }
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("UNLOCK job dropped tool=" + this.W + " end=" + ch2.O);
                return ug2;
            }
        } while (atomicReference.get() == c3932ea1);
        return ug2;
    }
}
