package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class D43 extends W33 implements InterfaceC3003b53 {
    private static final D43 zzb;
    private InterfaceC5138j43 zzd = C7822t53.R;

    static {
        D43 d43 = new D43();
        zzb = d43;
        W33.h(D43.class, d43);
    }

    public static J33 n() {
        return (J33) zzb.d();
    }

    public static void o(D43 d43, Q13 q13) {
        InterfaceC5138j43 interfaceC5138j43 = d43.zzd;
        if (!((AbstractC8879x23) interfaceC5138j43).O) {
            int size = interfaceC5138j43.size();
            d43.zzd = interfaceC5138j43.b(size == 0 ? 10 : size + size);
        }
        d43.zzd.add(q13);
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", Q13.class});
        }
        if (i2 == 3) {
            return new D43();
        }
        if (i2 == 4) {
            return new J33(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
