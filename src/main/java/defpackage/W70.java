package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class W70 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ V70 Q;
    public final /* synthetic */ InterfaceC6123mk1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ W70(V70 v70, InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(1);
        this.P = i;
        this.Q = v70;
        this.R = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool.booleanValue();
                this.R.setValue(bool);
                this.Q.d(zBooleanValue);
                GD0 gd0 = MayaForegroundService.T5;
                MayaForegroundService mayaForegroundService = MayaForegroundService.z6;
                if (mayaForegroundService != null) {
                    mayaForegroundService.A3();
                }
                break;
            case 1:
                Boolean bool2 = (Boolean) obj;
                boolean zBooleanValue2 = bool2.booleanValue();
                this.R.setValue(bool2);
                AbstractC6494o8.p(this.Q.a, "_speak_asleep", zBooleanValue2);
                break;
            default:
                Boolean bool3 = (Boolean) obj;
                boolean zBooleanValue3 = bool3.booleanValue();
                this.R.setValue(bool3);
                AbstractC6494o8.p(this.Q.a, "_speak_when_silent", zBooleanValue3);
                break;
        }
        return UG2.a;
    }
}
