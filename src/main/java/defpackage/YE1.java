package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class YE1 extends Sb3 {
    public final int c;

    public YE1(int i) {
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof YE1) && this.c == ((YE1) obj).c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c);
    }

    public final String toString() {
        return AbstractC3708dj.l(new StringBuilder("Wait(afterS="), this.c, ")");
    }
}
