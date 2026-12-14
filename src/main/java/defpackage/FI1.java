package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class FI1 extends HH0 implements InterfaceC0139Bi0 {
    public static final FI1 Q = new FI1(1, 0);
    public static final FI1 R = new FI1(1, 1);
    public static final FI1 S = new FI1(1, 2);
    public static final FI1 T = new FI1(1, 3);
    public static final FI1 U = new FI1(1, 4);
    public static final FI1 V = new FI1(1, 5);
    public static final FI1 W = new FI1(1, 6);
    public static final FI1 X = new FI1(1, 7);
    public static final FI1 Y = new FI1(1, 8);
    public static final FI1 Z = new FI1(1, 9);
    public static final FI1 a0 = new FI1(1, 10);
    public static final FI1 b0 = new FI1(1, 11);
    public static final FI1 c0 = new FI1(1, 12);
    public static final FI1 d0 = new FI1(1, 13);
    public static final FI1 e0 = new FI1(1, 14);
    public static final FI1 f0 = new FI1(1, 15);
    public static final FI1 g0 = new FI1(1, 16);
    public static final FI1 h0 = new FI1(1, 17);
    public static final FI1 i0 = new FI1(1, 18);
    public static final FI1 j0 = new FI1(1, 19);
    public static final FI1 k0 = new FI1(1, 20);
    public static final FI1 l0 = new FI1(1, 21);
    public static final FI1 m0 = new FI1(1, 22);
    public static final FI1 n0 = new FI1(1, 23);
    public static final FI1 o0 = new FI1(1, 24);
    public static final FI1 p0 = new FI1(1, 25);
    public static final FI1 q0 = new FI1(1, 26);
    public static final FI1 r0 = new FI1(1, 27);
    public static final FI1 s0 = new FI1(1, 28);
    public static final FI1 t0 = new FI1(1, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ FI1(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        UG2 ug2 = UG2.a;
        int i = 0;
        switch (this.P) {
            case 0:
                ED0 ed0 = (ED0) obj;
                return AbstractC6642og3.f(ed0.d.b, ed0.e);
            case 1:
                HJ1 hj1 = (HJ1) obj;
                if (hj1.isAttachedToWindow()) {
                    hj1.n();
                }
                return ug2;
            case 2:
                return Q50.O;
            case 3:
                C4408gL1 c4408gL1 = (C4408gL1) obj;
                return Boolean.valueOf(c4408gL1.a() != 1 && (c4408gL1.d.isEmpty() ^ true));
            case 4:
                HL1 hl1 = (HL1) obj;
                String str = hl1.b;
                String strConcat = str != null ? "at ".concat(str) : null;
                String str2 = hl1.c;
                return AbstractC6552oM.Q(AbstractC0450Ei.A(new String[]{hl1.a, strConcat, str2 != null ? AbstractC6079mb1.e("(", str2, ")") : null}), " ", null, null, null, 62);
            case 5:
                String str3 = (String) obj;
                if (str3.length() <= 1) {
                    return str3;
                }
                for (int i2 = 0; i2 < str3.length(); i2++) {
                    char cCharAt = str3.charAt(i2);
                    if (Character.isLetter(cCharAt) && !Character.isUpperCase(cCharAt)) {
                        return str3;
                    }
                }
                Locale locale = Locale.ROOT;
                String lowerCase = str3.toLowerCase(locale);
                if (lowerCase.length() <= 0) {
                    return lowerCase;
                }
                return ((Object) String.valueOf(lowerCase.charAt(0)).toUpperCase(locale)) + lowerCase.substring(1);
            case 6:
                return ug2;
            case 7:
                TL1 tl1 = TL1.d;
                InterfaceC2777aF0[] interfaceC2777aF0Arr = AbstractC8084u42.a;
                C8352v42 c8352v42 = C7548s42.c;
                InterfaceC2777aF0 interfaceC2777aF0 = AbstractC8084u42.a[1];
                c8352v42.a((C5137j42) obj, tl1);
                return ug2;
            case 8:
                int iIntValue = ((Number) obj).intValue();
                int i3 = iIntValue & 7;
                int i4 = iIntValue >> 3;
                return Integer.valueOf(((12 - (PM1.a(iIntValue) * 5)) + ((i3 == i4 || i3 + i4 == 7) ? 6 : 0)) - (i4 != 0 ? 0 : 6));
            case 9:
                int iIntValue2 = ((Number) obj).intValue();
                int i5 = iIntValue2 & 7;
                int i6 = iIntValue2 >> 3;
                int i7 = new int[]{18, 26, 8, -6, -6, 8, 26, 18}[i5];
                if (i6 != 0) {
                    i7 = i6 != 1 ? (-24) - (i6 * 10) : (i7 / 2) - 12;
                }
                return Integer.valueOf(i7);
            case 10:
                int iIntValue3 = ((Number) obj).intValue();
                int i8 = iIntValue3 >> 3;
                int i9 = iIntValue3 & 7;
                if (i8 != 0 && i8 != 7) {
                    i = (new int[]{0, 0, 4, 8, 16, 28, 50, 0}[i8] + ((3 > i9 || i9 >= 5 || 2 > i8 || i8 >= 5) ? (2 > i9 || i9 >= 6 || 2 > i8 || i8 >= 5) ? 0 : 5 : 14)) - ((3 > i9 || i9 >= 5 || i8 != 1) ? 0 : 6);
                }
                return Integer.valueOf(i);
            case 11:
                int iIntValue4 = ((Number) obj).intValue();
                int i10 = iIntValue4 & 7;
                return Integer.valueOf(((iIntValue4 >> 3) != 6 ? 0 : 18) + ((3 > i10 || i10 >= 5) ? (i10 == 0 || i10 == 7) ? -4 : 0 : 6));
            case 12:
                return Boolean.FALSE;
            case TYPE_UINT32_VALUE:
                return "- ".concat((String) obj);
            case TYPE_ENUM_VALUE:
                return ((EnumC2778aF1) obj).P;
            case TYPE_SFIXED32_VALUE:
                return ((EnumC2778aF1) obj).P;
            case 16:
                return AbstractC6079mb1.e("'", ((C9513zP1) AbstractC6552oM.R(AbstractC2894ag3.d((EnumC2778aF1) obj))).c, "'");
            case TYPE_SINT32_VALUE:
                return Yf3.d((AbstractC6651oi2) obj);
            case TYPE_SINT64_VALUE:
                return ((C3952ee1) obj).b;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                new JSONArray((String) obj);
                return Boolean.TRUE;
            case 20:
                C5911ly1 c5911ly1 = (C5911ly1) obj;
                return NK.g((String) c5911ly1.O, "=", (String) c5911ly1.P);
            case 21:
                new JSONObject((String) obj);
                return Boolean.TRUE;
            case 22:
                Map.Entry entry = (Map.Entry) obj;
                return entry.getKey() + "=" + entry.getValue();
            case 23:
                C9529zT1 c9529zT1 = (C9529zT1) obj;
                StringBuilder sb = new StringBuilder();
                sb.append(c9529zT1.b);
                sb.append(" (");
                return NK.h(sb, c9529zT1.c, ")");
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                C0223Cd0 c0223Cd0 = (C0223Cd0) obj;
                return AbstractC1329Mu.i(c0223Cd0.a, ": ", AbstractC5868ln2.p0(300, c0223Cd0.b), new StringBuilder("- "));
            case 25:
                C0223Cd0 c0223Cd1 = (C0223Cd0) obj;
                String strQ = AbstractC6552oM.Q(c0223Cd1.c, ", ", null, null, null, 62);
                StringBuilder sb2 = new StringBuilder("## ");
                sb2.append(c0223Cd1.a);
                sb2.append("\n");
                return AbstractC1329Mu.i(c0223Cd1.b, "\nSources: ", strQ, sb2);
            case 26:
                return ((P12) obj).c;
            case 27:
                String str4 = (String) obj;
                StringBuilder sb3 = new StringBuilder();
                while (i < str4.length()) {
                    char cF = Eg3.f(str4.charAt(i));
                    int i11 = i;
                    while (i11 < str4.length() && Eg3.f(str4.charAt(i11)) == cF) {
                        i11++;
                    }
                    if (cF == '.' || cF == '_' || cF == '-') {
                        sb3.append((CharSequence) str4, i, i11);
                    } else {
                        sb3.append(cF);
                        sb3.append(i11 - i);
                    }
                    i = i11;
                }
                return AbstractC5868ln2.p0(24, sb3.toString());
            case 28:
                Map.Entry entry2 = (Map.Entry) obj;
                return entry2.getKey() + "|" + ((HV1) entry2.getValue()).a + "|" + ((HV1) entry2.getValue()).b;
            default:
                return ug2;
        }
    }
}
