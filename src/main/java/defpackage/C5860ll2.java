package defpackage;

import java.util.Collections;

/* JADX INFO: renamed from: ll2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5860ll2 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ boolean P;
    public final /* synthetic */ boolean Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5860ll2(boolean z, boolean z2) {
        super(1);
        this.P = z;
        this.Q = z2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        InterfaceC2300Wc2 interfaceC2300Wc2 = (InterfaceC2300Wc2) obj;
        if (this.P) {
            AbstractC6128ml2.a.getClass();
            return Collections.singletonList(new AD1(C0985Jl2.K, Collections.singletonMap("who", interfaceC2300Wc2)));
        }
        AbstractC6128ml2.a.getClass();
        return AbstractC6820pM.i(new AD1(C0985Jl2.H, Collections.singletonMap("who", interfaceC2300Wc2)), new AD1(this.Q ? C0985Jl2.I : C0985Jl2.J));
    }
}
