package defpackage;

/* JADX INFO: renamed from: Wh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2317Wh extends AbstractC2525Yh {
    public final int a;

    public C2317Wh(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2317Wh) && this.a == ((C2317Wh) obj).a;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.a);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Keep(why=");
        switch (this.a) {
            case 1:
                str = "NO_WORDS";
                break;
            case 2:
                str = "NO_VERB";
                break;
            case 3:
                str = "NONE_NAMED";
                break;
            case 4:
                str = "SEVERAL_NAMED";
                break;
            case 5:
                str = "AGREE";
                break;
            case 6:
                str = "MODEL_MENTIONED";
                break;
            case 7:
                str = "LATER_STEP";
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
