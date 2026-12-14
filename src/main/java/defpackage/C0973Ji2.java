package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Ji2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0973Ji2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ int U = 5;
    public final /* synthetic */ C1908Si2 V;
    public final /* synthetic */ List W;
    public final /* synthetic */ String X;
    public final /* synthetic */ boolean Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0973Ji2(InterfaceC4174fU interfaceC4174fU, C1908Si2 c1908Si2, String str, List list, boolean z) {
        super(2, interfaceC4174fU);
        this.V = c1908Si2;
        this.W = list;
        this.X = str;
        this.Y = z;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0973Ji2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C0973Ji2 c0973Ji2 = new C0973Ji2(interfaceC4174fU, this.V, this.X, this.W, this.Y);
        c0973Ji2.T = obj;
        return c0973Ji2;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x003e  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        WU wu;
        WU wu2;
        boolean zJ;
        UG2 ug2;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            wu = (WU) this.T;
            int i2 = this.U;
            if (i2 > 0) {
                this.T = wu;
                this.S = 1;
                if (R03.b(((long) i2) * 1000, this) == xu) {
                    return xu;
                }
                wu2 = wu;
            }
            zJ = AbstractC8746wY2.j(wu);
            ug2 = UG2.a;
            if (!zJ) {
                return ug2;
            }
            C1908Si2 c1908Si2 = this.V;
            List list = this.W;
            c1908Si2.e = AbstractC5030if3.f(c1908Si2.c, null, 0, new C1388Ni2(null, c1908Si2, this.X, list, this.Y), 3);
            return ug2;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        wu2 = (WU) this.T;
        Gg3.i(obj);
        wu = wu2;
        zJ = AbstractC8746wY2.j(wu);
        ug2 = UG2.a;
        if (!zJ) {
            return ug2;
        }
        C1908Si2 c1908Si3 = this.V;
        List list2 = this.W;
        c1908Si3.e = AbstractC5030if3.f(c1908Si3.c, null, 0, new C1388Ni2(null, c1908Si3, this.X, list2, this.Y), 3);
        return ug2;
    }
}
