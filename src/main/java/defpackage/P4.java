package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* JADX INFO: loaded from: classes.dex */
public final class P4 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ S72 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ P4(S72 s72, int i) {
        super(3);
        this.P = i;
        this.Q = s72;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    AbstractC4321g13.d(this.Q, c7639sQ, 8);
                    AbstractC4857i13.a(c7639sQ, d.f(C2527Yh1.b, 24));
                }
                break;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    AbstractC2904ai3.a(AbstractC5952m63.i(R.string.settings_core_optional_image_note, c7639sQ2), null, EnumC4567gx.O, c7639sQ2, 384, 2);
                    AbstractC4857i13.a(c7639sQ2, d.f(C2527Yh1.b, 14));
                    AbstractC5297jf3.a(this.Q, c7639sQ2, 8);
                }
                break;
        }
        return UG2.a;
    }
}
