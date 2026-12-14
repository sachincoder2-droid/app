package defpackage;

import java.io.File;
import java.util.List;
import org.json.JSONException;

/* JADX INFO: renamed from: Jb2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0945Jb2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C7955tb2 T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0945Jb2(C7955tb2 c7955tb2, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c7955tb2;
        this.U = interfaceC6123mk1;
        this.V = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0945Jb2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0945Jb2(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        XU xu = XU.O;
        int i = this.S;
        InterfaceC6123mk1 interfaceC6123mk1 = this.U;
        if (i == 0) {
            Gg3.i(obj);
            C2175Ux1 c2175Ux1 = AbstractC1984Tb2.a;
            interfaceC6123mk1.setValue(Boolean.TRUE);
            this.S = 1;
            obj = AbstractC1984Tb2.i(this.T, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        InterfaceC5276jb2 interfaceC5276jb2 = (InterfaceC5276jb2) obj;
        C2175Ux1 c2175Ux2 = AbstractC1984Tb2.a;
        this.V.setValue(interfaceC5276jb2);
        interfaceC6123mk1.setValue(Boolean.FALSE);
        if (interfaceC5276jb2 instanceof C4206fb2) {
            File file = AbstractC3806e6.a;
            C4206fb2 c4206fb2 = (C4206fb2) interfaceC5276jb2;
            String str = c4206fb2.a.a;
            List list = c4206fb2.c;
            AbstractC8442vP2.j(AbstractC1329Mu.l("SITES ui status plan=", list != null ? list.size() : -1, str, " sites=", " blocked="), c4206fb2.d);
        }
        return UG2.a;
    }
}
