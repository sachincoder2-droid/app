package defpackage;

import android.content.Context;
import android.provider.Settings;
import com.getmaya.android.MayaApplication;
import java.io.File;
import java.nio.charset.Charset;
import java.text.DateFormat;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: wA0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8648wA0 {
    public static final C0432Ed1 a;
    public static final C3208br2 b;
    public static volatile String c;
    public static volatile long d;
    public static volatile String e;
    public static volatile String f;
    public static volatile String g;
    public static volatile long h;
    public static final Object i;
    public static final C3208br2 j;
    public static volatile String k;
    public static volatile long l;
    public static volatile AbstractC6905pf3 m;
    public static volatile C3560dA0 n;
    public static volatile long o;
    public static volatile long p;
    public static volatile long q;
    public static volatile Long r;

    static {
        Pattern pattern = C0432Ed1.d;
        a = AbstractC2983b13.b("application/json");
        b = new C3208br2(C0683Go0.i0);
        e = "";
        g = "";
        i = new Object();
        j = new C3208br2(C0683Go0.j0);
        k = "";
        m = new C5433kA0("no ticket");
        p = 60000L;
    }

    public static boolean a() {
        return AbstractC7291r63.d("V+VWCrcycZxjsgD7OczieEv8QwOlJjHdfb4C/w==").length() > 0;
    }

    public static String b(Context context) {
        Object nu1;
        try {
            nu1 = Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        String str = (String) nu1;
        return str == null ? "" : str;
    }

    public static C4273fq1 c() {
        return (C4273fq1) b.getValue();
    }

    public static String d(long j2, Context context, String str, boolean z) {
        long j3 = q;
        String strE = e(j2, context, str, z);
        if (strE != null) {
            return strE;
        }
        Long l2 = r;
        if (l2 != null) {
            long jLongValue = l2.longValue();
            AbstractC6905pf3 abstractC6905pf3 = m;
            C5165jA0 c5165jA0 = abstractC6905pf3 instanceof C5165jA0 ? (C5165jA0) abstractC6905pf3 : null;
            String str2 = c5165jA0 != null ? c5165jA0.a : null;
            if (str2 == null) {
                str2 = "";
            }
            if (str2.equals("unauthenticated") && Math.abs(l2.longValue() - j3) > 90000) {
                q = Math.abs(jLongValue) > 90000 ? jLongValue : 0L;
                File file = AbstractC3806e6.a;
                AbstractC0094Ax.t(jLongValue / ((long) 1000), "RELAY ticket unauthenticated, phone clock off by ", "s -> signed again on the relay's clock");
                String strE2 = e(j2, context, str, z);
                AbstractC6079mb1.k("RELAY ticket re-signed ok=", strE2 != null);
                return strE2;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0048  */
    public static String e(long j2, Context context, String str, boolean z) {
        String str2;
        Object nu1;
        AbstractC6905pf3 c5165jA0;
        Date date;
        r = null;
        String strB = b(context);
        if (strB.length() == 0 || strB.equals("unknown")) {
            m = new C5165jA0("bad_device", "");
            return null;
        }
        int[] iArr = C4816hs0.a;
        if (!C4816hs0.b(str.concat("/v1/ticket"))) {
            m = new C5165jA0("unentitled", "");
            return null;
        }
        long j3 = C1799Rh1.W;
        if (j3 <= 0) {
            str2 = "";
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis() - j3;
            if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 240000) {
                str2 = "";
            } else {
                str2 = C1799Rh1.V;
            }
        }
        if (str2.length() == 0) {
            m = new C5433kA0("no lease yet");
            return null;
        }
        String strM = m(context, strB, str2, z);
        KT1 kt1 = new KT1();
        kt1.f(str.concat("/v1/ticket"));
        String strValueOf = String.valueOf((System.currentTimeMillis() + q) / 1000.0d);
        for (Map.Entry entry : PU0.g(new C5911ly1("X-Ops-Device", strB), new C5911ly1("X-Ops-Ts", strValueOf), new C5911ly1("X-Ops-Sig", f(strValueOf, strM.getBytes(SD.a)))).entrySet()) {
            kt1.c((String) entry.getKey(), (String) entry.getValue());
        }
        C0432Ed1 c0432Ed1D = a;
        Charset charset = SD.a;
        if (c0432Ed1D != null) {
            Charset charsetA = c0432Ed1D.a(null);
            if (charsetA == null) {
                Pattern pattern = C0432Ed1.d;
                c0432Ed1D = AbstractC6494o8.d(c0432Ed1D, "; charset=utf-8");
            } else {
                charset = charsetA;
            }
        }
        byte[] bytes = strM.getBytes(charset);
        int length = bytes.length;
        AbstractC5471kJ2.c(bytes.length, 0, length);
        kt1.d("POST", new NT1(c0432Ed1D, length, bytes, 0));
        try {
            GU1 gu1F = c().b(kt1.a()).f();
            try {
                n = new C3560dA0(gu1F.R, System.nanoTime());
                C6026mO1 c6026mO1 = gu1F.U;
                String strY = c6026mO1 != null ? c6026mO1.y() : null;
                if (strY == null) {
                    strY = "";
                }
                try {
                    nu1 = new JSONObject(strY);
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                if (nu1 instanceof NU1) {
                    nu1 = null;
                }
                JSONObject jSONObject = (JSONObject) nu1;
                if (gu1F.c() && jSONObject != null) {
                    String strOptString = jSONObject.optString("ticket");
                    if (strOptString.length() == 0) {
                        m = new C5433kA0("no ticket in reply");
                        AbstractC8254uh3.a(gu1F, null);
                        return null;
                    }
                    c = strOptString;
                    d = j2 + jSONObject.optLong("expires_in_ms", 0L);
                    e = jSONObject.optString("tier", "free");
                    String strOptString2 = jSONObject.optString("voice_key");
                    if (strOptString2.length() <= 0) {
                        strOptString2 = null;
                    }
                    if (strOptString2 != null) {
                        g = strOptString2;
                        h = j2;
                    }
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("live");
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString3 = jSONObjectOptJSONObject.optString("token");
                        if (strOptString3.length() > 0) {
                            f = strOptString3;
                            jSONObjectOptJSONObject.optLong("expires_at", 0L);
                        }
                    }
                    File file = AbstractC3806e6.a;
                    AbstractC3806e6.c("RELAY ticket ok tier=" + e + " ttl_ms=" + jSONObject.optLong("expires_in_ms", 0L) + " live=" + (f != null ? 1 : 0));
                    AbstractC8254uh3.a(gu1F, null);
                    return strOptString;
                }
                String strOptString4 = jSONObject != null ? jSONObject.optString("error") : null;
                if (strOptString4 == null) {
                    strOptString4 = "";
                }
                if (strOptString4.length() == 0) {
                    c5165jA0 = new C5433kA0("HTTP " + gu1F.R);
                } else {
                    String strOptString5 = jSONObject != null ? jSONObject.optString("reason") : null;
                    if (strOptString5 == null) {
                        strOptString5 = "";
                    }
                    c5165jA0 = new C5165jA0(strOptString4, strOptString5);
                }
                m = c5165jA0;
                if (!gu1F.c()) {
                    g = "";
                    h = 0L;
                }
                if (gu1F.R == 401) {
                    String strD = gu1F.T.d("Date");
                    if (strD == null) {
                        date = null;
                        break;
                    }
                    C9565zc c9565zc = RW.a;
                    if (strD.length() != 0) {
                        ParsePosition parsePosition = new ParsePosition(0);
                        date = ((DateFormat) RW.a.get()).parse(strD, parsePosition);
                        if (parsePosition.getIndex() != strD.length()) {
                            String[] strArr = RW.b;
                            synchronized (strArr) {
                                try {
                                    int length2 = strArr.length;
                                    int i2 = 0;
                                    while (true) {
                                        if (i2 < length2) {
                                            DateFormat[] dateFormatArr = RW.c;
                                            DateFormat simpleDateFormat = dateFormatArr[i2];
                                            if (simpleDateFormat == null) {
                                                simpleDateFormat = new SimpleDateFormat(RW.b[i2], Locale.US);
                                                simpleDateFormat.setTimeZone(AbstractC5471kJ2.e);
                                                dateFormatArr[i2] = simpleDateFormat;
                                            }
                                            parsePosition.setIndex(0);
                                            Date date2 = simpleDateFormat.parse(strD, parsePosition);
                                            if (parsePosition.getIndex() != 0) {
                                                date = date2;
                                                break;
                                            }
                                            i2++;
                                        }
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        }
                    }
                    date = null;
                    break;
                    long time = date != null ? date.getTime() : 0L;
                    long j4 = gu1F.Y;
                    long j5 = gu1F.Z;
                    r = (time <= 0 || j4 <= 0 || j5 < j4) ? null : Long.valueOf(time - (((j5 - j4) / ((long) 2)) + j4));
                }
                File file2 = AbstractC3806e6.a;
                int i3 = gu1F.R;
                if (strOptString4.length() == 0) {
                    strOptString4 = "-";
                }
                AbstractC3806e6.c("RELAY ticket-denied code=" + i3 + " err=" + ((Object) strOptString4));
                AbstractC8254uh3.a(gu1F, null);
                return null;
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    AbstractC8254uh3.a(gu1F, th3);
                    throw th4;
                }
            }
        } catch (Exception e2) {
            String message = e2.getMessage();
            if (message == null) {
                message = e2.getClass().getSimpleName();
            }
            m = new C5433kA0(message);
            return null;
        }
    }

    public static String f(String str, byte[] bArr) {
        Object nu1;
        String strD = AbstractC7291r63.d("D6YXT/cwPYEgsV7+ede3Lgj1R0zwPTrXIbMIr3jSvCxd9BFM9G5tgyfmWa8hg7YoDfcWTqFua9Ep5g2odoOwKw==");
        if (strD.length() == 0) {
            return "";
        }
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            Charset charset = SD.a;
            mac.init(new SecretKeySpec(strD.getBytes(charset), "HmacSHA256"));
            mac.update(str.getBytes(charset));
            mac.update((byte) 46);
            mac.update(bArr);
            nu1 = AbstractC0450Ei.D(mac.doFinal(), "", null, null, C0283Cs0.c0, 30);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return (String) (nu1 instanceof NU1 ? "" : nu1);
    }

    public static AbstractC5506kS1 g(String str, String str2, String str3, boolean z) throws JSONException {
        AbstractC5506kS1 abstractC5506kS1E;
        String strD = AbstractC7291r63.d("V+VWCrcycZxjsgD7OczieEv8QwOlJjHdfb4C/w==");
        if (strD.length() == 0) {
            return new C3633dS1("no_relay");
        }
        Context context = MayaApplication.O;
        Context context2 = MayaApplication.O;
        if (context2 == null) {
            return new C3633dS1("no_context");
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("prompt", AbstractC6310nS1.b(str));
        jSONObject.put("aspect", str2);
        if (AbstractC6310nS1.c.e(str3)) {
            jSONObject.put("request_id", str3);
        }
        if (z) {
            jSONObject.put("premium", true);
        }
        String string = jSONObject.toString();
        long jCurrentTimeMillis = System.currentTimeMillis();
        AbstractC8244uf3 abstractC8244uf3O = o(context2, strD, "/v1/image", string, (C4273fq1) j.getValue());
        if (abstractC8244uf3O instanceof C6237nA0) {
            AbstractC6637of3 abstractC6637of3J = j(((C6237nA0) abstractC8244uf3O).a);
            if (abstractC6637of3J instanceof C4095fA0) {
                abstractC5506kS1E = new C4704hS1(((C4095fA0) abstractC6637of3J).a, 0);
            } else if (abstractC6637of3J.equals(C3827eA0.a)) {
                abstractC5506kS1E = new C3633dS1("no_lease");
            } else {
                if (!(abstractC6637of3J instanceof C4363gA0)) {
                    throw new C6288nN();
                }
                abstractC5506kS1E = new C5238jS1(((C4363gA0) abstractC6637of3J).a, 0);
            }
        } else if (abstractC8244uf3O instanceof C5969mA0) {
            C5969mA0 c5969mA0 = (C5969mA0) abstractC8244uf3O;
            abstractC5506kS1E = c5969mA0.b ? new C2830aS1("reply too big") : new C5238jS1(c5969mA0.a, 0);
        } else {
            if (!(abstractC8244uf3O instanceof C5701lA0)) {
                throw new C6288nN();
            }
            C5701lA0 c5701lA0 = (C5701lA0) abstractC8244uf3O;
            abstractC5506kS1E = AbstractC6310nS1.e(c5701lA0.a, new String(c5701lA0.b, SD.a));
        }
        File file = AbstractC3806e6.a;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        int i2 = 1 ^ (str3.length() == 0 ? 1 : 0);
        String str4 = z ? "premium=1 " : "";
        AbstractC3806e6.c("RELAY image ms=" + jCurrentTimeMillis2 + " rid=" + i2 + " " + str4 + i(abstractC5506kS1E));
        return abstractC5506kS1E;
    }

    public static AbstractC5570kg3 h(String str) {
        Object nu1;
        AbstractC5570kg3 sr1;
        boolean zE = AbstractC6310nS1.b.e(str);
        AbstractC5570kg3 sr2 = PR1.a;
        if (!zE) {
            return sr2;
        }
        String strD = AbstractC7291r63.d("V+VWCrcycZxjsgD7OczieEv8QwOlJjHdfb4C/w==");
        if (strD.length() == 0) {
            return new QR1("no_relay");
        }
        Context context = MayaApplication.O;
        Context context2 = MayaApplication.O;
        if (context2 == null) {
            return new QR1("no_context");
        }
        AbstractC8244uf3 abstractC8244uf3O = o(context2, strD, "/v1/image/file/".concat(str), null, (C4273fq1) j.getValue());
        if (abstractC8244uf3O instanceof C6237nA0) {
            AbstractC6637of3 abstractC6637of3J = j(((C6237nA0) abstractC8244uf3O).a);
            if (abstractC6637of3J instanceof C4095fA0) {
                return new RR1(((C4095fA0) abstractC6637of3J).a, 0);
            }
            if (abstractC6637of3J.equals(C3827eA0.a)) {
                return new QR1("no_lease");
            }
            if (abstractC6637of3J instanceof C4363gA0) {
                return new SR1(((C4363gA0) abstractC6637of3J).a, 0);
            }
            throw new C6288nN();
        }
        if (abstractC8244uf3O instanceof C5969mA0) {
            return new SR1(((C5969mA0) abstractC8244uf3O).a, 0);
        }
        if (!(abstractC8244uf3O instanceof C5701lA0)) {
            throw new C6288nN();
        }
        C5701lA0 c5701lA0 = (C5701lA0) abstractC8244uf3O;
        int i2 = c5701lA0.a;
        byte[] bArr = c5701lA0.b;
        String str2 = c5701lA0.c;
        if (200 <= i2 && i2 < 300) {
            if (bArr.length >= 2048) {
                AbstractC8011tn2.o(AbstractC5868ln2.s0(AbstractC5868ln2.l0(str2, ';', str2)).toString());
                sr1 = new OR1(bArr);
            } else {
                sr1 = new SR1(AbstractC1329Mu.g("short body (", bArr.length, " bytes)"), i2);
            }
            return sr1;
        }
        try {
            nu1 = new JSONObject(new String(bArr, SD.a)).optString("error");
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = "";
        }
        String string = AbstractC5868ln2.s0((String) nu1).toString();
        if (!AbstractC2894ag3.b(string, "not_found") && (i2 != 404 || string.length() != 0)) {
            sr2 = string.length() == 0 ? new SR1(AbstractC6494o8.j("http ", i2), i2) : new RR1(AbstractC5868ln2.p0(40, string), i2);
        }
        return sr2;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0048  */
    public static String i(AbstractC5506kS1 abstractC5506kS1) {
        String string;
        String str;
        if (abstractC5506kS1 instanceof C4168fS1) {
            C4168fS1 c4168fS1 = (C4168fS1) abstractC5506kS1;
            int length = c4168fS1.a.length;
            int i2 = (c4168fS1.d.length() == 0 ? 1 : 0) ^ 1;
            C5774lS1 c5774lS1 = c4168fS1.c;
            if (c5774lS1 != null) {
                str = "day=" + c5774lS1.a + "/" + c5774lS1.b + " week=" + c5774lS1.c + "/" + c5774lS1.d;
                if (str == null) {
                    str = "quota=-";
                }
            } else {
                str = "quota=-";
            }
            StringBuilder sb = new StringBuilder("ok aspect=");
            NK.i(length, c4168fS1.b, " bytes=", " id=", sb);
            sb.append(i2);
            sb.append(" again=");
            sb.append(c4168fS1.f ? 1 : 0);
            sb.append(" ");
            sb.append(str);
            return sb.toString();
        }
        if (abstractC5506kS1 instanceof C4972iS1) {
            return "tier_required tier=" + ((C4972iS1) abstractC5506kS1).a;
        }
        if (abstractC5506kS1 instanceof C3098bS1) {
            C3098bS1 c3098bS1 = (C3098bS1) abstractC5506kS1;
            return "limit_daily " + c3098bS1.b + "/" + c3098bS1.c + " resets_at=" + c3098bS1.a;
        }
        if (abstractC5506kS1 instanceof C3365cS1) {
            C3365cS1 c3365cS1 = (C3365cS1) abstractC5506kS1;
            return "limit_weekly " + c3365cS1.b + "/" + c3365cS1.c + " resets_at=" + c3365cS1.a;
        }
        if (abstractC5506kS1.equals(ZR1.a)) {
            return "busy";
        }
        if (abstractC5506kS1.equals(C3900eS1.a)) {
            return "off";
        }
        if (abstractC5506kS1.equals(YR1.a)) {
            return "budget";
        }
        if (abstractC5506kS1 instanceof C4436gS1) {
            C4436gS1 c4436gS1 = (C4436gS1) abstractC5506kS1;
            int i3 = c4436gS1.b;
            if (i3 > 0) {
                StringBuilder sbH = AbstractC6079mb1.h(" premium_offer=", i3, "/");
                sbH.append(c4436gS1.c);
                string = sbH.toString();
            } else {
                string = "";
            }
            return NK.h(new StringBuilder("refused why="), c4436gS1.a, string);
        }
        if (abstractC5506kS1 instanceof C2830aS1) {
            return "failed " + ((C2830aS1) abstractC5506kS1).a;
        }
        if (abstractC5506kS1 instanceof XR1) {
            return "bad_image " + ((XR1) abstractC5506kS1).a;
        }
        if (abstractC5506kS1 instanceof C5238jS1) {
            return "unreachable ".concat(AbstractC5868ln2.p0(60, ((C5238jS1) abstractC5506kS1).a));
        }
        if (abstractC5506kS1 instanceof C4704hS1) {
            return "rejected " + ((C4704hS1) abstractC5506kS1).a;
        }
        if (!(abstractC5506kS1 instanceof C3633dS1)) {
            throw new C6288nN();
        }
        return "not_configured " + ((C3633dS1) abstractC5506kS1).a;
    }

    public static AbstractC6637of3 j(AbstractC6905pf3 abstractC6905pf3) {
        if (abstractC6905pf3 instanceof C5165jA0) {
            return new C4095fA0(((C5165jA0) abstractC6905pf3).a);
        }
        if (!(abstractC6905pf3 instanceof C5433kA0)) {
            return new C4363gA0("no ticket");
        }
        C5433kA0 c5433kA0 = (C5433kA0) abstractC6905pf3;
        return AbstractC2894ag3.b(c5433kA0.a, "no lease yet") ? C3827eA0.a : new C4363gA0(c5433kA0.a);
    }

    public static Map k(long j2, String str, String str2) {
        String strValueOf = String.valueOf(j2 / 1000.0d);
        return PU0.g(new C5911ly1("X-Ops-Device", str), new C5911ly1("X-Ops-Ts", strValueOf), new C5911ly1("X-Ops-Sig", f(strValueOf, str2.getBytes(SD.a))));
    }

    public static AbstractC8780wf3 l(String str, String str2, C2650Zm0 c2650Zm0) throws JSONException {
        Object nu1;
        Object nu2;
        String strD = AbstractC7291r63.d("V+VWCrcycZxjsgD7OczieEv8QwOlJjHdfb4C/w==");
        if (strD.length() == 0) {
            return C6773pA0.a;
        }
        Context context = MayaApplication.O;
        Context context2 = MayaApplication.O;
        if (context2 == null) {
            return C6773pA0.a;
        }
        int i2 = 0;
        while (i2 < 2) {
            int i3 = i2 + 1;
            String strN = n(context2, strD);
            if (strN == null) {
                AbstractC6905pf3 abstractC6905pf3 = m;
                if (!(abstractC6905pf3 instanceof C5165jA0)) {
                    return abstractC6905pf3 instanceof C5433kA0 ? new C7576sA0(((C5433kA0) abstractC6905pf3).a) : new C7576sA0("no ticket");
                }
                C5165jA0 c5165jA0 = (C5165jA0) abstractC6905pf3;
                return new C7041qA0(c5165jA0.a, c5165jA0.b);
            }
            JSONObject jSONObjectJ = AbstractC6079mb1.j("model", str);
            jSONObjectJ.put("body", new JSONObject(str2));
            String string = jSONObjectJ.toString();
            KT1 kt1 = new KT1();
            kt1.f(strD.concat("/v1/generate/stream"));
            kt1.c.g("Authorization", "Bearer ".concat(strN));
            C0432Ed1 c0432Ed1D = a;
            Charset charset = SD.a;
            if (c0432Ed1D != null) {
                Charset charsetA = c0432Ed1D.a(null);
                if (charsetA == null) {
                    Pattern pattern = C0432Ed1.d;
                    c0432Ed1D = AbstractC6494o8.d(c0432Ed1D, "; charset=utf-8");
                } else {
                    charset = charsetA;
                }
            }
            byte[] bytes = string.getBytes(charset);
            int length = bytes.length;
            AbstractC5471kJ2.c(bytes.length, 0, length);
            kt1.d("POST", new NT1(c0432Ed1D, length, bytes, 0));
            try {
                C4420gO1 c4420gO1B = c().b(kt1.a());
                c2650Zm0.k(c4420gO1B);
                GU1 gu1F = c4420gO1B.f();
                if (gu1F.c()) {
                    return new C7308rA0(gu1F);
                }
                String strD2 = gu1F.T.d("X-Maya-Relay");
                if (strD2 == null) {
                    strD2 = null;
                }
                boolean zB = AbstractC2894ag3.b(strD2, "1");
                C6026mO1 c6026mO1 = gu1F.U;
                String strY = c6026mO1 != null ? c6026mO1.y() : null;
                if (strY == null) {
                    strY = "";
                }
                int i4 = gu1F.R;
                gu1F.close();
                if (!zB) {
                    return new C6505oA0(i4, strY);
                }
                try {
                    nu1 = new JSONObject(strY).optString("error");
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                if (nu1 instanceof NU1) {
                    nu1 = "";
                }
                String str3 = (String) nu1;
                try {
                    nu2 = new JSONObject(strY).optString("reason");
                } catch (Throwable th2) {
                    nu2 = new NU1(th2);
                }
                if (nu2 instanceof NU1) {
                    nu2 = "";
                }
                String str4 = (String) nu2;
                if (!AbstractC2894ag3.b(str3, "ticket_expired")) {
                    if (AbstractC2894ag3.b(str3, "model_denied")) {
                        return new C6505oA0(i4, strY);
                    }
                    if (str3.length() == 0) {
                        str3 = "refused";
                    }
                    return new C7041qA0(str3, str4);
                }
                synchronized (i) {
                    c = null;
                    d = 0L;
                }
                i2 = i3;
            } catch (Exception e2) {
                String message = e2.getMessage();
                if (message == null) {
                    message = e2.getClass().getSimpleName();
                }
                return new C7576sA0(message);
            }
        }
        return new C7576sA0("ticket_expired");
    }

    public static String m(Context context, String str, String str2, boolean z) {
        JSONObject jSONObjectQ = AbstractC0094Ax.q("device_id", str, "app_version", "5.2.73");
        int[] iArr = C4103fC0.a;
        String strD = C4103fC0.d(context);
        if (strD == null) {
            strD = "";
        }
        jSONObjectQ.put("signature_hash", strD);
        jSONObjectQ.put("tamper", C4103fC0.c);
        jSONObjectQ.put("nonce", YM0.a());
        jSONObjectQ.put("lease_proof", str2);
        jSONObjectQ.put("want_live", false);
        if (z) {
            jSONObjectQ.put("want_voice_key", true);
        }
        return jSONObjectQ.toString();
    }

    public static String n(Context context, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str2 = c;
        if (str2 != null && jCurrentTimeMillis < d - 15000) {
            return str2;
        }
        synchronized (i) {
            String str3 = c;
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (str3 != null && jCurrentTimeMillis2 < d - 15000) {
                return str3;
            }
            if (jCurrentTimeMillis2 < o) {
                return null;
            }
            long j2 = C1799Rh1.W;
            String str4 = "";
            if (j2 > 0) {
                long jCurrentTimeMillis3 = System.currentTimeMillis() - j2;
                if (jCurrentTimeMillis3 >= 0 && jCurrentTimeMillis3 <= 240000) {
                    str4 = C1799Rh1.V;
                }
            }
            if (str4.length() == 0) {
                m = new C5433kA0("no lease yet");
                return null;
            }
            String strD = d(jCurrentTimeMillis2, context, str, false);
            if (strD == null) {
                o = jCurrentTimeMillis2 + p;
                p = AbstractC9316yf3.f(p * ((long) 2), 600000L);
            } else {
                o = 0L;
                p = 60000L;
            }
            return strD;
        }
    }

    public static AbstractC8244uf3 o(Context context, String str, String str2, String str3, C4273fq1 c4273fq1) {
        Object nu1;
        int i2 = 0;
        while (i2 < 2) {
            int i3 = i2 + 1;
            String strN = n(context, str);
            if (strN == null) {
                return new C6237nA0(m);
            }
            KT1 kt1 = new KT1();
            kt1.f(str + str2);
            kt1.c.g("Authorization", "Bearer ".concat(strN));
            if (str3 != null) {
                C0432Ed1 c0432Ed1D = a;
                Charset charset = SD.a;
                if (c0432Ed1D != null) {
                    Charset charsetA = c0432Ed1D.a(null);
                    if (charsetA == null) {
                        Pattern pattern = C0432Ed1.d;
                        c0432Ed1D = AbstractC6494o8.d(c0432Ed1D, "; charset=utf-8");
                    } else {
                        charset = charsetA;
                    }
                }
                byte[] bytes = str3.getBytes(charset);
                int length = bytes.length;
                AbstractC5471kJ2.c(bytes.length, 0, length);
                kt1.d("POST", new NT1(c0432Ed1D, length, bytes, 0));
            } else {
                kt1.b();
            }
            try {
                GU1 gu1F = c4273fq1.b(kt1.a()).f();
                try {
                    int i4 = gu1F.R;
                    C6026mO1 c6026mO1 = gu1F.U;
                    byte[] bArrD = c6026mO1 != null ? c6026mO1.d() : new byte[0];
                    String strD = gu1F.T.d("Content-Type");
                    if (strD == null) {
                        strD = null;
                    }
                    if (strD == null) {
                        strD = "";
                    }
                    C5701lA0 c5701lA0 = new C5701lA0(i4, strD, bArrD);
                    AbstractC8254uh3.a(gu1F, null);
                    if ((200 > i4 || i4 >= 300) && bArrD.length < 4096) {
                        List list = AbstractC6310nS1.a;
                        try {
                            nu1 = new JSONObject(new String(bArrD, SD.a)).optString("error");
                        } catch (Throwable th) {
                            nu1 = new NU1(th);
                        }
                        if (nu1 instanceof NU1) {
                            nu1 = "";
                        }
                        if (AbstractC2894ag3.b(AbstractC5868ln2.s0((String) nu1).toString(), "ticket_expired")) {
                            synchronized (i) {
                                c = null;
                                d = 0L;
                            }
                            i2 = i3;
                        }
                    }
                    return c5701lA0;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        AbstractC8254uh3.a(gu1F, th2);
                        throw th3;
                    }
                }
            } catch (Exception e2) {
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("RELAY " + str2 + " unreachable " + e2.getClass().getSimpleName());
                String message = e2.getMessage();
                if (message == null) {
                    message = e2.getClass().getSimpleName();
                }
                return new C5969mA0(message, false);
            } catch (OutOfMemoryError unused) {
                return new C5969mA0("reply too big", true);
            }
        }
        return new C5969mA0("ticket_expired", false);
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00f8  */
    public static AbstractC8380vA0 p(int i2, long j2) {
        int i3;
        AbstractC8380vA0 c7844tA0;
        long j3 = (i2 & 2) != 0 ? 0L : j2;
        if (!a()) {
            return new C7844tA0(0, 6, "MX-7741", null);
        }
        Context context = MayaApplication.O;
        Context context2 = MayaApplication.O;
        if (context2 == null) {
            return new C7844tA0(0, 6, "MX-7741", null);
        }
        String strD = AbstractC7291r63.d("V+VWCrcycZxjsgD7OczieEv8QwOlJjHdfb4C/w==");
        if (strD.length() == 0) {
            return new C7844tA0(0, 6, "MX-7741", null);
        }
        String str = g;
        long j4 = h;
        synchronized (i) {
            g = "";
            h = 0L;
        }
        long jNanoTime = System.nanoTime();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Thread thread = new Thread(new RunnableC3524d3(countDownLatch, context2, strD, 16));
        thread.setDaemon(true);
        thread.setName("relay-voice-key");
        thread.start();
        try {
            countDownLatch.await(50000L, TimeUnit.MILLISECONDS);
        } catch (Throwable unused) {
        }
        String str2 = g;
        if (str2.length() > 0) {
            c7844tA0 = new C8112uA0(str2);
        } else {
            AbstractC6905pf3 abstractC6905pf3 = m;
            boolean z = str.length() > 0;
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean z2 = abstractC6905pf3 instanceof C5165jA0;
            if (j3 > 0 && z && !z2 && j4 > 0) {
                long j5 = jCurrentTimeMillis - j4;
                if (j5 >= 0 && j5 <= j3) {
                    synchronized (i) {
                        g = str;
                        h = j4;
                    }
                    AbstractC3806e6.c("RELAY voice-key reused within grace (no answer this time)");
                    return new C8112uA0(str);
                }
            }
            if (z2) {
                C5165jA0 c5165jA0 = (C5165jA0) abstractC6905pf3;
                c7844tA0 = new C7844tA0(0, 4, AbstractC2894ag3.b(c5165jA0.a, "no_key") ? "MX-7743" : "MX-7742", c5165jA0.a);
            } else {
                C3560dA0 c3560dA0 = n;
                if (c3560dA0 == null) {
                    i3 = 0;
                } else {
                    if (c3560dA0.a - jNanoTime < 0) {
                        c3560dA0 = null;
                    }
                    if (c3560dA0 != null) {
                        i3 = c3560dA0.b;
                    } else {
                        i3 = 0;
                    }
                }
                c7844tA0 = new C7844tA0(i3, 2, "MX-7741", null);
            }
        }
        return c7844tA0;
    }

    public static void q() {
        if (a()) {
            Context context = MayaApplication.O;
            Context context2 = MayaApplication.O;
            if (context2 == null) {
                return;
            }
            long j2 = C1799Rh1.W;
            String str = "";
            if (j2 > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis() - j2;
                if (jCurrentTimeMillis >= 0 && jCurrentTimeMillis <= 240000) {
                    str = C1799Rh1.V;
                }
            }
            if (str.length() == 0) {
                return;
            }
            Thread thread = new Thread(new RunnableC3256c3(context2, 3));
            thread.setDaemon(true);
            thread.setName("relay-warm");
            thread.start();
        }
    }
}
