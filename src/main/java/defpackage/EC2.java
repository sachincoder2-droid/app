package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class EC2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C5746lL1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EC2(C5746lL1 c5746lL1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c5746lL1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        EC2 ec2 = (EC2) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        ec2.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new EC2(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        List<DC2> listQ0;
        Gg3.i(obj);
        C5746lL1 c5746lL1 = this.S;
        synchronized (c5746lL1.c) {
            listQ0 = AbstractC6552oM.q0(((LinkedHashMap) c5746lL1.c()).values());
        }
        try {
            JSONObject jSONObject = new JSONObject();
            for (DC2 dc2 : listQ0) {
                JSONObject jSONObjectPut = new JSONObject().put("n", dc2.b).put("at", dc2.c);
                jSONObjectPut.put("g", dc2.d);
                int i = dc2.e;
                if (i > 0) {
                    jSONObjectPut.put("f", i);
                }
                jSONObject.put(dc2.a, jSONObjectPut);
            }
            AbstractC3946ed0.q(c5746lL1.b, jSONObject.toString());
        } catch (Exception e) {
            e.getMessage();
        }
        return UG2.a;
    }
}
