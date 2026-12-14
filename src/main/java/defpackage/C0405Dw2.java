package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: Dw2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0405Dw2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0405Dw2(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C0405Dw2 c0405Dw2 = (C0405Dw2) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c0405Dw2.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0405Dw2(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        JSONArray jSONArrayOptJSONArray;
        Gg3.i(obj);
        C0509Ew2 c0509Ew2 = C0509Ew2.a;
        File file = new File(this.S.getApplicationContext().getFilesDir(), "terminal/history.json");
        C3440cj c3440cjB = X53.b(file, C2248Vp2.l0);
        C0509Ew2.f = X53.e(c3440cjB);
        String str = c3440cjB.a;
        List listH = str != null ? Qh3.h(str) : null;
        if (listH == null) {
            listH = Q50.O;
        }
        if (str != null) {
            try {
                nu1 = new JSONObject(str);
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            if (nu1 instanceof NU1) {
                nu1 = null;
            }
            JSONObject jSONObject = (JSONObject) nu1;
            if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("runs")) != null) {
                ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
                ArrayList arrayList = new ArrayList();
                YB0 it = zb0O.iterator();
                while (it.Q) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(it.a());
                    Long lValueOf = jSONObjectOptJSONObject != null ? Long.valueOf(jSONObjectOptJSONObject.optLong("id")) : null;
                    if (lValueOf != null) {
                        arrayList.add(lValueOf);
                    }
                }
                if (arrayList.size() != AbstractC6552oM.t0(arrayList).size()) {
                    Bb3.o(file, Qh3.j(listH));
                }
            }
        }
        C2544Yl2 c2544Yl2 = C0509Ew2.c;
        c2544Yl2.getClass();
        c2544Yl2.j(null, listH);
        C0509Ew2.e = true;
        return UG2.a;
    }
}
