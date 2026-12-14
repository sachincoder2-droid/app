package defpackage;

import android.content.Context;
import java.util.Iterator;

/* JADX INFO: renamed from: ra0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7412ra0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C1404Nm2 S;
    public int T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ VQ0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7412ra0(Context context, VQ0 vq0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = context;
        this.V = vq0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7412ra0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7412ra0(this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object next;
        C1404Nm2 c1404Nm2;
        XU xu = XU.O;
        int i = this.T;
        if (i == 0) {
            Gg3.i(obj);
            C9561zb0 c9561zb0 = C9561zb0.a;
            C9561zb0.e(this.U);
            Iterator it = C9561zb0.j.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                C1404Nm2 c1404Nm3 = (C1404Nm2) next;
                if (AbstractC2894ag3.b(c1404Nm3.c, "boss") && AbstractC2894ag3.b(c1404Nm3.d, "yunet640-sfacew8-v1")) {
                    break;
                }
            }
            C1404Nm2 c1404Nm4 = (C1404Nm2) next;
            if (c1404Nm4 == null) {
                return EnumC8421vK1.R;
            }
            C3669db0 c3669db0 = AbstractC6078mb0.a;
            if (!AbstractC6078mb0.g(this.U)) {
                AbstractC6078mb0.c(this.U);
                return EnumC8421vK1.S;
            }
            AX ax = AbstractC5651l00.a;
            C7145qa0 c7145qa0 = new C7145qa0(this.U, null);
            this.S = c1404Nm4;
            this.T = 1;
            Object objH = AbstractC5030if3.h(ax, c7145qa0, this);
            if (objH == xu) {
                return xu;
            }
            c1404Nm2 = c1404Nm4;
            obj = objH;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c1404Nm2 = this.S;
            Gg3.i(obj);
        }
        if (obj == null) {
            return EnumC8421vK1.T;
        }
        VQ0 vq0 = this.V;
        C9561zb0 c9561zb1 = C9561zb0.a;
        vq0.c = C9561zb0.c();
        this.V.d = c1404Nm2.a;
        return EnumC8421vK1.P;
    }
}
