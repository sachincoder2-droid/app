package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class IA {
    public final EnumC4366gB a;
    public final int b;
    public final C8387vC c;
    public final int d;
    public final int e;
    public final long f;

    public IA(EnumC4366gB enumC4366gB, int i, C8387vC c8387vC, int i2, int i3, long j) {
        this.a = enumC4366gB;
        this.b = i;
        this.c = c8387vC;
        this.d = i2;
        this.e = i3;
        this.f = j;
    }

    public static IA a(IA ia, EnumC4366gB enumC4366gB, int i, C8387vC c8387vC, int i2, int i3, long j, int i4) {
        EnumC4366gB enumC4366gB2 = (i4 & 1) != 0 ? ia.a : enumC4366gB;
        int i5 = (i4 & 2) != 0 ? ia.b : i;
        C8387vC c8387vC2 = (i4 & 4) != 0 ? ia.c : c8387vC;
        int i6 = (i4 & 8) != 0 ? ia.d : i2;
        int i7 = (i4 & 16) != 0 ? ia.e : i3;
        long j2 = (i4 & 32) != 0 ? ia.f : j;
        ia.getClass();
        return new IA(enumC4366gB2, i5, c8387vC2, i6, i7, j2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IA)) {
            return false;
        }
        IA ia = (IA) obj;
        return this.a == ia.a && this.b == ia.b && AbstractC2894ag3.b(this.c, ia.c) && this.d == ia.d && this.e == ia.e && this.f == ia.f;
    }

    public final int hashCode() {
        int iQ = AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31);
        C8387vC c8387vC = this.c;
        return Long.hashCode(this.f) + AbstractC0707Gu0.q(this.e, AbstractC0707Gu0.q(this.d, (iQ + (c8387vC == null ? 0 : c8387vC.hashCode())) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CarromData(level=");
        sb.append(this.a);
        sb.append(", mySeat=");
        sb.append(this.b);
        sb.append(", game=");
        sb.append(this.c);
        sb.append(", wins=");
        sb.append(this.d);
        sb.append(", losses=");
        sb.append(this.e);
        sb.append(", startedAt=");
        return AbstractC3708dj.i(this.f, ")", sb);
    }

    public /* synthetic */ IA() {
        this(EnumC4366gB.MEDIUM, 0, null, 0, 0, 0L);
    }
}
