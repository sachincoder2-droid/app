package defpackage;

import android.content.Context;
import android.content.Intent;
import java.io.Serializable;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: od0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6624od0 implements InterfaceC3035bC2 {
    public final Context a;
    public final InterfaceC0139Bi0 b;
    public final C9304yd1 c;
    public final List d;

    public C6624od0(Context context, InterfaceC0139Bi0 interfaceC0139Bi0) {
        this.a = context;
        this.b = interfaceC0139Bi0;
        this.c = new C9304yd1(context);
        this.d = AbstractC6820pM.i("find_files", "open_file", "share_file", "share_text", "delete_file");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object d(C6624od0 c6624od0, String str, String str2, String str3, InterfaceC4174fU interfaceC4174fU) {
        C6088md0 c6088md0;
        C9036xd1 c9036xd1;
        C8165uN1 c8165uN1;
        boolean zBooleanValue;
        P92 p92A;
        c6624od0.getClass();
        if (interfaceC4174fU instanceof C6088md0) {
            c6088md0 = (C6088md0) interfaceC4174fU;
            int i = c6088md0.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6088md0.W = i - Integer.MIN_VALUE;
            } else {
                c6088md0 = new C6088md0(c6624od0, interfaceC4174fU);
            }
        } else {
            c6088md0 = new C6088md0(c6624od0, interfaceC4174fU);
        }
        Object objE = c6088md0.U;
        XU xu = XU.O;
        int i2 = c6088md0.W;
        if (i2 != 0) {
            if (i2 == 1) {
                c8165uN1 = (C8165uN1) c6088md0.S;
                c9036xd1 = (C9036xd1) c6088md0.R;
                Gg3.i(objE);
                String str4 = c9036xd1.a;
                c8165uN1.getClass();
                return C8165uN1.a((AbstractC7094qN1) objE, str4, null);
            }
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C9036xd1 c9036xd2 = c6088md0.T;
            str3 = (String) c6088md0.S;
            C6624od0 c6624od1 = (C6624od0) c6088md0.R;
            Gg3.i(objE);
            c9036xd1 = c9036xd2;
            c6624od0 = c6624od1;
            zBooleanValue = ((Boolean) objE).booleanValue();
            p92A = Q92.a(str3);
            if (p92A == null && zBooleanValue) {
                String strF = AbstractC6079mb1.f("WhatsApp pe file tum khud bhejti ho, isliye share list nahi kholi aur abhi kuch gaya NAHI. Ab turant whatsapp_send_file chalao: query='", AbstractC8011tn2.r(c9036xd1.a, "'", "", false), "'", p92A.a ? ", business=true" : "", ", name = jisko bhejna hai, bilkul waisa jaisa Boss ne bola. Boss ne naam nahi bola to pehle ek line me poochho 'kisko bhejun?' aur jawab milte hi khud bhejo. Boss ko contact chunne ya Send dabane ko mat kehna.");
                c6624od0.getClass();
                return j(strF);
            }
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType(c9036xd1.d);
            intent.putExtra("android.intent.extra.STREAM", c9036xd1.b);
            intent.addFlags(268435457);
            return c6624od0.f(intent, str3, NK.h(new StringBuilder("'"), c9036xd1.a, "'"), zBooleanValue);
        }
        Gg3.i(objE);
        AbstractC5018id0 abstractC5018id0G = c6624od0.g(str, str2);
        if (!(abstractC5018id0G instanceof C4482gd0)) {
            if (abstractC5018id0G instanceof C4750hd0) {
                return ((C4750hd0) abstractC5018id0G).a;
            }
            throw new C6288nN();
        }
        boolean zC = AbstractC6637of3.c(str3);
        c9036xd1 = ((C4482gd0) abstractC5018id0G).a;
        if (zC) {
            C8165uN1 c8165uN2 = C8165uN1.a;
            Ki3 ki3 = Ki3.b0;
            List listSingletonList = Collections.singletonList(c9036xd1.b);
            List listSingletonList2 = Collections.singletonList(c9036xd1.d);
            c6088md0.R = c9036xd1;
            c6088md0.S = c8165uN2;
            c6088md0.W = 1;
            objE = ki3.E(c6624od0.a, listSingletonList, listSingletonList2, c6088md0);
            if (objE == xu) {
                return xu;
            }
            c8165uN1 = c8165uN2;
            String str5 = c9036xd1.a;
            c8165uN1.getClass();
            return C8165uN1.a((AbstractC7094qN1) objE, str5, null);
        }
        c6088md0.R = c6624od0;
        c6088md0.S = str3;
        c6088md0.T = c9036xd1;
        c6088md0.W = 2;
        objE = c6624od0.e(c6088md0);
        if (objE == xu) {
            return xu;
        }
        zBooleanValue = ((Boolean) objE).booleanValue();
        p92A = Q92.a(str3);
        if (p92A == null) {
        }
        Intent intent2 = new Intent("android.intent.action.SEND");
        intent2.setType(c9036xd1.d);
        intent2.putExtra("android.intent.extra.STREAM", c9036xd1.b);
        intent2.addFlags(268435457);
        return c6624od0.f(intent2, str3, NK.h(new StringBuilder("'"), c9036xd1.a, "'"), zBooleanValue);
    }

    public static JSONObject h() throws JSONException {
        JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Gallery/files ki permission OFF hai (Maya app ki Settings → Advanced → Permissions → 'Gallery aur files' → Allow karo), phir main dhoondh paungi 🥺.", false);
        if (!AbstractC8011tn2.o("needs_permission")) {
            jSONObjectR.put("_reason", "needs_permission");
        }
        return jSONObjectR;
    }

    public static JSONObject j(String str) throws JSONException {
        JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", str, false);
        if (!AbstractC8011tn2.o("routed_whatsapp")) {
            jSONObjectR.put("_reason", "routed_whatsapp");
        }
        return jSONObjectR.put("_own_words", true);
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.d;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        if (AbstractC2894ag3.b(str, "share_text")) {
            return i(jSONObject.getString("text"), jSONObject.optString("app"), interfaceC4174fU);
        }
        return !this.c.d() ? h() : AbstractC5030if3.h(AbstractC5651l00.b, new C5552kd0(str, this, jSONObject, null), interfaceC4174fU);
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return AbstractC6820pM.i(C7854tC2.a("find_files"), C7854tC2.a("open_file"), C7854tC2.a("share_file"), C7854tC2.a("share_text"), C7854tC2.a("delete_file"));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable e(InterfaceC4174fU interfaceC4174fU) {
        C5284jd0 c5284jd0;
        Serializable nu1;
        if (interfaceC4174fU instanceof C5284jd0) {
            c5284jd0 = (C5284jd0) interfaceC4174fU;
            int i = c5284jd0.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5284jd0.T = i - Integer.MIN_VALUE;
            } else {
                c5284jd0 = new C5284jd0(this, interfaceC4174fU);
            }
        } else {
            c5284jd0 = new C5284jd0(this, interfaceC4174fU);
        }
        Object objK = c5284jd0.R;
        XU xu = XU.O;
        int i2 = c5284jd0.T;
        try {
            if (i2 == 0) {
                Gg3.i(objK);
                InterfaceC0139Bi0 interfaceC0139Bi0 = this.b;
                c5284jd0.T = 1;
                objK = interfaceC0139Bi0.k(c5284jd0);
                if (objK == xu) {
                    return xu;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objK);
            }
            nu1 = (Boolean) objK;
            nu1.getClass();
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return nu1 instanceof NU1 ? Boolean.FALSE : nu1;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0036  */
    public final JSONObject f(Intent intent, String str, String str2, boolean z) {
        String str3;
        String string = AbstractC5868ln2.s0(str).toString();
        Locale locale = Locale.ROOT;
        switch (string.toLowerCase(locale)) {
            case "telegram":
                str3 = "org.telegram.messenger";
                break;
            case "instagram":
                str3 = "com.instagram.android";
                break;
            case "email":
            case "gmail":
                str3 = "com.google.android.gm";
                break;
            case "whatsapp":
                str3 = "com.whatsapp";
                break;
            default:
                str3 = null;
                break;
        }
        Context context = this.a;
        if (str3 != null) {
            try {
                intent.setPackage(str3);
                if (intent.resolveActivity(context.getPackageManager()) != null) {
                    context.startActivity(intent);
                    Set set = Q92.a;
                    String strK = AbstractC7055qD2.k(str2, " ", str.toLowerCase(locale), z ? " me bhejne ke liye khola hai — abhi gaya NAHI. Agla kadam tumhara hai, Boss ka nahi: screen padho, jisko bhejna hai uski chat chuno aur Send dabao (naam nahi bola to pehle poochho 'kisko bhejun?'). 'Bhej diya' tabhi bolna jab screen pe bheja hua dikhe. Screen pe kuch nahi khula ya Accessibility band hai to Boss ko ek line me batao." : " me bhejne ke liye khola hai — abhi gaya NAHI. Wahan contact chun ke Send dabana hoga. Screen pe kuch nahi khula to bolo, main dobara kholti hoon.");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("success", true);
                    jSONObject.put("message", strK);
                    return jSONObject;
                }
                intent.setPackage(null);
            } catch (Exception e) {
                return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Share nahi ho paya: ", e.getMessage()), false);
            }
        }
        context.startActivity(Intent.createChooser(intent, "Share via").addFlags(268435456));
        Set set2 = Q92.a;
        String strConcat = z ? str2.concat(" ke liye share list kholi hai — abhi kuch gaya NAHI. Boss ne app aur naam bola hai to screen padh ke khud wo app chuno, chat chuno aur Send dabao; nahi bola to ek line me poochho. 'Bhej diya' tabhi bolna jab screen pe bheja hua dikhe.") : str2.concat(" ke liye share list kholi hai — app chuno; abhi kuch gaya nahi.");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("success", true);
        jSONObject2.put("message", strConcat);
        return jSONObject2;
    }

    public final AbstractC5018id0 g(String str, String str2) {
        String string = AbstractC5868ln2.s0(str).toString();
        boolean zC = AbstractC6089md1.c(string);
        C9304yd1 c9304yd1 = this.c;
        if (zC) {
            if (AbstractC6089md1.b(string)) {
                JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Ye file Termux ke private folder me hai (", string, ") — wahan tak main nahi pahunch sakti. Pehle termux_run se use phone ki storage me copy karo (jaise: cp <file> /sdcard/Maya/), phir naye path ke saath dobara call karo."), false);
                if (!AbstractC8011tn2.o("blocked_by_os")) {
                    jSONObjectR.put("_reason", "blocked_by_os");
                }
                return new C4750hd0(jSONObjectR);
            }
            C9036xd1 c9036xd1E = c9304yd1.e(string);
            if (c9036xd1E != null) {
                return new C4482gd0(c9036xd1E);
            }
            JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Is path pe koi file nahi mili: ", string, ". Path ek baar check karo, ya file ka naam do."), false);
            if (!AbstractC8011tn2.o("not_found")) {
                jSONObjectR2.put("_reason", "not_found");
            }
            return new C4750hd0(jSONObjectR2);
        }
        List list = C9304yd1.b;
        C9036xd1 c9036xd1C = c9304yd1.c(string, Y03.c(str2));
        if (c9036xd1C != null) {
            return new C4482gd0(c9036xd1C);
        }
        if (AbstractC8011tn2.o(string)) {
            string = "recent";
        }
        JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", "'" + ((Object) string) + "' naam ka kuch nahi mila.", false);
        if (!AbstractC8011tn2.o("not_found")) {
            jSONObjectR3.put("_reason", "not_found");
        }
        return new C4750hd0(jSONObjectR3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        C6356nd0 c6356nd0;
        C6624od0 c6624od0;
        if (interfaceC4174fU instanceof C6356nd0) {
            c6356nd0 = (C6356nd0) interfaceC4174fU;
            int i = c6356nd0.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6356nd0.W = i - Integer.MIN_VALUE;
            } else {
                c6356nd0 = new C6356nd0(this, interfaceC4174fU);
            }
        } else {
            c6356nd0 = new C6356nd0(this, interfaceC4174fU);
        }
        Object objE = c6356nd0.U;
        Object obj = XU.O;
        int i2 = c6356nd0.W;
        if (i2 == 0) {
            Gg3.i(objE);
            c6356nd0.R = this;
            c6356nd0.S = str;
            c6356nd0.T = str2;
            c6356nd0.W = 1;
            objE = e(c6356nd0);
            if (objE == obj) {
                return obj;
            }
            c6624od0 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = c6356nd0.T;
            str = c6356nd0.S;
            c6624od0 = c6356nd0.R;
            Gg3.i(objE);
        }
        boolean zBooleanValue = ((Boolean) objE).booleanValue();
        P92 p92A = Q92.a(str2);
        if (p92A == null || !zBooleanValue) {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("text/plain");
            intent.putExtra("android.intent.extra.TEXT", str);
            intent.addFlags(268435456);
            return c6624od0.f(intent, str2, "text", zBooleanValue);
        }
        String str3 = "WhatsApp pe message tum khud bhejti ho, isliye share list nahi kholi aur abhi kuch gaya NAHI. Ab turant whatsapp_send_message chalao: message = wahi text" + (p92A.a ? ", business=true" : "") + ", name = jisko bhejna hai, bilkul waisa jaisa Boss ne bola. Boss ne naam nahi bola to pehle ek line me poochho 'kisko bhejun?' aur jawab milte hi khud bhejo. Boss ko contact chunne ya Send dabane ko mat kehna.";
        c6624od0.getClass();
        return j(str3);
    }

    public C6624od0(Context context) {
        this(context, new C8096u7(1, 1, null));
    }
}
