package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: ca0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3396ca0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ C8322uy1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3396ca0(InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, C8322uy1 c8322uy1, Context context) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = interfaceC6123mk1;
        this.U = interfaceC6123mk2;
        this.V = c8322uy1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C3396ca0 c3396ca0 = (C3396ca0) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c3396ca0.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3396ca0(interfaceC4174fU, this.T, this.U, this.V, this.S);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        int iD;
        Gg3.i(obj);
        C9561zb0 c9561zb0 = C9561zb0.a;
        C9561zb0.e(this.S);
        InterfaceC6123mk1 interfaceC6123mk1 = this.T;
        List list = C9561zb0.j;
        ArrayList<C1404Nm2> arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (AbstractC2894ag3.b(((C1404Nm2) obj2).d, "yunet640-sfacew8-v1")) {
                arrayList.add(obj2);
            }
        }
        Context context = this.S;
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        for (C1404Nm2 c1404Nm2 : arrayList) {
            arrayList2.add(new C5911ly1(c1404Nm2, new Integer(AbstractC2983b13.e(context, c1404Nm2.a).size())));
        }
        interfaceC6123mk1.setValue(arrayList2);
        C8322uy1 c8322uy1 = this.V;
        if (((Boolean) this.U.getValue()).booleanValue()) {
            C5582kj0 c5582kj0 = C5582kj0.a;
            iD = C5582kj0.d(this.S);
        } else {
            iD = 0;
        }
        c8322uy1.i(iD);
        return UG2.a;
    }
}
