package defpackage;

import android.content.Context;
import java.time.format.DateTimeFormatter;

/* JADX INFO: renamed from: Tk1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2019Tk1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ Context V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2019Tk1(InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, Context context) {
        super(2, interfaceC4174fU);
        this.U = interfaceC6123mk1;
        this.V = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2019Tk1) r((InterfaceC4174fU) obj2, (C9229yL1) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C2019Tk1 c2019Tk1 = new C2019Tk1(interfaceC4174fU, this.U, this.V);
        c2019Tk1.T = obj;
        return c2019Tk1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C9229yL1 c9229yL1;
        C9229yL1 c9229yL2;
        AbstractC9458zB2 abstractC9458zB2;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            c9229yL1 = (C9229yL1) this.T;
            DateTimeFormatter dateTimeFormatter = AbstractC2331Wk1.a;
            String str = (String) this.U.getValue();
            if (str == null) {
                abstractC9458zB2 = C8922xB2.a;
            } else {
                ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                C1915Sk1 c1915Sk1 = new C1915Sk1(null, this.V, str);
                this.T = c9229yL1;
                this.S = 1;
                Object objH = AbstractC5030if3.h(executorC8203uX, c1915Sk1, this);
                if (objH == xu) {
                    return xu;
                }
                c9229yL2 = c9229yL1;
                obj = objH;
            }
            c9229yL1.setValue(abstractC9458zB2);
            return UG2.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c9229yL2 = (C9229yL1) this.T;
        Gg3.i(obj);
        C9229yL1 c9229yL3 = c9229yL2;
        abstractC9458zB2 = (AbstractC9458zB2) obj;
        c9229yL1 = c9229yL3;
        c9229yL1.setValue(abstractC9458zB2);
        return UG2.a;
    }
}
