package defpackage;

import com.getmaya.android.R;
import java.util.List;

/* JADX INFO: renamed from: rJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7343rJ extends HH0 implements InterfaceC0763Hi0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ long Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7343rJ(long j, InterfaceC6123mk1 interfaceC6123mk1, String str, InterfaceC6123mk1 interfaceC6123mk2, C5468kJ c5468kJ, InterfaceC6123mk1 interfaceC6123mk3) {
        super(4);
        this.Q = j;
        this.R = interfaceC6123mk1;
        this.U = str;
        this.S = interfaceC6123mk2;
        this.V = c5468kJ;
        this.T = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0763Hi0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) throws Throwable {
        int i;
        switch (this.P) {
            case 0:
                int iIntValue = ((Number) obj2).intValue();
                C7639sQ c7639sQ = (C7639sQ) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                if ((iIntValue2 & 112) == 0) {
                    iIntValue2 |= c7639sQ.e(iIntValue) ? 32 : 16;
                }
                if ((iIntValue2 & 721) == 144 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    InterfaceC6123mk1 interfaceC6123mk1 = this.R;
                    C3060bJ c3060bJ = (C3060bJ) ((List) interfaceC6123mk1.getValue()).get(iIntValue);
                    boolean z = !c3060bJ.b && iIntValue == AbstractC6820pM.f((List) interfaceC6123mk1.getValue());
                    boolean z2 = !c3060bJ.b;
                    c7639sQ.b0(1866966928);
                    String strJ = c3060bJ.d.isEmpty() ? "" : AbstractC5952m63.j(R.string.toolsui_code_attached, new Object[]{AbstractC6552oM.Q(c3060bJ.d, ", ", null, null, null, 62)}, c7639sQ);
                    c7639sQ.r(false);
                    Sg3.b(z2, c3060bJ.c, this.Q, strJ, false, ZF2.m(-407528873, c7639sQ, new C7076qJ(z, (String) this.U, this.Q, this.S, (C5468kJ) this.V, (InterfaceC6123mk1) this.T)), c7639sQ, 196608, 16);
                }
                break;
            default:
                GJ0 gj0 = (GJ0) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                C7639sQ c7639sQ2 = (C7639sQ) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                if ((iIntValue4 & 6) == 0) {
                    i = (c7639sQ2.g(gj0) ? 4 : 2) | iIntValue4;
                } else {
                    i = iIntValue4;
                }
                if ((iIntValue4 & 48) == 0) {
                    i |= c7639sQ2.e(iIntValue3) ? 32 : 16;
                }
                if ((i & 147) == 146 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    J91 j91 = (J91) ((List) this.T).get(iIntValue3);
                    c7639sQ2.b0(1149238767);
                    C7081qK0 c7081qK0 = new C7081qK0((C4724hX1) this.U, j91, (C2628Zg2) this.V, 7);
                    c7639sQ2.b0(1976746733);
                    boolean zG = c7639sQ2.g(j91);
                    Object objQ = c7639sQ2.Q();
                    C6536oI c6536oI = C6300nQ.a;
                    if (zG || objQ == c6536oI) {
                        objQ = new L91(j91, this.R, 0);
                        c7639sQ2.l0(objQ);
                    }
                    InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) objQ;
                    c7639sQ2.r(false);
                    c7639sQ2.b0(1976748366);
                    boolean zG2 = c7639sQ2.g(j91);
                    Object objQ2 = c7639sQ2.Q();
                    if (zG2 || objQ2 == c6536oI) {
                        objQ2 = new L91(j91, this.S, 1);
                        c7639sQ2.l0(objQ2);
                    }
                    c7639sQ2.r(false);
                    AbstractC9137y03.d(j91, this.Q, c7081qK0, interfaceC0035Ai0, (InterfaceC0035Ai0) objQ2, c7639sQ2, 0);
                    c7639sQ2.r(false);
                }
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7343rJ(List list, long j, C4724hX1 c4724hX1, C2628Zg2 c2628Zg2, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2) {
        super(4);
        this.T = list;
        this.Q = j;
        this.U = c4724hX1;
        this.V = c2628Zg2;
        this.R = interfaceC6123mk1;
        this.S = interfaceC6123mk2;
    }
}
