package defpackage;

/* JADX INFO: renamed from: Vy1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2283Vy1 extends AbstractC3506cz1 {
    public final float c;
    public final float d;

    public C2283Vy1(float f, float f2) {
        super(3, false, false);
        this.c = f;
        this.d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2283Vy1)) {
            return false;
        }
        C2283Vy1 c2283Vy1 = (C2283Vy1) obj;
        return Float.compare(this.c, c2283Vy1.c) == 0 && Float.compare(this.d, c2283Vy1.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + (Float.hashCode(this.c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeLineTo(dx=");
        sb.append(this.c);
        sb.append(", dy=");
        return AbstractC6494o8.m(sb, this.d, ')');
    }
}
