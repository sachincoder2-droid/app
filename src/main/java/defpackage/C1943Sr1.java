package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: Sr1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1943Sr1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C3211bs1 U;
    public final /* synthetic */ long V;
    public final /* synthetic */ long W;
    public final /* synthetic */ List X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1943Sr1(C3211bs1 c3211bs1, long j, long j2, ArrayList arrayList, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c3211bs1;
        this.V = j;
        this.W = j2;
        this.X = arrayList;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1943Sr1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C1943Sr1 c1943Sr1 = new C1943Sr1(this.U, this.V, this.W, (ArrayList) this.X, interfaceC4174fU);
        c1943Sr1.T = obj;
        return c1943Sr1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Object objD;
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                List list = this.X;
                this.S = 1;
                objD = AbstractC6622oc3.d((ArrayList) list, this);
                if (objD == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
                objD = obj;
            }
            nu1 = (List) objD;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        List list2 = (List) nu1;
        UG2 ug2 = UG2.a;
        if (list2 == null) {
            return ug2;
        }
        if (!list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (!(((AbstractC4250fk2) it.next()) instanceof C3447ck2)) {
                    return ug2;
                }
            }
        }
        long jLongValue = ((Number) this.U.i.a()).longValue() - this.V;
        double dG = this.U.r;
        C3211bs1 c3211bs1 = this.U;
        long j = this.W;
        if (j > 0 && jLongValue > 0) {
            dG = AbstractC9316yf3.g((AbstractC9316yf3.g(jLongValue / j, 0.6d, 4.0d) * 0.3d) + (dG * 0.7d), 0.6d, 4.0d);
        }
        c3211bs1.r = dG;
        C3211bs1 c3211bs2 = this.U;
        InterfaceC0139Bi0 interfaceC0139Bi0 = c3211bs2.j;
        long j2 = this.W;
        String str = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{new Double(c3211bs2.r)}, 1));
        StringBuilder sbA = AbstractC2868ab2.a(j2, "TTS hunter-ondevice pace predicted_ms=", " took_ms=");
        sbA.append(jLongValue);
        sbA.append(" factor=");
        sbA.append(str);
        interfaceC0139Bi0.k(sbA.toString());
        return ug2;
    }
}
