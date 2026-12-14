package defpackage;

/* JADX INFO: renamed from: Zy1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2699Zy1 extends AbstractC3506cz1 {
    public final float c;
    public final float d;

    public C2699Zy1(float f, float f2) {
        super(1, false, true);
        this.c = f;
        this.d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2699Zy1)) {
            return false;
        }
        C2699Zy1 c2699Zy1 = (C2699Zy1) obj;
        return Float.compare(this.c, c2699Zy1.c) == 0 && Float.compare(this.d, c2699Zy1.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + (Float.hashCode(this.c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeReflectiveQuadTo(dx=");
        sb.append(this.c);
        sb.append(", dy=");
        return AbstractC6494o8.m(sb, this.d, ')');
    }
}
