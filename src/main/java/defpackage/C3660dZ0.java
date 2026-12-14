package defpackage;

import com.getmaya.android.MainActivity;

/* JADX INFO: renamed from: dZ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3660dZ0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ boolean S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3660dZ0(InterfaceC4174fU interfaceC4174fU, String str, boolean z) {
        super(2, interfaceC4174fU);
        this.S = z;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C3660dZ0 c3660dZ0 = (C3660dZ0) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c3660dZ0.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3660dZ0(interfaceC4174fU, this.T, this.S);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C7324rE0 c7324rE0 = MainActivity.n0;
        MainActivity.r0 = this.S ? "app_lock_panel" : this.T;
        return UG2.a;
    }
}
