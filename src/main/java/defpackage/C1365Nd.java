package defpackage;

/* JADX INFO: renamed from: Nd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1365Nd implements InterfaceC1573Pd {
    public final int a;

    public C1365Nd(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1365Nd) && this.a == ((C1365Nd) obj).a;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.a);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Skip(why=");
        switch (this.a) {
            case 1:
                str = "TIER_UNKNOWN";
                break;
            case 2:
                str = "NOT_LICENSED";
                break;
            case 3:
                str = "ALREADY_ON_DISK";
                break;
            case 4:
                str = "DOWNLOADING";
                break;
            case 5:
                str = "WAITING_FOR_WIFI";
                break;
            case 6:
                str = "NOT_SUPPORTED";
                break;
            case 7:
                str = "LANGUAGE";
                break;
            case 8:
                str = "DISK_UNREADABLE";
                break;
            case 9:
                str = "KEY_NOT_INCLUDED";
                break;
            case 10:
                str = "KEY_REFUSED";
                break;
            case 11:
                str = "RETRY_GAP";
                break;
            case 12:
                str = "NO_NETWORK";
                break;
            case TYPE_UINT32_VALUE:
                str = "NETWORK_UNKNOWN";
                break;
            case TYPE_ENUM_VALUE:
                str = "DATA_SAVER";
                break;
            case TYPE_SFIXED32_VALUE:
                str = "IN_SESSION";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }
}
