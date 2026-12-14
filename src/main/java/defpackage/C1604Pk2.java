package defpackage;

/* JADX INFO: renamed from: Pk2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1604Pk2 extends AbstractC5143j53 {
    public final int c;

    public C1604Pk2(int i) {
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1604Pk2) && this.c == ((C1604Pk2) obj).c;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.c);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Hold(why=");
        switch (this.c) {
            case 1:
                str = "AGENTIC";
                break;
            case 2:
                str = "CUT";
                break;
            case 3:
                str = "NOT_USERS_TURN";
                break;
            case 4:
                str = "ALREADY_NUDGED";
                break;
            case 5:
                str = "TOOL_RUNNING";
                break;
            case 6:
                str = "CONFIRM_PENDING";
                break;
            case 7:
                str = "BACKGROUND_JOB";
                break;
            case 8:
                str = "NO_PROMISE";
                break;
            case 9:
                str = "QUESTION";
                break;
            case 10:
                str = "PROMISE_BEFORE_CALL";
                break;
            case 11:
                str = "HAND_OFF";
                break;
            case 12:
                str = "REFUSAL";
                break;
            case TYPE_UINT32_VALUE:
                str = "DELIVERED";
                break;
            case TYPE_ENUM_VALUE:
                str = "BEHAVIOUR";
                break;
            case TYPE_SFIXED32_VALUE:
                str = "USER_WAIT";
                break;
            case 16:
                str = "LOOKED";
                break;
            case TYPE_SINT32_VALUE:
                str = "HIS_STEP_FIRST";
                break;
            case TYPE_SINT64_VALUE:
                str = "WATCHING";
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
