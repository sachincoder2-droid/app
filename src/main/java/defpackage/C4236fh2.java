package defpackage;

/* JADX INFO: renamed from: fh2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4236fh2 extends V03 {
    public final String d;

    public C4236fh2(String str) {
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4236fh2) && AbstractC2894ag3.b(this.d, ((C4236fh2) obj).d);
    }

    public final int hashCode() {
        return this.d.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Ask(message="), this.d, ")");
    }
}
