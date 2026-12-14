package defpackage;

import android.content.Context;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: aC1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2766aC1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ List S;
    public final /* synthetic */ String T;
    public final /* synthetic */ EnumC4104fC1 U;
    public final /* synthetic */ GB2 V;
    public final /* synthetic */ Context W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2766aC1(List list, String str, EnumC4104fC1 enumC4104fC1, GB2 gb2, Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = list;
        this.T = str;
        this.U = enumC4104fC1;
        this.V = gb2;
        this.W = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2766aC1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2766aC1(this.S, this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C2129Um c2129Um = C2129Um.a;
        String str = this.U.O;
        for (C3724dn c3724dn : C2129Um.c(this.S, this.T, str, this.V)) {
            ConcurrentHashMap concurrentHashMap = AbstractC7740sn.a;
            LinkedHashSet linkedHashSetD = AbstractC7740sn.d(this.W, c3724dn);
            if (AbstractC7740sn.e(linkedHashSetD)) {
                return new C8486va2(c3724dn, linkedHashSetD);
            }
        }
        return null;
    }
}
