package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: tY1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7941tY1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ WK1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7941tY1(Context context, WK1 wk1, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = wk1;
        this.V = interfaceC6123mk1;
        this.W = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7941tY1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7941tY1(this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C5109iz c5109iz;
        XU xu = XU.O;
        int i = this.S;
        Context context = this.T;
        if (i == 0) {
            Gg3.i(obj);
            GD0 gd0 = MayaForegroundService.T5;
            String str = (String) this.V.getValue();
            this.S = 1;
            obj = gd0.A(this, context, str);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            GD0 gd1 = MayaForegroundService.T5;
            GK1 surfaceProvider = this.U.getSurfaceProvider();
            MayaForegroundService mayaForegroundService = MayaForegroundService.z6;
            if (mayaForegroundService != null && (c5109iz = mayaForegroundService.T) != null) {
                c5109iz.o = surfaceProvider;
                HK1 hk1 = c5109iz.i;
                if (hk1 != null) {
                    hk1.E(surfaceProvider);
                }
            }
        } else {
            this.W.setValue(AbstractC8765wc3.h(context, R.string.shell_scan_camera_busy, new Object[0]));
        }
        return UG2.a;
    }
}
