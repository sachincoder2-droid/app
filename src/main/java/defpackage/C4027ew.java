package defpackage;

/* JADX INFO: renamed from: ew, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4027ew extends Hf3 {
    public final String d;

    public C4027ew(String str) {
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4027ew) && AbstractC2894ag3.b(this.d, ((C4027ew) obj).d);
    }

    public final int hashCode() {
        return this.d.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Hangup(reason="), this.d, ")");
    }
}
