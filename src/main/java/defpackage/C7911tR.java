package defpackage;

import java.nio.charset.Charset;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: renamed from: tR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7911tR extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String S;
    public final /* synthetic */ C8179uR T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7911tR(String str, C8179uR c8179uR, String str2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = str;
        this.T = c8179uR;
        this.U = str2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7911tR) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7911tR(this.S, this.T, this.U, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:158:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:207:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x007b  */
    /* JADX WARN: Code duplicated, block: B:36:0x008c  */
    /* JADX WARN: Code duplicated, block: B:38:0x008f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0091 A[RETURN, SYNTHETIC] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        JSONObject jSONObject;
        JSONObject jSONObjectOptJSONObject2;
        String strOptString2;
        String strOptString3;
        Object nu2;
        String str;
        Object nu3;
        JSONObject jSONObjectOptJSONObject3;
        JSONObject jSONObjectOptJSONObject4;
        C6026mO1 c6026mO1;
        JSONObject jSONObjectOptJSONObject5;
        JSONObject jSONObjectOptJSONObject6;
        JSONObject jSONObjectOptJSONObject7;
        Gg3.i(obj);
        String str2 = this.S;
        DG dg = DG.q0;
        String str3 = this.U;
        C8179uR c8179uR = this.T;
        switch (str2) {
            case "telegram":
                String strE = AbstractC6079mb1.e("https://api.telegram.org/bot", str3, "/getMe");
                C0675Gm0 c0675Gm0 = C8179uR.c;
                c8179uR.getClass();
                try {
                    C4273fq1 c4273fq1 = c8179uR.b;
                    KT1 kt1 = new KT1();
                    kt1.f(strE);
                    GU1 gu1F = c4273fq1.b(kt1.a()).f();
                    try {
                        C6026mO1 c6026mO2 = gu1F.U;
                        if (c6026mO2 != null) {
                            JSONObject jSONObject2 = new JSONObject(c6026mO2.y());
                            boolean zOptBoolean = jSONObject2.optBoolean("ok");
                            jSONObject = jSONObject2;
                            if (!zOptBoolean) {
                                jSONObject = null;
                            }
                        } else {
                            jSONObject = null;
                        }
                        AbstractC8254uh3.a(gu1F, null);
                        nu1 = jSONObject;
                        boolean z = nu1 instanceof NU1;
                        Object obj2 = nu1;
                        if (z) {
                            obj2 = null;
                        }
                        JSONObject jSONObject3 = (JSONObject) obj2;
                        if (jSONObject3 == null || (jSONObjectOptJSONObject = jSONObject3.optJSONObject("result")) == null || (strOptString = jSONObjectOptJSONObject.optString("username")) == null) {
                            return null;
                        }
                        if (!(!AbstractC8011tn2.o(strOptString))) {
                            strOptString = null;
                        }
                        if (strOptString != null) {
                            return "@".concat(strOptString);
                        }
                        return null;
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
            case "gdrive":
                C0675Gm0 c0675Gm1 = C8179uR.c;
                JSONObject jSONObjectH = c8179uR.h("https://www.googleapis.com/drive/v3/about?fields=user", str3, dg);
                if (jSONObjectH == null || (jSONObjectOptJSONObject2 = jSONObjectH.optJSONObject("user")) == null) {
                    return null;
                }
                strOptString2 = jSONObjectOptJSONObject2.optString("emailAddress");
                if (AbstractC8011tn2.o(strOptString2)) {
                    strOptString2 = jSONObjectOptJSONObject2.optString("displayName");
                }
                if (strOptString2 == null || !(!AbstractC8011tn2.o(strOptString2))) {
                    return null;
                }
                return strOptString2;
            case "github":
                C0675Gm0 c0675Gm2 = C8179uR.c;
                JSONObject jSONObjectH2 = c8179uR.h("https://api.github.com/user", str3, dg);
                if (jSONObjectH2 == null || (strOptString3 = jSONObjectH2.optString("login")) == null || !(!AbstractC8011tn2.o(strOptString3))) {
                    return null;
                }
                return strOptString3;
            case "gitlab":
                C0675Gm0 c0675Gm3 = C8179uR.c;
                JSONObject jSONObjectH3 = c8179uR.h("https://gitlab.com/api/v4/user", str3, dg);
                if (jSONObjectH3 == null || (strOptString3 = jSONObjectH3.optString("username")) == null || !(!AbstractC8011tn2.o(strOptString3))) {
                    return null;
                }
                return strOptString3;
            case "todoist":
                C0675Gm0 c0675Gm4 = C8179uR.c;
                c8179uR.getClass();
                try {
                    KT1 kt2 = new KT1();
                    kt2.f("https://api.todoist.com/rest/v2/projects");
                    kt2.c.g("Authorization", "Bearer " + str3);
                    GU1 gu1F2 = c8179uR.b.b(kt2.a()).f();
                    try {
                        boolean zC = gu1F2.c();
                        AbstractC8254uh3.a(gu1F2, null);
                        nu2 = Boolean.valueOf(zC);
                    } catch (Throwable th4) {
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            AbstractC8254uh3.a(gu1F2, th4);
                            throw th5;
                        }
                    }
                } catch (Throwable th6) {
                    nu2 = new NU1(th6);
                }
                Object obj3 = Boolean.FALSE;
                if (nu2 instanceof NU1) {
                    nu2 = obj3;
                }
                if (((Boolean) nu2).booleanValue()) {
                    return "Todoist";
                }
                return null;
            case "linear":
                C0675Gm0 c0675Gm5 = C8179uR.c;
                c8179uR.getClass();
                try {
                    String string = new JSONObject().put("query", "{ viewer { name email } }").toString();
                    C0432Ed1 c0432Ed1D = C8179uR.e;
                    Charset charset = SD.a;
                    if (c0432Ed1D != null) {
                        Charset charsetA = c0432Ed1D.a(null);
                        if (charsetA == null) {
                            Pattern pattern = C0432Ed1.d;
                            c0432Ed1D = AbstractC2983b13.d(c0432Ed1D + "; charset=utf-8");
                        } else {
                            charset = charsetA;
                        }
                    }
                    byte[] bytes = string.getBytes(charset);
                    int length = bytes.length;
                    str = "name";
                    try {
                        AbstractC5471kJ2.c(bytes.length, 0, length);
                        NT1 nt1 = new NT1(c0432Ed1D, length, bytes, 0);
                        KT1 kt3 = new KT1();
                        kt3.f("https://api.linear.app/graphql");
                        kt3.c.g("Authorization", str3);
                        kt3.c.g("Content-Type", "application/json");
                        kt3.d("POST", nt1);
                        GU1 gu1F3 = c8179uR.b.b(kt3.a()).f();
                        try {
                            if (gu1F3.c() && (c6026mO1 = gu1F3.U) != null) {
                                nu3 = new JSONObject(c6026mO1.y());
                                break;
                            } else {
                                nu3 = null;
                            }
                            AbstractC8254uh3.a(gu1F3, null);
                            if (nu3 instanceof NU1) {
                                nu3 = null;
                            }
                            JSONObject jSONObject4 = (JSONObject) nu3;
                            if (jSONObject4 == null || (jSONObjectOptJSONObject3 = jSONObject4.optJSONObject("data")) == null || (jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("viewer")) == null) {
                                return null;
                            }
                            strOptString2 = jSONObjectOptJSONObject4.optString("email");
                            if (AbstractC8011tn2.o(strOptString2)) {
                                strOptString2 = jSONObjectOptJSONObject4.optString(str);
                            }
                            if (strOptString2 == null || !(!AbstractC8011tn2.o(strOptString2))) {
                                return null;
                            }
                            return strOptString2;
                        } catch (Throwable th7) {
                            try {
                                throw th7;
                            } catch (Throwable th8) {
                                AbstractC8254uh3.a(gu1F3, th7);
                                throw th8;
                            }
                        }
                    } catch (Throwable th9) {
                        th = th9;
                        nu3 = new NU1(th);
                    }
                } catch (Throwable th10) {
                    th = th10;
                    str = "name";
                }
            case "notion":
                DG dg2 = DG.r0;
                C0675Gm0 c0675Gm6 = C8179uR.c;
                JSONObject jSONObjectH4 = c8179uR.h("https://api.notion.com/v1/users/me", str3, dg2);
                if (jSONObjectH4 == null || (jSONObjectOptJSONObject5 = jSONObjectH4.optJSONObject("bot")) == null || (jSONObjectOptJSONObject6 = jSONObjectOptJSONObject5.optJSONObject("owner")) == null || (jSONObjectOptJSONObject7 = jSONObjectOptJSONObject6.optJSONObject("user")) == null || (strOptString2 = jSONObjectOptJSONObject7.optString("name")) == null) {
                    if (jSONObjectH4 != null || (strOptString2 = jSONObjectH4.optString("name")) == null || !(!AbstractC8011tn2.o(strOptString2))) {
                        strOptString2 = null;
                    }
                    if (strOptString2 == null) {
                        if (jSONObjectH4 != null) {
                            return "Notion workspace";
                        }
                        return null;
                    }
                } else {
                    if (!(!AbstractC8011tn2.o(strOptString2))) {
                        strOptString2 = null;
                    }
                    if (strOptString2 == null) {
                        if (jSONObjectH4 != null) {
                            strOptString2 = null;
                        } else {
                            strOptString2 = null;
                        }
                        if (strOptString2 == null) {
                            if (jSONObjectH4 != null) {
                                return "Notion workspace";
                            }
                            return null;
                        }
                    }
                }
                return strOptString2;
            case "vercel":
                C0675Gm0 c0675Gm7 = C8179uR.c;
                if (c8179uR.h("https://api.vercel.com/v9/projects?limit=1", str3, dg) != null) {
                    return "Vercel";
                }
                return null;
            default:
                return null;
        }
    }
}
