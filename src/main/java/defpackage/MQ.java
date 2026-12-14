package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class MQ extends AbstractC5045ii3 {
    public final String b;

    public MQ(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MQ) && AbstractC2894ag3.b(this.b, ((MQ) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Refused(reason="), this.b, ")");
    }
}
