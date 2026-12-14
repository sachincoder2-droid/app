package defpackage;

import com.getmaya.android.ui.facelock.WatchmanActivity;

/* JADX INFO: loaded from: classes.dex */
public final class HR2 extends AbstractC4710hU {
    public /* synthetic */ Object R;
    public final /* synthetic */ WatchmanActivity S;
    public int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HR2(WatchmanActivity watchmanActivity, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.S = watchmanActivity;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.R = obj;
        this.T |= Integer.MIN_VALUE;
        return WatchmanActivity.n(this.S, null, null, this);
    }
}
