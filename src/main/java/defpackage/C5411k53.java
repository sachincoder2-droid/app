package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: k53, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5411k53 implements T53 {
    public final AbstractC7539s23 a;
    public final C7191qj1 b;
    public final boolean c;
    public final C0675Gm0 d;

    public C5411k53(C7191qj1 c7191qj1, AbstractC7539s23 abstractC7539s23) {
        C0675Gm0 c0675Gm0 = AbstractC9420z33.a;
        this.b = c7191qj1;
        this.c = abstractC7539s23 instanceof P33;
        this.d = c0675Gm0;
        this.a = abstractC7539s23;
    }

    @Override // defpackage.T53
    public final void a(Object obj) {
        this.b.getClass();
        C7191qj1.T(obj);
        this.d.getClass();
        C0675Gm0.i0(obj);
    }

    @Override // defpackage.T53
    public final int b(Object obj) {
        B63 b63 = ((W33) obj).zzc;
        int iC = b63.d;
        if (iC == -1) {
            iC = 0;
            for (int i = 0; i < b63.a; i++) {
                int i2 = b63.b[i] >>> 3;
                X23 x23 = (X23) b63.c[i];
                int iC2 = C3528d33.c(8);
                int iC3 = C3528d33.c(i2) + C3528d33.c(16);
                int iC4 = C3528d33.c(24);
                int iG = x23.g();
                iC += iC2 + iC2 + iC3 + AbstractC8442vP2.c(iG, iG, iC4);
            }
            b63.d = iC;
        }
        if (!this.c) {
            return iC;
        }
        C3008b63 c3008b63 = ((P33) obj).zzb.a;
        int i3 = c3008b63.P;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            i4 += C33.i(c3008b63.d(i5));
        }
        Iterator it = c3008b63.b().iterator();
        while (it.hasNext()) {
            i4 += C33.i((Map.Entry) it.next());
        }
        return iC + i4;
    }

    @Override // defpackage.T53
    public final void c(Object obj, RF0 rf0) {
        Iterator itC = ((P33) obj).zzb.c();
        if (itC.hasNext()) {
            ((R33) ((Map.Entry) itC.next()).getKey()).getClass();
            throw null;
        }
        B63 b63 = ((W33) obj).zzc;
        for (int i = 0; i < b63.a; i++) {
            rf0.a0(b63.b[i] >>> 3, b63.c[i]);
        }
    }

    @Override // defpackage.T53
    public final void d(Object obj, Object obj2) {
        Y53.t(obj, obj2);
        if (this.c) {
            Y53.s(obj, obj2);
        }
    }

    @Override // defpackage.T53
    public final Object e() {
        AbstractC7539s23 abstractC7539s23 = this.a;
        return abstractC7539s23 instanceof W33 ? (W33) ((W33) abstractC7539s23).m(4, null) : ((M33) ((W33) abstractC7539s23).m(5, null)).e();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0071 A[EDGE_INSN: B:49:0x0071->B:27:0x0071 BREAK  A[LOOP:1: B:14:0x003f->B:52:0x003f], SYNTHETIC] */
    @Override // defpackage.T53
    public final void f(Object obj, byte[] bArr, int i, int i2, D23 d23) throws C6746p43 {
        W33 w33 = (W33) obj;
        B63 b63B = w33.zzc;
        if (b63B == B63.f) {
            b63B = B63.b();
            w33.zzc = b63B;
        }
        ((P33) obj).n();
        while (i < i2) {
            int iM = F73.m(bArr, i, d23);
            int i3 = d23.a;
            AbstractC7539s23 abstractC7539s23 = this.a;
            C8080u33 c8080u33 = d23.d;
            if (i3 == 11) {
                int i4 = 0;
                X23 x23 = null;
                while (iM < i2) {
                    iM = F73.m(bArr, iM, d23);
                    int i5 = d23.a;
                    int i6 = i5 >>> 3;
                    int i7 = i5 & 7;
                    if (i6 == 2) {
                        if (i7 != 0) {
                            if (i5 != 12) {
                                break;
                                break;
                            }
                            iM = F73.s(i5, bArr, iM, i2, d23);
                        } else {
                            iM = F73.m(bArr, iM, d23);
                            i4 = d23.a;
                            c8080u33.a(abstractC7539s23, i4);
                        }
                    } else if (i6 != 3 || i7 != 2) {
                        if (i5 != 12) {
                            break;
                        } else {
                            iM = F73.s(i5, bArr, iM, i2, d23);
                        }
                    } else {
                        iM = F73.e(bArr, iM, d23);
                        x23 = (X23) d23.c;
                    }
                }
                if (x23 != null) {
                    b63B.c((i4 << 3) | 2, x23);
                }
                i = iM;
            } else if ((i3 & 7) == 2) {
                c8080u33.a(abstractC7539s23, i3 >>> 3);
                i = F73.l(i3, bArr, iM, i2, b63B, d23);
            } else {
                i = F73.s(i3, bArr, iM, i2, d23);
            }
        }
        if (i != i2) {
            throw new C6746p43("Failed to parse the message.");
        }
    }

    @Override // defpackage.T53
    public final boolean g(Object obj, Object obj2) {
        if (!((W33) obj).zzc.equals(((W33) obj2).zzc)) {
            return false;
        }
        if (this.c) {
            return ((P33) obj).zzb.equals(((P33) obj2).zzb);
        }
        return true;
    }

    @Override // defpackage.T53
    public final boolean h(Object obj) {
        return ((P33) obj).zzb.f();
    }

    @Override // defpackage.T53
    public final int i(Object obj) {
        int iHashCode = ((W33) obj).zzc.hashCode();
        if (!this.c) {
            return iHashCode;
        }
        return ((P33) obj).zzb.a.hashCode() + (iHashCode * 53);
    }
}
