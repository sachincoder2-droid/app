package defpackage;

import android.widget.TextView;

/* JADX INFO: renamed from: d61, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3541d61 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C9293yb0 S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3541d61(C9293yb0 c9293yb0, boolean z, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c9293yb0;
        this.T = z;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C3541d61 c3541d61 = (C3541d61) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c3541d61.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3541d61(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C9293yb0 c9293yb0 = this.S;
        boolean z = this.T;
        String str = this.U;
        c9293yb0.p = true;
        c9293yb0.f();
        C7150qb0 c7150qb0 = c9293yb0.f;
        if (c7150qb0 != null) {
            c7150qb0.setScanning(false);
            c7150qb0.setProgress(1.0f);
            c7150qb0.setVerdict(z ? "MATCH FOUND" : "NO MATCH");
        }
        TextView textView = c9293yb0.g;
        if (textView != null) {
            textView.setText(str);
        }
        c9293yb0.c.removeCallbacks(c9293yb0.v);
        c9293yb0.c.postDelayed(c9293yb0.v, 2500L);
        return UG2.a;
    }
}
