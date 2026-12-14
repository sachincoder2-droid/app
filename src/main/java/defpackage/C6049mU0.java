package defpackage;

import com.getmaya.android.MainActivity;
import java.util.List;

/* JADX INFO: renamed from: mU0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6049mU0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ MainActivity S;
    public final /* synthetic */ List T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6049mU0(MainActivity mainActivity, List list, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = mainActivity;
        this.T = list;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6049mU0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6049mU0(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return AbstractC6920pi3.c(this.S.getApplicationContext(), this.T);
    }
}
