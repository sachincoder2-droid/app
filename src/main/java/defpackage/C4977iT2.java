package defpackage;

import java.util.ArrayList;

/* JADX INFO: renamed from: iT2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4977iT2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ ET2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4977iT2(ET2 et2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = et2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4977iT2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C4977iT2 c4977iT2 = new C4977iT2(this.T, interfaceC4174fU);
        c4977iT2.S = obj;
        return c4977iT2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [NU1] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.ArrayList] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        ?? nu1;
        Gg3.i(obj);
        try {
            ArrayList<FS> arrayListA = AbstractC6652oi3.a(this.T.a);
            nu1 = new ArrayList(AbstractC7088qM.r(arrayListA, 10));
            for (FS fs : arrayListA) {
                nu1.add(new C6699ou1(fs.a, fs.b));
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return nu1 instanceof NU1 ? Q50.O : nu1;
    }
}
