package defpackage;

import java.util.Map;

/* JADX INFO: renamed from: bg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3158bg extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String S;
    public final /* synthetic */ C6102mg T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3158bg(C6102mg c6102mg, InterfaceC4174fU interfaceC4174fU, String str) {
        super(2, interfaceC4174fU);
        this.S = str;
        this.T = c6102mg;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3158bg) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3158bg(this.T, interfaceC4174fU, this.S);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Boolean boolValueOf;
        Gg3.i(obj);
        Map map = AbstractC2213Vh.a;
        String strA = AbstractC2213Vh.a(this.S);
        C6102mg c6102mg = this.T;
        synchronized (c6102mg.c) {
            c6102mg.e();
            boolean z = c6102mg.f.remove(strA) != null;
            if (z) {
                c6102mg.f();
            }
            boolValueOf = Boolean.valueOf(z);
        }
        return boolValueOf;
    }
}
