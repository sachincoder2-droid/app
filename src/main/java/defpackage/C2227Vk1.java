package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: Vk1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2227Vk1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ AbstractC6978px0 U;
    public final /* synthetic */ Context V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2227Vk1(InterfaceC4174fU interfaceC4174fU, AbstractC6978px0 abstractC6978px0, Context context) {
        super(2, interfaceC4174fU);
        this.U = abstractC6978px0;
        this.V = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2227Vk1) r((InterfaceC4174fU) obj2, (C9229yL1) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C2227Vk1 c2227Vk1 = new C2227Vk1(interfaceC4174fU, this.U, this.V);
        c2227Vk1.T = obj;
        return c2227Vk1;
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
            AbstractC6978px0 abstractC6978px0 = this.U;
            if (abstractC6978px0 instanceof C6710ox0) {
                abstractC9458zB2 = C8922xB2.a;
            } else {
                if (!(abstractC6978px0 instanceof C6442nx0)) {
                    throw new C6288nN();
                }
                ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                C2123Uk1 c2123Uk1 = new C2123Uk1(null, abstractC6978px0, this.V);
                this.T = c9229yL1;
                this.S = 1;
                Object objH = AbstractC5030if3.h(executorC8203uX, c2123Uk1, this);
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
