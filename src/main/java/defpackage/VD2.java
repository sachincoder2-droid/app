package defpackage;

import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class VD2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ WD2 S;
    public final /* synthetic */ C4357g9 T;
    public final /* synthetic */ List U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VD2(WD2 wd2, C4357g9 c4357g9, List list, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = wd2;
        this.T = c4357g9;
        this.U = list;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((VD2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new VD2(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        boolean z = (this.S.h && (this.T == null && this.U.isEmpty())) ? false : true;
        UG2 ug2 = UG2.a;
        if (!z) {
            return ug2;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            C4357g9 c4357g9 = this.T;
            WD2 wd2 = this.S;
            List list = this.U;
            if (c4357g9 != null) {
                jSONObject.put("current", WD2.a(wd2, c4357g9));
            }
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(WD2.a(wd2, (C4357g9) it.next()));
            }
            jSONObject.put("recent", jSONArray);
            Bb3.o(this.S.a, jSONObject.toString());
        } catch (Exception unused) {
        }
        return ug2;
    }
}
