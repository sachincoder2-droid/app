package defpackage;

/* JADX INFO: renamed from: jj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5313jj extends Qb3 {
    public final String d;

    public C5313jj(String str) {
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
        return (obj instanceof C5313jj) && AbstractC2894ag3.b(this.d, ((C5313jj) obj).d);
    }

    public final int hashCode() {
        return this.d.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Run(why="), this.d, ")");
    }
}
