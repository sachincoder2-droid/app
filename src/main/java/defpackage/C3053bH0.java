package defpackage;

/* JADX INFO: renamed from: bH0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3053bH0 {
    public final boolean a;
    public final int b;
    public final boolean c;
    public final long d;
    public final boolean e;
    public final String f;

    public C3053bH0(int i, long j, String str, boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = i;
        this.c = z2;
        this.d = j;
        this.e = z3;
        this.f = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3053bH0)) {
            return false;
        }
        C3053bH0 c3053bH0 = (C3053bH0) obj;
        return this.a == c3053bH0.a && this.b == c3053bH0.b && this.c == c3053bH0.c && this.d == c3053bH0.d && this.e == c3053bH0.e && AbstractC2894ag3.b(this.f, c3053bH0.f);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        int i = this.b;
        return this.f.hashCode() + AbstractC7055qD2.i(PU1.b(this.d, AbstractC7055qD2.i((iHashCode + (i == 0 ? 0 : AbstractC0094Ax.C(i))) * 31, 31, this.c), 31), 31, this.e);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Verdict(newExit=");
        sb.append(this.a);
        sb.append(", kind=");
        switch (this.b) {
            case 1:
                str = "OEM_KILL";
                break;
            case 2:
                str = "LOW_MEMORY";
                break;
            case 3:
                str = "SIGNALED";
                break;
            case 4:
                str = "RESOURCE";
                break;
            case 5:
                str = "SYSTEM_OTHER";
                break;
            case 6:
                str = "USER_SWIPE";
                break;
            case 7:
                str = "FORCE_STOP";
                break;
            case 8:
                str = "USER_OTHER";
                break;
            case 9:
                str = "PERMISSION";
                break;
            case 10:
                str = "UPDATE";
                break;
            case 11:
                str = "CRASH";
                break;
            case 12:
                str = "SELF";
                break;
            case TYPE_UINT32_VALUE:
                str = "UNKNOWN";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(", inConversation=");
        sb.append(this.c);
        sb.append(", sinceTurnMs=");
        sb.append(this.d);
        sb.append(", resume=");
        sb.append(this.e);
        sb.append(", why=");
        return NK.h(sb, this.f, ")");
    }
}
