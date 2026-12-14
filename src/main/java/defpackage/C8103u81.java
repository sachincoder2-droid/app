package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: u81, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8103u81 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ MayaForegroundService Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8103u81(MayaForegroundService mayaForegroundService, int i) {
        super(0);
        this.P = i;
        this.Q = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                GD0 gd0 = MayaForegroundService.T5;
                this.Q.A3();
                return UG2.a;
            case 1:
                return this.Q.S3.a.a3;
            case 2:
                GD0 gd1 = MayaForegroundService.T5;
                this.Q.H3();
                return UG2.a;
            case 3:
                return this.Q.T1;
            case 4:
                return C7945tZ1.e.l(this.Q.getApplicationContext());
            case 5:
                MayaForegroundService mayaForegroundService = this.Q;
                return new C5503kR2(mayaForegroundService.getApplicationContext(), mayaForegroundService.O, new C1682Qe0(mayaForegroundService, null, 4));
            default:
                return new ET2(this.Q.getApplicationContext());
        }
    }
}
