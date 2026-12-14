package defpackage;

/* JADX INFO: renamed from: xP0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8976xP0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ C4696hQ1 R;
    public final /* synthetic */ SD0 S;
    public final /* synthetic */ C1799Rh1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8976xP0(String str, C4696hQ1 c4696hQ1, SD0 sd0, C1799Rh1 c1799Rh1, int i) {
        super(1);
        this.P = i;
        this.Q = str;
        this.R = c4696hQ1;
        this.S = sd0;
        this.T = c1799Rh1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        boolean z;
        String str;
        C7368rP0 c7368rP0;
        C7368rP0 c7368rP1;
        SD0 sd0 = this.S;
        C4696hQ1 c4696hQ1 = this.R;
        String str2 = this.Q;
        switch (this.P) {
            case 0:
                GU1 gu1 = (GU1) obj;
                boolean zC = gu1.c();
                C6026mO1 c6026mO1 = gu1.U;
                if (zC) {
                    StringBuilder sb = new StringBuilder();
                    C5766lQ1 c5766lQ1 = new C5766lQ1();
                    c5766lQ1.O = "";
                    C5766lQ1 c5766lQ2 = new C5766lQ1();
                    C4696hQ1 c4696hQ2 = new C4696hQ1();
                    AP0 ap0 = AP0.a;
                    boolean zF = AP0.f(c6026mO1.w(), sd0, null, new C8708wP0(c4696hQ2, c5766lQ2, this.Q, sb, this.T, c5766lQ1));
                    String str3 = (String) c5766lQ2.O;
                    if (str3 != null) {
                        return new C7368rP0(str3, AbstractC5868ln2.x(str3, "overloaded", true), false, false, null, null, 60);
                    }
                    if (AbstractC2894ag3.b(c5766lQ1.O, "refusal")) {
                        return new C7368rP0("refused by safety filter", false, false, false, null, null, 60);
                    }
                    String string = sb.toString();
                    boolean zB = AbstractC2894ag3.b(c5766lQ1.O, "max_tokens");
                    if (c4696hQ2.O) {
                        z = true;
                    } else {
                        z = true;
                        if (!(!AbstractC8011tn2.o((CharSequence) c5766lQ1.O))) {
                            z = false;
                        }
                    }
                    return AP0.c(str2, string, zB, z, zF);
                }
                String strY = c6026mO1 != null ? c6026mO1.y() : null;
                str = strY != null ? strY : "";
                int i = gu1.R;
                if (i == 429) {
                    LQ1 lq1 = SN1.a;
                    String strD = gu1.T.d("retry-after");
                    if (strD == null) {
                        strD = null;
                    }
                    RN1 rn1A = SN1.a(strD, str);
                    AP0 ap1 = AP0.a;
                    return new C7636sP0(rn1A, NK.g(str2, " 429: ", AbstractC5868ln2.p0(160, AP0.e(str))), null, null, null, 28);
                }
                if (i == 400 && c4696hQ1.O && AbstractC5868ln2.x(str, "thinking", true)) {
                    return new C7368rP0("400 thinking", false, false, false, null, null, 60);
                }
                if (i == 404) {
                    return new C7368rP0(AbstractC3708dj.j(str2, " unavailable (404)"), false, true, false, null, null, 56);
                }
                if (i == 401 || i == 403) {
                    AP0 ap2 = AP0.a;
                    return new C7368rP0(AbstractC1258Mc0.i(str2, i, " HTTP ", ": ", AbstractC5868ln2.p0(120, AP0.e(str))), false, false, true, null, null, 52);
                }
                if (i >= 500 || i == 529) {
                    return new C7368rP0(AbstractC6494o8.k(str2, i, " HTTP "), true, false, false, null, null, 60);
                }
                AP0 ap3 = AP0.a;
                return new C7368rP0(AbstractC1258Mc0.i(str2, i, " HTTP ", ": ", AbstractC5868ln2.p0(120, AP0.e(str))), false, false, false, null, null, 60);
            default:
                GU1 gu2 = (GU1) obj;
                boolean zC2 = gu2.c();
                C6026mO1 c6026mO2 = gu2.U;
                if (zC2) {
                    StringBuilder sb2 = new StringBuilder();
                    C5766lQ1 c5766lQ3 = new C5766lQ1();
                    c5766lQ3.O = "";
                    C5766lQ1 c5766lQ4 = new C5766lQ1();
                    C4696hQ1 c4696hQ3 = new C4696hQ1();
                    AP0 ap4 = AP0.a;
                    boolean zF2 = AP0.f(c6026mO2.w(), sd0, null, new C8708wP0(c4696hQ3, this.T, sb2, c5766lQ4, this.Q, c5766lQ3));
                    String str4 = (String) c5766lQ4.O;
                    if (str4 != null) {
                        return new C7368rP0(str4, false, false, false, null, null, 60);
                    }
                    return AP0.c(str2, sb2.toString(), AbstractC2894ag3.b(c5766lQ3.O, "length"), c4696hQ3.O || (AbstractC8011tn2.o((CharSequence) c5766lQ3.O) ^ true), zF2);
                }
                String strY2 = c6026mO2 != null ? c6026mO2.y() : null;
                str = strY2 != null ? strY2 : "";
                int i2 = gu2.R;
                if (i2 == 429) {
                    LQ1 lq2 = SN1.a;
                    String strD2 = gu2.T.d("Retry-After");
                    if (strD2 == null) {
                        strD2 = null;
                    }
                    RN1 rn1A2 = SN1.a(strD2, str);
                    AP0 ap5 = AP0.a;
                    return new C7636sP0(rn1A2, NK.g(str2, " 429: ", AbstractC5868ln2.p0(160, AP0.e(str))), null, null, null, 28);
                }
                if (i2 == 400 && c4696hQ1.O && AbstractC5868ln2.x(str, "reasoning", true)) {
                    return new C7368rP0("400 reasoning", false, false, false, null, null, 60);
                }
                if (i2 != 404 && (i2 != 400 || !AbstractC5868ln2.x(str, "model", true))) {
                    if (i2 == 401 || i2 == 403) {
                        AP0 ap6 = AP0.a;
                        c7368rP1 = new C7368rP0(AbstractC1258Mc0.i(str2, i2, " HTTP ", ": ", AbstractC5868ln2.p0(120, AP0.e(str))), false, false, true, null, null, 52);
                    } else if (i2 >= 500) {
                        c7368rP0 = new C7368rP0(AbstractC6494o8.k(str2, i2, " HTTP "), true, false, false, null, null, 60);
                    } else {
                        AP0 ap7 = AP0.a;
                        c7368rP1 = new C7368rP0(AbstractC1258Mc0.i(str2, i2, " HTTP ", ": ", AbstractC5868ln2.p0(120, AP0.e(str))), false, false, false, null, null, 60);
                    }
                    return c7368rP1;
                }
                c7368rP0 = new C7368rP0(AbstractC0707Gu0.l(i2, str2, " unavailable (", ")"), false, true, false, null, null, 56);
                return c7368rP0;
        }
    }
}
