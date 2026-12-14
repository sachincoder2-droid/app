package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class N81 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ MayaForegroundService S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N81(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((N81) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new N81(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C3639dU c3639dU = AbstractC7065qG0.a;
        MayaForegroundService mayaForegroundService = this.S;
        AbstractC9204yF0 abstractC9204yF0E = AbstractC7065qG0.e(mayaForegroundService.getApplicationContext());
        long j = mayaForegroundService.getApplicationContext().getApplicationContext().getSharedPreferences("maya_key_standing", 0).getLong("told_at", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = true;
        if (j > 0) {
            long j2 = jCurrentTimeMillis - j;
            z = j2 < 0 || j2 >= 43200000;
        }
        return new C5911ly1(abstractC9204yF0E, Boolean.valueOf(z));
    }
}
