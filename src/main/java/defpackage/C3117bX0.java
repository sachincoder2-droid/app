package defpackage;

import java.util.Map;

/* JADX INFO: renamed from: bX0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3117bX0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3117bX0(int i, C8322uy1 c8322uy1) {
        super(0);
        this.Q = i;
        this.R = c8322uy1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        int i = this.Q;
        Object obj = this.R;
        switch (this.P) {
            case 0:
                Map map = AbstractC5257jX0.a;
                ((C8322uy1) obj).i(i);
                return UG2.a;
            default:
                return Integer.valueOf(((N22) obj).f.f(i));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3117bX0(N22 n22, int i) {
        super(0);
        this.R = n22;
        this.Q = i;
    }
}
