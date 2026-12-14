package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: Ao1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0060Ao1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C9354yo1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0060Ao1(C9354yo1 c9354yo1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c9354yo1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0060Ao1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C0060Ao1 c0060Ao1 = new C0060Ao1(this.U, interfaceC4174fU);
        c0060Ao1.T = obj;
        return c0060Ao1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                C9354yo1 c9354yo1 = this.U;
                this.S = 1;
                if (c9354yo1.b(true, this) == xu) {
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
        C9354yo1 c9354yo2 = this.U;
        synchronized (c9354yo2.d) {
            try {
                ArrayList arrayListC = c9354yo2.c();
                if (!arrayListC.isEmpty()) {
                    Iterator it = arrayListC.iterator();
                    while (it.hasNext()) {
                        if (!((C8282uo1) it.next()).j) {
                            int size = arrayListC.size();
                            for (int i2 = 0; i2 < size; i2++) {
                                C8282uo1 c8282uo1 = (C8282uo1) arrayListC.get(i2);
                                arrayListC.set(i2, new C8282uo1(c8282uo1.a, c8282uo1.b, c8282uo1.c, c8282uo1.d, c8282uo1.e, c8282uo1.f, c8282uo1.g, c8282uo1.h, c8282uo1.i, true));
                            }
                            c9354yo2.f(arrayListC);
                            c9354yo2.e(arrayListC);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return UG2.a;
    }
}
