package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class Pe3 extends W33 implements InterfaceC3003b53 {
    private static final Pe3 zzb;
    private int zzd;
    private C4862i23 zze;
    private InterfaceC5138j43 zzh;
    private InterfaceC5138j43 zzi;
    private InterfaceC5138j43 zzj;
    private InterfaceC5138j43 zzk;
    private String zzl;
    private byte zzm = 2;
    private String zzf = "";
    private String zzg = "";

    static {
        Pe3 pe3 = new Pe3();
        zzb = pe3;
        W33.h(Pe3.class, pe3);
    }

    public Pe3() {
        C7822t53 c7822t53 = C7822t53.R;
        this.zzh = c7822t53;
        this.zzi = c7822t53;
        this.zzj = c7822t53;
        this.zzk = c7822t53;
        this.zzl = "";
    }

    public static Pe3 o() {
        return zzb;
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzm);
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0004\u0001\u0001ဉ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004\u001b\u0005\u001b\u0006\u001a\u0007Л\bဈ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", C6468o23.class, "zzi", Wh3.class, "zzj", "zzk", C3790e23.class, "zzl"});
        }
        if (i2 == 3) {
            return new Pe3();
        }
        if (i2 == 4) {
            return new C8378v93(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzm = w33 == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final C4862i23 n() {
        C4862i23 c4862i23 = this.zze;
        return c4862i23 == null ? C4862i23.n() : c4862i23;
    }

    public final String p() {
        return this.zzf;
    }

    public final String q() {
        return this.zzg;
    }

    public final InterfaceC5138j43 r() {
        return this.zzk;
    }

    public final InterfaceC5138j43 s() {
        return this.zzi;
    }

    public final InterfaceC5138j43 t() {
        return this.zzh;
    }

    public final InterfaceC5138j43 u() {
        return this.zzj;
    }
}
