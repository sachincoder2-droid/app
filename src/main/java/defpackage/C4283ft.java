package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.ui.browser.BrowserActivity;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: ft, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4283ft extends HH0 implements InterfaceC0763Hi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4283ft(Object obj, Object obj2, Object obj3, int i) {
        super(4);
        this.P = i;
        this.Q = obj;
        this.R = obj2;
        this.S = obj3;
    }

    @Override // defpackage.InterfaceC0763Hi0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        String strA;
        long j;
        boolean z;
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        C6536oI c6536oI = C6300nQ.a;
        UG2 ug2 = UG2.a;
        Object obj5 = this.S;
        Object obj6 = this.R;
        Object obj7 = this.Q;
        switch (this.P) {
            case 0:
                GJ0 gj0 = (GJ0) obj;
                int iIntValue = ((Number) obj2).intValue();
                C7639sQ c7639sQ = (C7639sQ) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                int i = (iIntValue2 & 6) == 0 ? (c7639sQ.g(gj0) ? 4 : 2) | iIntValue2 : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i |= c7639sQ.e(iIntValue) ? 32 : 16;
                }
                if ((i & 147) == 146 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    C3747dt c3747dt = (C3747dt) ((List) obj7).get(iIntValue);
                    c7639sQ.b0(-660990954);
                    C1668Qa2 c1668Qa2E = XV.e(c3747dt.b());
                    if (c1668Qa2E == null || (strA = c1668Qa2E.a) == null) {
                        Set set = AbstractC6043mS2.a;
                        strA = AbstractC6043mS2.a(c3747dt.b());
                    }
                    Set set2 = BrowserActivity.q0;
                    BrowserActivity browserActivity = (BrowserActivity) obj6;
                    if (browserActivity.v(c3747dt)) {
                        C4506gi.a.a();
                        j = C4506gi.c().k;
                    } else {
                        C4506gi.a.a();
                        j = C4506gi.c().j;
                    }
                    float f = AbstractC7156qc1.d;
                    float f2 = AbstractC7156qc1.b;
                    AbstractC4743hb3.b(a.o(d.d(c2527Yh1, 1.0f), 0.0f, AbstractC7156qc1.a, 1), new C4595h3((Object) browserActivity, (Object) c3747dt, (InterfaceC0035Ai0) obj5, 8), null, 0L, new C8427vM(j), 0.0f, a.d(f, f2, 0.0f, f2, 4), ZF2.m(1589290409, c7639sQ, new C0858Ig(c3747dt, strA, browserActivity, 2)), c7639sQ, 14155782, 44);
                    c7639sQ.r(false);
                }
                break;
            case 1:
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                int iIntValue3 = ((Number) obj3).intValue();
                boolean zBooleanValue2 = ((Boolean) obj4).booleanValue();
                ((InterfaceC6123mk1) obj6).setValue(Boolean.FALSE);
                AbstractC5307jh3.q(1, (C8322uy1) obj5);
                AbstractC5030if3.f((WU) obj7, null, 0, new C4922iG((Integer) obj, zBooleanValue, iIntValue3, zBooleanValue2, null), 3);
                break;
            case 2:
                GJ0 gj1 = (GJ0) obj;
                int iIntValue4 = ((Number) obj2).intValue();
                C7639sQ c7639sQ2 = (C7639sQ) obj3;
                int iIntValue5 = ((Number) obj4).intValue();
                int i2 = (iIntValue5 & 6) == 0 ? iIntValue5 | (c7639sQ2.g(gj1) ? 4 : 2) : iIntValue5;
                if ((iIntValue5 & 48) == 0) {
                    i2 |= c7639sQ2.e(iIntValue4) ? 32 : 16;
                }
                if ((i2 & 147) == 146 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    C0854If c0854If = (C0854If) ((List) obj7).get(iIntValue4);
                    c7639sQ2.b0(-1834754273);
                    String str = c0854If.b;
                    boolean zContains = ((Set) obj6).contains(c0854If.a);
                    c7639sQ2.b0(1880482329);
                    InterfaceC0555Fi0 interfaceC0555Fi0 = (InterfaceC0555Fi0) obj5;
                    boolean zG = c7639sQ2.g(interfaceC0555Fi0) | c7639sQ2.g(c0854If);
                    Object objQ = c7639sQ2.Q();
                    if (zG || objQ == c6536oI) {
                        objQ = new C1562Pa0(23, (U7) interfaceC0555Fi0, c0854If);
                        c7639sQ2.l0(objQ);
                    }
                    c7639sQ2.r(false);
                    AbstractC2904ai3.k(str, zContains, (InterfaceC0139Bi0) objQ, null, a.o(c2527Yh1, 0.0f, 4, 1), false, "", c7639sQ2, 1597440, 40);
                    c7639sQ2.r(false);
                }
                break;
            case 3:
                GJ0 gj2 = (GJ0) obj;
                int iIntValue6 = ((Number) obj2).intValue();
                C7639sQ c7639sQ3 = (C7639sQ) obj3;
                int iIntValue7 = ((Number) obj4).intValue();
                int i3 = (iIntValue7 & 6) == 0 ? iIntValue7 | (c7639sQ3.g(gj2) ? 4 : 2) : iIntValue7;
                if ((iIntValue7 & 48) == 0) {
                    i3 |= c7639sQ3.e(iIntValue6) ? 32 : 16;
                }
                if ((i3 & 147) == 146 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    EnumC3218bu0 enumC3218bu0 = (EnumC3218bu0) ((List) obj7).get(iIntValue6);
                    c7639sQ3.b0(18159706);
                    z = enumC3218bu0 == ((EnumC3218bu0) obj6);
                    c7639sQ3.b0(139133997);
                    InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) obj5;
                    boolean zG2 = c7639sQ3.g(interfaceC0139Bi0) | c7639sQ3.g(enumC3218bu0);
                    Object objQ2 = c7639sQ3.Q();
                    if (zG2 || objQ2 == c6536oI) {
                        objQ2 = new C5806la1(13, interfaceC0139Bi0, enumC3218bu0);
                        c7639sQ3.l0(objQ2);
                    }
                    c7639sQ3.r(false);
                    AbstractC1128Kv1.g(enumC3218bu0, z, (InterfaceC0035Ai0) objQ2, c7639sQ3, 0);
                    c7639sQ3.r(false);
                }
                break;
            default:
                GJ0 gj3 = (GJ0) obj;
                int iIntValue8 = ((Number) obj2).intValue();
                C7639sQ c7639sQ4 = (C7639sQ) obj3;
                int iIntValue9 = ((Number) obj4).intValue();
                int i4 = (iIntValue9 & 6) == 0 ? iIntValue9 | (c7639sQ4.g(gj3) ? 4 : 2) : iIntValue9;
                if ((iIntValue9 & 48) == 0) {
                    i4 |= c7639sQ4.e(iIntValue8) ? 32 : 16;
                }
                if ((i4 & 147) == 146 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    EnumC1543Ov1 enumC1543Ov1 = (EnumC1543Ov1) ((List) obj7).get(iIntValue8);
                    c7639sQ4.b0(1656034455);
                    z = enumC1543Ov1 == ((EnumC1543Ov1) obj6);
                    c7639sQ4.b0(1993084046);
                    InterfaceC0139Bi0 interfaceC0139Bi1 = (InterfaceC0139Bi0) obj5;
                    boolean zG3 = c7639sQ4.g(interfaceC0139Bi1) | c7639sQ4.g(enumC1543Ov1);
                    Object objQ3 = c7639sQ4.Q();
                    if (zG3 || objQ3 == c6536oI) {
                        objQ3 = new C5806la1(15, (G3) interfaceC0139Bi1, enumC1543Ov1);
                        c7639sQ4.l0(objQ3);
                    }
                    c7639sQ4.r(false);
                    AbstractC1128Kv1.i(enumC1543Ov1, z, (InterfaceC0035Ai0) objQ3, c7639sQ4, 0);
                    c7639sQ4.r(false);
                }
                break;
        }
        return ug2;
    }
}
