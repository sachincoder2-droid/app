package defpackage;

import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: Bl0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0151Bl0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ JSONObject T;
    public final /* synthetic */ C0255Cl0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0151Bl0(JSONObject jSONObject, C0255Cl0 c0255Cl0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = jSONObject;
        this.U = c0255Cl0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0151Bl0) r((InterfaceC4174fU) obj2, (C0359Dl0) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C0151Bl0 c0151Bl0 = new C0151Bl0(this.T, this.U, interfaceC4174fU);
        c0151Bl0.S = obj;
        return c0151Bl0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C0359Dl0 c0359Dl0 = (C0359Dl0) this.S;
        String strG = C0359Dl0.g(c0359Dl0, this.T);
        List list = C0255Cl0.d;
        this.U.getClass();
        return AbstractC0094Ax.r("success", "message", C0255Cl0.g(c0359Dl0, strG, true), true);
    }
}
