package defpackage;

/* JADX INFO: renamed from: kj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5581kj extends Qb3 {
    public final String d;

    public C5581kj(String str) {
        this.d = str;
    }

    @Override // defpackage.Qb3
    public final String d() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5581kj) && AbstractC2894ag3.b(this.d, ((C5581kj) obj).d);
    }

    public final int hashCode() {
        return this.d.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Skip(why="), this.d, ")");
    }
}
