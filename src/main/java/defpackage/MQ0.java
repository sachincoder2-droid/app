package defpackage;

import android.location.LocationManager;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final class MQ0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ LocationManager U;
    public final /* synthetic */ String V;
    public final /* synthetic */ QQ0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MQ0(LocationManager locationManager, String str, QQ0 qq0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = locationManager;
        this.V = str;
        this.W = qq0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((MQ0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        MQ0 mq0 = new MQ0(this.U, this.V, this.W, interfaceC4174fU);
        mq0.T = obj;
        return mq0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            WU wu = (WU) this.T;
            this.T = wu;
            LocationManager locationManager = this.U;
            String str = this.V;
            QQ0 qq0 = this.W;
            this.S = 1;
            C2181Uz c2181Uz = new C2181Uz(1, AbstractC3162bg3.d(this));
            c2181Uz.w();
            LQ0 lq0 = new LQ0(qq0, c2181Uz, locationManager);
            locationManager.requestLocationUpdates(str, 0L, 0.0f, lq0, Looper.getMainLooper());
            c2181Uz.y(new C1562Pa0(wu, locationManager, lq0));
            obj = c2181Uz.u();
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return obj;
    }
}
