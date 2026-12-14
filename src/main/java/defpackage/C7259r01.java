package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: r01, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7259r01 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7259r01(HF2 hf2, C7326rE2 c7326rE2, int i, String str) {
        super(2);
        this.P = 27;
        this.S = hf2;
        this.T = c7326rE2;
        this.R = i;
        this.Q = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        String strF;
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                AbstractC8331v01.a((S72) this.S, (WM0) this.T, (C7121qU0) ((InterfaceC0035Ai0) this.Q), (C7639sQ) obj, Gf3.e(this.R | 1));
                return UG2.a;
            case 1:
                ((Number) obj2).intValue();
                AbstractC8331v01.j((C4665hI2) this.S, (C1591Ph1) ((InterfaceC0035Ai0) this.Q), (TW0) ((InterfaceC0035Ai0) this.T), (C7639sQ) obj, Gf3.e(this.R | 1));
                return UG2.a;
            case 2:
                ((Number) obj2).intValue();
                AbstractC6190n03.b((C5020id2) this.S, (InterfaceC0035Ai0) this.Q, (C5670l4) ((InterfaceC0139Bi0) this.T), (C7639sQ) obj, Gf3.e(this.R | 1));
                return UG2.a;
            case 3:
                ((Number) obj2).intValue();
                AbstractC6190n03.c((C5286jd2) this.S, (InterfaceC0035Ai0) this.Q, (U7) ((InterfaceC0555Fi0) this.T), (C7639sQ) obj, Gf3.e(this.R | 1));
                return UG2.a;
            case 4:
                ((Number) obj2).intValue();
                AbstractC6190n03.e((C5286jd2) this.S, (InterfaceC0035Ai0) this.Q, (C5670l4) ((InterfaceC0139Bi0) this.T), (C7639sQ) obj, Gf3.e(this.R | 1));
                return UG2.a;
            case 5:
                ((Number) obj2).intValue();
                A03.d((String) this.S, (InterfaceC3170bi1) this.T, (InterfaceC1967Sx1) this.Q, (C7639sQ) obj, Gf3.e(this.R | 1));
                return UG2.a;
            case 6:
                ((Number) obj2).intValue();
                AbstractC2331Wk1.b((AbstractC6978px0) this.S, (InterfaceC0035Ai0) this.Q, (InterfaceC0035Ai0) this.T, (C7639sQ) obj, Gf3.e(this.R | 1));
                return UG2.a;
            case 7:
                ((Number) obj2).intValue();
                F63.a((C1192Ll1) this.S, (JX1) ((HX1) this.T), (JN) ((InterfaceC0555Fi0) this.Q), (C7639sQ) obj, Gf3.e(this.R | 1));
                return UG2.a;
            case 8:
                ((Number) obj2).intValue();
                AbstractC7482rp1.a((String) this.S, (InterfaceC0035Ai0) this.Q, (C3261c4) ((InterfaceC0659Gi0) this.T), (C7639sQ) obj, Gf3.e(this.R | 1));
                return UG2.a;
            case 9:
                ((Number) obj2).intValue();
                AbstractC7482rp1.d((String) this.S, (String) this.T, (InterfaceC0139Bi0) this.Q, (C7639sQ) obj, Gf3.e(this.R | 1));
                return UG2.a;
            case 10:
                ((Number) obj2).intValue();
                AbstractC4624h83.j((String) this.S, (EnumC4533go1) this.T, (InterfaceC3170bi1) this.Q, (C7639sQ) obj, Gf3.e(this.R | 1));
                return UG2.a;
            case 11:
                ((Number) obj2).intValue();
                AbstractC1128Kv1.c((List) this.S, (EnumC3218bu0) this.T, (InterfaceC0139Bi0) this.Q, (C7639sQ) obj, Gf3.e(this.R | 1));
                return UG2.a;
            case 12:
                ((Number) obj2).intValue();
                AbstractC2874ac3.a((String) this.S, (InterfaceC0035Ai0) this.Q, (InterfaceC0035Ai0) this.T, (C7639sQ) obj, Gf3.e(this.R | 1));
                return UG2.a;
            case TYPE_UINT32_VALUE:
                ((Number) obj2).intValue();
                ((JX1) this.S).e(this.T, (JN) ((InterfaceC0555Fi0) this.Q), (C7639sQ) obj, Gf3.e(this.R | 1));
                return UG2.a;
            case TYPE_ENUM_VALUE:
                ((Number) obj2).intValue();
                AbstractC2904ai3.d((String) this.S, (String) this.T, (JN) ((InterfaceC0555Fi0) this.Q), (C7639sQ) obj, Gf3.e(this.R | 1));
                return UG2.a;
            case TYPE_SFIXED32_VALUE:
                ((Number) obj2).intValue();
                AbstractC2904ai3.g((String) this.S, (InterfaceC3170bi1) this.T, (JN) ((InterfaceC0659Gi0) this.Q), (C7639sQ) obj, Gf3.e(this.R | 1));
                return UG2.a;
            case 16:
                ((Number) obj2).intValue();
                AbstractC4510gi3.g((String) this.S, (ArrayList) ((List) this.T), (InterfaceC0139Bi0) this.Q, (C7639sQ) obj, Gf3.e(this.R | 1));
                return UG2.a;
            case TYPE_SINT32_VALUE:
                ((Number) obj2).intValue();
                AbstractC5312ji3.h((JN) ((InterfaceC0555Fi0) this.S), (JN) ((InterfaceC0659Gi0) this.T), (JN) ((InterfaceC0659Gi0) this.Q), (C7639sQ) obj, Gf3.e(this.R | 1));
                return UG2.a;
            case TYPE_SINT64_VALUE:
                ((Number) obj2).intValue();
                WW.c((C2608Zb2) this.S, (C0317Da2) ((InterfaceC0139Bi0) this.T), (TW0) ((InterfaceC0035Ai0) this.Q), (C7639sQ) obj, Gf3.e(this.R | 1));
                return UG2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                ((Number) obj2).intValue();
                WW.d((YC) this.S, (EnumC0885Im2) this.T, (C6727p1) ((InterfaceC0035Ai0) this.Q), (C7639sQ) obj, Gf3.e(this.R | 1));
                return UG2.a;
            case 20:
                ((Number) obj2).intValue();
                AbstractC4321g13.f((C5013ic0) this.S, (InterfaceC0035Ai0) this.Q, (C1591Ph1) ((InterfaceC0035Ai0) this.T), (C7639sQ) obj, Gf3.e(this.R | 1));
                return UG2.a;
            case 21:
                ((Number) obj2).intValue();
                AbstractC3548d73.b((C4534go2) this.S, (InterfaceC3170bi1) this.T, (InterfaceC0555Fi0) this.Q, (C7639sQ) obj, Gf3.e(this.R | 1));
                return UG2.a;
            case 22:
                ((Number) obj2).intValue();
                I2.a((Y92) this.S, (C7775sv2) ((InterfaceC0035Ai0) this.Q), (C7775sv2) ((InterfaceC0035Ai0) this.T), (C7639sQ) obj, Gf3.e(this.R | 1));
                return UG2.a;
            case 23:
                ((Number) obj2).intValue();
                AbstractC8051tx2.b((String) this.S, (Integer) this.T, (Long) this.Q, (C7639sQ) obj, Gf3.e(this.R | 1));
                return UG2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                ((Number) obj2).intValue();
                AbstractC8051tx2.o((C1029Jw2) this.S, (C4838hx2) ((InterfaceC0035Ai0) this.Q), (C4838hx2) ((InterfaceC0035Ai0) this.T), (C7639sQ) obj, Gf3.e(this.R | 1));
                return UG2.a;
            case 25:
                ((Number) obj2).intValue();
                AbstractC8051tx2.i((EnumC0925Iw2) this.S, (C4838hx2) ((InterfaceC0035Ai0) this.Q), (C4838hx2) ((InterfaceC0035Ai0) this.T), (C7639sQ) obj, Gf3.e(this.R | 1));
                return UG2.a;
            case 26:
                ((Number) obj2).intValue();
                Object[] objArr = (Object[]) this.T;
                ((LA2) this.S).b(Arrays.copyOf(objArr, objArr.length), (InterfaceC0139Bi0) this.Q, (C7639sQ) obj, Gf3.e(this.R | 1));
                return UG2.a;
            case 27:
                float fFloatValue = ((Number) obj).floatValue();
                long jLongValue = ((Number) obj2).longValue();
                float fMax = Math.max(((HF2) this.S).b, ((C7326rE2) this.T).u.c().a);
                HF2 hf2 = (HF2) this.S;
                boolean z = hf2.a && fFloatValue >= Math.max(hf2.b, ((C7326rE2) this.T).u.c().a);
                boolean z2 = ((C7326rE2) this.T).g0 == this.R;
                long jC = fFloatValue < ((C7326rE2) this.T).u.c().e ? AbstractC9316yf3.c(AbstractC9316yf3.j(((HF2) this.S).e, 1500L, 8000L) - 900, 0L) : 0L;
                if (z2) {
                    C7326rE2 c7326rE2 = (C7326rE2) this.T;
                    synchronized (c7326rE2.k0) {
                        c7326rE2.n0 = jC;
                    }
                }
                InterfaceC0139Bi0 interfaceC0139Bi0 = ((C7326rE2) this.T).g;
                int i = this.R;
                int length = ((String) this.Q).length();
                Locale locale = Locale.ROOT;
                String str = String.format(locale, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(fFloatValue)}, 1));
                String str2 = String.format(locale, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(fMax)}, 1));
                if (jC > 0 && z2) {
                    strF = AbstractC2951au1.f(((HF2) this.S).e, "not finished, hold up to ", "ms");
                } else if (z) {
                    strF = !z2 ? "early, but he went on" : AbstractC2951au1.f(((HF2) this.S).c, "early end after ", "ms");
                } else {
                    strF = "full wait";
                }
                StringBuilder sbK = AbstractC1329Mu.k(i, length, "EARS quiet id=", " chars=", " p=");
                sbK.append(str);
                sbK.append(" took_ms=");
                sbK.append(jLongValue);
                interfaceC0139Bi0.k(AbstractC1329Mu.j(sbK, " sure=", str2, " -> ", strF));
                if (z && z2) {
                    ((C7326rE2) this.T).h0 = this.R;
                    InterfaceC8130uE2 interfaceC8130uE2 = ((C7326rE2) this.T).C;
                    if (interfaceC8130uE2 != null) {
                        interfaceC8130uE2.f(this.R);
                    }
                }
                return UG2.a;
            case 28:
                ((Number) obj2).intValue();
                AbstractC6827pN2.a((S72) this.S, (C5412k6) this.T, (C1833Rq) ((InterfaceC0035Ai0) this.Q), (C7639sQ) obj, Gf3.e(this.R | 1));
                return UG2.a;
            default:
                ((Number) obj2).intValue();
                AbstractC6827pN2.c((List) this.S, (InterfaceC0139Bi0) this.T, (InterfaceC0035Ai0) this.Q, (C7639sQ) obj, Gf3.e(this.R | 1));
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7259r01(Object obj, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0347Di0 interfaceC0347Di0, int i, int i2) {
        super(2);
        this.P = i2;
        this.S = obj;
        this.Q = interfaceC0035Ai0;
        this.T = interfaceC0347Di0;
        this.R = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7259r01(Object obj, Object obj2, Object obj3, int i, int i2) {
        super(2);
        this.P = i2;
        this.S = obj;
        this.T = obj2;
        this.Q = obj3;
        this.R = i;
    }
}
