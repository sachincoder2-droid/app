package defpackage;

import android.content.Intent;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: kd0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5552kd0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ String T;
    public final /* synthetic */ C6624od0 U;
    public final /* synthetic */ JSONObject V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5552kd0(String str, C6624od0 c6624od0, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = str;
        this.U = c6624od0;
        this.V = jSONObject;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5552kd0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5552kd0(this.T, this.U, this.V, interfaceC4174fU);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        JSONObject jSONObjectR;
        JSONObject jSONObjectR2;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            String str = this.T;
            int iHashCode = str.hashCode();
            C6624od0 c6624od0 = this.U;
            JSONObject jSONObject = this.V;
            switch (iHashCode) {
                case -1788382756:
                    if (str.equals("share_file")) {
                        String strOptString = jSONObject.optString("query");
                        String strOptString2 = jSONObject.optString("type");
                        String strOptString3 = jSONObject.optString("app");
                        this.S = 1;
                        obj = C6624od0.d(c6624od0, strOptString, strOptString2, strOptString3, this);
                        if (obj == xu) {
                            return xu;
                        }
                    }
                    return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                case -1122239600:
                    if (str.equals("delete_file")) {
                        String strOptString4 = jSONObject.optString("query");
                        String strOptString5 = jSONObject.optString("type");
                        c6624od0.getClass();
                        if (AbstractC8011tn2.o(strOptString4)) {
                            jSONObjectR = AbstractC0094Ax.r("success", "message", "Kaunsi file delete karni hai — naam ya keyword batao. Bina naam ke main kuch delete nahi karungi.", false);
                            if (!AbstractC8011tn2.o("needs_input")) {
                                jSONObjectR.put("_reason", "needs_input");
                            }
                        } else {
                            AbstractC5018id0 abstractC5018id0G = c6624od0.g(strOptString4, strOptString5);
                            if (abstractC5018id0G instanceof C4482gd0) {
                                C9036xd1 c9036xd1 = ((C4482gd0) abstractC5018id0G).a;
                                try {
                                    int iDelete = c6624od0.a.getContentResolver().delete(c9036xd1.b, null, null);
                                    String str2 = c9036xd1.a;
                                    if (iDelete > 0) {
                                        String str3 = "'" + str2 + "' delete kar diya.";
                                        jSONObjectR2 = new JSONObject();
                                        jSONObjectR2.put("success", true);
                                        jSONObjectR2.put("message", str3);
                                    } else {
                                        String str4 = "'" + str2 + "' delete nahi ho paya.";
                                        jSONObjectR2 = new JSONObject();
                                        jSONObjectR2.put("success", false);
                                        jSONObjectR2.put("message", str4);
                                    }
                                    break;
                                } catch (SecurityException unused) {
                                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", c9036xd1.a, "' delete karne ke liye system permission maang raha hai — gallery app se manually delete karna padega."), false);
                                } catch (Exception e) {
                                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Delete fail: ", e.getMessage()), false);
                                }
                                return jSONObjectR2;
                            }
                            if (!(abstractC5018id0G instanceof C4750hd0)) {
                                throw new C6288nN();
                            }
                            jSONObjectR = ((C4750hd0) abstractC5018id0G).a;
                        }
                        return jSONObjectR;
                    }
                    return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                case 435168369:
                    if (str.equals("find_files")) {
                        String strOptString6 = jSONObject.optString("query");
                        String strOptString7 = jSONObject.optString("type");
                        c6624od0.getClass();
                        if (AbstractC6089md1.c(strOptString6)) {
                            AbstractC5018id0 abstractC5018id0G2 = c6624od0.g(strOptString6, strOptString7);
                            if (abstractC5018id0G2 instanceof C4482gd0) {
                                C9036xd1 c9036xd2 = ((C4482gd0) abstractC5018id0G2).a;
                                jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.i(c9036xd2.d, "). Path: ", AbstractC5868ln2.s0(strOptString6).toString(), AbstractC2868ab2.b("Ye file mil gayi: ", c9036xd2.a, " (")), true);
                            } else {
                                if (!(abstractC5018id0G2 instanceof C4750hd0)) {
                                    throw new C6288nN();
                                }
                                jSONObjectR = ((C4750hd0) abstractC5018id0G2).a;
                            }
                        } else {
                            List list = C9304yd1.b;
                            List listB = c6624od0.c.b(strOptString6, Y03.c(strOptString7), 10);
                            if (listB.isEmpty()) {
                                if (AbstractC8011tn2.o(strOptString6)) {
                                    strOptString6 = "recent";
                                }
                                jSONObjectR = AbstractC0094Ax.r("success", "message", "Kuch nahi mila '" + ((Object) strOptString6) + "' ke liye.", false);
                            } else {
                                jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.c(listB.size(), "Ye mile (", "):\n", AbstractC6552oM.Q(listB, "\n", null, null, Z80.j0, 30)), true);
                            }
                        }
                        return jSONObjectR;
                    }
                    return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                case 1545922129:
                    if (str.equals("open_file")) {
                        AbstractC5018id0 abstractC5018id0G3 = c6624od0.g(jSONObject.optString("query"), jSONObject.optString("type"));
                        if (!(abstractC5018id0G3 instanceof C4482gd0)) {
                            if (abstractC5018id0G3 instanceof C4750hd0) {
                                return ((C4750hd0) abstractC5018id0G3).a;
                            }
                            throw new C6288nN();
                        }
                        Intent intent = new Intent("android.intent.action.VIEW");
                        C9036xd1 c9036xd3 = ((C4482gd0) abstractC5018id0G3).a;
                        try {
                            c6624od0.a.startActivity(intent.setDataAndType(c9036xd3.b, c9036xd3.d).addFlags(268435457));
                            String str5 = "'" + c9036xd3.a + "' khol diya.";
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("success", true);
                            jSONObject2.put("message", str5);
                            return jSONObject2;
                        } catch (Exception e2) {
                            return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Open nahi ho paya: ", e2.getMessage()), false);
                        }
                    }
                    return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                default:
                    return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
            }
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Gg3.i(obj);
        return (JSONObject) obj;
    }
}
