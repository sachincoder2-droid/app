package defpackage;

/* JADX INFO: renamed from: Bd2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0121Bd2 implements InterfaceC0329Dd2 {
    public final String a;
    public final EnumC1161Ld2 b;
    public final EnumC0849Id2 c;

    public C0121Bd2(String str, EnumC1161Ld2 enumC1161Ld2, EnumC0849Id2 enumC0849Id2) {
        this.a = str;
        this.b = enumC1161Ld2;
        this.c = enumC0849Id2;
    }

    public final String a() {
        String strJ;
        EnumC1161Ld2 enumC1161Ld2 = EnumC1161Ld2.U;
        EnumC0849Id2 enumC0849Id2 = this.c;
        String str = this.a;
        EnumC1161Ld2 enumC1161Ld3 = this.b;
        if (enumC1161Ld3 == enumC1161Ld2) {
            int i = enumC0849Id2 == null ? -1 : AbstractC0017Ad2.a[enumC0849Id2.ordinal()];
            if (i == -1) {
                return AbstractC3708dj.j(str, " isn't in Bluetooth range — move closer, or check its power.");
            }
            if (i == 1) {
                return AbstractC6079mb1.e("Bluetooth is off — turn it on to control ", str, ".");
            }
            if (i == 2) {
                return AbstractC6079mb1.e("Maya isn't allowed to use Bluetooth — allow it to control ", str, ".");
            }
            throw new C6288nN();
        }
        String str2 = "";
        switch (enumC1161Ld3.ordinal()) {
            case 0:
                strJ = AbstractC3708dj.j(str, " is offline — check its power and WiFi.");
                break;
            case 1:
                strJ = AbstractC6079mb1.e("No internet on this phone — can't reach ", str, ".");
                break;
            case 2:
                strJ = AbstractC3708dj.j(str, " didn't answer — try again.");
                break;
            case 3:
                strJ = AbstractC3708dj.j(str, " isn't answering on this WiFi — check its power.");
                break;
            case 4:
                strJ = AbstractC3708dj.j(str, " has old firmware and only works on its own WiFi. Update the box to use it from anywhere.");
                break;
            case 5:
                strJ = AbstractC3708dj.j(str, " refused that command.");
                break;
            case 6:
                strJ = "";
                break;
            case 7:
                strJ = AbstractC3708dj.j(str, " has never been on the internet, so it only works next to it — on its WiFi or over Bluetooth.");
                break;
            case 8:
                strJ = AbstractC3708dj.j(str, "'s password was changed — enter the new one in Devices.");
                break;
            case 9:
                strJ = AbstractC3708dj.j(str, " was reset with its button. Tap the button on the box once, then try again.");
                break;
            case 10:
                strJ = AbstractC6079mb1.e("Enter ", str, "'s password in Devices to use it.");
                break;
            default:
                throw new C6288nN();
        }
        if (enumC1161Ld3 == EnumC1161Ld2.W || enumC1161Ld3 == EnumC1161Ld2.Y || enumC1161Ld3 == EnumC1161Ld2.X) {
            return strJ;
        }
        int i2 = enumC0849Id2 == null ? -1 : AbstractC0017Ad2.a[enumC0849Id2.ordinal()];
        if (i2 != -1) {
            if (i2 == 1) {
                str2 = " Turn on Bluetooth to control it while you're next to it.";
            } else {
                if (i2 != 2) {
                    throw new C6288nN();
                }
                str2 = " Allow Bluetooth for Maya to control it while you're next to it.";
            }
        }
        return AbstractC3708dj.j(strJ, str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0121Bd2)) {
            return false;
        }
        C0121Bd2 c0121Bd2 = (C0121Bd2) obj;
        return AbstractC2894ag3.b(this.a, c0121Bd2.a) && this.b == c0121Bd2.b && this.c == c0121Bd2.c;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        EnumC0849Id2 enumC0849Id2 = this.c;
        return iHashCode + (enumC0849Id2 == null ? 0 : enumC0849Id2.hashCode());
    }

    public final String toString() {
        return "Offline(name=" + this.a + ", why=" + this.b + ", nearby=" + this.c + ")";
    }
}
