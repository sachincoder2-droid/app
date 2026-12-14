package defpackage;

import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.ui.browser.BrowserActivity;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: w1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8602w1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8602w1(int i, SJ0 sj0, Object obj) {
        super(2);
        this.P = 23;
        this.R = sj0;
        this.Q = i;
        this.S = obj;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        UG2 ug2 = UG2.a;
        Object obj3 = this.R;
        Object obj4 = this.S;
        int i = this.Q;
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                AbstractC4088f83.i((EnumC6721p) obj3, (EnumC4043f) obj4, (C7639sQ) obj, Gf3.e(i | 1));
                break;
            case 1:
                ((Number) obj2).intValue();
                G83.c((CC0) obj3, (InterfaceC0035Ai0) obj4, (C7639sQ) obj, Gf3.e(i | 1));
                break;
            case 2:
                ((Number) obj2).intValue();
                W83.a((C5) obj3, (InterfaceC3170bi1) obj4, (C7639sQ) obj, Gf3.e(i | 1));
                break;
            case 3:
                ((Number) obj2).intValue();
                AndroidCompositionLocals_androidKt.a((C6608oa) obj3, (InterfaceC0555Fi0) obj4, (C7639sQ) obj, Gf3.e(i | 1));
                break;
            case 4:
                ((Number) obj2).intValue();
                AbstractC1158Ld.a((C0950Jd) obj3, (List) obj4, (C7639sQ) obj, Gf3.e(i | 1));
                break;
            case 5:
                ((Number) obj2).intValue();
                AbstractC4207fb3.f((EnumC0627Ga0) obj3, (InterfaceC0139Bi0) obj4, (C7639sQ) obj, Gf3.e(i | 1));
                break;
            case 6:
                ((Number) obj2).intValue();
                AbstractC4207fb3.j((EnumC0338Dg) obj3, (InterfaceC0139Bi0) obj4, (C7639sQ) obj, Gf3.e(i | 1));
                break;
            case 7:
                ((Number) obj2).intValue();
                int iE = Gf3.e(i | 1);
                Set set = BrowserActivity.q0;
                ((BrowserActivity) obj3).m((InterfaceC0035Ai0) obj4, (C7639sQ) obj, iE);
                break;
            case 8:
                ((Number) obj2).intValue();
                AbstractC6106mg3.a((InterfaceC3170bi1) obj3, (InterfaceC0139Bi0) obj4, (C7639sQ) obj, Gf3.e(i | 1));
                break;
            case 9:
                ((Number) obj2).intValue();
                AbstractC8785wg3.b((C7147qa2) obj3, (InterfaceC3170bi1) obj4, (C7639sQ) obj, Gf3.e(i | 1));
                break;
            case 10:
                ((Number) obj2).intValue();
                AbstractC5307jh3.c((LE) obj3, (String) obj4, (C7639sQ) obj, Gf3.e(i | 1));
                break;
            case 11:
                ((Number) obj2).intValue();
                AbstractC5307jh3.e((PE) obj3, (NE) obj4, (C7639sQ) obj, Gf3.e(i | 1));
                break;
            case 12:
                ((Number) obj2).intValue();
                ((JN) obj3).e(obj4, (C7639sQ) obj, Gf3.e(i) | 1);
                break;
            case TYPE_UINT32_VALUE:
                ((Number) obj2).intValue();
                JM1[] jm1Arr = (JM1[]) obj3;
                AbstractC4242fi3.b((JM1[]) Arrays.copyOf(jm1Arr, jm1Arr.length), (InterfaceC0555Fi0) obj4, (C7639sQ) obj, Gf3.e(i | 1));
                break;
            case TYPE_ENUM_VALUE:
                ((Number) obj2).intValue();
                AbstractC4242fi3.a((JM1) obj3, (InterfaceC0555Fi0) obj4, (C7639sQ) obj, Gf3.e(i | 1));
                break;
            case TYPE_SFIXED32_VALUE:
                ((Number) obj2).intValue();
                ((VT) obj3).a((PT) obj4, (C7639sQ) obj, Gf3.e(i | 1));
                break;
            case 16:
                ((Number) obj2).intValue();
                C4901iA2 c4901iA2 = (C4901iA2) obj3;
                PU0.c(c4901iA2, (JN) ((InterfaceC0555Fi0) obj4), (C7639sQ) obj, Gf3.e(i | 1));
                break;
            case TYPE_SINT32_VALUE:
                ((Number) obj2).intValue();
                C7811t32 c7811t32 = (C7811t32) obj3;
                PU0.b(c7811t32, (JN) ((InterfaceC0555Fi0) obj4), (C7639sQ) obj, Gf3.e(i | 1));
                break;
            case TYPE_SINT64_VALUE:
                ((Number) obj2).intValue();
                AbstractC4321g13.c((C2628Zg2) ((List) obj3), (List) ((Collection) obj4), (C7639sQ) obj, Gf3.e(i | 1));
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                ((Number) obj2).intValue();
                A73.a((InterfaceC0139Bi0) obj3, (InterfaceC0139Bi0) obj4, (C7639sQ) obj, Gf3.e(i | 1));
                break;
            case 20:
                ((Number) obj2).intValue();
                AbstractC2190Vb0.a((InterfaceC0035Ai0) obj3, (InterfaceC0555Fi0) obj4, (C7639sQ) obj, Gf3.e(i | 1));
                break;
            case 21:
                ((Number) obj2).intValue();
                InterfaceC3170bi1 interfaceC3170bi1 = (InterfaceC3170bi1) obj3;
                AbstractC7956tb3.a(interfaceC3170bi1, (JN) ((InterfaceC0659Gi0) obj4), (C7639sQ) obj, Gf3.e(i | 1));
                break;
            case 22:
                ((Number) obj2).intValue();
                AbstractC2670Zr0.f((NR2) obj3, (EnumC6382ni1) obj4, (C7639sQ) obj, Gf3.e(i | 1));
                break;
            case 23:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    ((SJ0) obj3).c(i, obj4, c7639sQ, 0);
                }
                break;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                ((Number) obj2).intValue();
                Th3.g((GP0) obj3, (InterfaceC3170bi1) obj4, (C7639sQ) obj, Gf3.e(i | 1));
                break;
            case 25:
                ((Number) obj2).intValue();
                C3644dV0 c3644dV0 = (C3644dV0) obj3;
                AbstractC9264yU0.a(c3644dV0, (HV0) ((InterfaceC0555Fi0) obj4), (C7639sQ) obj, Gf3.e(i | 1));
                break;
            case 26:
                ((Number) obj2).intValue();
                AbstractC9264yU0.m((EnumC9099xr2) obj3, (InterfaceC0139Bi0) obj4, (C7639sQ) obj, Gf3.e(i | 1));
                break;
            case 27:
                ((Number) obj2).intValue();
                AbstractC5257jX0.j((XS) obj3, (InterfaceC0139Bi0) obj4, (C7639sQ) obj, Gf3.e(i | 1));
                break;
            case 28:
                ((Number) obj2).intValue();
                AbstractC8331v01.k((C4665hI2) obj3, (String) obj4, (C7639sQ) obj, Gf3.e(i | 1));
                break;
            default:
                ((Number) obj2).intValue();
                String str = (String) obj3;
                AbstractC8746wY2.b(str, (BZ0) ((InterfaceC0139Bi0) obj4), (C7639sQ) obj, Gf3.e(i | 1));
                break;
        }
        return ug2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8602w1(Object obj, Object obj2, int i, int i2) {
        super(2);
        this.P = i2;
        this.R = obj;
        this.S = obj2;
        this.Q = i;
    }
}
