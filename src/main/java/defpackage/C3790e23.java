package defpackage;

/* JADX INFO: renamed from: e23, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3790e23 extends W33 implements InterfaceC3003b53 {
    private static final C3790e23 zzb;
    private int zzd;
    private int zze;
    private C43 zzg;
    private byte zzh = 2;
    private InterfaceC5138j43 zzf = C7822t53.R;

    static {
        C3790e23 c3790e23 = new C3790e23();
        zzb = c3790e23;
        W33.h(C3790e23.class, c3790e23);
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0001\u0001᠌\u0000\u0002\u001a\u0003ᐉ\u0001", new Object[]{"zzd", "zze", JZ2.e, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new C3790e23();
        }
        if (i2 == 4) {
            return new C7683sa3(9, zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzh = w33 == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final InterfaceC5138j43 n() {
        return this.zzf;
    }

    public final int o() {
        int i;
        int i2 = this.zze;
        if (i2 != 0) {
            i = 2;
            if (i2 != 1) {
                i = i2 != 2 ? 0 : 3;
            }
        } else {
            i = 1;
        }
        if (i == 0) {
            return 1;
        }
        return i;
    }
}
