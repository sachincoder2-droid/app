package defpackage;

import android.content.Context;
import java.io.File;

/* JADX INFO: renamed from: Zm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2649Zm extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2649Zm(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2649Zm) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2649Zm(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C3456cn c3456cn = C3456cn.a;
        String str = Bb3.k(new File(this.S.getFilesDir(), "avatar_catalog.json"), C3673dc.r0).a;
        if (str == null) {
            return null;
        }
        C2129Um c2129Um = C2129Um.a;
        return C2129Um.f(str);
    }
}
