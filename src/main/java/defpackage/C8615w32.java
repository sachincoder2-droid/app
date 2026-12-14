package defpackage;

import android.os.Build;

/* JADX INFO: renamed from: w32, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8615w32 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ GY Q;
    public final /* synthetic */ InterfaceC6123mk1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8615w32(GY gy, InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(1);
        this.P = i;
        this.Q = gy;
        this.R = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                long j = ((N10) obj).a;
                float fB = N10.b(j);
                GY gy = this.Q;
                this.R.setValue(new C3568dC0(Mf3.a(gy.V(fB), gy.V(N10.a(j)))));
                return UG2.a;
            case 1:
                D7 d7 = new D7(12, (InterfaceC0035Ai0) obj);
                C8615w32 c8615w32 = new C8615w32(this.Q, this.R, 0);
                if (AbstractC5781lU0.a()) {
                    return AbstractC5781lU0.b(d7, c8615w32, Build.VERSION.SDK_INT == 28 ? C4652hF1.a : C5186jF1.a);
                }
                throw new UnsupportedOperationException("Magnifier is only supported on API level 28 and higher.");
            case 2:
                long j2 = ((N10) obj).a;
                float fB2 = N10.b(j2);
                GY gy2 = this.Q;
                this.R.setValue(new C3568dC0(Mf3.a(gy2.V(fB2), gy2.V(N10.a(j2)))));
                return UG2.a;
            default:
                D7 d8 = new D7(15, (InterfaceC0035Ai0) obj);
                C8615w32 c8615w33 = new C8615w32(this.Q, this.R, 2);
                if (AbstractC5781lU0.a()) {
                    return AbstractC5781lU0.b(d8, c8615w33, Build.VERSION.SDK_INT == 28 ? C4652hF1.a : C5186jF1.a);
                }
                throw new UnsupportedOperationException("Magnifier is only supported on API level 28 and higher.");
        }
    }
}
