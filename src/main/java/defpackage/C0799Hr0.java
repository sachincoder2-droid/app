package defpackage;

import java.nio.charset.Charset;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: renamed from: Hr0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0799Hr0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;
    public final /* synthetic */ C1526Or0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0799Hr0(String str, String str2, C1526Or0 c1526Or0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = str;
        this.T = str2;
        this.U = c1526Or0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0799Hr0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0799Hr0(this.S, this.T, this.U, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0153  */
    /* JADX WARN: Code duplicated, block: B:67:0x0169 A[Catch: all -> 0x0085, TRY_LEAVE, TryCatch #0 {all -> 0x0085, blocks: (B:10:0x0075, B:12:0x0080, B:17:0x0089, B:20:0x008f, B:23:0x0098, B:25:0x00a2, B:27:0x00aa, B:29:0x00c8, B:32:0x00d2, B:33:0x00f3, B:35:0x00fd, B:36:0x0101, B:38:0x0105, B:41:0x010e, B:42:0x0112, B:45:0x011b, B:48:0x0125, B:49:0x0128, B:52:0x0132, B:53:0x0135, B:56:0x013e, B:57:0x014a, B:61:0x0155, B:64:0x015e, B:65:0x0161, B:67:0x0169, B:22:0x0093), top: B:81:0x0075, outer: #2, inners: #3 }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        JSONObject jSONObject;
        Gg3.i(obj);
        try {
            KT1 kt1 = new KT1();
            kt1.f("https://sync.hunterislive.online/home/join");
            LQ1 lq1 = AbstractC2950au0.a;
            String string = new JSONObject().put("id", this.S).put("password", this.T).toString();
            C0432Ed1 c0432Ed1D = C1526Or0.w;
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
            AbstractC5471kJ2.c(bytes.length, 0, length);
            kt1.d("POST", new NT1(c0432Ed1D, length, bytes, 0));
            GU1 gu1F = this.U.d.b(kt1.a()).f();
            try {
                Integer num = new Integer(gu1F.R);
                C6026mO1 c6026mO1 = gu1F.U;
                String strY = c6026mO1 != null ? c6026mO1.y() : null;
                try {
                    if (strY == null) {
                        strY = "";
                    }
                    jSONObject = new JSONObject(strY);
                } catch (Exception unused) {
                    jSONObject = new JSONObject();
                }
                int iIntValue = num.intValue();
                Object c1119Kt0 = C1222Lt0.a;
                if (iIntValue == 200 && jSONObject.optBoolean("ok", false)) {
                    String strOptString = jSONObject.optString("id");
                    String lowerCase = AbstractC5868ln2.s0(jSONObject.optString("key")).toString().toLowerCase(Locale.ROOT);
                    if (!AbstractC8011tn2.o(strOptString) && AbstractC2950au0.a.e(lowerCase)) {
                        c1119Kt0 = new C1430Nt0(strOptString, AbstractC9316yf3.i(jSONObject.optInt("channels", 8), 1, 8), lowerCase, jSONObject.optString("name"), jSONObject.optString("fw"));
                    }
                } else {
                    String strOptString2 = jSONObject.optString("error");
                    C0911It0 c0911It0 = C0911It0.a;
                    if (strOptString2 != null) {
                        switch (strOptString2.hashCode()) {
                            case -1548612125:
                                if (strOptString2.equals("offline")) {
                                    c1119Kt0 = C1326Mt0.a;
                                } else if (num.intValue() == 422 || num.intValue() == 400) {
                                    c1119Kt0 = c0911It0;
                                }
                                break;
                            case -1396655211:
                                if (strOptString2.equals("bad_id")) {
                                    c1119Kt0 = c0911It0;
                                } else if (num.intValue() == 422) {
                                    c1119Kt0 = c0911It0;
                                } else {
                                    c1119Kt0 = c0911It0;
                                }
                                break;
                            case -1097452790:
                                if (strOptString2.equals("locked")) {
                                    c1119Kt0 = new C1119Kt0(jSONObject.optInt("retry_after", 0));
                                } else if (num.intValue() == 422) {
                                    c1119Kt0 = c0911It0;
                                } else {
                                    c1119Kt0 = c0911It0;
                                }
                                break;
                            case -284840886:
                                if (strOptString2.equals("unknown")) {
                                    c1119Kt0 = C1638Pt0.a;
                                } else if (num.intValue() == 422) {
                                    c1119Kt0 = c0911It0;
                                } else {
                                    c1119Kt0 = c0911It0;
                                }
                                break;
                            case 113405357:
                                if (strOptString2.equals("wrong")) {
                                    c1119Kt0 = C1742Qt0.a;
                                } else if (num.intValue() == 422) {
                                    c1119Kt0 = c0911It0;
                                } else {
                                    c1119Kt0 = c0911It0;
                                }
                                break;
                            case 992440044:
                                if (!strOptString2.equals("no_reply")) {
                                    if (num.intValue() == 422) {
                                        c1119Kt0 = c0911It0;
                                    } else {
                                        c1119Kt0 = c0911It0;
                                    }
                                }
                                break;
                            case 1544803905:
                                if (strOptString2.equals("default")) {
                                    c1119Kt0 = C1015Jt0.a;
                                } else if (num.intValue() == 422) {
                                    c1119Kt0 = c0911It0;
                                } else {
                                    c1119Kt0 = c0911It0;
                                }
                                break;
                            default:
                                if (num.intValue() == 422) {
                                    c1119Kt0 = c0911It0;
                                } else {
                                    c1119Kt0 = c0911It0;
                                }
                                break;
                        }
                    } else if (num.intValue() == 422) {
                        c1119Kt0 = c0911It0;
                    } else {
                        c1119Kt0 = c0911It0;
                    }
                }
                AbstractC8254uh3.a(gu1F, null);
                return c1119Kt0;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(gu1F, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            e.getMessage();
            LQ1 lq2 = AbstractC2950au0.a;
            return C1534Ot0.a;
        }
    }
}
