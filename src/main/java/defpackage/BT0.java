package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class BT0 extends AbstractC8292ur {
    public final int e;

    public BT0(int i) {
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BT0) && this.e == ((BT0) obj).e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e);
    }

    public final String toString() {
        return AbstractC3708dj.l(new StringBuilder("NotLegal(token="), this.e, ")");
    }
}
