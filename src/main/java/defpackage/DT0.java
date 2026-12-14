package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class DT0 extends AbstractC8292ur {
    public final int e;

    public DT0(int i) {
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DT0) && this.e == ((DT0) obj).e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e);
    }

    public final String toString() {
        return AbstractC3708dj.l(new StringBuilder("Token(token="), this.e, ")");
    }
}
