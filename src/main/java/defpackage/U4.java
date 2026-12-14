package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class U4 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC6123mk1 Q;
    public final /* synthetic */ WU R;
    public final /* synthetic */ S72 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ U4(int i, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, S72 s72) {
        super(3);
        this.P = i;
        this.Q = interfaceC6123mk1;
        this.R = c3639dU;
        this.S = s72;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        boolean z;
        Object obj4;
        String str;
        int i = 4;
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        S72 s72 = this.S;
        InterfaceC6123mk1 interfaceC6123mk1 = this.Q;
        UG2 ug2 = UG2.a;
        WU wu = this.R;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    for (C5911ly1 c5911ly1 : AbstractC6820pM.i(new C5911ly1("slow", Integer.valueOf(R.string.settings_core_adv_typing_slow)), new C5911ly1("normal", Integer.valueOf(R.string.settings_core_adv_typing_normal)), new C5911ly1("fast", Integer.valueOf(R.string.settings_core_adv_typing_fast)))) {
                        String str2 = (String) c5911ly1.O;
                        int iIntValue = ((Number) c5911ly1.P).intValue();
                        InterfaceC6123mk1 interfaceC6123mk2 = this.Q;
                        boolean zB = AbstractC2894ag3.b(str2, (String) interfaceC6123mk2.getValue());
                        T4 t4 = new T4(str2, (C3639dU) wu, interfaceC6123mk2, this.S, 0);
                        JN jnM = ZF2.m(1792854933, c7639sQ, new C7524s(iIntValue, i));
                        float f = AbstractC8231ud0.a;
                        C4506gi c4506gi = C4506gi.a;
                        c4506gi.a();
                        long j = C4506gi.c().k;
                        c4506gi.a();
                        IH.d(zB, t4, jnM, null, false, null, null, null, AbstractC8231ud0.a(0L, 0L, j, C4506gi.c().p, c7639sQ, 3455), null, null, null, c7639sQ, 384, 0, 3832);
                    }
                }
                return ug2;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    EnumC3872eL1 enumC3872eL1 = EnumC3872eL1.P;
                    boolean zC = AbstractC5813lb3.c(enumC3872eL1, c7639sQ2);
                    c7639sQ2.b0(-611110556);
                    Object objQ = c7639sQ2.Q();
                    C6536oI c6536oI = C6300nQ.a;
                    if (objQ == c6536oI) {
                        objQ = T03.h(Boolean.FALSE, H53.Y);
                        c7639sQ2.l0(objQ);
                    }
                    InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objQ;
                    if (((Boolean) AbstractC6494o8.h(c7639sQ2, false, -611108641, interfaceC6123mk3)).booleanValue()) {
                        String strI = AbstractC5952m63.i(R.string.settings_core_maya_rename_title, c7639sQ2);
                        GB2 gb2C = CC2.c(enumC3872eL1);
                        GB2 gb2G = AbstractC5813lb3.g(c7639sQ2);
                        c7639sQ2.b0(-611096614);
                        Object objQ2 = c7639sQ2.Q();
                        if (objQ2 == c6536oI) {
                            objQ2 = new O91(interfaceC6123mk3, 26);
                            c7639sQ2.l0(objQ2);
                        }
                        c7639sQ2.r(false);
                        Ye3.b(strI, gb2C, gb2G, (InterfaceC0035Ai0) objQ2, c7639sQ2, 3072);
                    }
                    c7639sQ2.r(false);
                    InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
                    int i2 = c7639sQ2.P;
                    AB1 ab1N = c7639sQ2.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, c2527Yh1);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    if (!(c7639sQ2.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ2.f0();
                    if (c7639sQ2.O) {
                        c7639sQ2.m(c4643hD0);
                    } else {
                        c7639sQ2.o0();
                    }
                    Ve3.g(c7639sQ2, C4962iQ.f, interfaceC2611Zc1E);
                    Ve3.g(c7639sQ2, C4962iQ.e, ab1N);
                    MP mp = C4962iQ.g;
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i2))) {
                        AbstractC6494o8.n(i2, c7639sQ2, i2, mp);
                    }
                    Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C);
                    b bVar = b.a;
                    IH.i((String) interfaceC6123mk1.getValue(), new G3(13, (C3639dU) wu, interfaceC6123mk1, s72), d.d(c2527Yh1, 1.0f), zC, false, null, null, AbstractC7635sP.h, null, null, null, null, null, false, null, null, null, true, 0, 0, null, AbstractC2904ai3.n(c7639sQ2), c7639sQ2, 12583296, 12582912, 0, 1965936);
                    c7639sQ2.b0(-1415167067);
                    if (zC) {
                        z = false;
                    } else {
                        InterfaceC3170bi1 interfaceC3170bi1A = bVar.a();
                        c7639sQ2.b0(-1415161000);
                        Object objQ3 = c7639sQ2.Q();
                        if (objQ3 == c6536oI) {
                            objQ3 = new O91(interfaceC6123mk3, 27);
                            c7639sQ2.l0(objQ3);
                        }
                        c7639sQ2.r(false);
                        z = false;
                        AbstractC1837Rr.a(a.e(interfaceC3170bi1A, false, null, null, (InterfaceC0035Ai0) objQ3, 7), c7639sQ2, 0);
                    }
                    c7639sQ2.r(z);
                    c7639sQ2.r(true);
                }
                return ug2;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    S72.g.getClass();
                    Iterator it = C3809e62.e().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object next = it.next();
                            if (AbstractC2894ag3.b(((C5911ly1) next).O, (String) interfaceC6123mk1.getValue())) {
                                obj4 = next;
                            }
                        } else {
                            obj4 = null;
                        }
                    }
                    C5911ly1 c5911ly2 = (C5911ly1) obj4;
                    if (c5911ly2 == null || (str = (String) c5911ly2.P) == null) {
                        str = (String) interfaceC6123mk1.getValue();
                    }
                    S72.g.getClass();
                    AbstractC4510gi3.g(str, C3809e62.e(), new G3(14, (C3639dU) wu, interfaceC6123mk1, s72), c7639sQ3, 64);
                }
                return ug2;
            case 3:
                C7639sQ c7639sQ4 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    AbstractC2904ai3.k(AbstractC5952m63.i(R.string.settings_core_maya_memory_auto, c7639sQ4), ((Boolean) interfaceC6123mk1.getValue()).booleanValue(), new G3(15, (C3639dU) wu, interfaceC6123mk1, s72), ((Boolean) interfaceC6123mk1.getValue()).booleanValue() ? PU1.c(c7639sQ4, -1760310306, R.string.settings_core_maya_memory_auto_on, c7639sQ4, false) : PU1.c(c7639sQ4, -1760207107, R.string.settings_core_maya_memory_auto_off, c7639sQ4, false), null, false, "maya.memory_auto", c7639sQ4, 1572864, 48);
                    AbstractC2904ai3.a(AbstractC7896tN0.h(c2527Yh1, 12, c7639sQ4, R.string.settings_core_maya_memory_note, c7639sQ4), null, null, c7639sQ4, 0, 6);
                }
                return ug2;
            case 4:
                C7639sQ c7639sQ5 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    C3809e62 c3809e62 = S72.g;
                    String str3 = (String) interfaceC6123mk1.getValue();
                    c3809e62.getClass();
                    String str4 = C3809e62.g(str3).b;
                    List<QH0> list = S72.S0;
                    ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
                    for (QH0 qh0 : list) {
                        arrayList.add(new C5911ly1(qh0.a, qh0.b));
                    }
                    AbstractC4510gi3.g(str4, arrayList, new G3(16, (C3639dU) wu, interfaceC6123mk1, s72), c7639sQ5, 64);
                }
                return ug2;
            case 5:
                C7639sQ c7639sQ6 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    S72.g.getClass();
                    for (C5911ly1 c5911ly3 : S72.T0) {
                        String str5 = (String) c5911ly3.O;
                        String str6 = (String) c5911ly3.P;
                        InterfaceC6123mk1 interfaceC6123mk4 = this.Q;
                        IH.d(AbstractC2894ag3.b(str5, (String) interfaceC6123mk4.getValue()), new T4(str5, (C3639dU) wu, interfaceC6123mk4, this.S, 1), ZF2.m(-449958829, c7639sQ6, new GA1(4, str5, str6)), null, false, null, null, null, AbstractC4510gi3.i(c7639sQ6), null, null, null, c7639sQ6, 384, 0, 3832);
                    }
                }
                return ug2;
            case 6:
                C7639sQ c7639sQ7 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ7.F()) {
                    c7639sQ7.V();
                } else {
                    AbstractC3956ef0.a(null, AbstractC8255ui.g(8), AbstractC8255ui.g(4), 0, 0, null, ZF2.m(2006437277, c7639sQ7, new U4(5, (C3639dU) wu, interfaceC6123mk1, s72)), c7639sQ7, 1573296, 57);
                }
                return ug2;
            case 7:
                C7639sQ c7639sQ8 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ8.F()) {
                    c7639sQ8.V();
                } else {
                    IH.i((String) interfaceC6123mk1.getValue(), new G3(17, (C3639dU) wu, interfaceC6123mk1, s72), d.d(c2527Yh1, 1.0f), false, false, null, null, AbstractC7635sP.c, null, null, null, null, null, false, null, new C9476zG0(0, null, 4, 0, 123), null, true, 0, 0, null, AbstractC2904ai3.n(c7639sQ8), c7639sQ8, 12583296, 12779520, 0, 1933176);
                }
                return ug2;
            default:
                C7639sQ c7639sQ9 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ9.F()) {
                    c7639sQ9.V();
                } else {
                    S72.g.getClass();
                    for (C5911ly1 c5911ly4 : S72.Q0) {
                        String str7 = (String) c5911ly4.O;
                        String str8 = (String) c5911ly4.P;
                        InterfaceC6123mk1 interfaceC6123mk5 = this.Q;
                        IH.d(AbstractC2894ag3.b(str7, (String) interfaceC6123mk5.getValue()), new T4(str7, (C3639dU) wu, interfaceC6123mk5, this.S, 2), ZF2.m(-430417707, c7639sQ9, new C2237Vn(str8, 21)), null, false, null, null, null, AbstractC4510gi3.i(c7639sQ9), null, null, null, c7639sQ9, 384, 0, 3832);
                    }
                }
                return ug2;
        }
    }
}
