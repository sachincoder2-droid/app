package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final class IL extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ ML S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IL(ML ml, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = ml;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) throws JSONException {
        IL il = (IL) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        il.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new IL(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        Gg3.i(obj);
        ML ml = this.S;
        List listK = ml.e.k();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listK) {
            if (AbstractC2894ag3.b(((C3064bK) obj2).j, this.T)) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ml.e.r(C3064bK.a((C3064bK) it.next(), null, null, null, 0L, null, null, "", "", null, null, 6655));
        }
        return UG2.a;
    }
}
