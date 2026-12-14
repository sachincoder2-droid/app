package defpackage;

import com.getmaya.android.ui.terminal.TerminalReelActivity;

/* JADX INFO: renamed from: Ww2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2380Ww2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ TerminalReelActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2380Ww2(long j, int i, TerminalReelActivity terminalReelActivity, int i2) {
        super(2);
        this.P = i2;
        this.Q = j;
        this.R = i;
        this.S = terminalReelActivity;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    c7639sQ.b0(1733373550);
                    TerminalReelActivity terminalReelActivity = this.S;
                    boolean zG = c7639sQ.g(terminalReelActivity);
                    Object objQ = c7639sQ.Q();
                    if (zG || objQ == C6300nQ.a) {
                        objQ = new C4956iO1(terminalReelActivity, 26);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    int i = this.R;
                    AbstractC8646w93.a(this.Q, i, (InterfaceC0035Ai0) objQ, c7639sQ, 0);
                }
                break;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    AbstractC7959tc1.a(ZF2.m(673390798, c7639sQ2, new C2380Ww2(this.Q, this.R, this.S, 0)), c7639sQ2, 6);
                }
                break;
        }
        return UG2.a;
    }
}
