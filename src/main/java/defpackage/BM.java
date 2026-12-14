package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* JADX INFO: loaded from: classes.dex */
public abstract class BM {
    public static final C7204qm2 a = new C7204qm2(C2921an.m0);
    public static final C7204qm2 b = new C7204qm2(C2921an.n0);

    public static final long a(AM am, long j) {
        if (C8427vM.c(j, am.a)) {
            return am.b;
        }
        if (C8427vM.c(j, am.f)) {
            return am.g;
        }
        if (C8427vM.c(j, am.j)) {
            return am.k;
        }
        if (C8427vM.c(j, am.n)) {
            return am.o;
        }
        if (C8427vM.c(j, am.w)) {
            return am.x;
        }
        if (C8427vM.c(j, am.c)) {
            return am.d;
        }
        if (C8427vM.c(j, am.h)) {
            return am.i;
        }
        if (C8427vM.c(j, am.l)) {
            return am.m;
        }
        if (C8427vM.c(j, am.y)) {
            return am.z;
        }
        if (C8427vM.c(j, am.u)) {
            return am.v;
        }
        boolean zC = C8427vM.c(j, am.p);
        long j2 = am.q;
        if (!zC) {
            if (C8427vM.c(j, am.r)) {
                return am.s;
            }
            if (!C8427vM.c(j, am.D) && !C8427vM.c(j, am.F) && !C8427vM.c(j, am.G) && !C8427vM.c(j, am.H) && !C8427vM.c(j, am.I) && !C8427vM.c(j, am.J)) {
                int i = C8427vM.i;
                return C8427vM.h;
            }
        }
        return j2;
    }

    public static final long b(long j, C7639sQ c7639sQ) {
        c7639sQ.b0(-1680936624);
        long jA = a((AM) c7639sQ.l(a), j);
        if (jA == 16) {
            jA = ((C8427vM) c7639sQ.l(RS.a)).a;
        }
        c7639sQ.r(false);
        return jA;
    }

    public static final long c(AM am, int i) {
        switch (AbstractC0094Ax.C(i)) {
            case 0:
                return am.n;
            case 1:
                return am.w;
            case 2:
                return am.y;
            case 3:
                return am.v;
            case 4:
                return am.e;
            case 5:
                return am.u;
            case 6:
                return am.o;
            case 7:
                return am.x;
            case 8:
                return am.z;
            case 9:
                return am.b;
            case 10:
                return am.d;
            case 11:
            case 12:
            case TYPE_SFIXED32_VALUE:
            case 16:
            case 21:
            case 22:
            case 27:
            case 28:
            case 32:
            case 33:
            default:
                return C8427vM.h;
            case TYPE_UINT32_VALUE:
                return am.g;
            case TYPE_ENUM_VALUE:
                return am.i;
            case TYPE_SINT32_VALUE:
                return am.q;
            case TYPE_SINT64_VALUE:
                return am.s;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return am.k;
            case 20:
                return am.m;
            case 23:
                return am.A;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return am.B;
            case 25:
                return am.a;
            case 26:
                return am.c;
            case 29:
                return am.C;
            case 30:
                return am.f;
            case 31:
                return am.h;
            case 34:
                return am.p;
            case 35:
                return am.D;
            case 36:
                return am.F;
            case 37:
                return am.G;
            case 38:
                return am.H;
            case 39:
                return am.I;
            case 40:
                return am.J;
            case 41:
                return am.E;
            case 42:
                return am.t;
            case 43:
                return am.r;
            case 44:
                return am.j;
            case 45:
                return am.l;
        }
    }

    public static final long d(int i, C7639sQ c7639sQ) {
        return c((AM) c7639sQ.l(a), i);
    }

    public static AM e() {
        long j = AbstractC8963xM.t;
        return new AM(j, AbstractC8963xM.j, AbstractC8963xM.u, AbstractC8963xM.k, AbstractC8963xM.e, AbstractC8963xM.w, AbstractC8963xM.l, AbstractC8963xM.x, AbstractC8963xM.m, AbstractC8963xM.H, AbstractC8963xM.p, AbstractC8963xM.I, AbstractC8963xM.q, AbstractC8963xM.a, AbstractC8963xM.g, AbstractC8963xM.y, AbstractC8963xM.n, AbstractC8963xM.G, AbstractC8963xM.o, j, AbstractC8963xM.f, AbstractC8963xM.d, AbstractC8963xM.b, AbstractC8963xM.h, AbstractC8963xM.c, AbstractC8963xM.i, AbstractC8963xM.r, AbstractC8963xM.s, AbstractC8963xM.v, AbstractC8963xM.z, AbstractC8963xM.F, AbstractC8963xM.A, AbstractC8963xM.B, AbstractC8963xM.C, AbstractC8963xM.D, AbstractC8963xM.E);
    }
}
