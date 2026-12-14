package defpackage;

import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: iw2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5100iw2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String S;
    public final /* synthetic */ C5368jw2 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;
    public final /* synthetic */ JSONObject W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5100iw2(String str, C5368jw2 c5368jw2, String str2, String str3, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = str;
        this.T = c5368jw2;
        this.U = str2;
        this.V = str3;
        this.W = jSONObject;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5100iw2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5100iw2(this.S, this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        JSONObject jSONObjectR;
        Charset charsetA;
        Gg3.i(obj);
        String str = this.S;
        boolean zB = AbstractC2894ag3.b(str, "telegram_send_message");
        String str2 = "https://api.telegram.org/bot";
        String str3 = "chat_id";
        String str4 = this.V;
        String str5 = this.U;
        C5368jw2 c5368jw2 = this.T;
        JSONObject jSONObject = this.W;
        if (!zB) {
            if (!AbstractC2894ag3.b(str, "telegram_send_file")) {
                return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Unknown tool: ", str), false);
            }
            String string = jSONObject.getString("path");
            String strOptString = jSONObject.optString("caption");
            C0432Ed1 c0432Ed1 = C5368jw2.d;
            c5368jw2.getClass();
            File file = new File(string);
            if (!file.exists() || !file.isFile()) {
                jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", string, "' pe koi file nahi hai."), false);
            } else if (file.length() > 52428800) {
                jSONObjectR = AbstractC0094Ax.r("success", "message", "File 50 MB se badi hai — Telegram bot itni badi file nahi bhej sakta.", false);
            } else {
                C7398rW2 c7398rW2 = new C7398rW2(29);
                c7398rW2.X(C9602zj1.f);
                c7398rW2.a("chat_id", str4);
                if (!AbstractC8011tn2.o(strOptString)) {
                    c7398rW2.a("caption", strOptString);
                }
                String name = file.getName();
                Pattern pattern = C0432Ed1.d;
                ((ArrayList) c7398rW2.R).add(AbstractC6756p63.a("document", name, new MT1(AbstractC2983b13.b("application/octet-stream"), file)));
                C9602zj1 c9602zj1F = c7398rW2.f();
                KT1 kt1 = new KT1();
                kt1.f("https://api.telegram.org/bot" + str5 + "/sendDocument");
                kt1.d("POST", c9602zj1F);
                NY nyB = AbstractC7163qd3.b(c5368jw2.b, kt1.a());
                jSONObjectR = C5368jw2.d(nyB) ? AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(file.getName(), " bhej diya ✅"), true) : C5368jw2.e(nyB, "File bhej nahi paayi.");
            }
            return jSONObjectR;
        }
        String str6 = "text";
        String string2 = jSONObject.getString("text");
        C0432Ed1 c0432Ed2 = C5368jw2.d;
        c5368jw2.getClass();
        if (AbstractC8011tn2.o(string2)) {
            JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Message khali hai.", false);
            if (AbstractC8011tn2.o("needs_input")) {
                return jSONObjectR2;
            }
            jSONObjectR2.put("_reason", "needs_input");
            return jSONObjectR2;
        }
        ArrayList arrayListW = AbstractC5868ln2.w(4000, string2);
        int i = 0;
        for (Object obj2 : arrayListW) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC6820pM.q();
                throw null;
            }
            JSONObject jSONObjectQ = AbstractC0094Ax.q(str3, str4, str6, (String) obj2);
            KT1 kt1F = AbstractC6494o8.f(AbstractC6079mb1.e(str2, str5, "/sendMessage"));
            String string3 = jSONObjectQ.toString();
            Charset charset = SD.a;
            C0432Ed1 c0432Ed1D = C5368jw2.d;
            if (c0432Ed1D == null) {
                charsetA = charset;
            } else {
                charsetA = c0432Ed1D.a(null);
                if (charsetA == null) {
                    Pattern pattern2 = C0432Ed1.d;
                    c0432Ed1D = AbstractC6494o8.d(c0432Ed1D, "; charset=utf-8");
                    charsetA = charset;
                }
            }
            byte[] bytes = string3.getBytes(charsetA);
            int length = bytes.length;
            String str7 = str6;
            String str8 = str2;
            String str9 = str3;
            String str10 = str4;
            String str11 = str5;
            ArrayList arrayList = arrayListW;
            AbstractC5471kJ2.c(bytes.length, 0, length);
            kt1F.d("POST", new NT1(c0432Ed1D, length, bytes, 0));
            NY nyB2 = AbstractC7163qd3.b(c5368jw2.b, kt1F.a());
            if (!C5368jw2.d(nyB2)) {
                return C5368jw2.e(nyB2, i == 0 ? "" : AbstractC1329Mu.e(arrayList.size(), i, "Message adhoora gaya — ", " me se sirf ", " part gaye."));
            }
            i = i2;
            str6 = str7;
            str2 = str8;
            str3 = str9;
            str4 = str10;
            str5 = str11;
            arrayListW = arrayList;
        }
        return AbstractC0094Ax.r("success", "message", "Telegram pe bhej diya ✅", true);
    }
}
