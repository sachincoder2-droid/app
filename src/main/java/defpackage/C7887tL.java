package defpackage;

import org.json.JSONObject;

/* JADX INFO: renamed from: tL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7887tL extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ ML T;
    public final /* synthetic */ JSONObject U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7887tL(ML ml, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = ml;
        this.U = jSONObject;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7887tL) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7887tL(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        XU xu = XU.O;
        int i = this.S;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
            return obj;
        }
        Gg3.i(obj);
        ML ml = this.T;
        C4410gM c4410gM = ml.e;
        JSONObject jSONObject = this.U;
        C3064bK c3064bKE = c4410gM.e(ml.p(jSONObject, true));
        if (c3064bKE == null) {
            String strP = ml.p(jSONObject, true);
            this.S = 1;
            Object objN = ml.n(strP, this);
            return objN == xu ? xu : objN;
        }
        boolean zOptBoolean = jSONObject.optBoolean("liked", true);
        String strJ = AbstractC0094Ax.j("comment", jSONObject);
        ml.e.r(C3064bK.a(c3064bKE, null, null, null, 0L, null, null, null, null, null, AbstractC6552oM.d0(new ZJ(System.currentTimeMillis(), strJ, zOptBoolean), c3064bKE.m), 4095));
        C6630oe1 c6630oe1 = ml.c;
        if (c6630oe1 != null) {
            C6630oe1.p(c6630oe1, AbstractC1329Mu.j(new StringBuilder("'"), c3064bKE.b, "' website ke baare me user ne kaha: ", zOptBoolean ? "pasand aayi" : "pasand nahi aayi", AbstractC8011tn2.o(strJ) ^ true ? " — ".concat(strJ) : ""), "preference", 2, null, 24);
        }
        return AbstractC0094Ax.r("success", "message", "Yaad rakh liya.", true);
    }
}
