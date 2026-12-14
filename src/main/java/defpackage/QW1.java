package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class QW1 implements E92 {
    public final MU O;
    public final MU P;
    public final MU Q;
    public final MU R;

    public QW1(MU mu, MU mu2, MU mu3, MU mu4) {
        this.O = mu;
        this.P = mu2;
        this.Q = mu3;
        this.R = mu4;
    }

    public static QW1 a(QW1 qw1, L10 l10, L10 l11, L10 l12, int i) {
        MU mu = l10;
        if ((i & 1) != 0) {
            mu = qw1.O;
        }
        MU mu2 = qw1.P;
        MU mu3 = l11;
        if ((i & 4) != 0) {
            mu3 = qw1.Q;
        }
        qw1.getClass();
        return new QW1(mu, mu2, mu3, l12);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QW1)) {
            return false;
        }
        QW1 qw1 = (QW1) obj;
        if (!AbstractC2894ag3.b(this.O, qw1.O)) {
            return false;
        }
        if (!AbstractC2894ag3.b(this.P, qw1.P)) {
            return false;
        }
        if (AbstractC2894ag3.b(this.Q, qw1.Q)) {
            return AbstractC2894ag3.b(this.R, qw1.R);
        }
        return false;
    }

    public final int hashCode() {
        return this.R.hashCode() + ((this.Q.hashCode() + ((this.P.hashCode() + (this.O.hashCode() * 31)) * 31)) * 31);
    }

    @Override // defpackage.E92
    public final AbstractC2959aw1 n(long j, EnumC8144uI0 enumC8144uI0, GY gy) {
        float fA = this.O.a(j, gy);
        float fA2 = this.P.a(j, gy);
        float fA3 = this.Q.a(j, gy);
        float fA4 = this.R.a(j, gy);
        float fC = C2088Ub2.c(j);
        float f = fA + fA4;
        if (f > fC) {
            float f2 = fC / f;
            fA *= f2;
            fA4 *= f2;
        }
        float f3 = fA2 + fA3;
        if (f3 > fC) {
            float f4 = fC / f3;
            fA2 *= f4;
            fA3 *= f4;
        }
        if (fA < 0.0f || fA2 < 0.0f || fA3 < 0.0f || fA4 < 0.0f) {
            throw new IllegalArgumentException(("Corner size in Px can't be negative(topStart = " + fA + ", topEnd = " + fA2 + ", bottomEnd = " + fA3 + ", bottomStart = " + fA4 + ")!").toString());
        }
        if (fA + fA2 + fA3 + fA4 == 0.0f) {
            return new C2583Yv1(Mf3.b(0L, j));
        }
        C6298nP1 c6298nP1B = Mf3.b(0L, j);
        EnumC8144uI0 enumC8144uI1 = EnumC8144uI0.O;
        float f5 = enumC8144uI0 == enumC8144uI1 ? fA : fA2;
        long jA = AbstractC6923pj1.a(f5, f5);
        if (enumC8144uI0 == enumC8144uI1) {
            fA = fA2;
        }
        long jA2 = AbstractC6923pj1.a(fA, fA);
        float f6 = enumC8144uI0 == enumC8144uI1 ? fA3 : fA4;
        long jA3 = AbstractC6923pj1.a(f6, f6);
        if (enumC8144uI0 != enumC8144uI1) {
            fA4 = fA3;
        }
        return new C2687Zv1(new PW1(c6298nP1B.a, c6298nP1B.b, c6298nP1B.c, c6298nP1B.d, jA, jA2, jA3, AbstractC6923pj1.a(fA4, fA4)));
    }

    public final String toString() {
        return "RoundedCornerShape(topStart = " + this.O + ", topEnd = " + this.P + ", bottomEnd = " + this.Q + ", bottomStart = " + this.R + ')';
    }
}
