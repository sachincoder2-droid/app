package defpackage;

/* JADX INFO: renamed from: jy1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5375jy1 {
    public C0734Hb a;
    public C0482Eq b;
    public float c = 1.0f;
    public EnumC8144uI0 d = EnumC8144uI0.O;

    public abstract void a(float f);

    public abstract void b(C0482Eq c0482Eq);

    public final void c(InterfaceC2990b30 interfaceC2990b30, long j, float f, C0482Eq c0482Eq) {
        if (this.c != f) {
            a(f);
            this.c = f;
        }
        if (!AbstractC2894ag3.b(this.b, c0482Eq)) {
            b(c0482Eq);
            this.b = c0482Eq;
        }
        EnumC8144uI0 layoutDirection = interfaceC2990b30.getLayoutDirection();
        if (this.d != layoutDirection) {
            this.d = layoutDirection;
        }
        float fD = C2088Ub2.d(interfaceC2990b30.d()) - C2088Ub2.d(j);
        float fB = C2088Ub2.b(interfaceC2990b30.d()) - C2088Ub2.b(j);
        ((LW1) interfaceC2990b30.H().P).G(0.0f, 0.0f, fD, fB);
        if (f > 0.0f) {
            try {
                if (C2088Ub2.d(j) > 0.0f && C2088Ub2.b(j) > 0.0f) {
                    e(interfaceC2990b30);
                }
            } finally {
                ((LW1) interfaceC2990b30.H().P).G(-0.0f, -0.0f, -fD, -fB);
            }
        }
    }

    public abstract long d();

    public abstract void e(InterfaceC2990b30 interfaceC2990b30);
}
