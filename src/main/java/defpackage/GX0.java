package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class GX0 extends AbstractC1743Qt1 {
    public final String c;

    public GX0(String str) {
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GX0) && AbstractC2894ag3.b(this.c, ((GX0) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("RoomStarted(room="), this.c, ")");
    }
}
