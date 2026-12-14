package defpackage;

/* JADX INFO: renamed from: h42, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4603h42 {
    public String a;
    public long b;
    public String c;
    public long d = -4611686018427387904L;
    public boolean e;

    public final String a(Z32 z32, long j) {
        String str;
        if (!(z32 instanceof V32)) {
            if (z32 instanceof W32) {
                if (this.e) {
                    return null;
                }
                this.e = true;
                if (j - this.d < 2500) {
                    return null;
                }
                this.c = "bas aise hi ruko";
                this.d = j;
                return "bas aise hi ruko";
            }
            if (!(z32 instanceof Y32)) {
                if (z32.equals(X32.a)) {
                    return null;
                }
                throw new C6288nN();
            }
            if (AbstractC2894ag3.b(this.c, "perfect, smile!")) {
                return null;
            }
            this.c = "perfect, smile!";
            this.d = j;
            return "perfect, smile!";
        }
        this.e = false;
        switch (((V32) z32).a.ordinal()) {
            case 0:
                str = "chehra nahi dikh raha, camera ki taraf dekho";
                break;
            case 1:
                str = "roshni kam hai, light ki taraf mudo";
                break;
            case 2:
                str = "thoda paas aao";
                break;
            case 3:
                str = "thoda door jao";
                break;
            case 4:
                str = "chehra thoda upar";
                break;
            case 5:
                str = "chehra thoda neeche";
                break;
            case 6:
                str = "chehra beech me lao";
                break;
            case 7:
                str = "seedha camera me dekho";
                break;
            case 8:
                str = "sir seedha karo";
                break;
            default:
                throw new C6288nN();
        }
        if (!str.equals(this.a)) {
            this.a = str;
            this.b = j;
            return null;
        }
        if (j - this.b < 600) {
            return null;
        }
        if ((str.equals(this.c) && j - this.d < 6000) || j - this.d < 2500) {
            return null;
        }
        this.c = str;
        this.d = j;
        return str;
    }
}
