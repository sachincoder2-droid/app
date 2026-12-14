package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class O60 {
    public static final List k = AbstractC6820pM.i(new O60(200, 1, 0.45d, 0.5d, 900, 320.0d, false, false, 400, 4000), new O60(400, 1, 0.3d, 0.35d, 600, 230.0d, false, false, 400, 5000), new O60(600, 1, 0.2d, 0.25d, 400, 160.0d, false, false, 450, 6000), new O60(800, 2, 0.12d, 0.15d, 300, 110.0d, true, false, 500, 12000), new O60(1000, 2, 0.07d, 0.08d, 200, 80.0d, true, false, 500, 15000), new O60(1200, 2, 0.04d, 0.04d, 140, 55.0d, true, false, 550, 20000), new O60(1400, 3, 0.02d, 0.02d, 90, 35.0d, true, false, 600, 30000), new O60(1600, 3, 0.01d, 0.0d, 60, 22.0d, true, false, 650, 40000), new O60(1800, 4, 0.0d, 0.0d, 35, 12.0d, true, false, 700, 60000), new O60(2000, 6, 0.0d, 0.0d, 0, 1.0d, true, true, 800, 150000));
    public final int a;
    public final int b;
    public final double c;
    public final double d;
    public final int e;
    public final double f;
    public final boolean g;
    public final boolean h;
    public final long i;
    public final long j;

    public O60(int i, int i2, double d, double d2, int i3, double d3, boolean z, boolean z2, long j, long j2) {
        this.a = i;
        this.b = i2;
        this.c = d;
        this.d = d2;
        this.e = i3;
        this.f = d3;
        this.g = z;
        this.h = z2;
        this.i = j;
        this.j = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O60)) {
            return false;
        }
        O60 o60 = (O60) obj;
        return this.a == o60.a && this.b == o60.b && Double.compare(this.c, o60.c) == 0 && Double.compare(this.d, o60.d) == 0 && this.e == o60.e && Double.compare(this.f, o60.f) == 0 && this.g == o60.g && this.h == o60.h && this.i == o60.i && this.j == o60.j;
    }

    public final int hashCode() {
        return Long.hashCode(this.j) + PU1.b(this.i, AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC7055qD2.h(this.f, AbstractC0707Gu0.q(this.e, AbstractC7055qD2.h(this.d, AbstractC7055qD2.h(this.c, AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31, this.g), 31, this.h), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EngineLevel(elo=");
        sb.append(this.a);
        sb.append(", depth=");
        sb.append(this.b);
        sb.append(", randomRate=");
        sb.append(this.c);
        sb.append(", missCaptureRate=");
        sb.append(this.d);
        sb.append(", lossCp=");
        sb.append(this.e);
        sb.append(", temperatureCp=");
        sb.append(this.f);
        sb.append(", takesMateInOne=");
        sb.append(this.g);
        sb.append(", fullStrength=");
        sb.append(this.h);
        sb.append(", timeMs=");
        sb.append(this.i);
        sb.append(", nodes=");
        return AbstractC3708dj.i(this.j, ")", sb);
    }
}
