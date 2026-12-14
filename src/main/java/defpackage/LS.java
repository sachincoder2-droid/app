package defpackage;

import android.content.Intent;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class LS extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String S;
    public final /* synthetic */ C8516vg2 T;
    public final /* synthetic */ JSONObject U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LS(String str, C8516vg2 c8516vg2, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = str;
        this.T = c8516vg2;
        this.U = jSONObject;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((LS) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new LS(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        Gg3.i(obj);
        String str = this.S;
        boolean zB = AbstractC2894ag3.b(str, "save_contact");
        C8516vg2 c8516vg2 = this.T;
        JSONObject jSONObject = this.U;
        if (zB) {
            String string = jSONObject.getString("name");
            String string2 = jSONObject.getString("number");
            c8516vg2.getClass();
            Intent intent = new Intent("android.intent.action.INSERT");
            intent.setType("vnd.android.cursor.dir/contact");
            intent.putExtra("name", string);
            intent.putExtra("phone", string2);
            intent.addFlags(268435456);
            return c8516vg2.m(intent, "'" + string + "' ka contact editor khol diya — Save dabā do 😊.");
        }
        if (!AbstractC2894ag3.b(str, "edit_contact")) {
            return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Unknown tool: ", str), false);
        }
        String string3 = jSONObject.getString("name");
        String string4 = jSONObject.getString("number");
        c8516vg2.getClass();
        Intent intent2 = new Intent("android.intent.action.INSERT_OR_EDIT");
        intent2.setType("vnd.android.cursor.item/contact");
        intent2.putExtra("name", string3);
        intent2.putExtra("phone", string4);
        intent2.addFlags(268435456);
        String strB = AbstractC6652oi3.b(c8516vg2.b, string3);
        return c8516vg2.m(intent2, AbstractC6079mb1.f("'", string3, "'", strB != null ? AbstractC6079mb1.e(" (", strB, " mila)") : "", " ka contact edit ke liye khol diya — Save kar do."));
    }
}
