package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class KJ0 implements InterfaceC4240fi1 {
    public static final IJ0 g = new IJ0();
    public final LJ0 b;
    public final RF0 c;
    public final boolean d;
    public final EnumC8144uI0 e;
    public final EnumC1855Rv1 f;

    public KJ0(LJ0 lj0, RF0 rf0, boolean z, EnumC8144uI0 enumC8144uI0, EnumC1855Rv1 enumC1855Rv1) {
        this.b = lj0;
        this.c = rf0;
        this.d = z;
        this.e = enumC8144uI0;
        this.f = enumC1855Rv1;
    }

    @Override // defpackage.InterfaceC4240fi1
    public final HM1 getKey() {
        return AbstractC0894Ip.a;
    }

    @Override // defpackage.InterfaceC4240fi1
    public final Object getValue() {
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0018  */
    public final boolean m(HJ0 hj0, int i) {
        boolean z;
        boolean zC = Te3.c(i, 5) ? true : Te3.c(i, 6);
        EnumC1855Rv1 enumC1855Rv1 = this.f;
        if (!zC) {
            if (!(Te3.c(i, 3) ? true : Te3.c(i, 4))) {
                if (!(Te3.c(i, 1) ? true : Te3.c(i, 2))) {
                    throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction".toString());
                }
            } else if (enumC1855Rv1 == EnumC1855Rv1.O) {
                z = true;
            }
            z = false;
        } else if (enumC1855Rv1 == EnumC1855Rv1.P) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return false;
        }
        if (n(i)) {
            if (hj0.b < this.b.a() - 1) {
                return true;
            }
        } else if (hj0.a > 0) {
            return true;
        }
        return false;
    }

    public final boolean n(int i) {
        if (!Te3.c(i, 1)) {
            if (Te3.c(i, 2)) {
                return true;
            }
            boolean zC = Te3.c(i, 5);
            boolean z = this.d;
            if (!zC) {
                if (!Te3.c(i, 6)) {
                    boolean zC2 = Te3.c(i, 3);
                    EnumC8144uI0 enumC8144uI0 = this.e;
                    if (zC2) {
                        int iOrdinal = enumC8144uI0.ordinal();
                        if (iOrdinal != 0) {
                            if (iOrdinal != 1) {
                                throw new C6288nN();
                            }
                            if (!z) {
                                return true;
                            }
                        }
                    } else {
                        if (!Te3.c(i, 4)) {
                            throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction".toString());
                        }
                        int iOrdinal2 = enumC8144uI0.ordinal();
                        if (iOrdinal2 != 0) {
                            if (iOrdinal2 != 1) {
                                throw new C6288nN();
                            }
                        } else if (!z) {
                            return true;
                        }
                    }
                } else if (!z) {
                    return true;
                }
            }
            return z;
        }
        return false;
    }
}
