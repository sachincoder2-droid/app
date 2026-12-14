package defpackage;

import android.content.Context;
import android.provider.Settings;
import java.nio.charset.Charset;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class OQ extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public S72 S;
    public String T;
    public String U;
    public int V;
    public /* synthetic */ Object W;
    public final /* synthetic */ Context X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OQ(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.X = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((OQ) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        OQ oq = new OQ(this.X, interfaceC4174fU);
        oq.W = obj;
        return oq;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:29:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:32:0x0119  */
    /* JADX WARN: Code duplicated, block: B:36:0x015c A[Catch: Exception -> 0x0230, TryCatch #0 {Exception -> 0x0230, blocks: (B:34:0x012d, B:36:0x015c, B:38:0x0173, B:80:0x0225, B:85:0x022c, B:86:0x022f, B:39:0x019a, B:41:0x019e, B:48:0x01ac, B:54:0x01c9, B:57:0x01d0, B:61:0x01db, B:66:0x01f0, B:69:0x01f6, B:71:0x01fa, B:76:0x0205, B:78:0x021f, B:77:0x020b, B:65:0x01ea, B:79:0x0221, B:53:0x01c3, B:82:0x0229), top: B:89:0x012d, inners: #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0172  */
    /* JADX WARN: Code duplicated, block: B:41:0x019e A[Catch: all -> 0x01a3, TryCatch #2 {all -> 0x01a3, blocks: (B:39:0x019a, B:41:0x019e, B:48:0x01ac, B:54:0x01c9, B:57:0x01d0, B:61:0x01db, B:66:0x01f0, B:69:0x01f6, B:71:0x01fa, B:76:0x0205, B:78:0x021f, B:77:0x020b, B:65:0x01ea, B:79:0x0221, B:53:0x01c3, B:50:0x01b2, B:62:0x01dd), top: B:92:0x019a, outer: #0, inners: #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:46:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:47:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:56:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:59:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:61:0x01db A[Catch: all -> 0x01a3, TRY_LEAVE, TryCatch #2 {all -> 0x01a3, blocks: (B:39:0x019a, B:41:0x019e, B:48:0x01ac, B:54:0x01c9, B:57:0x01d0, B:61:0x01db, B:66:0x01f0, B:69:0x01f6, B:71:0x01fa, B:76:0x0205, B:78:0x021f, B:77:0x020b, B:65:0x01ea, B:79:0x0221, B:53:0x01c3, B:50:0x01b2, B:62:0x01dd), top: B:92:0x019a, outer: #0, inners: #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:71:0x01fa A[Catch: all -> 0x01a3, TryCatch #2 {all -> 0x01a3, blocks: (B:39:0x019a, B:41:0x019e, B:48:0x01ac, B:54:0x01c9, B:57:0x01d0, B:61:0x01db, B:66:0x01f0, B:69:0x01f6, B:71:0x01fa, B:76:0x0205, B:78:0x021f, B:77:0x020b, B:65:0x01ea, B:79:0x0221, B:53:0x01c3, B:50:0x01b2, B:62:0x01dd), top: B:92:0x019a, outer: #0, inners: #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0201  */
    /* JADX WARN: Code duplicated, block: B:74:0x0202  */
    /* JADX WARN: Code duplicated, block: B:76:0x0205 A[Catch: all -> 0x01a3, TryCatch #2 {all -> 0x01a3, blocks: (B:39:0x019a, B:41:0x019e, B:48:0x01ac, B:54:0x01c9, B:57:0x01d0, B:61:0x01db, B:66:0x01f0, B:69:0x01f6, B:71:0x01fa, B:76:0x0205, B:78:0x021f, B:77:0x020b, B:65:0x01ea, B:79:0x0221, B:53:0x01c3, B:50:0x01b2, B:62:0x01dd), top: B:92:0x019a, outer: #0, inners: #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x020b A[Catch: all -> 0x01a3, TryCatch #2 {all -> 0x01a3, blocks: (B:39:0x019a, B:41:0x019e, B:48:0x01ac, B:54:0x01c9, B:57:0x01d0, B:61:0x01db, B:66:0x01f0, B:69:0x01f6, B:71:0x01fa, B:76:0x0205, B:78:0x021f, B:77:0x020b, B:65:0x01ea, B:79:0x0221, B:53:0x01c3, B:50:0x01b2, B:62:0x01dd), top: B:92:0x019a, outer: #0, inners: #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:36:0x015c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:77:0x020b, please report this as an issue */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        WU wu;
        Object objJ;
        S72 s72;
        String str;
        Object objD;
        String str2;
        String strD;
        String str3;
        String strD2;
        JSONObject jSONObject;
        C0432Ed1 c0432Ed1B;
        Charset charset;
        Charset charsetA;
        boolean z;
        GU1 gu1F;
        C6026mO1 c6026mO1;
        String strY;
        Object nu1;
        Object obj2;
        Object nu2;
        String str4;
        MQ mq;
        XU xu = XU.O;
        int i = this.V;
        if (i != 0) {
            if (i == 1) {
                str = this.T;
                s72 = this.S;
                wu = (WU) this.W;
                Gg3.i(obj);
                objJ = obj;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = this.U;
                str = this.T;
                s72 = this.S;
                Gg3.i(obj);
                objD = obj;
            }
            C4205fb1 c4205fb1 = (C4205fb1) objD;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("gemini", s72.q());
            strD = s72.D("youtube_api_key");
            str3 = "";
            if (strD == null) {
                strD = "";
            }
            jSONObject2.put("youtube", strD);
            jSONObject2.put("groq", s72.h());
            jSONObject2.put("openrouter", s72.k());
            strD2 = s72.D("maps_api_key");
            if (strD2 == null) {
                strD2 = "";
            }
            jSONObject2.put("maps", strD2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("userName", c4205fb1.h);
            jSONObject3.put("assistantName", c4205fb1.H);
            jSONObject3.put("voice", c4205fb1.d);
            jSONObject3.put("model", c4205fb1.b);
            jSONObject3.put("nakhreLevel", 2);
            jSONObject3.put("youtubeChannel", c4205fb1.l);
            jSONObject3.put("language", c4205fb1.a0);
            jSONObject = new JSONObject();
            if (str2.length() > 0) {
                jSONObject.put("license_key", str2);
            }
            jSONObject.put("device_id", str);
            jSONObject.put("settings", jSONObject3);
            jSONObject.put("keys", jSONObject2);
            try {
                KT1 kt1 = new KT1();
                kt1.f(WM0.x + "/api/android/config");
                String string = jSONObject.toString();
                Pattern pattern = C0432Ed1.d;
                c0432Ed1B = AbstractC2983b13.b("application/json");
                charset = SD.a;
                charsetA = c0432Ed1B.a(null);
                if (charsetA == null) {
                    c0432Ed1B = AbstractC2983b13.d(c0432Ed1B + "; charset=utf-8");
                } else {
                    charset = charsetA;
                }
                byte[] bytes = string.getBytes(charset);
                int length = bytes.length;
                z = false;
                AbstractC5471kJ2.c(bytes.length, 0, length);
                kt1.d("POST", new NT1(c0432Ed1B, length, bytes, 0));
                gu1F = PQ.a.b(kt1.a()).f();
                try {
                    c6026mO1 = gu1F.U;
                    if (c6026mO1 != null) {
                        strY = c6026mO1.y();
                    } else {
                        strY = null;
                    }
                    if (strY == null) {
                        str3 = strY;
                    }
                    if (gu1F.c()) {
                        try {
                            nu1 = Boolean.valueOf(new JSONObject(str3).optBoolean("success", false));
                        } catch (Throwable th) {
                            nu1 = new NU1(th);
                        }
                        obj2 = Boolean.FALSE;
                        if (nu1 instanceof NU1) {
                            nu1 = obj2;
                        }
                        if (((Boolean) nu1).booleanValue()) {
                            z = true;
                        }
                    }
                    if (!z) {
                        C4273fq1 c4273fq1 = PQ.a;
                        try {
                            nu2 = new JSONObject(str3).optString("error");
                        } catch (Throwable th2) {
                            nu2 = new NU1(th2);
                        }
                        if (nu2 instanceof NU1) {
                            nu2 = null;
                        }
                        str4 = (String) nu2;
                        if (str4 == null) {
                            mq = new MQ("http_" + gu1F.R);
                        } else {
                            if (!AbstractC8011tn2.o(str4)) {
                                str4 = null;
                            }
                            if (str4 != null) {
                                mq = new MQ(str4);
                            } else {
                                mq = new MQ("http_" + gu1F.R);
                            }
                        }
                        PQ.b = mq;
                    }
                    Boolean boolValueOf = Boolean.valueOf(z);
                    AbstractC8254uh3.a(gu1F, null);
                    return boolValueOf;
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        AbstractC8254uh3.a(gu1F, th3);
                        throw th4;
                    }
                }
            } catch (Exception unused) {
                C4273fq1 c4273fq2 = PQ.a;
                PQ.b = NQ.b;
                return Boolean.FALSE;
            }
        }
        Gg3.i(obj);
        wu = (WU) this.W;
        C4273fq1 c4273fq3 = PQ.a;
        PQ.b = null;
        S72 s72D = S72.g.d(this.X);
        String string2 = Settings.Secure.getString(this.X.getContentResolver(), "android_id");
        if (string2 == null) {
            string2 = "unknown";
        }
        this.W = wu;
        this.S = s72D;
        this.T = string2;
        this.V = 1;
        objJ = s72D.j(this);
        if (objJ == xu) {
            return xu;
        }
        String str5 = string2;
        s72 = s72D;
        str = str5;
        CharSequence charSequenceC = (CharSequence) objJ;
        Context context = this.X;
        if (AbstractC8011tn2.o(charSequenceC)) {
            charSequenceC = K82.c(context);
        }
        String str6 = (String) charSequenceC;
        this.W = wu;
        this.S = s72;
        this.T = str;
        this.U = str6;
        this.V = 2;
        objD = AbstractC7301r83.d(s72.f, this);
        if (objD == xu) {
            return xu;
        }
        str2 = str6;
        C4205fb1 c4205fb2 = (C4205fb1) objD;
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("gemini", s72.q());
        strD = s72.D("youtube_api_key");
        str3 = "";
        if (strD == null) {
            strD = "";
        }
        jSONObject4.put("youtube", strD);
        jSONObject4.put("groq", s72.h());
        jSONObject4.put("openrouter", s72.k());
        strD2 = s72.D("maps_api_key");
        if (strD2 == null) {
            strD2 = "";
        }
        jSONObject4.put("maps", strD2);
        JSONObject jSONObject5 = new JSONObject();
        jSONObject5.put("userName", c4205fb2.h);
        jSONObject5.put("assistantName", c4205fb2.H);
        jSONObject5.put("voice", c4205fb2.d);
        jSONObject5.put("model", c4205fb2.b);
        jSONObject5.put("nakhreLevel", 2);
        jSONObject5.put("youtubeChannel", c4205fb2.l);
        jSONObject5.put("language", c4205fb2.a0);
        jSONObject = new JSONObject();
        if (str2.length() > 0) {
            jSONObject.put("license_key", str2);
        }
        jSONObject.put("device_id", str);
        jSONObject.put("settings", jSONObject5);
        jSONObject.put("keys", jSONObject4);
        KT1 kt2 = new KT1();
        kt2.f(WM0.x + "/api/android/config");
        String string3 = jSONObject.toString();
        Pattern pattern2 = C0432Ed1.d;
        c0432Ed1B = AbstractC2983b13.b("application/json");
        charset = SD.a;
        charsetA = c0432Ed1B.a(null);
        if (charsetA == null) {
            c0432Ed1B = AbstractC2983b13.d(c0432Ed1B + "; charset=utf-8");
        } else {
            charset = charsetA;
        }
        byte[] bytes2 = string3.getBytes(charset);
        int length2 = bytes2.length;
        z = false;
        AbstractC5471kJ2.c(bytes2.length, 0, length2);
        kt2.d("POST", new NT1(c0432Ed1B, length2, bytes2, 0));
        gu1F = PQ.a.b(kt2.a()).f();
        c6026mO1 = gu1F.U;
        if (c6026mO1 != null) {
            strY = c6026mO1.y();
        } else {
            strY = null;
        }
        if (strY == null) {
            str3 = strY;
        }
        if (gu1F.c()) {
            nu1 = Boolean.valueOf(new JSONObject(str3).optBoolean("success", false));
            obj2 = Boolean.FALSE;
            if (nu1 instanceof NU1) {
                nu1 = obj2;
            }
            if (((Boolean) nu1).booleanValue()) {
                z = true;
            }
        }
        if (!z) {
            C4273fq1 c4273fq4 = PQ.a;
            nu2 = new JSONObject(str3).optString("error");
            if (nu2 instanceof NU1) {
                nu2 = null;
            }
            str4 = (String) nu2;
            if (str4 == null) {
                mq = new MQ("http_" + gu1F.R);
            } else {
                if (!AbstractC8011tn2.o(str4)) {
                    str4 = null;
                }
                if (str4 != null) {
                    mq = new MQ(str4);
                } else {
                    mq = new MQ("http_" + gu1F.R);
                }
            }
            PQ.b = mq;
        }
        Boolean boolValueOf2 = Boolean.valueOf(z);
        AbstractC8254uh3.a(gu1F, null);
        return boolValueOf2;
    }
}
