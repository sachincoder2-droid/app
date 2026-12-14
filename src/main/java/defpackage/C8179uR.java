package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: uR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8179uR {
    public static final C0675Gm0 c = new C0675Gm0(24);
    public static final C0432Ed1 d;
    public static final C0432Ed1 e;
    public static volatile C8179uR f;
    public final C9519zR a;
    public final C4273fq1 b;

    static {
        Pattern pattern = C0432Ed1.d;
        d = AbstractC2983b13.b("application/x-www-form-urlencoded");
        e = AbstractC2983b13.b("application/json");
    }

    public C8179uR(Context context) {
        this.a = C9519zR.e.o(context);
        C4005eq1 c4005eq1 = new C4005eq1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c4005eq1.b(15L, timeUnit);
        this.b = AbstractC0094Ax.c(c4005eq1, 20L, timeUnit, c4005eq1);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object a(String str, InterfaceC4174fU interfaceC4174fU) {
        C5232jR c5232jR;
        C8447vR c8447vRB;
        C8715wR c8715wRA;
        C8179uR c8179uR;
        long j;
        int i;
        String string;
        long j2;
        long jOptLong;
        String str2 = str;
        if (interfaceC4174fU instanceof C5232jR) {
            c5232jR = (C5232jR) interfaceC4174fU;
            int i2 = c5232jR.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5232jR.X = i2 - Integer.MIN_VALUE;
            } else {
                c5232jR = new C5232jR(this, interfaceC4174fU);
            }
        } else {
            c5232jR = new C5232jR(this, interfaceC4174fU);
        }
        Object objH = c5232jR.V;
        XU xu = XU.O;
        int i3 = c5232jR.X;
        if (i3 == 0) {
            Gg3.i(objH);
            C9519zR c9519zR = this.a;
            c8447vRB = c9519zR.b(str2);
            if (c8447vRB == null || (c8715wRA = AbstractC3894eR.a(str)) == null) {
                return null;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            Set set = C8018tp1.a;
            long j3 = c8447vRB.d;
            String str3 = c8447vRB.b;
            if (j3 == 0 || jCurrentTimeMillis < j3 - 60000) {
                C8447vR c8447vRB2 = c9519zR.b(str2);
                if (c8447vRB2 != null) {
                    c9519zR.e(C8447vR.a(c8447vRB2, null, null, 0L, jCurrentTimeMillis, null, 383));
                }
                return str3;
            }
            C7750sp1 c7750sp1 = c8715wRA.h;
            if (c7750sp1 == null || AbstractC8011tn2.o(c8447vRB.c)) {
                return str3;
            }
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C5500kR c5500kR = new C5500kR(this, c7750sp1, c8447vRB, null);
            c5232jR.R = this;
            c5232jR.S = str2;
            c5232jR.T = c8447vRB;
            c5232jR.U = jCurrentTimeMillis;
            c5232jR.X = 1;
            objH = AbstractC5030if3.h(executorC8203uX, c5500kR, c5232jR);
            if (objH == xu) {
                return xu;
            }
            c8179uR = this;
            j = jCurrentTimeMillis;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j4 = c5232jR.U;
            C8447vR c8447vR = c5232jR.T;
            String str4 = c5232jR.S;
            c8179uR = c5232jR.R;
            Gg3.i(objH);
            j = j4;
            c8447vRB = c8447vR;
            str2 = str4;
        }
        C4966iR c4966iR = (C4966iR) objH;
        JSONObject jSONObject = c4966iR != null ? c4966iR.b : null;
        String strOptString = jSONObject != null ? jSONObject.optString("access_token") : null;
        if (strOptString == null) {
            strOptString = "";
        }
        Set set2 = C8018tp1.a;
        Integer num = c4966iR != null ? new Integer(c4966iR.a) : null;
        String strOptString2 = jSONObject != null ? jSONObject.optString("error") : null;
        if (!AbstractC8011tn2.o(strOptString)) {
            i = 1;
        } else if (num != null && (num.intValue() == 400 || num.intValue() == 401)) {
            String lowerCase = (strOptString2 == null || (string = AbstractC5868ln2.s0(strOptString2).toString()) == null) ? null : string.toLowerCase(Locale.ROOT);
            if (lowerCase == null) {
                lowerCase = "";
            }
            if (C8018tp1.a.contains(lowerCase)) {
                i = 3;
            } else {
                i = 2;
            }
        } else {
            i = 2;
        }
        int iC = AbstractC0094Ax.C(i);
        if (iC == 1) {
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("CONNECTOR " + str2 + " refresh not answered (HTTP " + (c4966iR != null ? new Integer(c4966iR.a) : "offline") + ") — link kept");
            return c8447vRB.b;
        }
        if (iC == 2) {
            File file2 = AbstractC3806e6.a;
            AbstractC0094Ax.v("CONNECTOR ", str2, " refresh REJECTED — unlinking");
            c8179uR.a.f(str2);
            return null;
        }
        String strOptString3 = jSONObject != null ? jSONObject.optString("refresh_token") : null;
        String str5 = strOptString3 != null ? strOptString3 : "";
        String str6 = AbstractC8011tn2.o(str5) ? c8447vRB.c : str5;
        if (jSONObject != null) {
            j2 = 0;
            jOptLong = jSONObject.optLong("expires_in", 0L);
        } else {
            j2 = 0;
            jOptLong = 0;
        }
        c8179uR.a.e(C8447vR.a(c8447vRB, strOptString, str6, jOptLong <= j2 ? j2 : (jOptLong * 1000) + j, j, null, 369));
        return strOptString;
    }

    /* JADX WARN: Code duplicated, block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x009d  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00da  */
    /* JADX WARN: Code duplicated, block: B:35:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:38:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:40:0x0110 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x0112  */
    /* JADX WARN: Code duplicated, block: B:44:0x011d  */
    /* JADX WARN: Code duplicated, block: B:47:0x012e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0131  */
    /* JADX WARN: Code duplicated, block: B:51:0x013a  */
    /* JADX WARN: Code duplicated, block: B:53:0x013f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0141  */
    /* JADX WARN: Code duplicated, block: B:56:0x0146  */
    /* JADX WARN: Code duplicated, block: B:59:0x014c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0157  */
    /* JADX WARN: Code duplicated, block: B:66:0x0160  */
    /* JADX WARN: Code duplicated, block: B:67:0x0162  */
    /* JADX WARN: Code duplicated, block: B:70:0x016b  */
    /* JADX WARN: Code duplicated, block: B:73:0x0174  */
    /* JADX WARN: Code duplicated, block: B:74:0x0176  */
    /* JADX WARN: Code duplicated, block: B:76:0x017e  */
    /* JADX WARN: Code duplicated, block: B:77:0x0180  */
    /* JADX WARN: Code duplicated, block: B:78:0x0182  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:99:0x01cf  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00da -> B:33:0x00e7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(defpackage.C8715wR r21, defpackage.C4698hR r22, defpackage.InterfaceC4174fU r23) {
        /*
            Method dump skipped, instruction units count: 489
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C8179uR.b(wR, hR, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(C8715wR c8715wR, InterfaceC4174fU interfaceC4174fU) {
        C6304nR c6304nR;
        if (interfaceC4174fU instanceof C6304nR) {
            c6304nR = (C6304nR) interfaceC4174fU;
            int i = c6304nR.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6304nR.T = i - Integer.MIN_VALUE;
            } else {
                c6304nR = new C6304nR(this, interfaceC4174fU);
            }
        } else {
            c6304nR = new C6304nR(this, interfaceC4174fU);
        }
        Object objH = c6304nR.R;
        XU xu = XU.O;
        int i2 = c6304nR.T;
        if (i2 == 0) {
            Gg3.i(objH);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C6572oR c6572oR = new C6572oR(c8715wR, this, null);
            c6304nR.T = 1;
            objH = AbstractC5030if3.h(executorC8203uX, c6572oR, c6304nR);
            if (objH == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objH);
        }
        return ((OU1) objH).O;
    }

    public final String d(C8715wR c8715wR) throws JSONException {
        C7750sp1 c7750sp1 = c8715wR.h;
        if (c7750sp1 == null) {
            return null;
        }
        String str = c7750sp1.a;
        if (!AbstractC8011tn2.o(str)) {
            String str2 = c7750sp1.b;
            if (!AbstractC8011tn2.o(str2)) {
                Set set = C8018tp1.a;
                byte[] bArr = new byte[64];
                new SecureRandom().nextBytes(bArr);
                String strEncodeToString = Base64.getUrlEncoder().withoutPadding().encodeToString(bArr);
                byte[] bArr2 = new byte[16];
                new SecureRandom().nextBytes(bArr2);
                String strEncodeToString2 = Base64.getUrlEncoder().withoutPadding().encodeToString(bArr2);
                SharedPreferences.Editor editorEdit = this.a.c().edit();
                JSONObject jSONObject = new JSONObject();
                String str3 = c8715wR.a;
                jSONObject.put("id", str3);
                jSONObject.put("verifier", strEncodeToString);
                jSONObject.put("state", strEncodeToString2);
                jSONObject.put("started_at", System.currentTimeMillis());
                editorEdit.putString("pending_auth", jSONObject.toString()).apply();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("client_id", str);
                linkedHashMap.put("response_type", "code");
                linkedHashMap.put("redirect_uri", C8018tp1.b(c7750sp1, str3));
                if (!c7750sp1.e.isEmpty()) {
                    linkedHashMap.put("scope", AbstractC6552oM.Q(c7750sp1.e, c7750sp1.f, null, null, null, 62));
                }
                linkedHashMap.put("state", strEncodeToString2);
                linkedHashMap.put("code_challenge", Base64.getUrlEncoder().withoutPadding().encodeToString(MessageDigest.getInstance("SHA-256").digest(strEncodeToString.getBytes(SD.b))));
                linkedHashMap.put("code_challenge_method", "S256");
                for (Map.Entry entry : c7750sp1.g.entrySet()) {
                    linkedHashMap.put((String) entry.getKey(), (String) entry.getValue());
                }
                return NK.g(str2, "?", C8018tp1.a(linkedHashMap));
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object e(String str, String str2, String str3, FU0 fu0, InterfaceC4174fU interfaceC4174fU) {
        C6840pR c6840pR;
        Object nu1;
        C9251yR c9251yR;
        C8715wR c8715wR;
        Map map;
        C8179uR c8179uR;
        if (interfaceC4174fU instanceof C6840pR) {
            c6840pR = (C6840pR) interfaceC4174fU;
            int i = c6840pR.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6840pR.W = i - Integer.MIN_VALUE;
            } else {
                c6840pR = new C6840pR(this, interfaceC4174fU);
            }
        } else {
            c6840pR = new C6840pR(this, interfaceC4174fU);
        }
        C6840pR c6840pR2 = c6840pR;
        Object obj = c6840pR2.U;
        XU xu = XU.O;
        int i2 = c6840pR2.W;
        if (i2 == 0) {
            Gg3.i(obj);
            C9519zR c9519zR = this.a;
            String string = c9519zR.c().getString("pending_auth", null);
            if (string == null) {
                c9251yR = null;
            } else {
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    nu1 = new C9251yR(jSONObject.getString("id"), jSONObject.optLong("started_at", 0L), jSONObject.getString("verifier"), jSONObject.getString("state"));
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                if (nu1 instanceof NU1) {
                    nu1 = null;
                }
                c9251yR = (C9251yR) nu1;
            }
            if (c9251yR == null) {
                return new NU1(new IllegalStateException("koi link flow chal hi nahi raha tha"));
            }
            boolean zB = AbstractC2894ag3.b(c9251yR.c, str3);
            String str4 = c9251yR.a;
            if (!zB) {
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("CONNECTOR oauth STATE MISMATCH for " + str4 + " — rejected");
                return new NU1(new IllegalStateException("security check fail — dobara try karo"));
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = c9251yR.d;
            if (j > 0 && jCurrentTimeMillis - j > 900000) {
                c9519zR.c().edit().remove("pending_auth").apply();
                return new NU1(new IllegalStateException("Ye link flow bahut purana ho gaya — Connectors me Connect dobara dabao"));
            }
            c9519zR.c().edit().remove("pending_auth").apply();
            C8715wR c8715wRA = AbstractC3894eR.a(str4);
            if (c8715wRA == null) {
                return new NU1(new IllegalStateException("unknown connector"));
            }
            C7750sp1 c7750sp1 = c8715wRA.h;
            if (c7750sp1 == null) {
                return new NU1(new IllegalStateException("no oauth config"));
            }
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C7108qR c7108qR = new C7108qR(this, c7750sp1, str2, c9251yR, str, null);
            c6840pR2.R = this;
            c6840pR2.S = fu0;
            c6840pR2.T = c8715wRA;
            c6840pR2.W = 1;
            Object objH = AbstractC5030if3.h(executorC8203uX, c7108qR, c6840pR2);
            if (objH == xu) {
                return xu;
            }
            c8715wR = c8715wRA;
            map = fu0;
            obj = objH;
            c8179uR = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
                return ((OU1) obj).O;
            }
            C8715wR c8715wR2 = c6840pR2.T;
            Map map2 = c6840pR2.S;
            C8179uR c8179uR2 = c6840pR2.R;
            Gg3.i(obj);
            map = map2;
            c8179uR = c8179uR2;
            c8715wR = c8715wR2;
        }
        JSONObject jSONObject2 = (JSONObject) obj;
        if (jSONObject2 == null) {
            return new NU1(new IOException("network"));
        }
        String strOptString = jSONObject2.optString("access_token");
        if (AbstractC8011tn2.o(strOptString)) {
            String strOptString2 = jSONObject2.optString("error_description");
            if (AbstractC8011tn2.o(strOptString2)) {
                strOptString2 = jSONObject2.optString("error");
                if (AbstractC8011tn2.o(strOptString2)) {
                    strOptString2 = "token nahi mila";
                }
            }
            return new NU1(new IllegalStateException(strOptString2));
        }
        c6840pR2.R = null;
        c6840pR2.S = null;
        c6840pR2.T = null;
        c6840pR2.W = 2;
        Object objG = c8179uR.g(c8715wR, strOptString, jSONObject2, map, c6840pR2);
        return objG == xu ? xu : objG;
    }

    public final String f(String str, String str2) {
        Map map;
        String str3;
        C8447vR c8447vRB = this.a.b(str);
        if (c8447vRB == null || (map = c8447vRB.i) == null || (str3 = (String) map.get(str2)) == null || !(!AbstractC8011tn2.o(str3))) {
            return null;
        }
        return str3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object g(C8715wR c8715wR, String str, JSONObject jSONObject, Map map, InterfaceC4174fU interfaceC4174fU) {
        C7375rR c7375rR;
        JSONObject jSONObject2;
        Map map2;
        C8179uR c8179uR;
        String str2;
        long j;
        Map map3;
        C8715wR c8715wR2 = c8715wR;
        if (interfaceC4174fU instanceof C7375rR) {
            c7375rR = (C7375rR) interfaceC4174fU;
            int i = c7375rR.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7375rR.Z = i - Integer.MIN_VALUE;
            } else {
                c7375rR = new C7375rR(this, interfaceC4174fU);
            }
        } else {
            c7375rR = new C7375rR(this, interfaceC4174fU);
        }
        Object objH = c7375rR.X;
        XU xu = XU.O;
        int i2 = c7375rR.Z;
        if (i2 == 0) {
            Gg3.i(objH);
            long jCurrentTimeMillis = System.currentTimeMillis();
            String str3 = c8715wR2.a;
            c7375rR.R = this;
            c7375rR.S = c8715wR2;
            c7375rR.T = str;
            jSONObject2 = jSONObject;
            c7375rR.U = jSONObject2;
            map2 = map;
            c7375rR.V = map2;
            c7375rR.W = jCurrentTimeMillis;
            c7375rR.Z = 1;
            objH = AbstractC5030if3.h(AbstractC5651l00.b, new C7911tR(str3, this, str, null), c7375rR);
            if (objH == xu) {
                return xu;
            }
            c8179uR = this;
            str2 = str;
            j = jCurrentTimeMillis;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j2 = c7375rR.W;
            Map map4 = c7375rR.V;
            jSONObject2 = c7375rR.U;
            String str4 = c7375rR.T;
            C8715wR c8715wR3 = c7375rR.S;
            C8179uR c8179uR2 = c7375rR.R;
            Gg3.i(objH);
            j = j2;
            c8179uR = c8179uR2;
            map2 = map4;
            str2 = str4;
            c8715wR2 = c8715wR3;
        }
        String str5 = (String) objH;
        if (str5 == null) {
            str5 = c8715wR2.b;
        }
        String str6 = str5;
        C8447vR c8447vRB = c8179uR.a.b(c8715wR2.a);
        if (c8447vRB == null || (map3 = c8447vRB.i) == null) {
            map3 = R50.O;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map3);
        linkedHashMap.putAll(map2);
        String strOptString = jSONObject2.optString("refresh_token");
        Set set = C8018tp1.a;
        long jOptLong = jSONObject2.optLong("expires_in", 0L);
        c8179uR.a.e(new C8447vR(c8715wR2.a, str2, strOptString, jOptLong > 0 ? (jOptLong * 1000) + j : 0L, str6, jSONObject2.optString("scope"), j, j, linkedHashMap));
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("CONNECTOR " + c8715wR2.a + " linked as " + str6);
        return str6;
    }

    public final JSONObject h(String str, String str2, InterfaceC0139Bi0 interfaceC0139Bi0) {
        Object nu1;
        C6026mO1 c6026mO1;
        try {
            KT1 kt1 = new KT1();
            kt1.f(str);
            kt1.c.g("Authorization", "Bearer " + str2);
            kt1.c.g("Accept", "application/json");
            GU1 gu1F = this.b.b(((KT1) interfaceC0139Bi0.k(kt1)).a()).f();
            try {
                nu1 = (gu1F.c() && (c6026mO1 = gu1F.U) != null) ? new JSONObject(c6026mO1.y()) : null;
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
        return (JSONObject) (nu1 instanceof NU1 ? null : nu1);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Serializable i(C8715wR c8715wR, String str, InterfaceC4174fU interfaceC4174fU) {
        C7643sR c7643sR;
        String str2;
        C8179uR c8179uR;
        C8715wR c8715wR2 = c8715wR;
        if (interfaceC4174fU instanceof C7643sR) {
            c7643sR = (C7643sR) interfaceC4174fU;
            int i = c7643sR.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7643sR.W = i - Integer.MIN_VALUE;
            } else {
                c7643sR = new C7643sR(this, interfaceC4174fU);
            }
        } else {
            c7643sR = new C7643sR(this, interfaceC4174fU);
        }
        Object obj = c7643sR.U;
        XU xu = XU.O;
        int i2 = c7643sR.W;
        if (i2 == 0) {
            Gg3.i(obj);
            String string = AbstractC5868ln2.s0(str).toString();
            if (string.length() == 0) {
                return new NU1(new IllegalArgumentException("token khali hai"));
            }
            String str3 = c8715wR2.a;
            c7643sR.R = this;
            c7643sR.S = c8715wR2;
            c7643sR.T = string;
            c7643sR.W = 1;
            Object objH = AbstractC5030if3.h(AbstractC5651l00.b, new C7911tR(str3, this, string, null), c7643sR);
            if (objH == xu) {
                return xu;
            }
            str2 = string;
            obj = objH;
            c8179uR = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str4 = c7643sR.T;
            C8715wR c8715wR3 = c7643sR.S;
            c8179uR = c7643sR.R;
            Gg3.i(obj);
            str2 = str4;
            c8715wR2 = c8715wR3;
        }
        String str5 = (String) obj;
        if (str5 == null) {
            return new NU1(new IllegalStateException("Ye token kaam nahi kar raha — dobara check karo"));
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        c8179uR.a.e(new C8447vR(c8715wR2.a, str2, "", 0L, str5, "", jCurrentTimeMillis, jCurrentTimeMillis, R50.O));
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("CONNECTOR " + c8715wR2.a + " linked (token) as " + str5);
        return str5;
    }

    public final C4966iR j(String str, String str2) {
        Object nu1;
        JSONObject jSONObject;
        Object nu2;
        try {
            KT1 kt1 = new KT1();
            kt1.f(str);
            kt1.c.g("Accept", "application/json");
            C0432Ed1 c0432Ed1D = d;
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
            byte[] bytes = str2.getBytes(charset);
            int length = bytes.length;
            AbstractC5471kJ2.c(bytes.length, 0, length);
            kt1.d("POST", new NT1(c0432Ed1D, length, bytes, 0));
            GU1 gu1F = this.b.b(kt1.a()).f();
            try {
                int i = gu1F.R;
                C6026mO1 c6026mO1 = gu1F.U;
                if (c6026mO1 != null) {
                    try {
                        nu2 = new JSONObject(c6026mO1.y());
                    } catch (Throwable th) {
                        nu2 = new NU1(th);
                    }
                    if (nu2 instanceof NU1) {
                        nu2 = null;
                    }
                    jSONObject = (JSONObject) nu2;
                } else {
                    jSONObject = null;
                }
                nu1 = new C4966iR(i, jSONObject);
                AbstractC8254uh3.a(gu1F, null);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC8254uh3.a(gu1F, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            nu1 = new NU1(th4);
        }
        return (C4966iR) (nu1 instanceof NU1 ? null : nu1);
    }

    public final void k(String str, String str2, String str3) {
        Map mapSingletonMap;
        C9519zR c9519zR = this.a;
        C8447vR c8447vRB = c9519zR.b(str);
        if (c8447vRB == null) {
            return;
        }
        Map map = c8447vRB.i;
        if (map.isEmpty()) {
            mapSingletonMap = Collections.singletonMap(str2, str3);
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            linkedHashMap.put(str2, str3);
            mapSingletonMap = linkedHashMap;
        }
        c9519zR.e(C8447vR.a(c8447vRB, null, null, 0L, 0L, mapSingletonMap, 255));
    }

    public final C8983xR l(C8715wR c8715wR) {
        String str;
        C8447vR c8447vRB = this.a.b(c8715wR.a);
        return new C8983xR(c8715wR, c8447vRB != null, (c8447vRB == null || (str = c8447vRB.e) == null || !(true ^ AbstractC8011tn2.o(str))) ? null : str, c8447vRB != null ? c8447vRB.g : 0L, c8447vRB != null ? c8447vRB.h : 0L);
    }
}
