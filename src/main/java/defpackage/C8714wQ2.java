package defpackage;

/* JADX INFO: renamed from: wQ2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8714wQ2 {
    public final float a;
    public final float b;
    public final float c;

    public C8714wQ2(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8714wQ2)) {
            return false;
        }
        C8714wQ2 c8714wQ2 = (C8714wQ2) obj;
        return Float.compare(this.a, c8714wQ2.a) == 0 && Float.compare(this.b, c8714wQ2.b) == 0 && Float.compare(this.c, c8714wQ2.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + AbstractC1258Mc0.g(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "WakeScores(heyMaya=" + this.a + ", wakeUpMaya=" + this.b + ", helloMaya=" + this.c + ")";
    }
}
