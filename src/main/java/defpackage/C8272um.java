package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: um, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8272um {
    public static final C8272um d = new C8272um(0, 2, null);
    public static final Set e = Collections.unmodifiableSet(new HashSet(Arrays.asList(0, -1)));
    public static final YR f = new YR(new C8272um(0, 1, null));
    public final int a;
    public final int b;
    public final C0258Cm c;

    public C8272um(int i, int i2, C0258Cm c0258Cm) {
        this.a = i;
        if (i2 == 0) {
            throw new NullPointerException("Null streamState");
        }
        this.b = i2;
        this.c = c0258Cm;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C8272um)) {
            return false;
        }
        C8272um c8272um = (C8272um) obj;
        if (this.a == c8272um.a && AbstractC0094Ax.a(this.b, c8272um.b)) {
            C0258Cm c0258Cm = c8272um.c;
            C0258Cm c0258Cm2 = this.c;
            if (c0258Cm2 == null) {
                if (c0258Cm == null) {
                    return true;
                }
            } else if (c0258Cm2.equals(c0258Cm)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iC = (((this.a ^ 1000003) * 1000003) ^ AbstractC0094Ax.C(this.b)) * 1000003;
        C0258Cm c0258Cm = this.c;
        return (c0258Cm == null ? 0 : c0258Cm.hashCode()) ^ iC;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("StreamInfo{id=");
        sb.append(this.a);
        sb.append(", streamState=");
        int i = this.b;
        if (i != 1) {
            str = i != 2 ? "null" : "INACTIVE";
        } else {
            str = "ACTIVE";
        }
        sb.append(str);
        sb.append(", inProgressTransformationInfo=");
        sb.append(this.c);
        sb.append("}");
        return sb.toString();
    }
}
