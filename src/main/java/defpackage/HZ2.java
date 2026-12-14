package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class HZ2 extends W33 implements InterfaceC3003b53 {
    private static final HZ2 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private byte zzg = 2;

    static {
        HZ2 hz2 = new HZ2();
        zzb = hz2;
        W33.h(HZ2.class, hz2);
    }

    public static EZ2 p() {
        return (EZ2) zzb.d();
    }

    public static /* synthetic */ void q(HZ2 hz2, int i) {
        hz2.zzd |= 1;
        hz2.zze = i;
    }

    public static /* synthetic */ void r(HZ2 hz2, int i) {
        hz2.zzd |= 2;
        hz2.zzf = i;
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzg);
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔄ\u0000\u0002ᔄ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new HZ2();
        }
        if (i2 == 4) {
            return new EZ2(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzg = w33 == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final int n() {
        return this.zze;
    }

    public final int o() {
        return this.zzf;
    }
}
