package defpackage;

import com.getmaya.android.MainActivity;
import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: qU0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7121qU0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ MainActivity Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7121qU0(MainActivity mainActivity, int i) {
        super(0);
        this.P = i;
        this.Q = mainActivity;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        UG2 ug2 = UG2.a;
        MainActivity mainActivity = this.Q;
        switch (this.P) {
            case 0:
                C7324rE0 c7324rE0 = MainActivity.n0;
                mainActivity.p();
                break;
            default:
                C7324rE0 c7324rE1 = MainActivity.n0;
                mainActivity.getClass();
                EnumC5004ia1 enumC5004ia1 = (EnumC5004ia1) MayaForegroundService.k6.O.getValue();
                if (enumC5004ia1 == EnumC5004ia1.O || enumC5004ia1 == EnumC5004ia1.S) {
                    mainActivity.m0 = true;
                    mainActivity.p();
                }
                break;
        }
        return ug2;
    }
}
