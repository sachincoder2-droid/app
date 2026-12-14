package defpackage;

/* JADX INFO: renamed from: fM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4142fM {
    public final C3064bK a;
    public final YJ b;
    public final boolean c;

    public C4142fM(C3064bK c3064bK, YJ yj, boolean z) {
        this.a = c3064bK;
        this.b = yj;
        this.c = z;
    }

    public final String a() {
        YJ yj = this.b;
        return yj.c() + "/" + yj.b.size();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4142fM)) {
            return false;
        }
        C4142fM c4142fM = (C4142fM) obj;
        return AbstractC2894ag3.b(this.a, c4142fM.a) && AbstractC2894ag3.b(this.b, c4142fM.b) && this.c == c4142fM.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Unfinished(project=");
        sb.append(this.a);
        sb.append(", plan=");
        sb.append(this.b);
        sb.append(", interrupted=");
        return PU1.e(sb, this.c, ")");
    }
}
