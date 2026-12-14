package defpackage;

import android.net.Uri;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: ys, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9368ys implements B12 {
    public final String a;
    public volatile String b;
    public final C4273fq1 c;
    public final /* synthetic */ int d;
    public final String e;

    public C9368ys(String str, char c) {
        this.a = str;
        C4005eq1 c4005eq1 = new C4005eq1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c4005eq1.b(10L, timeUnit);
        this.c = AbstractC0094Ax.c(c4005eq1, 25L, timeUnit, c4005eq1);
    }

    @Override // defpackage.B12
    public final String a() {
        return this.b;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:62:0x0186  */
    /* JADX WARN: Code duplicated, block: B:9:0x0026  */
    @Override // defpackage.B12
    public final Object b(int i, InterfaceC4174fU interfaceC4174fU, String str) throws JSONException {
        C9100xs c9100xs;
        Object obj;
        int i2;
        C9368ys c9368ys;
        C4340g52 c4340g52;
        int i3;
        C9368ys c9368ys2;
        C3228bw2 c3228bw2;
        int i4;
        C9368ys c9368ys3;
        switch (this.d) {
            case 0:
                if (interfaceC4174fU instanceof C9100xs) {
                    c9100xs = (C9100xs) interfaceC4174fU;
                    int i5 = c9100xs.V;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        c9100xs.V = i5 - Integer.MIN_VALUE;
                    } else {
                        c9100xs = new C9100xs(this, interfaceC4174fU);
                    }
                } else {
                    c9100xs = new C9100xs(this, interfaceC4174fU);
                }
                Object objH = c9100xs.T;
                XU xu = XU.O;
                int i6 = c9100xs.V;
                if (i6 == 0) {
                    Gg3.i(objH);
                    if (!c()) {
                        this.b = "no key";
                        return null;
                    }
                    this.b = null;
                    KT1 kt1 = new KT1();
                    kt1.f("https://api.search.brave.com/res/v1/web/search?q=" + Uri.encode(str) + "&count=" + i);
                    kt1.c.g("Accept", "application/json");
                    kt1.c.g("X-Subscription-Token", this.a);
                    LT1 lt1A = kt1.a();
                    c9100xs.R = this;
                    c9100xs.S = i;
                    c9100xs.V = 1;
                    obj = null;
                    objH = AbstractC5030if3.h(AbstractC5651l00.b, new BG0(this, lt1A, null), c9100xs);
                    if (objH == xu) {
                        return xu;
                    }
                    i2 = i;
                    c9368ys = this;
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i7 = c9100xs.S;
                    c9368ys = c9100xs.R;
                    Gg3.i(objH);
                    i2 = i7;
                    obj = null;
                }
                String str2 = (String) objH;
                if (str2 != null) {
                    try {
                        JSONObject jSONObjectOptJSONObject = new JSONObject(str2).optJSONObject("web");
                        if (jSONObjectOptJSONObject != null) {
                            return c9368ys.d(jSONObjectOptJSONObject.toString(), i2, "results", "url", "description");
                        }
                        c9368ys.b = "no web block";
                    } catch (Exception e) {
                        c9368ys.b = AbstractC1329Mu.h("parse: ", e.getMessage());
                    }
                }
                return obj;
            case 1:
                if (interfaceC4174fU instanceof C4340g52) {
                    c4340g52 = (C4340g52) interfaceC4174fU;
                    int i8 = c4340g52.V;
                    if ((i8 & Integer.MIN_VALUE) != 0) {
                        c4340g52.V = i8 - Integer.MIN_VALUE;
                    } else {
                        c4340g52 = new C4340g52(this, interfaceC4174fU);
                    }
                } else {
                    c4340g52 = new C4340g52(this, interfaceC4174fU);
                }
                Object objH2 = c4340g52.T;
                XU xu2 = XU.O;
                int i9 = c4340g52.V;
                if (i9 == 0) {
                    Gg3.i(objH2);
                    if (c()) {
                        this.b = null;
                        KT1 kt2 = new KT1();
                        String strEncode = Uri.encode(str);
                        String str3 = this.a;
                        StringBuilder sbL = AbstractC1329Mu.l("https://serpapi.com/search.json?engine=google&q=", i, strEncode, "&num=", "&api_key=");
                        sbL.append(str3);
                        kt2.f(sbL.toString());
                        LT1 lt1A2 = kt2.a();
                        c4340g52.R = this;
                        c4340g52.S = i;
                        c4340g52.V = 1;
                        objH2 = AbstractC5030if3.h(AbstractC5651l00.b, new BG0(this, lt1A2, null), c4340g52);
                        if (objH2 == xu2) {
                            return xu2;
                        }
                        i3 = i;
                        c9368ys2 = this;
                    } else {
                        this.b = "no key";
                    }
                    return null;
                }
                if (i9 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i10 = c4340g52.S;
                C9368ys c9368ys4 = c4340g52.R;
                Gg3.i(objH2);
                i3 = i10;
                c9368ys2 = c9368ys4;
                String str4 = (String) objH2;
                if (str4 != null) {
                    return c9368ys2.d(str4, i3, "organic_results", "link", "snippet");
                }
                return null;
            default:
                if (interfaceC4174fU instanceof C3228bw2) {
                    c3228bw2 = (C3228bw2) interfaceC4174fU;
                    int i11 = c3228bw2.V;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c3228bw2.V = i11 - Integer.MIN_VALUE;
                    } else {
                        c3228bw2 = new C3228bw2(this, interfaceC4174fU);
                    }
                } else {
                    c3228bw2 = new C3228bw2(this, interfaceC4174fU);
                }
                Object objH3 = c3228bw2.T;
                XU xu3 = XU.O;
                int i12 = c3228bw2.V;
                if (i12 == 0) {
                    Gg3.i(objH3);
                    if (!c()) {
                        this.b = "no key";
                        return null;
                    }
                    this.b = null;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("api_key", this.a);
                    jSONObject.put("query", str);
                    jSONObject.put("max_results", i);
                    jSONObject.put("search_depth", "basic");
                    String string = jSONObject.toString();
                    KT1 kt1F = AbstractC6494o8.f("https://api.tavily.com/search");
                    kt1F.c.g("Content-Type", "application/json");
                    Pattern pattern = C0432Ed1.d;
                    C0432Ed1 c0432Ed1B = AbstractC2983b13.b("application/json");
                    Charset charset = SD.a;
                    Charset charsetA = c0432Ed1B.a(null);
                    if (charsetA == null) {
                        c0432Ed1B = AbstractC6494o8.d(c0432Ed1B, "; charset=utf-8");
                    } else {
                        charset = charsetA;
                    }
                    byte[] bytes = string.getBytes(charset);
                    int length = bytes.length;
                    AbstractC5471kJ2.c(bytes.length, 0, length);
                    kt1F.d("POST", new NT1(c0432Ed1B, length, bytes, 0));
                    LT1 lt1A3 = kt1F.a();
                    c3228bw2.R = this;
                    c3228bw2.S = i;
                    c3228bw2.V = 1;
                    objH3 = AbstractC5030if3.h(AbstractC5651l00.b, new BG0(this, lt1A3, null), c3228bw2);
                    if (objH3 == xu3) {
                        return xu3;
                    }
                    i4 = i;
                    c9368ys3 = this;
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i13 = c3228bw2.S;
                    C9368ys c9368ys5 = c3228bw2.R;
                    Gg3.i(objH3);
                    i4 = i13;
                    c9368ys3 = c9368ys5;
                }
                String str5 = (String) objH3;
                if (str5 == null) {
                    return null;
                }
                return c9368ys3.d(str5, i4, "results", "url", "content");
        }
    }

    @Override // defpackage.B12
    public final boolean c() {
        return !AbstractC8011tn2.o(this.a);
    }

    public final ArrayList d(String str, int i, String str2, String str3, String str4) {
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray(str2);
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                ArrayList arrayList = new ArrayList(Math.min(i, jSONArrayOptJSONArray.length()));
                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length() && arrayList.size() < i; i2++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
                    if (jSONObjectOptJSONObject != null) {
                        String string = AbstractC5868ln2.s0(jSONObjectOptJSONObject.optString(str3)).toString();
                        if (!AbstractC8011tn2.o(string)) {
                            arrayList.add(new P12(AbstractC5868ln2.s0(jSONObjectOptJSONObject.optString("title")).toString(), string, AbstractC5868ln2.s0(jSONObjectOptJSONObject.optString(str4)).toString()));
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    return arrayList;
                }
                this.b = "no usable results";
                return null;
            }
            this.b = "no results";
            return null;
        } catch (Exception e) {
            this.b = AbstractC1329Mu.h("parse: ", e.getMessage());
            return null;
        }
    }

    @Override // defpackage.B12
    public final String getName() {
        switch (this.d) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.e;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C9368ys(String str, int i) {
        this(str, (char) 0);
        this.d = i;
        switch (i) {
            case 1:
                this(str, (char) 0);
                this.e = "serpapi";
                break;
            case 2:
                this(str, (char) 0);
                this.e = "tavily";
                break;
            default:
                this.e = "brave";
                break;
        }
    }
}
