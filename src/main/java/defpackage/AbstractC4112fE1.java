package defpackage;

/* JADX INFO: renamed from: fE1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4112fE1 {
    public boolean a;

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(AbstractC4112fE1 abstractC4112fE1, AbstractC4380gE1 abstractC4380gE1) {
        abstractC4112fE1.getClass();
        if (abstractC4380gE1 instanceof InterfaceC9061xi1) {
            ((InterfaceC9061xi1) abstractC4380gE1).R(abstractC4112fE1.a);
        }
    }

    public static void d(AbstractC4112fE1 abstractC4112fE1, AbstractC4380gE1 abstractC4380gE1, int i, int i2) {
        abstractC4112fE1.getClass();
        long jA = Kf3.a(i, i2);
        a(abstractC4112fE1, abstractC4380gE1);
        abstractC4380gE1.p0(WB0.c(jA, abstractC4380gE1.S), 0.0f, null);
    }

    public static void e(AbstractC4112fE1 abstractC4112fE1, AbstractC4380gE1 abstractC4380gE1, long j) {
        abstractC4112fE1.getClass();
        a(abstractC4112fE1, abstractC4380gE1);
        abstractC4380gE1.p0(WB0.c(j, abstractC4380gE1.S), 0.0f, null);
    }

    public static void f(AbstractC4112fE1 abstractC4112fE1, AbstractC4380gE1 abstractC4380gE1, int i, int i2) {
        long jA = Kf3.a(i, i2);
        if (abstractC4112fE1.b() == EnumC8144uI0.O || abstractC4112fE1.c() == 0) {
            a(abstractC4112fE1, abstractC4380gE1);
            abstractC4380gE1.p0(WB0.c(jA, abstractC4380gE1.S), 0.0f, null);
        } else {
            long jA2 = Kf3.a((abstractC4112fE1.c() - abstractC4380gE1.O) - ((int) (jA >> 32)), (int) (jA & 4294967295L));
            a(abstractC4112fE1, abstractC4380gE1);
            abstractC4380gE1.p0(WB0.c(jA2, abstractC4380gE1.S), 0.0f, null);
        }
    }

    public static void g(AbstractC4112fE1 abstractC4112fE1, AbstractC4380gE1 abstractC4380gE1, int i, int i2) {
        int i3 = AbstractC4648hE1.b;
        C3836eC1 c3836eC1 = C3836eC1.j0;
        long jA = Kf3.a(i, i2);
        if (abstractC4112fE1.b() == EnumC8144uI0.O || abstractC4112fE1.c() == 0) {
            a(abstractC4112fE1, abstractC4380gE1);
            abstractC4380gE1.p0(WB0.c(jA, abstractC4380gE1.S), 0.0f, c3836eC1);
        } else {
            long jA2 = Kf3.a((abstractC4112fE1.c() - abstractC4380gE1.O) - ((int) (jA >> 32)), (int) (jA & 4294967295L));
            a(abstractC4112fE1, abstractC4380gE1);
            abstractC4380gE1.p0(WB0.c(jA2, abstractC4380gE1.S), 0.0f, c3836eC1);
        }
    }

    public static void h(AbstractC4112fE1 abstractC4112fE1, AbstractC4380gE1 abstractC4380gE1, long j) {
        int i = AbstractC4648hE1.b;
        C3836eC1 c3836eC1 = C3836eC1.j0;
        if (abstractC4112fE1.b() == EnumC8144uI0.O || abstractC4112fE1.c() == 0) {
            a(abstractC4112fE1, abstractC4380gE1);
            abstractC4380gE1.p0(WB0.c(j, abstractC4380gE1.S), 0.0f, c3836eC1);
        } else {
            long jA = Kf3.a((abstractC4112fE1.c() - abstractC4380gE1.O) - ((int) (j >> 32)), (int) (j & 4294967295L));
            a(abstractC4112fE1, abstractC4380gE1);
            abstractC4380gE1.p0(WB0.c(jA, abstractC4380gE1.S), 0.0f, c3836eC1);
        }
    }

    public static void i(AbstractC4112fE1 abstractC4112fE1, AbstractC4380gE1 abstractC4380gE1, int i, int i2, InterfaceC0139Bi0 interfaceC0139Bi0, int i3) {
        if ((i3 & 8) != 0) {
            int i4 = AbstractC4648hE1.b;
            interfaceC0139Bi0 = C3836eC1.j0;
        }
        abstractC4112fE1.getClass();
        long jA = Kf3.a(i, i2);
        a(abstractC4112fE1, abstractC4380gE1);
        abstractC4380gE1.p0(WB0.c(jA, abstractC4380gE1.S), 0.0f, interfaceC0139Bi0);
    }

    public static void j(AbstractC4112fE1 abstractC4112fE1, AbstractC4380gE1 abstractC4380gE1, long j) {
        int i = AbstractC4648hE1.b;
        C3836eC1 c3836eC1 = C3836eC1.j0;
        abstractC4112fE1.getClass();
        a(abstractC4112fE1, abstractC4380gE1);
        abstractC4380gE1.p0(WB0.c(j, abstractC4380gE1.S), 0.0f, c3836eC1);
    }

    public abstract EnumC8144uI0 b();

    public abstract int c();
}
