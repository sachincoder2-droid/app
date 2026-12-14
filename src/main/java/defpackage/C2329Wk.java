package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: Wk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2329Wk implements InterfaceC3035bC2 {
    public final Context a;
    public final C2017Tk b;
    public final boolean c;
    public final ArrayList d;

    public C2329Wk(Context context) {
        Object nu1;
        this.a = context;
        C2017Tk c2017TkO = C2017Tk.b.o(context);
        this.b = c2017TkO;
        try {
            nu1 = Boolean.valueOf(c2017TkO.a.getBoolean("support_granted", false));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        boolean zBooleanValue = ((Boolean) (nu1 instanceof NU1 ? Boolean.FALSE : nu1)).booleanValue();
        this.c = zBooleanValue;
        this.d = AbstractC6552oM.c0(zBooleanValue ? Collections.singletonList("support_summary") : Q50.O, AbstractC6820pM.i("set_whatsapp_autoreply", "get_whatsapp_autoreply"));
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.d;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        return AbstractC5030if3.h(AbstractC5651l00.b, new C2121Uk(str, this, jSONObject, null), interfaceC4174fU);
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return AbstractC6552oM.c0(this.c ? Collections.singletonList(C7854tC2.a("support_summary")) : Q50.O, AbstractC6820pM.i(C7854tC2.a("set_whatsapp_autoreply"), C7854tC2.a("get_whatsapp_autoreply")));
    }
}
