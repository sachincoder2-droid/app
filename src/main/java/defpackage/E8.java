package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class E8 {
    public static final E8 a = new E8();

    public static String a(E8 e8, List list) {
        return AbstractC6552oM.Q(AbstractC6552oM.l0(AbstractC6552oM.k0(list, new C8751wa(6)), 6), "; ", null, null, G1.j0, 30);
    }

    public static String b(int i) {
        int iC = AbstractC0094Ax.C(i);
        if (iC == 0) {
            return "photos ki permission nahi";
        }
        if (iC == 1 || iC == 2) {
            return "model ya chehra ready nahi";
        }
        if (iC == 3) {
            return "battery 20% se kam";
        }
        if (iC == 4) {
            return "rok diya gaya";
        }
        if (iC == 5) {
            return "folder khali tha";
        }
        throw new C6288nN();
    }

    public static String c(String str, C2206Vf0 c2206Vf0, int i, String str2) {
        String strV0 = AbstractC5868ln2.v0(str2, '/');
        StringBuilder sb = new StringBuilder("'");
        NK.i(i, c2206Vf0.b, "' folder ki ", " photos me ", sb);
        AbstractC0707Gu0.p(sb, str, " ka chehra dhoondhna shuru kar diya — har match ", strV0, " me copy hogi. Lagbhag ");
        return AbstractC3708dj.l(sb, (i / 240) + 1, " minute. Ho jaane pe main khud bata dungi aur album screen pe khol dungi. Abhi 'mil gayi' ya 'copy ho gayi' MAT bolna.");
    }
}
