package defpackage;

import com.getmaya.android.R;

/* JADX INFO: renamed from: r1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7262r1 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC6268nI Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ InterfaceC6123mk1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7262r1(InterfaceC6268nI interfaceC6268nI, String str, InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(0);
        this.P = i;
        this.Q = interfaceC6268nI;
        this.R = str;
        this.S = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                ((U9) this.Q).b(new C0950Jd(6, this.R, null));
                this.S.setValue(Integer.valueOf(R.string.a11y_result_copied));
                break;
            default:
                ((U9) this.Q).b(new C0950Jd(6, this.R, null));
                this.S.setValue(Boolean.TRUE);
                break;
        }
        return UG2.a;
    }
}
