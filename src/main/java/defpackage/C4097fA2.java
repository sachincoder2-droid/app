package defpackage;

/* JADX INFO: renamed from: fA2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4097fA2 implements InterfaceC6462o12 {
    public final /* synthetic */ InterfaceC6462o12 a;
    public final RY b;
    public final RY c;

    public C4097fA2(InterfaceC6462o12 interfaceC6462o12, C4365gA2 c4365gA2) {
        this.a = interfaceC6462o12;
        this.b = T03.d(new C3829eA2(c4365gA2, 1));
        this.c = T03.d(new C3829eA2(c4365gA2, 0));
    }

    @Override // defpackage.InterfaceC6462o12
    public final boolean a() {
        return ((Boolean) this.c.getValue()).booleanValue();
    }

    @Override // defpackage.InterfaceC6462o12
    public final boolean b() {
        return this.a.b();
    }

    @Override // defpackage.InterfaceC6462o12
    public final Object c(EnumC8802wk1 enumC8802wk1, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        return this.a.c(enumC8802wk1, interfaceC0555Fi0, interfaceC4174fU);
    }

    @Override // defpackage.InterfaceC6462o12
    public final boolean d() {
        return ((Boolean) this.b.getValue()).booleanValue();
    }

    @Override // defpackage.InterfaceC6462o12
    public final float e(float f) {
        return this.a.e(f);
    }
}
