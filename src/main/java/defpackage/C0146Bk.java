package defpackage;

/* JADX INFO: renamed from: Bk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0146Bk extends AbstractC4480gc3 {
    public final String b;

    public C0146Bk(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0146Bk) && AbstractC2894ag3.b(this.b, ((C0146Bk) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Send(text="), this.b, ")");
    }
}
