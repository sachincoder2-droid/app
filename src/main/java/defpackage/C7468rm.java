package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: rm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7468rm {
    public final SX a;
    public final List b;
    public final String c;
    public final int d;
    public final W30 e;

    public C7468rm(SX sx, List list, String str, int i, W30 w30) {
        this.a = sx;
        this.b = list;
        this.c = str;
        this.d = i;
        this.e = w30;
    }

    public static C8890x5 a(SX sx) {
        C8890x5 c8890x5 = new C8890x5(5, false);
        if (sx == null) {
            throw new NullPointerException("Null surface");
        }
        c8890x5.b = sx;
        List listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            throw new NullPointerException("Null sharedSurfaces");
        }
        c8890x5.c = listEmptyList;
        c8890x5.d = null;
        c8890x5.e = -1;
        c8890x5.f = W30.d;
        return c8890x5;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C7468rm)) {
            return false;
        }
        C7468rm c7468rm = (C7468rm) obj;
        if (this.a.equals(c7468rm.a) && this.b.equals(c7468rm.b)) {
            String str = c7468rm.c;
            String str2 = this.c;
            if (str2 != null ? str2.equals(str) : str == null) {
                if (this.d == c7468rm.d && this.e.equals(c7468rm.e)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        String str = this.c;
        return ((((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.d) * 1000003) ^ this.e.hashCode();
    }

    public final String toString() {
        return "OutputConfig{surface=" + this.a + ", sharedSurfaces=" + this.b + ", physicalCameraId=" + this.c + ", surfaceGroupId=" + this.d + ", dynamicRange=" + this.e + "}";
    }
}
