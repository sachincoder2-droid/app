package defpackage;

import com.getmaya.android.tapsend.TapShareActivity;

/* JADX INFO: renamed from: uv2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8311uv2 extends AbstractC4710hU {
    public WM0 R;
    public /* synthetic */ Object S;
    public final /* synthetic */ TapShareActivity T;
    public int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8311uv2(TapShareActivity tapShareActivity, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.T = tapShareActivity;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.S = obj;
        this.U |= Integer.MIN_VALUE;
        return TapShareActivity.l(this, null, this.T);
    }
}
