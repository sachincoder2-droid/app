package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.URI;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class MS2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String S;
    public final /* synthetic */ OS2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MS2(String str, OS2 os2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = str;
        this.T = os2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((MS2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new MS2(this.S, this.T, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01f9 A[Catch: all -> 0x02af, TRY_ENTER, TryCatch #8 {all -> 0x02af, blocks: (B:88:0x01bc, B:90:0x01c0, B:92:0x01cd, B:94:0x01d8, B:98:0x01e1, B:106:0x01fb, B:118:0x0228, B:134:0x0272, B:139:0x027d, B:105:0x01f9), top: B:185:0x01bc }] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        Object nu1;
        Object c3502cy1;
        C2591Yx1 c2591Yx1;
        C2591Yx1 c2591Yx2;
        JSONObject jSONObjectR;
        Throwable th;
        Charset charsetA;
        OS2 os2 = this.T;
        String str = this.S;
        Gg3.i(obj);
        Set set = AbstractC4037ey1.a;
        try {
            nu1 = new URI(AbstractC5868ln2.s0(str).toString());
        } catch (Throwable th2) {
            nu1 = new NU1(th2);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        URI uri = (URI) nu1;
        if (uri == null) {
            c3502cy1 = new C3502cy1("Ye URL samajh nahi aaya.");
        } else {
            String scheme = uri.getScheme();
            String lowerCase = scheme != null ? scheme.toLowerCase(Locale.ROOT) : null;
            if (AbstractC2894ag3.b(lowerCase, "http") || AbstractC2894ag3.b(lowerCase, "https")) {
                String host = uri.getHost();
                if (host == null) {
                    String authority = uri.getAuthority();
                    if (authority != null) {
                        String strJ0 = AbstractC5868ln2.j0(authority, '@', authority);
                        host = AbstractC5868ln2.l0(strJ0, ':', strJ0);
                    } else {
                        host = null;
                    }
                }
                c3502cy1 = (host == null || AbstractC8011tn2.o(host)) ? new C3502cy1("URL me host nahi hai.") : AbstractC4037ey1.a(host);
            } else {
                c3502cy1 = new C3502cy1("Poora URL chahiye (https:// ke saath).");
            }
        }
        int i = 0;
        if (c3502cy1 instanceof C3502cy1) {
            JSONObject jSONObjectJ = AbstractC7896tN0.j("success", false);
            jSONObjectJ.put("message", ((C3502cy1) c3502cy1).a);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectJ.put("_reason", "needs_input");
            }
            return jSONObjectJ;
        }
        if (c3502cy1 instanceof C3234by1) {
            JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder("Ye address is phone ya ghar ke network ka hai ("), ((C3234by1) c3502cy1).a, ") — Maya andar ke addresses nahi kholti. Public website ka link do."), false);
            if (!AbstractC8011tn2.o("local_host")) {
                jSONObjectR2.put("_reason", "local_host");
            }
            return jSONObjectR2;
        }
        c3502cy1.equals(C3769dy1.a);
        try {
            try {
                KT1 kt1 = new KT1();
                kt1.f(str);
                kt1.c.g("User-Agent", "Mozilla/5.0 (Linux; Android 13) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36");
                kt1.c.g("Accept-Language", "en-IN,en;q=0.9,hi;q=0.8");
                kt1.c.g("Accept", "text/html,application/xhtml+xml,text/plain;q=0.9,*/*;q=0.5");
                GU1 gu1F = os2.d.b(kt1.a()).f();
                try {
                    try {
                        if (!gu1F.c()) {
                            String str2 = "Page nahi khula (HTTP " + gu1F.R + ").";
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("success", false);
                            jSONObject.put("message", str2);
                            if (!AbstractC8011tn2.o("http_error")) {
                                jSONObject.put("_reason", "http_error");
                            }
                            AbstractC8254uh3.a(gu1F, null);
                            return jSONObject;
                        }
                        C6026mO1 c6026mO1 = gu1F.U;
                        if (c6026mO1 == null) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("success", false);
                            jSONObject2.put("message", "Page khaali aaya.");
                            if (!AbstractC8011tn2.o("http_error")) {
                                jSONObject2.put("_reason", "http_error");
                            }
                            AbstractC8254uh3.a(gu1F, null);
                            return jSONObject2;
                        }
                        Set set2 = AbstractC4037ey1.a;
                        String strD = gu1F.T.d("Content-Type");
                        if (strD == null) {
                            strD = null;
                        }
                        AbstractC7148qa3 abstractC7148qa3E = AbstractC4037ey1.e(c6026mO1.g(), strD);
                        if (abstractC7148qa3E instanceof C2967ay1) {
                            String str3 = ((C2967ay1) abstractC7148qa3E).a;
                            String str4 = ((C2967ay1) abstractC7148qa3E).b;
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("success", false);
                            jSONObject3.put("message", str3);
                            if (str4 != null && !AbstractC8011tn2.o(str4)) {
                                jSONObject3.put("_reason", str4);
                            }
                            AbstractC8254uh3.a(gu1F, null);
                            return jSONObject3;
                        }
                        abstractC7148qa3E.equals(C2695Zx1.a);
                        InputStream inputStreamC = c6026mO1.c();
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.min(3145728, 65536));
                        int i2 = 16384;
                        try {
                            byte[] bArr = new byte[16384];
                            while (i < 3145728) {
                                int i3 = inputStreamC.read(bArr, 0, Math.min(i2, 3145728 - i));
                                if (i3 <= 0) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArr, 0, i3);
                                i += i3;
                                i2 = 16384;
                            }
                            boolean z = i >= 3145728 && inputStreamC.read() >= 0;
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            C0432Ed1 c0432Ed1M = c6026mO1.m();
                            if (c0432Ed1M != null) {
                                try {
                                    charsetA = c0432Ed1M.a(SD.a);
                                    if (charsetA == null) {
                                        charsetA = SD.a;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    c2591Yx1 = null;
                                    throw th;
                                }
                            } else {
                                charsetA = SD.a;
                            }
                            String str5 = new String(byteArray, charsetA);
                            try {
                                if (AbstractC8011tn2.o(str5)) {
                                    JSONObject jSONObject4 = new JSONObject();
                                    jSONObject4.put("success", false);
                                    jSONObject4.put("message", "Page khaali aaya.");
                                    if (!AbstractC8011tn2.o("no_text")) {
                                        jSONObject4.put("_reason", "no_text");
                                    }
                                    AbstractC8254uh3.a(gu1F, null);
                                    return jSONObject4;
                                }
                                String strA = SW.a(OS2.h.g(OS2.g.g(OS2.f.g(str5, " "), " "), " "));
                                if (AbstractC8011tn2.o(strA)) {
                                    JSONObject jSONObject5 = new JSONObject();
                                    jSONObject5.put("success", false);
                                    jSONObject5.put("message", "Is page se text nahi nikla (shayad JS-only hai).");
                                    if (!AbstractC8011tn2.o("no_text")) {
                                        jSONObject5.put("_reason", "no_text");
                                    }
                                    AbstractC8254uh3.a(gu1F, null);
                                    return jSONObject5;
                                }
                                boolean z2 = z || strA.length() > 6000;
                                String str6 = "Page text from " + str + " (summarise; don't read it out verbatim):\n" + AbstractC5868ln2.p0(6000, strA) + (z2 ? "\n...(page lamba tha, sirf shuruaat padhi)" : "");
                                jSONObjectR = new JSONObject();
                                jSONObjectR.put("success", true);
                                jSONObjectR.put("message", str6);
                                AbstractC8254uh3.a(gu1F, null);
                                return jSONObjectR;
                            } catch (Exception e) {
                                e = e;
                                c2591Yx1 = null;
                                Set set3 = AbstractC4037ey1.a;
                                Throwable cause = e;
                                int i4 = 0;
                                while (true) {
                                    if (cause == null || i4 >= 6) {
                                        c2591Yx2 = c2591Yx1;
                                        break;
                                    }
                                    if (cause instanceof C2591Yx1) {
                                        c2591Yx2 = (C2591Yx1) cause;
                                        break;
                                    }
                                    cause = cause.getCause();
                                    i4++;
                                }
                                if (c2591Yx2 != null) {
                                    JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder("Ye link ghumkar is phone ya ghar ke network ke andar jaa raha tha ("), c2591Yx2.O, ") — Maya wahan request nahi bhejti."), false);
                                    if (!AbstractC8011tn2.o("local_host")) {
                                        jSONObjectR3.put("_reason", "local_host");
                                    }
                                    return jSONObjectR3;
                                }
                                jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Page padh nahi paayi (", e.getMessage(), ")."), false);
                                if (!AbstractC8011tn2.o("unreachable")) {
                                    jSONObjectR.put("_reason", "unreachable");
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            c2591Yx1 = null;
                            th = th;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        c2591Yx1 = null;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    c2591Yx1 = null;
                }
                th = th;
                try {
                    throw th;
                } catch (Throwable th7) {
                    AbstractC8254uh3.a(gu1F, th);
                    throw th7;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Exception e3) {
            e = e3;
            c2591Yx1 = null;
        }
    }
}
