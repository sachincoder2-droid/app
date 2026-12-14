package defpackage;

import android.os.SystemClock;
import java.util.List;

/* JADX INFO: renamed from: wG1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8673wG1 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ C5730lH1 Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8673wG1(C5730lH1 c5730lH1, int i, String str) {
        super(0);
        this.Q = c5730lH1;
        this.R = i;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        int i;
        String str = this.S;
        int i2 = this.R;
        C5730lH1 c5730lH1 = this.Q;
        switch (this.P) {
            case 0:
                c5730lH1.w(new EX0(SystemClock.elapsedRealtime(), i2, str));
                return c5730lH1.w(new CX0(str, new C6521oE0("unknown_game"), Integer.valueOf(i2)));
            default:
                AbstractC6065mY0 abstractC6065mY0 = (AbstractC6065mY0) c5730lH1.n.getValue();
                if (abstractC6065mY0.a()) {
                    if (abstractC6065mY0 instanceof C4995iY0) {
                        i = ((C4995iY0) abstractC6065mY0).c;
                    } else {
                        i = abstractC6065mY0 instanceof C5529kY0 ? ((C5529kY0) abstractC6065mY0).f : 2;
                    }
                    if (i != i2) {
                        c5730lH1.w(DX0.e);
                        C7098qO1 c7098qO1 = c5730lH1.E;
                        if (c7098qO1 != null && c5730lH1.F) {
                            try {
                                int iIncrementAndGet = c5730lH1.S.incrementAndGet();
                                List list = KH1.a;
                                c7098qO1.j(KH1.o(iIncrementAndGet));
                                break;
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }
                return Boolean.valueOf(!AbstractC2894ag3.b((AbstractC6065mY0) c5730lH1.n.getValue(), c5730lH1.w(new EX0(SystemClock.elapsedRealtime(), i2, str))));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8673wG1(C5730lH1 c5730lH1, String str, int i) {
        super(0);
        this.Q = c5730lH1;
        this.S = str;
        this.R = i;
    }
}
