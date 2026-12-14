package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;

/* JADX INFO: loaded from: classes.dex */
public interface GY {
    default float B0(float f) {
        return f / a();
    }

    default float C(float f) {
        return a() * f;
    }

    default int K(long j) {
        return Math.round(l0(j));
    }

    default float M(long j) {
        if (!C3566dB2.a(C3298cB2.b(j), 4294967296L)) {
            throw new IllegalStateException("Only Sp can convert to Px");
        }
        float[] fArr = AbstractC1171Lg0.a;
        if (p() < 1.03f) {
            return p() * C3298cB2.c(j);
        }
        InterfaceC1067Kg0 interfaceC1067Kg0A = AbstractC1171Lg0.a(p());
        float fC = C3298cB2.c(j);
        return interfaceC1067Kg0A == null ? p() * fC : interfaceC1067Kg0A.b(fC);
    }

    default int V(float f) {
        float fC = C(f);
        return Float.isInfinite(fC) ? Reader.READ_DONE : Math.round(fC);
    }

    float a();

    default long h0(long j) {
        if (j != 9205357640488583168L) {
            return AbstractC4986iW.a(C(N10.b(j)), C(N10.a(j)));
        }
        return 9205357640488583168L;
    }

    default float l0(long j) {
        if (C3566dB2.a(C3298cB2.b(j), 4294967296L)) {
            return C(M(j));
        }
        throw new IllegalStateException("Only Sp can convert to Px".toString());
    }

    float p();

    default long r0(float f) {
        return w(B0(f));
    }

    default long w(float f) {
        float[] fArr = AbstractC1171Lg0.a;
        if (!(p() >= 1.03f)) {
            return Xa3.p(f / p(), 4294967296L);
        }
        InterfaceC1067Kg0 interfaceC1067Kg0A = AbstractC1171Lg0.a(p());
        return Xa3.p(interfaceC1067Kg0A != null ? interfaceC1067Kg0A.a(f) : f / p(), 4294967296L);
    }

    default long x(long j) {
        if (j != 9205357640488583168L) {
            return AbstractC5143j53.a(B0(C2088Ub2.d(j)), B0(C2088Ub2.b(j)));
        }
        return 9205357640488583168L;
    }

    default float z0(int i) {
        return i / a();
    }
}
