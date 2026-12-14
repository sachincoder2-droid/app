package defpackage;

import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class EG2 implements InterfaceC6031mP2 {
    public static final C0432Ed1 i;
    public static final C3208br2 j;
    public final InterfaceC7593sE1 a;
    public final String b;
    public final FG2 c;
    public final String d;
    public final InterfaceC0035Ai0 e;
    public final C4273fq1 f;
    public final InterfaceC0139Bi0 g;
    public final String h;

    static {
        Pattern pattern = C0432Ed1.d;
        i = AbstractC2983b13.b("application/json; charset=utf-8");
        j = new C3208br2(C8823wp2.o0);
    }

    public EG2(String str, FG2 fg2, String str2, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0139Bi0 interfaceC0139Bi0) {
        C8933xE1 c8933xE1 = C8933xE1.a;
        C4273fq1 c4273fq1 = (C4273fq1) j.getValue();
        this.a = c8933xE1;
        this.b = str;
        this.c = fg2;
        this.d = str2;
        this.e = interfaceC0035Ai0;
        this.f = c4273fq1;
        this.g = interfaceC0139Bi0;
        this.h = "ultra";
    }

    @Override // defpackage.InterfaceC6031mP2
    public final void a() {
    }

    @Override // defpackage.InterfaceC6031mP2
    public final C7095qN2 b(String str, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1) throws JSONException {
        GU1 gu1F;
        int i2;
        String strY;
        Object nu1;
        int i3 = 1;
        int i4 = 0;
        FC0 fc0 = (FC0) this.e.a();
        VR vr = new VR(fc0);
        C5230jQ1 c5230jQ1 = new C5230jQ1();
        C0870Ij c0870Ij = c5230jQ1.O == 0 ? new C0870Ij(str, 0) : new C0870Ij(AbstractC5868ln2.s0(AbstractC0974Jj.f(AbstractC0974Jj.e(new C1(14, vr, c5230jQ1), str))).toString(), c5230jQ1.O);
        int i5 = c0870Ij.b;
        if (i5 > 0) {
            this.g.k("VOICE ultra dropped " + i5 + " tag(s) above the conversation's level (" + fc0 + ")");
        }
        String strP0 = AbstractC5868ln2.p0(1500, c0870Ij.a);
        Charset charset = null;
        if (AbstractC8011tn2.o(strP0)) {
            return null;
        }
        boolean z = false;
        while (true) {
            InterfaceC7593sE1 interfaceC7593sE1 = this.a;
            AbstractC9564zb3 abstractC9564zb3E = ((C8933xE1) interfaceC7593sE1).e();
            if (!(abstractC9564zb3E instanceof C8129uE1)) {
                if (abstractC9564zb3E instanceof C7861tE1) {
                    return new C7095qN2(60000L, 1, AbstractC1329Mu.h("no plan bearer: ", ((C7861tE1) abstractC9564zb3E).a.i()));
                }
                throw new C6288nN();
            }
            KT1 kt1 = new KT1();
            char[] cArr = new char[i3];
            cArr[i4] = '/';
            kt1.f(AbstractC5868ln2.v0(this.b, cArr) + "/tts");
            StringBuilder sb = new StringBuilder("Bearer ");
            String str2 = ((C8129uE1) abstractC9564zb3E).a;
            sb.append(str2);
            kt1.c.g("Authorization", sb.toString());
            JSONObject jSONObjectQ = AbstractC0094Ax.q("text", strP0, "voice", this.c.O);
            String str3 = this.d;
            if (((AbstractC8011tn2.o(str3) ? 1 : 0) ^ i3) != 0) {
                jSONObjectQ.put("language", str3);
            }
            String string = jSONObjectQ.toString();
            Charset charset2 = SD.a;
            C0432Ed1 c0432Ed1D = i;
            if (c0432Ed1D != null) {
                Charset charsetA = c0432Ed1D.a(charset);
                if (charsetA == null) {
                    Pattern pattern = C0432Ed1.d;
                    c0432Ed1D = AbstractC6494o8.d(c0432Ed1D, "; charset=utf-8");
                } else {
                    charset2 = charsetA;
                }
            }
            byte[] bytes = string.getBytes(charset2);
            int length = bytes.length;
            AbstractC5471kJ2.c(bytes.length, i4, length);
            i4 = 0;
            kt1.d("POST", new NT1(c0432Ed1D, length, bytes, 0));
            C4420gO1 c4420gO1B = this.f.b(kt1.a());
            interfaceC0139Bi0.k(c4420gO1B);
            gu1F = c4420gO1B.f();
            C6026mO1 c6026mO1 = gu1F.U;
            i2 = gu1F.R;
            if (i2 != 200) {
                if (c6026mO1 != null) {
                    try {
                        strY = c6026mO1.y();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AbstractC8254uh3.a(gu1F, th);
                            throw th2;
                        }
                    }
                } else {
                    strY = null;
                }
                Object obj = "";
                if (strY == null) {
                    strY = "";
                }
                if (!z && i2 == 401) {
                    try {
                        nu1 = new JSONObject(strY).optString("error");
                    } catch (Throwable th3) {
                        nu1 = new NU1(th3);
                    }
                    if (!(nu1 instanceof NU1)) {
                        obj = nu1;
                    }
                    if (!AbstractC2894ag3.b(obj, "token_expired")) {
                        break;
                    }
                    ((C8933xE1) interfaceC7593sE1).g(str2);
                    AbstractC8254uh3.a(gu1F, null);
                    charset = null;
                    z = true;
                    i3 = 1;
                } else {
                    break;
                }
            } else {
                if (c6026mO1 == null) {
                    C7095qN2 c7095qN2 = new C7095qN2(6, "no body");
                    AbstractC8254uh3.a(gu1F, null);
                    return c7095qN2;
                }
                InputStream inputStreamC = c6026mO1.c();
                C4368gB1 c4368gB1 = new C4368gB1(interfaceC0139Bi1);
                byte[] bArr = new byte[8192];
                while (true) {
                    int i6 = inputStreamC.read(bArr);
                    if (i6 < 0) {
                        c4368gB1.e();
                        AbstractC8254uh3.a(gu1F, null);
                        return null;
                    }
                    c4368gB1.d(i6, bArr);
                }
            }
        }
        String strD = gu1F.T.d("X-Maya-Relay");
        if (strD == null) {
            strD = null;
        }
        C7095qN2 c7095qN2I = Ac3.i(strY, i2, AbstractC2894ag3.b(strD, "1"));
        AbstractC8254uh3.a(gu1F, null);
        return c7095qN2I;
    }

    @Override // defpackage.InterfaceC6031mP2
    public final int c() {
        return 0;
    }

    @Override // defpackage.InterfaceC6031mP2
    public final String getName() {
        return this.h;
    }
}
