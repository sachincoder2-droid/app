package defpackage;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* JADX INFO: renamed from: fL0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4139fL0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C6549oL0 S;
    public final /* synthetic */ C5625ku T;
    public final /* synthetic */ SimpleDateFormat U;
    public final /* synthetic */ long V;
    public final /* synthetic */ List W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4139fL0(C6549oL0 c6549oL0, C5625ku c5625ku, SimpleDateFormat simpleDateFormat, long j, ArrayList arrayList, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c6549oL0;
        this.T = c5625ku;
        this.U = simpleDateFormat;
        this.V = j;
        this.W = arrayList;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4139fL0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4139fL0(this.S, this.T, this.U, this.V, (ArrayList) this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        T00 t00 = new T00(this.S.b);
        String strJ = AbstractC1258Mc0.j("Leads - ", AbstractC5868ln2.p0(40, this.T.b), " ", this.U.format(new Date(this.V)));
        P73.j(t00.b(strJ, "xlsx"), "Leads", this.W);
        return strJ;
    }
}
