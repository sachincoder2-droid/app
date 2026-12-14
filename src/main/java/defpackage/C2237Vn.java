package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: Vn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2237Vn extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2237Vn(String str, int i) {
        super(2);
        this.P = i;
        this.Q = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v22, types: [Q50] */
    /* JADX WARN: Type inference failed for: r3v23, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r3v26, types: [java.util.ArrayList] */
    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i;
        int i2;
        String str;
        boolean z;
        ?? arrayList;
        boolean z2;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    DA2.b(this.Q, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.Z.M(), c7639sQ, 0, 0, 65534);
                }
                return UG2.a;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    C4506gi.a.a();
                    DA2.b(this.Q, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ2, 0, 0, 131066);
                }
                return UG2.a;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    DA2.b(AbstractC5952m63.i(AbstractC2190Vb0.g(this.Q), c7639sQ3), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ3, 0, 0, 65534);
                }
                return UG2.a;
            case 3:
                C7639sQ c7639sQ4 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    if (AbstractC2894ag3.b(this.Q, "block")) {
                        i = -1236168144;
                        i2 = R.string.toolsui_play_block_note;
                    } else {
                        i = -1236166415;
                        i2 = R.string.toolsui_play_remove_note;
                    }
                    DA2.b(PU1.c(c7639sQ4, i, i2, c7639sQ4, false), null, C0247Cj0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.J, c7639sQ4, 0, 1572864, 65530);
                }
                return UG2.a;
            case 4:
                C7639sQ c7639sQ5 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    DA2.b(this.Q, null, C0247Cj0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.t, c7639sQ5, 0, 1572864, 65530);
                }
                return UG2.a;
            case 5:
                C7639sQ c7639sQ6 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    Map map = AbstractC5257jX0.a;
                    String str2 = this.Q;
                    Integer num = (Integer) map.get(str2);
                    c7639sQ6.b0(1326102541);
                    String strI = num == null ? null : AbstractC5952m63.i(num.intValue(), c7639sQ6);
                    c7639sQ6.r(false);
                    if (strI == null) {
                        strI = str2;
                    }
                    DA2.b(strI, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ6, 0, 0, 131070);
                }
                return UG2.a;
            case 6:
                C7639sQ c7639sQ7 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ7.F()) {
                    c7639sQ7.V();
                } else {
                    DA2.b(this.Q, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.Z.J(), c7639sQ7, 0, 0, 65534);
                }
                return UG2.a;
            case 7:
                C7639sQ c7639sQ8 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ8.F()) {
                    c7639sQ8.V();
                } else {
                    DA2.b(this.Q, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ8, 0, 0, 131070);
                }
                return UG2.a;
            case 8:
                C7639sQ c7639sQ9 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ9.F()) {
                    c7639sQ9.V();
                } else {
                    DA2.b(AbstractC5952m63.j(R.string.toolsui_num_for, new Object[]{this.Q}, c7639sQ9), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ9, 0, 0, 131070);
                }
                return UG2.a;
            case 9:
                ((Number) obj2).longValue();
                KA1 ka1A = ((LA1) obj).a(this.Q);
                if (ka1A == null || (str = ka1A.a) == null) {
                    str = "";
                }
                return new C5911ly1(str, Boolean.FALSE);
            case 10:
                ((Number) obj2).longValue();
                return new C5911ly1((KA1) ((LA1) obj).a.get(this.Q), Boolean.FALSE);
            case 11:
                C9453zA1 c9453zA1 = (C9453zA1) obj;
                ((Number) obj2).longValue();
                UG2 ug2 = UG2.a;
                String str3 = this.Q;
                if (AbstractC8011tn2.o(str3)) {
                    z = false;
                } else {
                    LinkedHashSet linkedHashSet = c9453zA1.b;
                    linkedHashSet.remove(str3);
                    linkedHashSet.add(str3);
                    while (linkedHashSet.size() > 200) {
                        linkedHashSet.remove(AbstractC6552oM.H(linkedHashSet));
                    }
                    LinkedHashMap linkedHashMap = c9453zA1.a;
                    for (Map.Entry entry : AbstractC6552oM.q0(linkedHashMap.entrySet())) {
                        String str4 = (String) entry.getKey();
                        C9185yA1 c9185yA1 = (C9185yA1) entry.getValue();
                        if (AbstractC2894ag3.b(c9185yA1.o, str3)) {
                            linkedHashMap.put(str4, C9185yA1.a(c9185yA1, null, null, 0, null, 0L, 0L, null, 0.0d, false, null, false, null, "", 16383));
                        }
                    }
                    z = true;
                }
                return new C5911ly1(ug2, Boolean.valueOf(z));
            case 12:
                C9453zA1 c9453zA2 = (C9453zA1) obj;
                ((Number) obj2).longValue();
                String str5 = this.Q;
                if (AbstractC8011tn2.o(str5) || c9453zA2.b.contains(str5)) {
                    arrayList = Q50.O;
                } else {
                    arrayList = new ArrayList();
                    LinkedHashMap linkedHashMap2 = c9453zA2.a;
                    for (Map.Entry entry2 : AbstractC6552oM.q0(linkedHashMap2.entrySet())) {
                        String str6 = (String) entry2.getKey();
                        C9185yA1 c9185yA2 = (C9185yA1) entry2.getValue();
                        if (AbstractC2894ag3.b(c9185yA2.o, str5)) {
                            C9185yA1 c9185yA1A = C9185yA1.a(c9185yA2, null, null, 0, null, 0L, 0L, null, 0.0d, false, null, false, null, "", 16383);
                            linkedHashMap2.put(str6, c9185yA1A);
                            arrayList.add(c9185yA1A);
                        }
                    }
                }
                return new C5911ly1(arrayList, Boolean.valueOf(!arrayList.isEmpty()));
            case TYPE_UINT32_VALUE:
                ((Number) obj2).longValue();
                return new C5911ly1((C9185yA1) ((C9453zA1) obj).a.get(this.Q), Boolean.FALSE);
            case TYPE_ENUM_VALUE:
                long jLongValue = ((Number) obj2).longValue();
                UG2 ug3 = UG2.a;
                LinkedHashMap linkedHashMap3 = ((C9453zA1) obj).a;
                String str7 = this.Q;
                C9185yA1 c9185yA3 = (C9185yA1) linkedHashMap3.get(str7);
                if (c9185yA3 == null) {
                    z2 = false;
                } else {
                    linkedHashMap3.put(str7, c9185yA3.c.P ? C9185yA1.a(c9185yA3, null, IA1.W, 0, null, 0L, jLongValue, null, 0.0d, false, null, true, null, null, 28539) : C9185yA1.a(c9185yA3, null, null, 0, null, 0L, 0L, null, 0.0d, false, null, true, null, null, 28671));
                    z2 = true;
                }
                return new C5911ly1(ug3, Boolean.valueOf(z2));
            case TYPE_SFIXED32_VALUE:
                C9453zA1 c9453zA3 = (C9453zA1) obj;
                long jLongValue2 = ((Number) obj2).longValue();
                String str8 = this.Q;
                StringBuilder sb = new StringBuilder(str8.length());
                String lowerCase = str8.toLowerCase(Locale.ROOT);
                int length = lowerCase.length();
                boolean z3 = false;
                for (int i3 = 0; i3 < length; i3++) {
                    char cCharAt = lowerCase.charAt(i3);
                    if (Character.isLetterOrDigit(cCharAt)) {
                        if (z3 && sb.length() > 0) {
                            sb.append(' ');
                        }
                        sb.append(cCharAt);
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                }
                String string = sb.toString();
                Object obj3 = null;
                if (string.length() != 0) {
                    for (Object obj4 : c9453zA3.a.values()) {
                        C9185yA1 c9185yA4 = (C9185yA1) obj4;
                        if (c9185yA4.c.P && !c9185yA4.m && AbstractC2894ag3.b(c9185yA4.n, string)) {
                            long j = jLongValue2 - c9185yA4.f;
                            if (0 <= j && j < 600001) {
                                obj3 = obj4;
                                obj3 = (C9185yA1) obj3;
                            }
                        }
                    }
                    obj3 = (C9185yA1) obj3;
                }
                return new C5911ly1(obj3, Boolean.FALSE);
            case 16:
                ((Number) obj2).longValue();
                UG2 ug4 = UG2.a;
                LinkedHashMap linkedHashMap4 = ((C9453zA1) obj).a;
                String str9 = this.Q;
                C9185yA1 c9185yA5 = (C9185yA1) linkedHashMap4.get(str9);
                boolean z4 = false;
                if (c9185yA5 != null) {
                    if (c9185yA5.c == IA1.R) {
                        linkedHashMap4.put(str9, C9185yA1.a(c9185yA5, null, IA1.Q, 0, null, 0L, 0L, null, 0.0d, false, null, false, null, null, 32763));
                        z4 = true;
                    }
                }
                return new C5911ly1(ug4, Boolean.valueOf(z4));
            case TYPE_SINT32_VALUE:
                ((Number) obj2).longValue();
                boolean zD = ((C9453zA1) obj).d(this.Q);
                return new C5911ly1(Boolean.valueOf(zD), Boolean.valueOf(zD));
            case TYPE_SINT64_VALUE:
                C7639sQ c7639sQ10 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ10.F()) {
                    c7639sQ10.V();
                } else {
                    C6986pz0 c6986pz0H = AbstractC6726p03.h();
                    C4506gi.a.a();
                    AbstractC3760dw0.a(c6986pz0H, this.Q, d.l(C2527Yh1.b, 24), C4506gi.c().q, c7639sQ10, 384, 0);
                }
                return UG2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C7639sQ c7639sQ11 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ11.F()) {
                    c7639sQ11.V();
                } else {
                    DA2.b(AbstractC5952m63.j(R.string.toolsui_play_report_block_q, new Object[]{this.Q}, c7639sQ11), null, C0247Cj0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.J, c7639sQ11, 0, 1572864, 65530);
                }
                return UG2.a;
            case 20:
                C7639sQ c7639sQ12 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ12.F()) {
                    c7639sQ12.V();
                } else {
                    DA2.b(this.Q, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ12, 0, 0, 131070);
                }
                return UG2.a;
            case 21:
                C7639sQ c7639sQ13 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ13.F()) {
                    c7639sQ13.V();
                } else {
                    DA2.b(this.Q, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ13, 0, 0, 131070);
                }
                return UG2.a;
            case 22:
                C7639sQ c7639sQ14 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ14.F()) {
                    c7639sQ14.V();
                } else {
                    DA2.b(this.Q, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ14, 0, 0, 131070);
                }
                return UG2.a;
            case 23:
                C7639sQ c7639sQ15 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ15.F()) {
                    c7639sQ15.V();
                } else {
                    DA2.b(this.Q, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ15, 0, 0, 131070);
                }
                return UG2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                C7639sQ c7639sQ16 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ16.F()) {
                    c7639sQ16.V();
                } else {
                    DA2.b(this.Q, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.Z.M(), c7639sQ16, 0, 0, 65534);
                }
                return UG2.a;
            case 25:
                C7639sQ c7639sQ17 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ17.F()) {
                    c7639sQ17.V();
                } else {
                    ZA2 za2N = C6536oI.N();
                    C4506gi.a.a();
                    DA2.b(this.Q, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2N, c7639sQ17, 0, 0, 65530);
                }
                return UG2.a;
            case 26:
                C7639sQ c7639sQ18 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ18.F()) {
                    c7639sQ18.V();
                } else {
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ18, 0);
                    int i4 = c7639sQ18.P;
                    AB1 ab1N = c7639sQ18.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ18, c2527Yh1);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    if (!(c7639sQ18.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ18.f0();
                    if (c7639sQ18.O) {
                        c7639sQ18.m(c4643hD0);
                    } else {
                        c7639sQ18.o0();
                    }
                    Ve3.g(c7639sQ18, C4962iQ.f, mmA);
                    Ve3.g(c7639sQ18, C4962iQ.e, ab1N);
                    MP mp = C4962iQ.g;
                    if (c7639sQ18.O || !AbstractC2894ag3.b(c7639sQ18.Q(), Integer.valueOf(i4))) {
                        AbstractC6494o8.n(i4, c7639sQ18, i4, mp);
                    }
                    Ve3.g(c7639sQ18, C4962iQ.d, interfaceC3170bi1C);
                    ZA2 za2B0 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
                    C4506gi.a.a();
                    DA2.b(this.Q, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ18, 0, 0, 65530);
                    AbstractC4857i13.a(c7639sQ18, d.f(c2527Yh1, 4));
                    c7639sQ18.r(true);
                }
                return UG2.a;
            case 27:
                C7639sQ c7639sQ19 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ19.F()) {
                    c7639sQ19.V();
                } else {
                    DA2.b(this.Q, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ19, 0, 0, 131070);
                }
                return UG2.a;
            case 28:
                C7639sQ c7639sQ20 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ20.F()) {
                    c7639sQ20.V();
                } else {
                    DA2.b(this.Q, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ20, 0, 0, 131070);
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ21 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ21.F()) {
                    c7639sQ21.V();
                } else {
                    DA2.b(this.Q, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.Z.M(), c7639sQ21, 0, 0, 65534);
                }
                return UG2.a;
        }
    }
}
