package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class OS2 implements InterfaceC3035bC2 {
    public static final LQ1 f;
    public static final LQ1 g;
    public static final LQ1 h;
    public final Context a;
    public final S12 b;
    public final N30 c = new N30();
    public final C4273fq1 d;
    public final List e;

    static {
        MQ1 mq1 = MQ1.DOT_MATCHES_ALL;
        MQ1 mq2 = MQ1.IGNORE_CASE;
        f = new LQ1("<script[^>]*>.*?</script>", B52.i(mq1, mq2));
        g = new LQ1("<style[^>]*>.*?</style>", B52.i(mq1, mq2));
        h = new LQ1("<(nav|header|footer|aside)[^>]*>.*?</\\1>", B52.i(mq1, mq2));
    }

    public OS2(Context context, S12 s12) {
        this.a = context;
        this.b = s12;
        C4005eq1 c4005eq1 = new C4005eq1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c4005eq1.b(10L, timeUnit);
        c4005eq1.e(20L, timeUnit);
        c4005eq1.a(30L, timeUnit);
        c4005eq1.h = true;
        Set set = AbstractC4037ey1.a;
        c4005eq1.d.add(new C5083is0(1));
        this.d = new C4273fq1(c4005eq1);
        this.e = AbstractC6820pM.i("search_web", "read_url");
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.e;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        if (AbstractC2894ag3.b(str, "search_web")) {
            return d(AbstractC9316yf3.i(jSONObject.optInt("max_results", 5), 1, 10), interfaceC4174fU, jSONObject.getString("query"));
        }
        if (!AbstractC2894ag3.b(str, "read_url")) {
            return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Unknown tool: ", str), false);
        }
        return AbstractC5030if3.h(AbstractC5651l00.b, new MS2(AbstractC0094Ax.j("url", jSONObject), this, null), interfaceC4174fU);
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return AbstractC6820pM.i(C7854tC2.a("search_web"), C7854tC2.a("read_url"));
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:45:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object d(int i, InterfaceC4174fU interfaceC4174fU, String str) {
        NS2 ns2;
        int i2;
        OS2 os2;
        String str2;
        int i3;
        String str3;
        OS2 os3;
        List list;
        String str4 = str;
        if (interfaceC4174fU instanceof NS2) {
            ns2 = (NS2) interfaceC4174fU;
            int i4 = ns2.W;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                ns2.W = i4 - Integer.MIN_VALUE;
            } else {
                ns2 = new NS2(this, interfaceC4174fU);
            }
        } else {
            ns2 = new NS2(this, interfaceC4174fU);
        }
        Object objD = ns2.U;
        XU xu = XU.O;
        int i5 = ns2.W;
        if (i5 != 0) {
            if (i5 == 1) {
                i3 = ns2.T;
                str2 = ns2.S;
                os2 = ns2.R;
                try {
                    Gg3.i(objD);
                } catch (Exception unused) {
                    String str5 = str2;
                    i2 = i3;
                    str4 = str5;
                    str3 = null;
                }
            } else {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str4 = ns2.S;
                os3 = ns2.R;
                Gg3.i(objD);
            }
            list = (List) objD;
            if (!list.isEmpty()) {
                return AbstractC0094Ax.r("success", "message", NK.g(AbstractC6079mb1.e("Top web results for '", str4, "'. Jawab SIRF inme likhi baat se do, apne shabdon me; URL mat padho. Nateeja (kaun jeeta), score, tareekh ya koi number tabhi bolo jab result me saaf likha ho. Saaf nahi likha, ya do result alag baat keh rahe hain, to andaze ya yaad se mat bharo: sabse sahi source ko read_url se khol ke pakka karo, ya bolo ki pakka nahi pata. Kis din ki baat hai, ye bhi result se milao:"), "\n", AbstractC6552oM.Q(list, "\n• ", "• ", null, C7091qM2.q0, 28)), true);
            }
            os3.getClass();
            try {
                os3.a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://www.google.com/search?q=" + Uri.encode(str4))).addFlags(268435456));
                String str6 = "Iska seedha jawab nahi mila, '" + str4 + "' ka search browser me khol diya 🔍";
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("success", true);
                jSONObject.put("message", str6);
                return jSONObject;
            } catch (Exception e) {
                return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Browser khol nahi paya (", e.getMessage(), ")."), false);
            }
        }
        Gg3.i(objD);
        try {
            N30 n30 = this.c;
            ns2.R = this;
            ns2.S = str4;
            i2 = i;
            try {
                ns2.T = i2;
                ns2.W = 1;
                objD = n30.d(str4, ns2);
                if (objD == xu) {
                    return xu;
                }
                os2 = this;
                str2 = str4;
                i3 = i2;
            } catch (Exception unused2) {
                os2 = this;
                str3 = null;
            }
        } catch (Exception unused3) {
            i2 = i;
        }
        str3 = (String) objD;
        String str7 = str2;
        i2 = i3;
        str4 = str7;
        if (str3 != null && !AbstractC8011tn2.o(str3)) {
            return AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.j("Search result for '", str4, "':\n", str3), true);
        }
        S12 s12 = os2.b;
        ns2.R = os2;
        ns2.S = str4;
        ns2.W = 2;
        objD = s12.a(str4, i2, ns2);
        if (objD == xu) {
            return xu;
        }
        os3 = os2;
        list = (List) objD;
        if (!list.isEmpty()) {
            return AbstractC0094Ax.r("success", "message", NK.g(AbstractC6079mb1.e("Top web results for '", str4, "'. Jawab SIRF inme likhi baat se do, apne shabdon me; URL mat padho. Nateeja (kaun jeeta), score, tareekh ya koi number tabhi bolo jab result me saaf likha ho. Saaf nahi likha, ya do result alag baat keh rahe hain, to andaze ya yaad se mat bharo: sabse sahi source ko read_url se khol ke pakka karo, ya bolo ki pakka nahi pata. Kis din ki baat hai, ye bhi result se milao:"), "\n", AbstractC6552oM.Q(list, "\n• ", "• ", null, C7091qM2.q0, 28)), true);
        }
        os3.getClass();
        os3.a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://www.google.com/search?q=" + Uri.encode(str4))).addFlags(268435456));
        String str8 = "Iska seedha jawab nahi mila, '" + str4 + "' ka search browser me khol diya 🔍";
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("success", true);
        jSONObject2.put("message", str8);
        return jSONObject2;
    }
}
