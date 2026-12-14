package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ej3 extends W33 implements InterfaceC3003b53 {
    private static final ej3 zzb;

    static {
        ej3 ej3Var = new ej3();
        zzb = ej3Var;
        W33.h(ej3.class, ej3Var);
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0001\u0000", null);
        }
        if (i2 == 3) {
            return new ej3();
        }
        if (i2 == 4) {
            return new C8378v93(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
