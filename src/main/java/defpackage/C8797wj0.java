package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: wj0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8797wj0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ List S;
    public final /* synthetic */ C8322uy1 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8797wj0(InterfaceC4174fU interfaceC4174fU, C8322uy1 c8322uy1, String str, String str2, List list) {
        super(2, interfaceC4174fU);
        this.S = list;
        this.T = c8322uy1;
        this.U = str;
        this.V = str2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8797wj0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8797wj0(interfaceC4174fU, this.T, this.U, this.V, this.S);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        List list = this.S;
        int size = list.size();
        C8322uy1 c8322uy1 = this.T;
        int iH = c8322uy1.h();
        UG2 ug2 = UG2.a;
        if (size < iH) {
            c8322uy1.i(list.size());
            return ug2;
        }
        List listD = AbstractC6552oM.D(list, c8322uy1.h());
        c8322uy1.i(list.size());
        if (!listD.isEmpty()) {
            Iterator it = listD.iterator();
            while (it.hasNext()) {
                if (!AbstractC6086mc3.s((C7130qW1) it.next(), this.U, this.V)) {
                    C7190qj0.b(C7190qj0.a, EnumC8377v92.m0, 0.0f, 6);
                    break;
                }
            }
        }
        return ug2;
    }
}
