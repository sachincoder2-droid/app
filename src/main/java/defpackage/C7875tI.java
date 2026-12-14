package defpackage;

/* JADX INFO: renamed from: tI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C7875tI {
    public final float a;
    public final float b;

    public C7875tI(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public static boolean b(Float f, Float f2) {
        return f.floatValue() <= f2.floatValue();
    }

    public final boolean a() {
        return this.a > this.b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C7875tI) {
            if (!a() || !((C7875tI) obj).a()) {
                C7875tI c7875tI = (C7875tI) obj;
                if (this.a != c7875tI.a || this.b != c7875tI.b) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        if (a()) {
            return -1;
        }
        return (Float.hashCode(this.a) * 31) + Float.hashCode(this.b);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
