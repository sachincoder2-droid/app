package defpackage;

import java.nio.charset.Charset;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class KE1 {
    public static final C0432Ed1 i;
    public final int a;
    public final String b;
    public final Integer c;
    public final InterfaceC7593sE1 d;
    public final String e;
    public final InterfaceC0035Ai0 f;
    public volatile String g;
    public volatile boolean h;

    static {
        Pattern pattern = C0432Ed1.d;
        i = AbstractC2983b13.b("application/json");
    }

    public KE1(int i2, String str, Integer num, int i3) {
        i2 = (i3 & 1) != 0 ? 2 : i2;
        num = (i3 & 4) != 0 ? null : num;
        C8933xE1 c8933xE1 = C8933xE1.a;
        String strF = C8933xE1.f();
        C0828Hy1 c0828Hy1 = C0828Hy1.Z;
        this.a = i2;
        this.b = str;
        this.c = num;
        this.d = c8933xE1;
        this.e = strF;
        this.f = c0828Hy1;
    }

    public static String c(Bb3 bb3) {
        long j;
        if (bb3 instanceof DE1) {
            j = ((DE1) bb3).b;
        } else {
            if (!(bb3 instanceof EE1)) {
                return "";
            }
            j = ((EE1) bb3).b;
        }
        return AbstractC6079mb1.d(j, " until ");
    }

    public final String a(String str, String str2) {
        return b(new JSONArray().put(new JSONObject().put("role", "system").put("content", str)).put(new JSONObject().put("role", "user").put("content", str2)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String b(JSONArray jSONArray) throws JSONException {
        String strE;
        String str;
        String str2;
        String str3;
        String str4;
        Throwable th;
        boolean z = false;
        this.h = false;
        if (this.e.length() == 0) {
            this.g = "plan refused: plan_not_configured (no relay in this build)";
            return null;
        }
        String strJ = AbstractC3708dj.j(this.e, "/chat/completions");
        String str5 = this.b;
        String strN = str5 != null ? Ub3.n(str5) : null;
        int i2 = 0;
        boolean z2 = false;
        boolean z3 = false;
        while (i2 < 4) {
            AbstractC9564zb3 abstractC9564zb3E = ((C8933xE1) this.d).e();
            if (!(abstractC9564zb3E instanceof C8129uE1)) {
                if (!(abstractC9564zb3E instanceof C7861tE1)) {
                    throw new C6288nN();
                }
                Bb3 bb3 = ((C7861tE1) abstractC9564zb3E).a;
                if (bb3 instanceof IE1) {
                    strE = AbstractC6079mb1.e("plan token exception: could not reach the relay (", AbstractC5868ln2.p0(40, ((IE1) bb3).c), ")");
                } else if (bb3 instanceof BE1) {
                    int i3 = ((BE1) bb3).b;
                    strE = AbstractC1329Mu.g("plan busy (rate limit), retry after ", i3 < 3 ? 3 : i3, " s");
                } else {
                    strE = AbstractC6079mb1.e("plan refused: ", bb3.i(), c(bb3));
                }
                this.g = strE;
                return null;
            }
            String str6 = ((C8129uE1) abstractC9564zb3E).a;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("model", "deepseek-flash");
            jSONObject.put("stream", z);
            String str7 = strN;
            jSONObject.put("temperature", 0.6d);
            Integer num = this.c;
            if (num != null) {
                jSONObject.put("max_tokens", num.intValue());
            }
            jSONObject.put("messages", jSONArray);
            String string = jSONObject.toString();
            KT1 kt1F = AbstractC6494o8.f(strJ);
            kt1F.c.g("Authorization", AbstractC1329Mu.h("Bearer ", str6));
            kt1F.c.g("Content-Type", "application/json");
            kt1F.c.g("X-Maya-Purpose", AbstractC2951au1.c(this.a));
            if (str7 != null) {
                str = str7;
                kt1F.c.g("X-Maya-Task", str);
            } else {
                str = str7;
            }
            C0432Ed1 c0432Ed1D = i;
            Charset charset = SD.a;
            if (c0432Ed1D != null) {
                Charset charsetA = c0432Ed1D.a(null);
                str2 = str;
                if (charsetA == null) {
                    Pattern pattern = C0432Ed1.d;
                    c0432Ed1D = AbstractC6494o8.d(c0432Ed1D, "; charset=utf-8");
                } else {
                    charset = charsetA;
                }
            } else {
                str2 = str;
            }
            byte[] bytes = string.getBytes(charset);
            int length = bytes.length;
            String str8 = str2;
            String str9 = strJ;
            int i4 = i2;
            AbstractC5471kJ2.c(bytes.length, 0, length);
            kt1F.d("POST", new NT1(c0432Ed1D, length, bytes, 0));
            try {
                try {
                    GU1 gu1F = ((C4273fq1) this.f.a()).b(kt1F.a()).f();
                    try {
                        C6026mO1 c6026mO1 = gu1F.U;
                        String strY = c6026mO1 != null ? c6026mO1.y() : null;
                        String str10 = "";
                        String str11 = strY == null ? "" : strY;
                        if (gu1F.c()) {
                            InterfaceC7593sE1 interfaceC7593sE1 = this.d;
                            String strD = gu1F.T.d("X-Maya-Plan-Daily-Pct");
                            if (strD == null) {
                                strD = null;
                            }
                            Double dK = Ub3.k(strD);
                            String strD2 = gu1F.T.d("X-Maya-Plan-Weekly-Pct");
                            if (strD2 == null) {
                                strD2 = null;
                            }
                            ((C8933xE1) interfaceC7593sE1).d(dK, Ub3.k(strD2));
                            JSONObject jSONObject2 = new JSONObject(str11).getJSONArray("choices").getJSONObject(0);
                            this.h = AbstractC2894ag3.b(jSONObject2.optString("finish_reason"), "length");
                            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("message");
                            String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("content") : null;
                            if (strOptString != null) {
                                str10 = strOptString;
                            }
                            String string2 = AbstractC5868ln2.s0(str10).toString();
                            if (string2.length() != 0) {
                                this.g = null;
                                AbstractC8254uh3.a(gu1F, null);
                                return string2;
                            }
                            try {
                                this.g = "empty content";
                                AbstractC8254uh3.a(gu1F, null);
                                return null;
                            } catch (Throwable th2) {
                                th = th2;
                                Throwable th3 = th;
                                try {
                                    throw th3;
                                } catch (Throwable th4) {
                                    AbstractC8254uh3.a(gu1F, th3);
                                    throw th4;
                                }
                            }
                        }
                        int i5 = gu1F.R;
                        String strD3 = gu1F.T.d("X-Maya-Relay");
                        if (strD3 == null) {
                            strD3 = null;
                        }
                        Sb3 sb3C = Ub3.c(str11, i5, AbstractC2894ag3.b(strD3, "1"));
                        if (sb3C == null) {
                            this.g = "HTTP " + gu1F.R + ": " + AbstractC5868ln2.p0(120, str11);
                            AbstractC8254uh3.a(gu1F, null);
                            return null;
                        }
                        if (sb3C.equals(WE1.c)) {
                            if (z2) {
                                this.g = "plan refused: a freshly minted bearer was refused too";
                                AbstractC8254uh3.a(gu1F, null);
                                return null;
                            }
                            ((C8933xE1) this.d).g(str6);
                            th = null;
                            z2 = true;
                        } else if (sb3C instanceof YE1) {
                            if (z3) {
                                int i6 = ((YE1) sb3C).c;
                                this.g = "plan busy (rate limit), retry after " + (i6 < 3 ? 3 : i6) + " s";
                                AbstractC8254uh3.a(gu1F, null);
                                return null;
                            }
                            Thread.sleep(((long) AbstractC9316yf3.i(((YE1) sb3C).c, 1, 8)) * 1000);
                            th = null;
                            z3 = true;
                        } else {
                            if (sb3C instanceof XE1) {
                                Bb3 bb4 = ((XE1) sb3C).d;
                                if (bb4 != null) {
                                    ((C8933xE1) this.d).m(bb4);
                                }
                                if (JE1.a[((XE1) sb3C).c.ordinal()] == 1) {
                                    str4 = "plan " + ((XE1) sb3C).e + ": HTTP " + gu1F.R;
                                } else {
                                    str4 = "plan refused: " + ((XE1) sb3C).e + c(((XE1) sb3C).d);
                                }
                                this.g = str4;
                                AbstractC8254uh3.a(gu1F, null);
                                return null;
                            }
                            th = null;
                        }
                        try {
                            AbstractC8254uh3.a(gu1F, th);
                            i2 = i4 + 1;
                            z = false;
                            strJ = str9;
                            strN = str8;
                        } catch (InterruptedException unused) {
                            str3 = th;
                            Thread.currentThread().interrupt();
                            this.g = "exception: interrupted";
                            return str3;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } catch (InterruptedException unused2) {
                    str3 = 0;
                }
            } catch (Exception e) {
                String message = e.getMessage();
                if (message == null) {
                    message = e.getClass().getSimpleName();
                }
                this.g = "exception: ".concat(message);
                return null;
            }
        }
        if (this.g != null) {
            return null;
        }
        this.g = "plan refused: gave up after 4 tries";
        return null;
    }
}
