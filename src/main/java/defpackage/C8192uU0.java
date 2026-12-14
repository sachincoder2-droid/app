package defpackage;

import com.getmaya.android.MainActivity;

/* JADX INFO: renamed from: uU0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8192uU0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ MainActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8192uU0(MainActivity mainActivity, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = mainActivity;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8192uU0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8192uU0(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C3639dU c3639dU = AbstractC7065qG0.a;
        return AbstractC7065qG0.e(this.S.getApplicationContext());
    }
}
