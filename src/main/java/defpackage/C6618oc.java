package defpackage;

/* JADX INFO: renamed from: oc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6618oc extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ InterfaceC2455Xp1 P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ boolean R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6618oc(InterfaceC2455Xp1 interfaceC2455Xp1, boolean z, boolean z2) {
        super(1);
        this.P = interfaceC2455Xp1;
        this.Q = z;
        this.R = z2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        C5137j42 c5137j42 = (C5137j42) obj;
        long jA = this.P.a();
        c5137j42.f(AbstractC5132j32.c, new C4866i32(this.Q ? EnumC5338jp0.P : EnumC5338jp0.Q, jA, this.R ? 1 : 3, R73.g(jA)));
        return UG2.a;
    }
}
