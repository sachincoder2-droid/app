package defpackage;

import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: wP0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8708wP0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ C4696hQ1 Q;
    public final /* synthetic */ C1799Rh1 R;
    public final /* synthetic */ StringBuilder S;
    public final /* synthetic */ C5766lQ1 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ C5766lQ1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8708wP0(C4696hQ1 c4696hQ1, C1799Rh1 c1799Rh1, StringBuilder sb, C5766lQ1 c5766lQ1, String str, C5766lQ1 c5766lQ2) {
        super(2);
        this.Q = c4696hQ1;
        this.R = c1799Rh1;
        this.S = sb;
        this.T = c5766lQ1;
        this.U = str;
        this.V = c5766lQ2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        Object nu1;
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        JSONObject jSONObjectOptJSONObject2;
        Object nu2;
        UG2 ug2 = UG2.a;
        StringBuilder sb = this.S;
        C1799Rh1 c1799Rh1 = this.R;
        C5766lQ1 c5766lQ1 = this.V;
        C5766lQ1 c5766lQ2 = this.T;
        String str = this.U;
        C4696hQ1 c4696hQ1 = this.Q;
        switch (this.P) {
            case 0:
                String strOptString2 = (String) obj;
                String str2 = (String) obj2;
                AP0 ap0 = AP0.a;
                try {
                    nu1 = new JSONObject(str2);
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                if (nu1 instanceof NU1) {
                    nu1 = null;
                }
                JSONObject jSONObject = (JSONObject) nu1;
                if (jSONObject != null) {
                    if (strOptString2.length() == 0) {
                        strOptString2 = jSONObject.optString("type");
                    }
                    if (strOptString2 != null) {
                        switch (strOptString2.hashCode()) {
                            case -1286099654:
                                if (strOptString2.equals("message_stop")) {
                                    c4696hQ1.O = true;
                                }
                                break;
                            case -1228685952:
                                if (strOptString2.equals("message_delta") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("delta")) != null && (strOptString = jSONObjectOptJSONObject.optString("stop_reason")) != null) {
                                    String str3 = AbstractC8011tn2.o(strOptString) ^ true ? strOptString : null;
                                    if (str3 != null) {
                                        c5766lQ1.O = str3;
                                    }
                                }
                                break;
                            case 96784904:
                                if (strOptString2.equals("error")) {
                                    JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("error");
                                    String strOptString3 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString("message") : null;
                                    c5766lQ2.O = AbstractC1329Mu.i(str, ": ", AbstractC5868ln2.p0(160, strOptString3 != null ? strOptString3 : "error"), new StringBuilder());
                                }
                                break;
                            case 1521756864:
                                if (strOptString2.equals("content_block_delta") && (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("delta")) != null) {
                                    String strOptString4 = jSONObjectOptJSONObject2.optString("type");
                                    if (AbstractC2894ag3.b(strOptString4, "text_delta")) {
                                        String strOptString5 = jSONObjectOptJSONObject2.optString("text");
                                        String str4 = strOptString5.length() > 0 ? strOptString5 : null;
                                        if (str4 != null) {
                                            sb.append(str4);
                                            c1799Rh1.getClass();
                                            C1799Rh1.C(str4);
                                        }
                                    } else if (AbstractC2894ag3.b(strOptString4, "thinking_delta")) {
                                        String strOptString6 = jSONObjectOptJSONObject2.optString("thinking");
                                        String str5 = strOptString6.length() > 0 ? strOptString6 : null;
                                        if (str5 != null) {
                                            c1799Rh1.getClass();
                                            C1799Rh1.D(str5);
                                        }
                                    }
                                }
                                break;
                        }
                    }
                }
                break;
            default:
                String str6 = (String) obj2;
                if (!AbstractC2894ag3.b(AbstractC5868ln2.s0(str6).toString(), "[DONE]")) {
                    AP0 ap1 = AP0.a;
                    try {
                        nu2 = new JSONObject(str6);
                    } catch (Throwable th2) {
                        nu2 = new NU1(th2);
                    }
                    if (nu2 instanceof NU1) {
                        nu2 = null;
                    }
                    JSONObject jSONObject2 = (JSONObject) nu2;
                    if (jSONObject2 != null) {
                        JSONObject jSONObjectOptJSONObject4 = jSONObject2.optJSONObject("error");
                        if (jSONObjectOptJSONObject4 == null) {
                            JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("choices");
                            JSONObject jSONObjectOptJSONObject5 = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.optJSONObject(0) : null;
                            if (jSONObjectOptJSONObject5 != null) {
                                String strOptString7 = jSONObjectOptJSONObject5.optString("finish_reason");
                                String str7 = (!(AbstractC8011tn2.o(strOptString7) ^ true) || strOptString7.equals("null")) ? null : strOptString7;
                                if (str7 != null) {
                                    c5766lQ1.O = str7;
                                }
                                JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject5.optJSONObject("delta");
                                if (jSONObjectOptJSONObject6 != null) {
                                    String strOptString8 = jSONObjectOptJSONObject6.optString("reasoning_content");
                                    if (strOptString8.length() == 0) {
                                        strOptString8 = jSONObjectOptJSONObject6.optString("reasoning");
                                    }
                                    if (strOptString8.length() > 0 && !strOptString8.equals("null")) {
                                        c1799Rh1.getClass();
                                        C1799Rh1.D(strOptString8);
                                    }
                                    String strOptString9 = jSONObjectOptJSONObject6.optString("content");
                                    if (strOptString9.length() > 0 && !strOptString9.equals("null")) {
                                        sb.append(strOptString9);
                                        c1799Rh1.getClass();
                                        C1799Rh1.C(strOptString9);
                                    }
                                }
                            }
                        } else {
                            c5766lQ2.O = AbstractC1329Mu.i(str, ": ", AbstractC5868ln2.p0(160, jSONObjectOptJSONObject4.optString("message")), new StringBuilder());
                        }
                    }
                } else {
                    c4696hQ1.O = true;
                }
                break;
        }
        return ug2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8708wP0(C4696hQ1 c4696hQ1, C5766lQ1 c5766lQ1, String str, StringBuilder sb, C1799Rh1 c1799Rh1, C5766lQ1 c5766lQ2) {
        super(2);
        this.Q = c4696hQ1;
        this.T = c5766lQ1;
        this.U = str;
        this.S = sb;
        this.R = c1799Rh1;
        this.V = c5766lQ2;
    }
}
