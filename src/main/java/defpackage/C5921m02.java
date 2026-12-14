package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: m02, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5921m02 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ C7260r02 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5921m02(C7260r02 c7260r02, String str, String str2, String str3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c7260r02;
        this.U = str;
        this.V = str2;
        this.W = str3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5921m02) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C5921m02 c5921m02 = new C5921m02(this.T, this.U, this.V, this.W, interfaceC4174fU);
        c5921m02.S = obj;
        return c5921m02;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        C7260r02 c7260r02 = this.T;
        String str = this.U;
        String str2 = this.V;
        String str3 = this.W;
        try {
            C7461rk0 c7461rk0 = new C7461rk0(S72.g.d(c7260r02.a).f(), null, 0, false, false, 62);
            List listSingletonList = Collections.singletonList(str3);
            boolean z = c7461rk0.c;
            nu1 = c7461rk0.b(c7461rk0.a(str, str2, listSingletonList, z), AbstractC8755wa3.a(str, listSingletonList.size(), str2), z ? c7461rk0.a(str, str2, listSingletonList, false) : null);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            return null;
        }
        return nu1;
    }
}
