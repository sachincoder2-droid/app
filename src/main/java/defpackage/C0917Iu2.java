package defpackage;

import com.getmaya.android.R;

/* JADX INFO: renamed from: Iu2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0917Iu2 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ AbstractC6168mv2 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0917Iu2(AbstractC6168mv2 abstractC6168mv2, int i) {
        super(3);
        this.P = i;
        this.Q = abstractC6168mv2;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else if (((C5900lv2) this.Q).c == 1) {
                    AbstractC4088f83.g(0, c7639sQ, AbstractC5952m63.i(R.string.system_tapsend_hint_too_short, c7639sQ));
                }
                break;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else if (((C5632kv2) this.Q).d == 1) {
                    AbstractC4088f83.g(0, c7639sQ2, AbstractC5952m63.i(R.string.system_tapsend_hint_too_short, c7639sQ2));
                }
                break;
        }
        return UG2.a;
    }
}
