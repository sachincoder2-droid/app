package defpackage;

import android.graphics.PorterDuffColorFilter;
import android.os.Build;

/* JADX INFO: renamed from: rc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7421rc extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7421rc(long j, InterfaceC0035Ai0 interfaceC0035Ai0, boolean z) {
        super(1);
        this.R = j;
        this.S = interfaceC0035Ai0;
        this.Q = z;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                C2369Wu c2369Wu = (C2369Wu) obj;
                C6613ob c6613obE = AbstractC7951ta3.e(c2369Wu, C2088Ub2.d(c2369Wu.O.d()) / 2.0f);
                int i = Build.VERSION.SDK_INT;
                long j = this.R;
                return c2369Wu.b(new C7154qc((InterfaceC0035Ai0) this.S, this.Q, c6613obE, new C0482Eq(j, 5, i >= 29 ? C0586Fq.a.a(j, 5) : new PorterDuffColorFilter(Qh3.n(j), T93.d(5)))));
            case 1:
                AbstractC4112fE1 abstractC4112fE1 = (AbstractC4112fE1) obj;
                boolean z = this.Q;
                AbstractC4380gE1 abstractC4380gE1 = (AbstractC4380gE1) this.S;
                AbstractC4112fE1.f(abstractC4112fE1, abstractC4380gE1, z ? C5772lS.i(this.R) - abstractC4380gE1.O : 0, 0);
                return UG2.a;
            default:
                InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
                interfaceC2990b30.G(C8427vM.b(((Number) ((InterfaceC2232Vl2) this.S).getValue()).floatValue(), this.R), (C2088Ub2.c(interfaceC2990b30.d()) / 2.0f) * (this.Q ? 0.92f : 0.8f), (120 & 4) != 0 ? interfaceC2990b30.b0() : 0L, 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7421rc(long j, boolean z, C9184yA0 c9184yA0) {
        super(1);
        this.R = j;
        this.Q = z;
        this.S = c9184yA0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7421rc(AbstractC4380gE1 abstractC4380gE1, boolean z, long j) {
        super(1);
        this.S = abstractC4380gE1;
        this.Q = z;
        this.R = j;
    }
}
