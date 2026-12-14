package defpackage;

import java.util.Collections;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: renamed from: Ja1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0940Ja1 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ C3937eb1 P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ C4205fb1 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ EnumC4104fC1 V;
    public final /* synthetic */ QH0 W;
    public final /* synthetic */ XO0 X;
    public final /* synthetic */ JSONArray Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ String a0;
    public final /* synthetic */ String b0;
    public final /* synthetic */ String c0;
    public final /* synthetic */ String d0;
    public final /* synthetic */ String e0;
    public final /* synthetic */ String f0;
    public final /* synthetic */ String g0;
    public final /* synthetic */ InterfaceC0035Ai0 h0;
    public final /* synthetic */ InterfaceC0035Ai0 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0940Ja1(C3937eb1 c3937eb1, String str, String str2, boolean z, C4205fb1 c4205fb1, String str3, EnumC4104fC1 enumC4104fC1, QH0 qh0, XO0 xo0, JSONArray jSONArray, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, InterfaceC0035Ai0 interfaceC0035Ai0, EU eu) {
        super(3);
        this.P = c3937eb1;
        this.Q = str;
        this.R = str2;
        this.S = z;
        this.T = c4205fb1;
        this.U = str3;
        this.V = enumC4104fC1;
        this.W = qh0;
        this.X = xo0;
        this.Y = jSONArray;
        this.Z = str4;
        this.a0 = str5;
        this.b0 = str6;
        this.c0 = str7;
        this.d0 = str8;
        this.e0 = str9;
        this.f0 = str10;
        this.g0 = str11;
        this.h0 = interfaceC0035Ai0;
        this.i0 = eu;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x007f A[PHI: r6
  0x007f: PHI (r6v5 java.lang.String) = (r6v2 java.lang.String), (r6v2 java.lang.String), (r6v2 java.lang.String), (r6v1 java.lang.String) binds: [B:38:0x0085, B:40:0x0088, B:42:0x008e, B:34:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        FM2 fm2 = (FM2) obj;
        String str = (String) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        C3937eb1 c3937eb1 = this.P;
        CharSequence charSequence = this.Q;
        if (zBooleanValue) {
            CharSequence charSequence2 = (CharSequence) c3937eb1.d.a();
            if (!AbstractC8011tn2.o(charSequence2)) {
                charSequence = charSequence2;
            }
            charSequence = (String) charSequence;
        }
        String str2 = charSequence;
        String str3 = this.R.length() > 0 ? "relay" : "local";
        boolean z = this.S;
        C4205fb1 c4205fb1 = this.T;
        boolean z2 = z && !(AbstractC6822pM1.a("actingMode") && c4205fb1.q0);
        String strJ = this.U;
        if (strJ == null) {
            S72.g.getClass();
            strJ = C3809e62.j(c4205fb1, this.V);
        }
        String str4 = strJ;
        QH0 qh0 = this.W;
        String str5 = qh0.c;
        String str6 = (str5 == null || !this.X.S) ? null : str5;
        String str7 = qh0.g;
        if (str7 == null || AbstractC8011tn2.o(str7)) {
            str7 = "hi-IN";
            if (qh0.e || str5 == null || AbstractC8011tn2.o(str5)) {
                str5 = str7;
            }
        } else {
            str5 = str7;
        }
        List listSingletonList = str5.equalsIgnoreCase("en-IN") ? Collections.singletonList("en-IN") : AbstractC6820pM.i(str5, "en-IN");
        c3937eb1.getClass();
        EU eu = (EU) this.i0;
        QH0 qh1 = this.W;
        XO0 xo0 = this.X;
        return new C0808Ht1(this.R, xo0, str4, z2, new C0836Ia1(str2, qh1, xo0, this.V, this.T, c3937eb1, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, eu), this.Y, fm2, str6, listSingletonList, str, false, str3);
    }
}
