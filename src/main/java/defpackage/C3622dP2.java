package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: dP2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3622dP2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ C4961iP2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3622dP2(InterfaceC6123mk1 interfaceC6123mk1, C4961iP2 c4961iP2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = interfaceC6123mk1;
        this.T = c4961iP2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3622dP2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3622dP2(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        List list = BM2.a;
        InterfaceC6123mk1 interfaceC6123mk1 = this.S;
        ArrayList arrayList = AbstractC4640hC1.b((EnumC4104fC1) interfaceC6123mk1.getValue()) ? BM2.b : BM2.c;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            EnumC4104fC1 enumC4104fC1 = (EnumC4104fC1) interfaceC6123mk1.getValue();
            String str = ((YO2) obj2).a;
            C4961iP2 c4961iP2 = this.T;
            c4961iP2.getClass();
            try {
                AbstractC8254uh3.a(c4961iP2.a.getAssets().open(BM2.b(enumC4104fC1, str)), null);
                nu1 = Boolean.TRUE;
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Object obj3 = Boolean.FALSE;
            if (nu1 instanceof NU1) {
                nu1 = obj3;
            }
            if (((Boolean) nu1).booleanValue()) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((YO2) it.next()).a);
        }
        return AbstractC6552oM.t0(arrayList3);
    }
}
