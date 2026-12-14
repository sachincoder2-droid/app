package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: El, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0462El extends AbstractC6588oV {
    public final Context a;
    public final KI2 b;
    public final KI2 c;
    public final String d;

    public C0462El(Context context, KI2 ki2, KI2 ki3, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.a = context;
        if (ki2 == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.b = ki2;
        if (ki3 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.c = ki3;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC6588oV)) {
            return false;
        }
        AbstractC6588oV abstractC6588oV = (AbstractC6588oV) obj;
        if (this.a.equals(((C0462El) abstractC6588oV).a)) {
            C0462El c0462El = (C0462El) abstractC6588oV;
            if (this.b.equals(c0462El.b) && this.c.equals(c0462El.c) && this.d.equals(c0462El.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreationContext{applicationContext=");
        sb.append(this.a);
        sb.append(", wallClock=");
        sb.append(this.b);
        sb.append(", monotonicClock=");
        sb.append(this.c);
        sb.append(", backendName=");
        return NK.h(sb, this.d, "}");
    }
}
