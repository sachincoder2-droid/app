package defpackage;

import com.getmaya.android.R;

/* JADX INFO: loaded from: classes.dex */
public final class LW2 implements InterfaceC7907tQ, InterfaceC5485kN0 {
    public final C6608oa O;
    public final InterfaceC7907tQ P;
    public boolean Q;
    public C6825pN0 R;
    public InterfaceC0555Fi0 S = SP.a;

    public LW2(C6608oa c6608oa, C8979xQ c8979xQ) {
        this.O = c6608oa;
        this.P = c8979xQ;
    }

    @Override // defpackage.InterfaceC7907tQ
    public final void a() {
        if (!this.Q) {
            this.Q = true;
            this.O.getView().setTag(R.id.wrapped_composition_tag, null);
            C6825pN0 c6825pN0 = this.R;
            if (c6825pN0 != null) {
                c6825pN0.f(this);
            }
        }
        this.P.a();
    }

    @Override // defpackage.InterfaceC7907tQ
    public final void b(InterfaceC0555Fi0 interfaceC0555Fi0) {
        this.O.setOnViewTreeOwnersAvailable(new C2080Tz2(18, this, interfaceC0555Fi0));
    }

    @Override // defpackage.InterfaceC5485kN0
    public final void w(InterfaceC6289nN0 interfaceC6289nN0, EnumC3077bN0 enumC3077bN0) {
        if (enumC3077bN0 == EnumC3077bN0.ON_DESTROY) {
            a();
        } else {
            if (enumC3077bN0 != EnumC3077bN0.ON_CREATE || this.Q) {
                return;
            }
            b(this.S);
        }
    }
}
