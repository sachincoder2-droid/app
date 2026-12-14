package defpackage;

import org.json.JSONException;

/* JADX INFO: renamed from: wA1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8649wA1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC6123mk1 S;
    public int T;
    public final /* synthetic */ NR1 U;
    public final /* synthetic */ String V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8649wA1(NR1 nr1, String str, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = nr1;
        this.V = str;
        this.W = interfaceC6123mk1;
        this.X = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8649wA1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8649wA1(this.U, this.V, this.W, this.X, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        InterfaceC6123mk1 interfaceC6123mk1;
        XU xu = XU.O;
        int i = this.T;
        if (i == 0) {
            Gg3.i(obj);
            InterfaceC6123mk1 interfaceC6123mk2 = this.W;
            this.S = interfaceC6123mk2;
            this.T = 1;
            Object objK = this.U.k(this.V, null, 40000L, this);
            if (objK == xu) {
                return xu;
            }
            interfaceC6123mk1 = interfaceC6123mk2;
            obj = objK;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC6123mk1 = this.S;
            Gg3.i(obj);
        }
        interfaceC6123mk1.setValue((String) obj);
        this.X.setValue(Boolean.FALSE);
        return UG2.a;
    }
}
