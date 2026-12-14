package defpackage;

import java.util.Locale;

/* JADX INFO: renamed from: qi1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7186qi1 {
    public static final C6918pi1 a;

    static {
        C6918pi1 c6918pi1 = new C6918pi1();
        c6918pi1.b = -1073741824;
        c6918pi1.c = 1;
        a = c6918pi1;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0010  */
    public static C3736dq0 a(String str, int i, String str2) {
        boolean z;
        C3736dq0 c3736dq0;
        boolean z2 = false;
        if (str != null) {
            InterfaceC0139Bi0 interfaceC0139Bi0 = AbstractC7753sq0.a;
            if (AbstractC5868ln2.x(str, "[user hansa", false)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (str != null) {
            InterfaceC0139Bi0 interfaceC0139Bi1 = AbstractC7753sq0.a;
            if (AbstractC5868ln2.x(str, "[user ro raha", false)) {
                z2 = true;
            }
        }
        EnumC7134qX1 enumC7134qX1A = AbstractC7669sX1.a(str2);
        if (z2) {
            return new C3736dq0(4, "cry");
        }
        if (enumC7134qX1A != null) {
            c3736dq0 = new C3736dq0(4, (z ? "laugh_sad_words:" : "sad_words:").concat(enumC7134qX1A.name().toLowerCase(Locale.ROOT)));
        } else {
            if (z && i >= 3) {
                return new C3736dq0(2, "laugh");
            }
            if (!z) {
                return new C3736dq0(1, "-");
            }
            c3736dq0 = new C3736dq0(3, "laugh_cooldown");
        }
        return c3736dq0;
    }
}
