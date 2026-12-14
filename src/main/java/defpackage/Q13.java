package defpackage;

import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class Q13 extends W33 implements InterfaceC3003b53 {
    private static final Q13 zzb;
    private int zzd;
    private InterfaceC4068f43 zze;
    private InterfaceC4068f43 zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;

    static {
        Q13 q13 = new Q13();
        zzb = q13;
        W33.h(Q13.class, q13);
    }

    public Q13() {
        G33 g33 = G33.R;
        this.zze = g33;
        this.zzf = g33;
    }

    public static H03 n() {
        return (H03) zzb.d();
    }

    public static /* synthetic */ void o(Q13 q13, int i) {
        q13.zzd |= 2;
        q13.zzh = i;
    }

    public static void p(Q13 q13, float f) {
        RandomAccess randomAccess = q13.zze;
        if (!((AbstractC8879x23) randomAccess).O) {
            G33 g33 = (G33) randomAccess;
            int i = g33.Q;
            int i2 = i == 0 ? 10 : i + i;
            if (i2 < i) {
                throw new IllegalArgumentException();
            }
            q13.zze = new G33(Arrays.copyOf(g33.P, i2), g33.Q, true);
        }
        ((G33) q13.zze).g(f);
    }

    public static void q(Q13 q13, float f) {
        RandomAccess randomAccess = q13.zzf;
        if (!((AbstractC8879x23) randomAccess).O) {
            G33 g33 = (G33) randomAccess;
            int i = g33.Q;
            int i2 = i == 0 ? 10 : i + i;
            if (i2 < i) {
                throw new IllegalArgumentException();
            }
            q13.zzf = new G33(Arrays.copyOf(g33.P, i2), g33.Q, true);
        }
        ((G33) q13.zzf).g(f);
    }

    public static /* synthetic */ void r(Q13 q13, int i) {
        q13.zzd |= 1;
        q13.zzg = i;
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0002\u0000\u0001\u0013\u0002\u0013\u0003ဋ\u0000\u0004ဋ\u0001\u0005ဋ\u0002\u0006ဋ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new Q13();
        }
        if (i2 == 4) {
            return new H03(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
