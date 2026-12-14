package defpackage;

import java.io.IOException;

/* JADX INFO: renamed from: hp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4803hp extends W33 implements InterfaceC3003b53 {
    private static final C4803hp zzb;
    private int zzd;
    private int zzf;
    private byte zzi = 2;
    private InterfaceC5138j43 zze = C7822t53.R;
    private String zzg = "";
    private X23 zzh = X23.P;

    static {
        C4803hp c4803hp = new C4803hp();
        zzb = c4803hp;
        W33.h(C4803hp.class, c4803hp);
    }

    public static C4803hp n(byte[] bArr, C8080u33 c8080u33) throws C6746p43 {
        W33 w33 = zzb;
        int length = bArr.length;
        if (length != 0) {
            w33 = (W33) w33.m(4, null);
            try {
                T53 t53A = C7554s53.c.a(w33.getClass());
                t53A.f(w33, bArr, 0, length, new D23(c8080u33));
                t53A.a(w33);
            } catch (IOException e) {
                if (e.getCause() instanceof C6746p43) {
                    throw ((C6746p43) e.getCause());
                }
                throw new C6746p43(e.getMessage(), e);
            } catch (IndexOutOfBoundsException unused) {
                throw new C6746p43("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            } catch (C6746p43 e2) {
                throw e2;
            } catch (C8631w63 e3) {
                throw new C6746p43(e3.getMessage());
            }
        }
        if (w33 == null || W33.j(w33, true)) {
            return (C4803hp) w33;
        }
        throw new C6746p43(new C8631w63().getMessage());
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzi);
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0002\u0001Л\u0002ᴌ\u0000\u0003ဈ\u0001\u0004ည\u0002", new Object[]{"zzd", "zze", K13.class, "zzf", JZ2.c, "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new C4803hp();
        }
        if (i2 == 4) {
            return new C7683sa3(13, zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzi = w33 == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final InterfaceC5138j43 o() {
        return this.zze;
    }
}
