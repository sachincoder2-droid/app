package defpackage;

import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class GW0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ HW0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GW0(HW0 hw0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = hw0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((GW0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new GW0(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        HW0.a(this.S);
        JW0 jw0 = (JW0) this.S.d.getValue();
        List list = (List) this.S.f.getValue();
        boolean z = (this.S.c && (jw0 == null && list.isEmpty())) ? false : true;
        UG2 ug2 = UG2.a;
        if (!z) {
            return ug2;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            HW0 hw0 = this.S;
            if (jw0 != null) {
                jSONObject.put("current", HW0.b(hw0, jw0));
            }
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(HW0.b(hw0, (JW0) it.next()));
            }
            jSONObject.put("recent", jSONArray);
            Bb3.o(this.S.a, jSONObject.toString());
        } catch (Exception unused) {
        }
        return ug2;
    }
}
