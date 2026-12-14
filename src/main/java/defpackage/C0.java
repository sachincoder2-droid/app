package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class C0 {
    public static final char a = (char) 8377;
    public static final List b = AbstractC6820pM.i("Unlimited talk. No daily limit.", "Every tool Maya has.", "More characters.");

    public static boolean a(C9401z0 c9401z0, boolean z) {
        switch (c9401z0.a.ordinal()) {
            case 1:
            case 2:
                if (!c9401z0.c && z) {
                    return true;
                }
            case 0:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                return false;
            default:
                throw new C6288nN();
        }
    }

    public static List b(EnumC1798Rh0 enumC1798Rh0, boolean z) {
        boolean z2;
        if (enumC1798Rh0 == EnumC1798Rh0.O) {
            return Q50.O;
        }
        switch (enumC1798Rh0.ordinal()) {
            case 0:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                z2 = false;
                break;
            case 1:
            case 2:
                z2 = true;
                break;
            default:
                throw new C6288nN();
        }
        A0 a0 = A0.R;
        A0 a1 = A0.Q;
        return (!z2 || z) ? AbstractC6820pM.i(a1, a0) : AbstractC6820pM.i(A0.O, A0.P, a1, a0);
    }
}
