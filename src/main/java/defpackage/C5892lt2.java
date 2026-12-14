package defpackage;

/* JADX INFO: renamed from: lt2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5892lt2 extends F73 {
    public final P73 b;

    public C5892lt2(P73 p73) {
        this.b = p73;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5892lt2) && AbstractC2894ag3.b(this.b, ((C5892lt2) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "Answered(answer=" + this.b + ")";
    }
}
