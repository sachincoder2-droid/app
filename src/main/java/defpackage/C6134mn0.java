package defpackage;

import java.nio.charset.Charset;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: mn0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6134mn0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;
    public final /* synthetic */ C6670on0 U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6134mn0(String str, String str2, C6670on0 c6670on0, String str3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = str;
        this.T = str2;
        this.U = c6670on0;
        this.V = str3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6134mn0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6134mn0(this.S, this.T, this.U, this.V, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:90:0x0139  */
    /* JADX WARN: Code duplicated, block: B:91:0x0140  */
    /* JADX WARN: Code duplicated, block: B:95:0x0154  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [long] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.String] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        ?? r10;
        String message;
        ?? P0;
        JSONObject jSONObjectR;
        Throwable th;
        String strY;
        int i;
        String str = this.T;
        String str2 = this.S;
        Gg3.i(obj);
        try {
            KT1 kt1 = new KT1();
            kt1.f(str2);
            Pattern pattern = C0432Ed1.d;
            C0432Ed1 c0432Ed1B = AbstractC2983b13.b("application/json; charset=utf-8");
            Charset charset = SD.a;
            Charset charsetA = c0432Ed1B.a(null);
            if (charsetA == null) {
                c0432Ed1B = AbstractC2983b13.d(c0432Ed1B + "; charset=utf-8");
            } else {
                charset = charsetA;
            }
            byte[] bytes = str.getBytes(charset);
            int length = bytes.length;
            C0432Ed1 c0432Ed1 = c0432Ed1B;
            r10 = length;
            try {
                try {
                    AbstractC5471kJ2.c(bytes.length, 0, r10);
                    kt1.d("POST", new NT1(c0432Ed1, length, bytes, 0));
                    GU1 gu1F = ((C4273fq1) this.U.f.getValue()).b(kt1.a()).f();
                    String str3 = this.V;
                    try {
                        C6026mO1 c6026mO1 = gu1F.U;
                        if (c6026mO1 != null) {
                            try {
                                strY = c6026mO1.y();
                            } catch (Throwable th2) {
                                th = th2;
                                r10 = 0;
                                try {
                                    throw th;
                                } catch (Throwable th3) {
                                    AbstractC8254uh3.a(gu1F, th);
                                    throw th3;
                                }
                            }
                        } else {
                            strY = null;
                        }
                        if (strY == null) {
                            strY = "";
                        }
                        String strP0 = AbstractC5868ln2.p0(200, strY);
                        int i2 = gu1F.R;
                        if (200 <= i2 && i2 < 300) {
                            i = 1;
                        } else if (i2 != 307) {
                            switch (i2) {
                                case 301:
                                case 302:
                                case 303:
                                    i = 2;
                                    break;
                                default:
                                    if (i2 == 308) {
                                        i = 2;
                                    } else if (i2 != 429) {
                                        i = (400 <= i2 && i2 < 500) ? 3 : 5;
                                    } else {
                                        i = 4;
                                    }
                                    break;
                            }
                        } else {
                            i = 2;
                        }
                        try {
                            int iC = AbstractC0094Ax.C(i);
                            if (iC != 0 && iC != 1) {
                                if (iC == 2 || iC == 3) {
                                    K42.o(K42.a, str2, str, false, 12);
                                } else if (iC != 4) {
                                    throw new C6288nN();
                                }
                            }
                            if (str3 == null) {
                                str3 = "";
                            }
                            String strC = AbstractC7713sg3.c(i, i2, str3, strP0);
                            if (i == 1 || i == 2) {
                                jSONObjectR = new JSONObject();
                                jSONObjectR.put("success", true);
                                jSONObjectR.put("message", strC);
                            } else {
                                jSONObjectR = new JSONObject();
                                jSONObjectR.put("success", false);
                                jSONObjectR.put("message", strC);
                                if (!AbstractC8011tn2.o("unreachable")) {
                                    jSONObjectR.put("_reason", "unreachable");
                                }
                            }
                            AbstractC8254uh3.a(gu1F, null);
                        } catch (Throwable th4) {
                            th = th4;
                            r10 = 0;
                            th = th;
                            throw th;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } catch (Exception e) {
                    e = e;
                    r10 = 0;
                    K42.o(K42.a, str2, str, false, 12);
                    message = e.getMessage();
                    if (message != null) {
                        P0 = AbstractC5868ln2.p0(80, message);
                    } else {
                        P0 = r10;
                    }
                    jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Webhook tak pahunch nahi paayi (", P0, ") - pata nahi data gaya ya nahi, wahan check kar lo."), false);
                    if (!AbstractC8011tn2.o("unreachable")) {
                        jSONObjectR.put("_reason", "unreachable");
                    }
                }
            } catch (Exception e2) {
                e = e2;
                K42.o(K42.a, str2, str, false, 12);
                message = e.getMessage();
                if (message != null) {
                    P0 = AbstractC5868ln2.p0(80, message);
                } else {
                    P0 = r10;
                }
                jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Webhook tak pahunch nahi paayi (", P0, ") - pata nahi data gaya ya nahi, wahan check kar lo."), false);
                if (!AbstractC8011tn2.o("unreachable")) {
                    jSONObjectR.put("_reason", "unreachable");
                }
                return jSONObjectR;
            }
        } catch (Exception e3) {
            e = e3;
            r10 = 0;
        }
        return jSONObjectR;
    }
}
