package defpackage;

import com.getmaya.android.R;

/* JADX INFO: loaded from: classes.dex */
public final class Z90 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ C0835Ia0 R;
    public final /* synthetic */ InterfaceC0139Bi0 S;
    public final /* synthetic */ C8322uy1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Z90(int i, C0835Ia0 c0835Ia0, InterfaceC0139Bi0 interfaceC0139Bi0, C8322uy1 c8322uy1, int i2) {
        super(3);
        this.P = i2;
        this.Q = i;
        this.R = c0835Ia0;
        this.S = interfaceC0139Bi0;
        this.T = c8322uy1;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    String strI = AbstractC5952m63.i(R.string.settings_safety_ffeat_tg_face, c7639sQ);
                    boolean z = false;
                    int i = this.Q;
                    C0835Ia0 c0835Ia0 = this.R;
                    if (i >= 0 && c0835Ia0.a.getBoolean("touch_guard_face", false)) {
                        z = true;
                    }
                    AbstractC2904ai3.k(strI, z, new Y90(this.S, c0835Ia0, this.T, 0), AbstractC5952m63.i(R.string.settings_safety_ffeat_tg_face_sub, c7639sQ), null, false, "face_lock.touch_guard_face", c7639sQ, 1572864, 48);
                }
                break;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    String strI2 = AbstractC5952m63.i(R.string.settings_safety_ffeat_vg_face, c7639sQ2);
                    int i2 = this.Q;
                    C0835Ia0 c0835Ia1 = this.R;
                    boolean z2 = i2 >= 0 && c0835Ia1.a.getBoolean("guardian_face", false);
                    String strI3 = AbstractC5952m63.i(R.string.settings_safety_ffeat_vg_face_sub, c7639sQ2);
                    InterfaceC0139Bi0 interfaceC0139Bi0 = this.S;
                    C8322uy1 c8322uy1 = this.T;
                    AbstractC2904ai3.k(strI2, z2, new Y90(interfaceC0139Bi0, c0835Ia1, c8322uy1, 1), strI3, null, false, "face_lock.guard_face", c7639sQ2, 1572864, 48);
                    AbstractC2904ai3.f(null, c7639sQ2, 0);
                    AbstractC2904ai3.k(AbstractC5952m63.i(R.string.settings_safety_ffeat_vg_photo, c7639sQ2), i2 >= 0 && c0835Ia1.a.getBoolean("guardian_photo", true), new C2861aa0(c0835Ia1, c8322uy1, 0), AbstractC5952m63.i(R.string.settings_safety_ffeat_vg_photo_sub, c7639sQ2), null, false, "face_lock.guard_photo", c7639sQ2, 1572864, 48);
                }
                break;
        }
        return UG2.a;
    }
}
