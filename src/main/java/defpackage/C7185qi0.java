package defpackage;

import java.io.File;
import java.util.List;

/* JADX INFO: renamed from: qi0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7185qi0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C5730lH1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7185qi0(C5730lH1 c5730lH1, int i) {
        super(0);
        this.P = i;
        this.Q = c5730lH1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        UG2 ug2 = UG2.a;
        C5730lH1 c5730lH1 = this.Q;
        switch (this.P) {
            case 0:
                c5730lH1.t("retry");
                return ug2;
            case 1:
                c5730lH1.t("retry");
                return ug2;
            case 2:
                c5730lH1.t("retry");
                return ug2;
            case 3:
                c5730lH1.t("retry");
                return ug2;
            case 4:
                c5730lH1.t("retry");
                return ug2;
            case 5:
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
                return ug2;
            case 6:
                return WM0.w.v(c5730lH1.a);
            case 7:
                C7098qO1 c7098qO2 = c5730lH1.E;
                if (c7098qO2 != null && c5730lH1.F) {
                    try {
                        int iIncrementAndGet2 = c5730lH1.S.incrementAndGet();
                        List list2 = KH1.a;
                        c7098qO2.j(KH1.o(iIncrementAndGet2));
                        break;
                    } catch (Throwable unused2) {
                    }
                }
                return ug2;
            case 8:
                return new C7074qI1(new File(c5730lH1.a.getFilesDir(), "play.json"));
            default:
                c5730lH1.t("retry");
                return ug2;
        }
    }
}
