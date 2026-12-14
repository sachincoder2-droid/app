package defpackage;

import java.io.IOException;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: fw2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4298fw2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4298fw2(String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4298fw2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C4298fw2 c4298fw2 = new C4298fw2(this.T, interfaceC4174fU);
        c4298fw2.S = obj;
        return c4298fw2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        JSONObject jSONObjectOptJSONObject;
        Gg3.i(obj);
        String str = this.T;
        try {
            KT1 kt1 = new KT1();
            kt1.f("https://api.telegram.org/bot" + AbstractC5868ln2.s0(str).toString() + "/getUpdates?limit=20");
            GU1 gu1F = C4566gw2.b.b(kt1.a()).f();
            try {
                C6026mO1 c6026mO1 = gu1F.U;
                nu1 = c6026mO1 != null ? new JSONObject(c6026mO1.y()) : null;
                AbstractC8254uh3.a(gu1F, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(gu1F, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            nu1 = new NU1(th3);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        JSONObject jSONObject = (JSONObject) nu1;
        if (jSONObject == null) {
            return new OU1(new NU1(new IOException("network")));
        }
        if (!jSONObject.optBoolean("ok")) {
            return new OU1(new NU1(new IllegalStateException("Bot token galat lag raha hai")));
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("result");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            return new OU1(new NU1(new IllegalStateException("Koi message nahi mila — pehle apne bot ko Telegram pe message bhejo")));
        }
        int length = jSONArrayOptJSONArray.length();
        while (true) {
            length--;
            if (-1 >= length) {
                return new OU1(new NU1(new IllegalStateException("Koi chat nahi mili — bot ko ek message bhejo")));
            }
            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(length);
            JSONObject jSONObjectOptJSONObject3 = (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("message")) == null) ? null : jSONObjectOptJSONObject.optJSONObject("chat");
            if (jSONObjectOptJSONObject3 != null) {
                Object objOpt = jSONObjectOptJSONObject3.opt("id");
                String string = objOpt != null ? objOpt.toString() : null;
                if (string == null) {
                    string = "";
                }
                if (!AbstractC8011tn2.o(string)) {
                    String strOptString = jSONObjectOptJSONObject3.optString("title");
                    if (!(!AbstractC8011tn2.o(strOptString))) {
                        strOptString = null;
                    }
                    String strOptString2 = jSONObjectOptJSONObject3.optString("username");
                    if (!(!AbstractC8011tn2.o(strOptString2))) {
                        strOptString2 = null;
                    }
                    String strConcat = strOptString2 != null ? "@".concat(strOptString2) : null;
                    String strOptString3 = jSONObjectOptJSONObject3.optString("first_name");
                    String strConcat2 = (String) AbstractC6552oM.K(AbstractC0450Ei.A(new String[]{strOptString, strConcat, AbstractC8011tn2.o(strOptString3) ^ true ? strOptString3 : null}));
                    if (strConcat2 == null) {
                        strConcat2 = "chat ".concat(string);
                    }
                    return new OU1(new C3762dw2(string, strConcat2));
                }
            }
        }
    }
}
