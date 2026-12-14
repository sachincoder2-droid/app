package defpackage;

/* JADX INFO: renamed from: Pg0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1586Pg0 {
    public final int a;

    public C1586Pg0(int i) {
        this.a = i;
    }

    public final String a() {
        return "wght";
    }

    public final float b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1586Pg0)) {
            return false;
        }
        C1586Pg0 c1586Pg0 = (C1586Pg0) obj;
        c1586Pg0.getClass();
        return "wght".equals("wght") && this.a == c1586Pg0.a;
    }

    public final int hashCode() {
        return 113071012 + this.a;
    }

    public final String toString() {
        return AbstractC3708dj.k(new StringBuilder("FontVariation.Setting(axisName='wght', value="), this.a, ')');
    }
}
