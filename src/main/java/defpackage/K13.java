package defpackage;

import androidx.security.crypto.MasterKey;

/* JADX INFO: loaded from: classes2.dex */
public final class K13 extends W33 implements InterfaceC3003b53 {
    private static final K13 zzb;
    private byte zzA = 2;
    private int zzd;
    private int zze;
    private X23 zzf;
    private String zzg;
    private CZ2 zzh;
    private int zzi;
    private Pe3 zzj;
    private Wh3 zzk;
    private C6468o23 zzl;
    private PZ2 zzm;
    private C4584h03 zzn;
    private XZ2 zzo;
    private fj3 zzp;
    private Bd3 zzq;
    private Rf3 zzr;
    private C7842t93 zzs;
    private InterfaceC5138j43 zzt;
    private InterfaceC4604h43 zzu;
    private String zzv;
    private InterfaceC5138j43 zzw;
    private boolean zzx;
    private double zzy;
    private X23 zzz;

    static {
        K13 k13 = new K13();
        zzb = k13;
        W33.h(K13.class, k13);
    }

    public K13() {
        V23 v23 = X23.P;
        this.zzf = v23;
        this.zzg = "";
        C7822t53 c7822t53 = C7822t53.R;
        this.zzt = c7822t53;
        this.zzu = Y33.R;
        this.zzv = "";
        this.zzw = c7822t53;
        this.zzx = true;
        this.zzz = v23;
    }

    public static void B(K13 k13, int i, HZ2 hz2) {
        InterfaceC5138j43 interfaceC5138j43 = k13.zzt;
        if (!((AbstractC8879x23) interfaceC5138j43).O) {
            int size = interfaceC5138j43.size();
            k13.zzt = interfaceC5138j43.b(size == 0 ? 10 : size + size);
        }
        k13.zzt.set(i, hz2);
    }

    public final InterfaceC5138j43 A() {
        return this.zzt;
    }

    public final boolean C() {
        return (this.zzd & 4096) != 0;
    }

    public final boolean D() {
        return (this.zzd & 32) != 0;
    }

    public final boolean E() {
        return (this.zzd & 8192) != 0;
    }

    public final boolean F() {
        return (this.zzd & 64) != 0;
    }

    public final boolean G() {
        return (this.zzd & 2048) != 0;
    }

    public final boolean H() {
        return (this.zzd & 128) != 0;
    }

    public final boolean I() {
        return (this.zzd & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0;
    }

    public final boolean J() {
        return (this.zzd & 1024) != 0;
    }

    public final boolean K() {
        return (this.zzd & 512) != 0;
    }

    public final int L() {
        int iH = AbstractC4773hh3.h(this.zze);
        if (iH == 0) {
            return 1;
        }
        return iH;
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzA);
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0004\u0016\u0000\u0001\u0001\u0017\u0016\u0000\u0003\u000b\u0001ᴌ\u0000\u0002ᔊ\u0001\u0003ᔈ\u0002\u0004ᴌ\u0004\u0005ᐉ\u0005\u0006ဉ\u0006\u0007ဉ\u0007\bᐉ\b\tᐉ\t\nᐉ\n\u000bЛ\fဈ\u000f\rЛ\u000eည\u0012\u000fᐉ\u000b\u0010ဉ\f\u0011ဉ\r\u0012\u0016\u0013ဉ\u000e\u0014ဇ\u0010\u0015က\u0011\u0017ဉ\u0003", new Object[]{"zzd", "zze", JZ2.g, "zzf", "zzg", "zzi", JZ2.h, "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzt", HZ2.class, "zzv", "zzw", HZ2.class, "zzz", "zzp", "zzq", "zzr", "zzu", "zzs", "zzx", "zzy", "zzh"});
        }
        if (i2 == 3) {
            return new K13();
        }
        if (i2 == 4) {
            return new K03(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzA = w33 == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final int n() {
        int iE = AbstractC5575kh3.e(this.zzi);
        if (iE == 0) {
            return 1;
        }
        return iE;
    }

    public final int o() {
        return this.zzt.size();
    }

    public final C6468o23 p() {
        C6468o23 c6468o23 = this.zzl;
        return c6468o23 == null ? C6468o23.n() : c6468o23;
    }

    public final Bd3 q() {
        Bd3 bd3 = this.zzq;
        return bd3 == null ? Bd3.p() : bd3;
    }

    public final Pe3 r() {
        Pe3 pe3 = this.zzj;
        return pe3 == null ? Pe3.o() : pe3;
    }

    public final Rf3 s() {
        Rf3 rf3 = this.zzr;
        return rf3 == null ? Rf3.n() : rf3;
    }

    public final Wh3 t() {
        Wh3 wh3 = this.zzk;
        return wh3 == null ? Wh3.n() : wh3;
    }

    public final fj3 u() {
        fj3 fj3Var = this.zzp;
        return fj3Var == null ? fj3.p() : fj3Var;
    }

    public final PZ2 v() {
        PZ2 pz2 = this.zzm;
        return pz2 == null ? PZ2.n() : pz2;
    }

    public final XZ2 w() {
        XZ2 xz2 = this.zzo;
        return xz2 == null ? XZ2.n() : xz2;
    }

    public final C4584h03 x() {
        C4584h03 c4584h03 = this.zzn;
        return c4584h03 == null ? C4584h03.n() : c4584h03;
    }

    public final X23 y() {
        return this.zzf;
    }

    public final String z() {
        return this.zzg;
    }
}
