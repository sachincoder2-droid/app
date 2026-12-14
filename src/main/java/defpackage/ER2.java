package defpackage;

import com.getmaya.android.R;
import com.getmaya.android.ui.facelock.WatchmanActivity;

/* JADX INFO: loaded from: classes.dex */
public final class ER2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ WatchmanActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ER2(WatchmanActivity watchmanActivity, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = watchmanActivity;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ER2 er2 = (ER2) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        er2.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new ER2(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Integer num;
        Object value;
        Gg3.i(obj);
        C9561zb0 c9561zb0 = C9561zb0.a;
        C9561zb0.e(this.S.getApplicationContext());
        this.S.l0 = C9561zb0.c();
        if (AbstractC4986iW.d(this.S, "android.permission.CAMERA") != 0) {
            num = new Integer(R.string.settings_safety_watchman_need_camera);
        } else {
            C3669db0 c3669db0 = AbstractC6078mb0.a;
            if (AbstractC6078mb0.g(this.S.getApplicationContext())) {
                num = Q90.m.b(this.S.getApplicationContext()) == null ? new Integer(R.string.settings_safety_lock_engine_failed) : null;
            } else {
                AbstractC6078mb0.c(this.S.getApplicationContext());
                num = new Integer(R.string.settings_safety_watchman_model_downloading);
            }
        }
        C2544Yl2 c2544Yl2 = this.S.i0;
        do {
            value = c2544Yl2.getValue();
        } while (!c2544Yl2.h(value, C9522zR2.a((C9522zR2) value, num == null ? R.string.settings_safety_watchman_watching : R.string.settings_safety_watchman_cant_watch, 0, null, 0, num, 14)));
        return UG2.a;
    }
}
